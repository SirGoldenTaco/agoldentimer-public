package com.agolden.flipfuse;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.view.WindowManager;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class MainActivity extends Activity {
    private static final int PICK_SOUND = 42;
    private static final String REPO = "SirGoldenTaco/agoldentimer-public";
    private static final String APK_NAME = "FlipAndFuse.apk";

    static volatile boolean visible;
    // timer state mirrored from the page, read by the floating bubble
    static volatile String timerState = "idle";

    /** A countdown running or an alarm ringing: an automatic update waits (it restarts the app). */
    static boolean busyTimer(String st) {
        return "ringing".equals(st) || "running".equals(st);
    }
    static volatile long timerEnd, timerRemain;
    static volatile boolean timerHidden;
    static volatile String timerId = "";
    private static java.lang.ref.WeakReference<MainActivity> instance;
    private WebView web;
    private ValueCallback<Uri[]> pending;

    // update state
    private String pendingAssetUrl;   // set while waiting for the "install unknown apps" permission
    private long pendingAssetSize;
    private boolean checking;
    private long lastCheck;
    private String deferredUrl;      // auto-update waiting for timers to finish
    private long deferredSize;
    private String deferredTag;
    private BroadcastReceiver installReceiver;
    private String installAction;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        overLockScreen(getIntent());
        // Keep the screen awake while the app is open so the random timer keeps running.
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

        web = new WebView(this);
        web.setBackgroundColor(0xFF000000);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setMediaPlaybackRequiresUserGesture(false);
        web.addJavascriptInterface(new Danger(this, web), "AGDanger");      // Settings → Danger zone (reset / uninstall)
        web.addJavascriptInterface(new Vault(this, web), "agVault");        // secrets (keys, tokens) encrypted with the Android Keystore; the page uses window.agVault
        web.addJavascriptInterface(new Bridge(), "AGoldenApp");
        // the page says which theme is on (Dark, Light, AMOLED) and its background colour: the phone's bars match it
        web.addJavascriptInterface(new Object() {
            @android.webkit.JavascriptInterface public void theme(String s) { runOnUiThread(() -> agBars(s)); }
        }, "agAndroid");
        web.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest req) {
                Uri u = req.getUrl();
                if ("file".equals(u.getScheme())) return false;
                // (12-17) a link no app on the phone opens (no browser, an odd scheme) used to crash the app
                try {
                    startActivity(new Intent(Intent.ACTION_VIEW, u));
                } catch (Exception e) {
                    android.widget.Toast.makeText(MainActivity.this, "No app on this phone opens this link.", android.widget.Toast.LENGTH_LONG).show();
                }
                return true;
            }
        });
        // Lets the page's "Choose sound" button open the phone's file picker.
        web.setWebChromeClient(new WebChromeClient() {
            @Override public boolean onConsoleMessage(android.webkit.ConsoleMessage m) {  return super.onConsoleMessage(m); }
            @Override
            public boolean onShowFileChooser(WebView view, ValueCallback<Uri[]> cb, FileChooserParams params) {
                if (pending != null) pending.onReceiveValue(null);
                pending = cb;
                Intent i = new Intent(Intent.ACTION_GET_CONTENT);
                i.addCategory(Intent.CATEGORY_OPENABLE);
                i.setType("audio/*");
                try {
                    startActivityForResult(Intent.createChooser(i, "Choose flip sound"), PICK_SOUND);
                } catch (Exception e) {
                    pending = null;
                    return false;
                }
                return true;
            }
        });
        setContentView(web);
        if (savedInstanceState != null) web.restoreState(savedInstanceState);
        else web.loadUrl("file:///android_asset/index.html");

        instance = new java.lang.ref.WeakReference<>(this);
        registerInstallReceiver();
        AlarmReceiver.ensureChannel(this);
        // the copy read when an alarm rings after a restart, before the phone is first unlocked
        AlarmReceiver.bootPrefs(this).edit().putBoolean("vibrateOnly", prefs().getBoolean("vibrateOnly", false)).apply();
        askNotificationPermission();
        // Quiet check on launch; only speaks up if there is an update.
        if (savedInstanceState == null && updatesEnabled() && prefs().getBoolean("autoUpdate", false)) {
            web.postDelayed(() -> checkForUpdate(false), 1500);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        visible = true;
        AlarmReceiver.cancelNotification(this);   // the page takes over ringing while it's on screen
        // Back from the "install unknown apps" settings screen: continue the update if allowed now.
        if (pendingAssetUrl != null && canInstall()) {
            String url = pendingAssetUrl;
            long size = pendingAssetSize;
            pendingAssetUrl = null;
            downloadAndInstall(url, size, false);
        }
        // Coming back after a while: look for updates again.
        if (lastCheck > 0 && updatesEnabled() && prefs().getBoolean("autoUpdate", false)
                && System.currentTimeMillis() - lastCheck > 30 * 60 * 1000L) {
            checkForUpdate(false);
        }
    }

    @Override
    protected void onStart() {
        super.onStart();
        stopService(new Intent(this, BubbleService.class));   // app is on screen: no bubble
    }

    @Override
    protected void onStop() {
        super.onStop();
        if (!"ringing".equals(timerState)) leaveLockScreen();
        maybeStartBubble();
    }

    private volatile boolean awakeRunning;

    private void applyAwake() {
        final boolean on = awakeRunning && prefs().getBoolean("keepAwake", false);
        runOnUiThread(() -> {
            if (on) getWindow().addFlags(android.view.WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
            else getWindow().clearFlags(android.view.WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        });
    }

    private android.content.SharedPreferences prefs() {
        return getSharedPreferences("ff", MODE_PRIVATE);
    }

    private boolean canOverlay() {
        return Build.VERSION.SDK_INT < 23 || Settings.canDrawOverlays(this);
    }

    private void maybeStartBubble() {
        String st = timerState;
        boolean active = "running".equals(st) || "paused".equals(st) || "ringing".equals(st);
        if (!active || !prefs().getBoolean("bubble", false) || !canOverlay()) return;
        Intent i = new Intent(this, BubbleService.class);
        try {
            if (Build.VERSION.SDK_INT >= 26) startForegroundService(i); else startService(i);
        } catch (Exception ignored) { }
    }

    @Override
    protected void onPause() {
        visible = false;
        super.onPause();
    }

    private void askNotificationPermission() {
        if (Build.VERSION.SDK_INT >= 33
                && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != android.content.pm.PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, 7);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] results) {
        super.onRequestPermissionsResult(requestCode, permissions, results);
        if (web != null) web.evaluateJavascript("window.ffNotifCheck&&window.ffNotifCheck()", null);
    }

    /** The alarm notification's Dismiss: asks the page to end every timer whose time is up. */
    static boolean dismissDone() {
        MainActivity a = instance != null ? instance.get() : null;
        if (a == null || a.web == null || a.isFinishing()) return false;
        a.runOnUiThread(() -> a.web.evaluateJavascript("window.ffDismissDone&&window.ffDismissDone()", null));
        return true;
    }

    /** Asks the page to stop the timer the bubble shows. Returns false if the app page isn't alive. */
    static boolean stopFromBubble(String id) {
        MainActivity a = instance != null ? instance.get() : null;
        if (a == null || a.web == null || a.isFinishing()) return false;
        a.runOnUiThread(() -> a.web.evaluateJavascript(
                "window.ffStopFromBubble&&window.ffStopFromBubble(" + JSONObject.quote(id == null ? "" : id) + ")", null));
        return true;
    }

    @Override
    protected void onDestroy() {
        if (installReceiver != null) {
            try { unregisterReceiver(installReceiver); } catch (Exception ignored) { }
        }
        super.onDestroy();
    }

    @Override
    protected void onSaveInstanceState(Bundle out) {
        super.onSaveInstanceState(out);
        if (web != null) web.saveState(out);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_SOUND && pending != null) {
            pending.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(resultCode, data));
            pending = null;
        }
    }

    // Back sends the app to the background instead of closing it, so a running timer isn't lost.
    @Override
    public void onBackPressed() {
        moveTaskToBack(true);
    }

    /* ------------------------------------------------------------ page bridge */

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        overLockScreen(intent);
    }

    /** When the alarm opens this screen: show it over the lock screen and wake the display, so the flash is seen. */
    @SuppressWarnings("deprecation")
    private void overLockScreen(Intent i) {
        if (i == null || !i.getBooleanExtra("ring", false)) return;
        if (Build.VERSION.SDK_INT >= 27) {
            setShowWhenLocked(true);
            setTurnScreenOn(true);
        } else {
            getWindow().addFlags(WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED | WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON);
        }
    }

    /** Once the alarm is dealt with, the app goes back behind the lock screen like any other app. */
    @SuppressWarnings("deprecation")
    private void leaveLockScreen() {
        if (getIntent() != null) getIntent().removeExtra("ring");
        if (Build.VERSION.SDK_INT >= 27) {
            setShowWhenLocked(false);
            setTurnScreenOn(false);
        } else {
            getWindow().clearFlags(WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED | WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON);
        }
    }

    private class Bridge {
        @JavascriptInterface
        public void setFlash(boolean on) {
            getSharedPreferences("ff", MODE_PRIVATE).edit().putBoolean("flash", on).apply();
        }

        @JavascriptInterface
        public void checkForUpdates() {
            runOnUiThread(() -> checkForUpdate(true));
        }

        /** Settings → Force update: the newest release again, even when it's the one installed (asks first, like an update). */
        @JavascriptInterface
        public void forceUpdate() {
            runOnUiThread(() -> checkForUpdate(true, true));
        }

        /** Called by the timer: ms since epoch when it should ring, or 0 to cancel. */
        @JavascriptInterface
        public void setAlarm(String atMs) {
            long at = 0;
            try { at = Long.parseLong(atMs); } catch (Exception ignored) { }
            AlarmReceiver.schedule(MainActivity.this, at);
            if (at > 0) runOnUiThread(MainActivity.this::askNotificationPermission);
        }

        /** The alarm sound picked in Settings (a data: URL), or "" for Android's own alarm sound. */
        @JavascriptInterface
        public void setAlarmSound(String dataUrl) {
            try {
                java.io.File f = new java.io.File(getFilesDir(), SoundProvider.FILE);
                android.content.SharedPreferences sp = getSharedPreferences("ff", MODE_PRIVATE);
                if (dataUrl == null || dataUrl.isEmpty() || !dataUrl.contains(",")) {
                    f.delete();
                    sp.edit().remove("alarmSoundTag").apply();
                } else {
                    byte[] data = android.util.Base64.decode(dataUrl.substring(dataUrl.indexOf(',') + 1), android.util.Base64.DEFAULT);
                    String tag = Integer.toHexString(java.util.Arrays.hashCode(data));
                    if (tag.equals(sp.getString("alarmSoundTag", "")) && f.exists()) return;
                    try (java.io.FileOutputStream o = new java.io.FileOutputStream(f)) { o.write(data); }
                    sp.edit().putString("alarmSoundTag", tag).apply();
                }
                AlarmReceiver.ensureChannel(MainActivity.this);
            } catch (Exception ignored) { }
        }

        /** Every running timer and upcoming alarm: JSON array of {at: ms since epoch, label, secret, alarm}.
         *  Alarms at a set time ("alarm": true) only become system alarms: the widget, the watchdog and keep-awake
         *  only look at the timers. */
        @JavascriptInterface
        public void setAlarms(String json) {
            try {
                JSONArray a = new JSONArray(json);
                JSONArray timers = new JSONArray();
                long[] at = new long[a.length()];
                String[] labels = new String[a.length()];
                for (int i = 0; i < a.length(); i++) {
                    JSONObject o = a.getJSONObject(i);
                    at[i] = o.getLong("at");
                    labels[i] = o.optString("label", "");
                    if (!o.optBoolean("alarm")) timers.put(o);
                }
                AlarmReceiver.scheduleMany(MainActivity.this, at, labels);
                TimerWidget.save(MainActivity.this, timers.toString(), json);
                KeepService.sync(MainActivity.this);
                awakeRunning = timers.length() > 0;
                applyAwake();
                if (at.length > 0) runOnUiThread(MainActivity.this::askNotificationPermission);
            } catch (Exception ignored) { }
        }

        /** Called whenever the timer changes: state, end time and time left (ms), secret mode. */
        @JavascriptInterface
        public void timerState(String st, String end, String remain, boolean hidden, String id) {
            if ("ringing".equals(timerState) && !"ringing".equals(st)) runOnUiThread(MainActivity.this::leaveLockScreen);
            timerState = st;
            timerId = id == null ? "" : id;
            try { timerEnd = Long.parseLong(end); } catch (Exception ignored) { }
            try { timerRemain = Long.parseLong(remain); } catch (Exception ignored) { }
            timerHidden = hidden;
            if (!busyTimer(st) && deferredUrl != null && canInstall()) {
                final String u = deferredUrl, t = deferredTag; final long z = deferredSize;
                deferredUrl = null;
                pageStatus("Installing update " + t.substring(1) + "…");
                runOnUiThread(() -> downloadAndInstall(u, z, true));
            }
        }

        /** Turn the floating bubble on/off. Returns whether it's usable now. */
        @JavascriptInterface
        public boolean setBubble(boolean on) {
            prefs().edit().putBoolean("bubble", on).apply();
            if (on && !canOverlay()) {
                runOnUiThread(() -> new AlertDialog.Builder(MainActivity.this)
                        .setTitle("Allow the floating bubble")
                        .setMessage("Android needs your OK to show the timer bubble over other apps. "
                                + "Turn on \"Allow display over other apps\" for aGoldenTimer, then come back.")
                        .setPositiveButton("Open settings", (d, w) -> openSettings(new Intent(
                                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                                Uri.parse("package:" + getPackageName()))))
                        .setNegativeButton("Cancel", null)
                        .show());
                return false;
            }
            return on;
        }

        /** Keep the screen on while a timer is running. */
        @JavascriptInterface
        public void setKeepAwake(boolean on) {
            prefs().edit().putBoolean("keepAwake", on).apply();
            applyAwake();
        }

        @JavascriptInterface
        public boolean keepAwake() { return prefs().getBoolean("keepAwake", false); }

        /** The watchdog that reopens the app when it gets closed while a timer runs. */
        @JavascriptInterface
        public void setWatchdog(boolean on) {
            prefs().edit().putBoolean("watchdog", on).apply();
            KeepService.sync(MainActivity.this);
        }

        @JavascriptInterface
        public boolean watchdog() { return KeepService.wanted(MainActivity.this); }

        /** Whether the alarm notification can show (the Alarms page warns when it can't). */
        @JavascriptInterface
        public boolean notificationsAllowed() { return AlarmReceiver.notificationsAllowed(MainActivity.this); }

        /** Opens Android's notification settings for this app. */
        @JavascriptInterface
        public void openNotificationSettings() {
            runOnUiThread(() -> {
                try {
                    if (Build.VERSION.SDK_INT >= 26) startActivity(new Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS)
                            .putExtra(Settings.EXTRA_APP_PACKAGE, getPackageName()));
                    else startActivity(new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.parse("package:" + getPackageName())));
                } catch (Exception ignored) { }
            });
        }

        @JavascriptInterface
        public boolean bubbleEnabled() {
            return prefs().getBoolean("bubble", false) && canOverlay();
        }

        @JavascriptInterface
        public void setVibrateOnly(boolean on) {
            prefs().edit().putBoolean("vibrateOnly", on).apply();
            AlarmReceiver.bootPrefs(MainActivity.this).edit().putBoolean("vibrateOnly", on).apply();
        }

        @JavascriptInterface
        public boolean vibrateOnly() {
            return prefs().getBoolean("vibrateOnly", false);
        }

        /** When Dismiss was pressed while the app was closed: that moment (ms), once; otherwise "0". */
        @JavascriptInterface
        public String takeDismiss() {
            android.content.SharedPreferences boot = AlarmReceiver.bootPrefs(MainActivity.this);   // dismissed before the first unlock
            long t = Math.max(prefs().getLong("dismissAt", 0), boot.getLong("dismissAt", 0));
            if (t > 0) { prefs().edit().remove("dismissAt").apply(); boot.edit().remove("dismissAt").apply(); }
            return String.valueOf(t);
        }

        @JavascriptInterface
        public void setAutoInstall(boolean on) {
            prefs().edit().putBoolean("autoInstall", on).apply();
        }

        @JavascriptInterface
        public boolean autoInstall() {
            return prefs().getBoolean("autoInstall", false);
        }

        @JavascriptInterface
        public void setAutoUpdate(boolean on) {
            prefs().edit().putBoolean("autoUpdate", on).apply();
        }

        @JavascriptInterface
        public boolean autoUpdate() {
            return prefs().getBoolean("autoUpdate", false);
        }

        @JavascriptInterface
        public String versionName() {
            return currentVersionName();
        }

        @JavascriptInterface
        public boolean updatesEnabled() {
            return MainActivity.this.updatesEnabled();
        }
    }

    private void pageStatus(String msg) {
        runOnUiThread(() -> web.evaluateJavascript(
                "window.ffUpdateStatus&&window.ffUpdateStatus(" + JSONObject.quote(msg) + ")", null));
    }

    /* ------------------------------------------------------------ update check */

    private boolean updatesEnabled() {
        return true;
    }

    private long currentVersionCode() {
        try {
            PackageInfo pi = getPackageManager().getPackageInfo(getPackageName(), 0);
            return Build.VERSION.SDK_INT >= 28 ? pi.getLongVersionCode() : pi.versionCode;
        } catch (Exception e) {
            return 0;
        }
    }

    private String currentVersionName() {
        try {
            return getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
        } catch (Exception e) {
            return "?";
        }
    }

    private void checkForUpdate(boolean manual) { checkForUpdate(manual, false); }

    private void checkForUpdate(boolean manual, boolean force) {
        if (!updatesEnabled()) {
            if (manual) pageStatus("Update checks aren't set up in this build.");
            return;
        }
        if (checking) return;
        checking = true;
        lastCheck = System.currentTimeMillis();
        if (manual) pageStatus("Checking for updates…");
        new Thread(() -> {
            try {
                HttpURLConnection c = (HttpURLConnection) new URL(
                        "https://api.github.com/repos/" + REPO + "/releases/latest").openConnection();
                
                c.setRequestProperty("Accept", "application/vnd.github+json");
                c.setRequestProperty("X-GitHub-Api-Version", "2022-11-28");
                c.setConnectTimeout(15000);
                c.setReadTimeout(15000);
                int code = c.getResponseCode();
                if (code != 200) throw new Exception("GitHub answered " + code);
                JSONObject rel = new JSONObject(readAll(c.getInputStream()));
                String tag = rel.getString("tag_name");                 // e.g. v1.7
                long latest = Long.parseLong(tag.substring(tag.lastIndexOf('.') + 1));
                String assetUrl = null;
                long assetSize = 0;
                JSONArray assets = rel.getJSONArray("assets");
                for (int i = 0; i < assets.length(); i++) {
                    JSONObject a = assets.getJSONObject(i);
                    if (APK_NAME.equals(a.getString("name"))) {
                        assetUrl = a.getString("url");
                        assetSize = a.optLong("size", 0);
                    }
                }
                final String fTag = tag;
                final String fUrl = assetUrl;
                final long fSize = assetSize;
                if ((force || latest > currentVersionCode()) && fUrl != null) {
                    boolean auto = !manual && !force && prefs().getBoolean("autoInstall", false) && canInstall();
                    // (12-17) an update restarts the app: it waits while a countdown runs or an alarm rings (alarms waiting
                    // for their time don't count, they are set again after the update by BootReceiver)
                    if (auto && !busyTimer(timerState)) {
                        pageStatus("Installing update " + fTag.substring(1) + "…");
                        runOnUiThread(() -> downloadAndInstall(fUrl, fSize, true));
                    } else if (auto) {
                        deferredUrl = fUrl; deferredSize = fSize; deferredTag = fTag;
                        pageStatus("Update " + fTag.substring(1) + " is ready. It installs as soon as no timer is running or ringing.");
                    } else {
                        runOnUiThread(() -> showUpdateDialog(fTag, fUrl, fSize));
                        pageStatus("Update available: " + fTag.substring(1));
                    }
                } else if (manual) {
                    pageStatus("You're up to date (" + currentVersionName() + ").");
                }
            } catch (Exception e) {
                if (manual) pageStatus("Couldn't check for updates. " + e.getMessage());
            } finally {
                checking = false;
            }
        }).start();
    }

    private void showUpdateDialog(String tag, String assetUrl, long size) {
        if (isFinishing()) return;
        new AlertDialog.Builder(this)
                .setTitle("Update to " + tag + " available")
                .setMessage("aGoldenTimer " + tag.substring(1) + " is ready. You have "
                        + currentVersionName() + ".\n\nYour stats and settings are kept.")
                .setPositiveButton("Install now", (d, w) -> startUpdate(assetUrl, size))
                .setNegativeButton("Later", null)
                .show();
    }

    /** A settings screen some phones don't have: the app's own details page instead, never a crash (12-17). */
    private void openSettings(Intent i) {
        try {
            startActivity(i);
        } catch (Exception e) {
            try {
                startActivity(new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.parse("package:" + getPackageName())));
            } catch (Exception e2) {
                android.widget.Toast.makeText(this, "This phone has no such settings screen.", android.widget.Toast.LENGTH_LONG).show();
            }
        }
    }

    private boolean canInstall() {
        return Build.VERSION.SDK_INT < 26 || getPackageManager().canRequestPackageInstalls();
    }

    private void startUpdate(String assetUrl, long size) {
        if (canInstall()) {
            downloadAndInstall(assetUrl, size, false);
            return;
        }
        pendingAssetUrl = assetUrl;
        pendingAssetSize = size;
        new AlertDialog.Builder(this)
                .setTitle("Allow updates")
                .setMessage("Android needs your OK once before aGoldenTimer can install its own updates. "
                        + "Turn on \"Allow from this source\", then come back.")
                .setPositiveButton("Open settings", (d, w) -> openSettings(new Intent(
                        Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                        Uri.parse("package:" + getPackageName()))))
                .setNegativeButton("Cancel", (d, w) -> pendingAssetUrl = null)
                .show();
    }

    /* ------------------------------------------------------------ download + install */

    private void downloadAndInstall(String assetUrl, long size, boolean quiet) {
        // open the app again once the new version is in (see BootReceiver, MY_PACKAGE_REPLACED)
        getSharedPreferences("ff", MODE_PRIVATE).edit().putLong("reopenAfterUpdate", System.currentTimeMillis()).apply();
        final TextView label;
        final ProgressBar bar;
        final AlertDialog dlg;
        if (quiet) {
            label = null; bar = null; dlg = null;
        } else {
            LinearLayout box = new LinearLayout(this);
            box.setOrientation(LinearLayout.VERTICAL);
            int pad = (int) (20 * getResources().getDisplayMetrics().density);
            box.setPadding(pad, pad, pad, pad / 2);
            label = new TextView(this);
            label.setText("Downloading…");
            label.setGravity(Gravity.START);
            bar = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
            bar.setMax(100);
            bar.setIndeterminate(size <= 0);
            box.addView(label);
            box.addView(bar);
            dlg = new AlertDialog.Builder(this)
                    .setTitle("Updating aGoldenTimer")
                    .setView(box)
                    .setCancelable(false)
                    .show();
        }

        new Thread(() -> {
            PackageInstaller.Session session = null;
            try {
                // Ask GitHub for the file; it answers with a redirect to the real download.
                HttpURLConnection c = (HttpURLConnection) new URL(assetUrl).openConnection();
                c.setInstanceFollowRedirects(false);
                
                c.setRequestProperty("Accept", "application/octet-stream");
                c.setRequestProperty("X-GitHub-Api-Version", "2022-11-28");
                c.setConnectTimeout(20000);
                c.setReadTimeout(30000);
                int code = c.getResponseCode();
                if (code == 301 || code == 302 || code == 303 || code == 307 || code == 308) {
                    String loc = c.getHeaderField("Location");
                    c.disconnect();
                    c = (HttpURLConnection) new URL(loc).openConnection(); // no token on the redirect
                    c.setConnectTimeout(20000);
                    c.setReadTimeout(30000);
                    code = c.getResponseCode();
                }
                if (code != 200) throw new Exception("Download failed (" + code + ")");
                long total = size > 0 ? size : c.getContentLengthLong();

                PackageInstaller pi = getPackageManager().getPackageInstaller();
                PackageInstaller.SessionParams params =
                        new PackageInstaller.SessionParams(PackageInstaller.SessionParams.MODE_FULL_INSTALL);
                params.setAppPackageName(getPackageName());
                if (Build.VERSION.SDK_INT >= 31) {
                    // Android 12+: an app updating itself may skip the Install prompt.
                    params.setRequireUserAction(PackageInstaller.SessionParams.USER_ACTION_NOT_REQUIRED);
                }
                int id = pi.createSession(params);
                session = pi.openSession(id);
                try (InputStream in = c.getInputStream();
                     OutputStream out = session.openWrite("base.apk", 0, total > 0 ? total : -1)) {
                    byte[] buf = new byte[16384];
                    long done = 0;
                    int n, lastPct = -1;
                    while ((n = in.read(buf)) > 0) {
                        out.write(buf, 0, n);
                        done += n;
                        if (total > 0) {
                            int pct = (int) (done * 100 / total);
                            if (pct != lastPct) {
                                lastPct = pct;
                                final int p = pct;
                                if (quiet) {
                                    if (p % 10 == 0) pageStatus("Downloading update… " + p + "%");
                                } else {
                                    runOnUiThread(() -> { bar.setProgress(p); label.setText("Downloading… " + p + "%"); });
                                }
                            }
                        }
                    }
                    session.fsync(out);
                }
                if (quiet) pageStatus("Installing update…");
                else runOnUiThread(() -> label.setText("Installing…"));
                Intent i = new Intent(installAction).setPackage(getPackageName());
                int flags = PendingIntent.FLAG_UPDATE_CURRENT
                        | (Build.VERSION.SDK_INT >= 31 ? PendingIntent.FLAG_MUTABLE : 0);
                PendingIntent sender = PendingIntent.getBroadcast(this, id, i, flags);
                session.commit(sender.getIntentSender());
                session.close();
                session = null;
                if (dlg != null) runOnUiThread(dlg::dismiss);
            } catch (Exception e) {
                if (session != null) { try { session.abandon(); } catch (Exception ignored) { } }
                final String msg = e.getMessage();
                if (quiet) {
                    pageStatus("Automatic update didn't finish. Pull down to try again.");
                    return;
                }
                runOnUiThread(() -> {
                    dlg.dismiss();
                    new AlertDialog.Builder(this)
                            .setTitle("Update failed")
                            .setMessage("Couldn't download the update. " + (msg != null ? msg : "")
                                    + "\n\nCheck your connection and try again.")
                            .setPositiveButton("OK", null)
                            .show();
                });
            }
        }).start();
    }

    private void registerInstallReceiver() {
        installAction = getPackageName() + ".INSTALL_STATUS";
        installReceiver = new BroadcastReceiver() {
            @Override
            public void onReceive(Context ctx, Intent intent) {
                int status = intent.getIntExtra(PackageInstaller.EXTRA_STATUS, -999);
                if (status == PackageInstaller.STATUS_PENDING_USER_ACTION) {
                    Intent confirm = intent.getParcelableExtra(Intent.EXTRA_INTENT);
                    if (confirm != null) {
                        confirm.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                        startActivity(confirm);
                    }
                } else if (status != PackageInstaller.STATUS_SUCCESS) {
                    String why = intent.getStringExtra(PackageInstaller.EXTRA_STATUS_MESSAGE);
                    if (status == PackageInstaller.STATUS_FAILURE_ABORTED) return; // user tapped Cancel
                    new AlertDialog.Builder(MainActivity.this)
                            .setTitle("Update not installed")
                            .setMessage(why != null ? why : "Android didn't install the update.")
                            .setPositiveButton("OK", null)
                            .show();
                }
            }
        };
        IntentFilter f = new IntentFilter(installAction);
        if (Build.VERSION.SDK_INT >= 33) registerReceiver(installReceiver, f, Context.RECEIVER_NOT_EXPORTED);
        else registerReceiver(installReceiver, f);
    }

    private static String readAll(InputStream in) throws Exception {
        ByteArrayOutputStream b = new ByteArrayOutputStream();
        byte[] buf = new byte[8192];
        int n;
        while ((n = in.read(buf)) > 0) b.write(buf, 0, n);
        in.close();
        return b.toString("UTF-8");
    }

    /** The phone's status and navigation bars take the page's background ("dark|rgb(20, 22, 26)"), with dark icons in Light. */
    private void agBars(String s) {
        try {
            String t = s == null ? "" : s.split("\\|")[0];
            int c = 0xFF000000;
            java.util.regex.Matcher m = java.util.regex.Pattern.compile("(\\d+)\\D+(\\d+)\\D+(\\d+)").matcher(s == null ? "" : s);
            if (m.find()) c = 0xFF000000 | (Integer.parseInt(m.group(1)) << 16) | (Integer.parseInt(m.group(2)) << 8) | Integer.parseInt(m.group(3));
            else if ("light".equals(t)) c = 0xFFF3F4F6;
            android.view.Window w = getWindow();
            w.setStatusBarColor(c);
            w.setNavigationBarColor(c);
            if (web != null) web.setBackgroundColor(c);
            android.view.View d = w.getDecorView();
            int f = d.getSystemUiVisibility(), lightBits = android.view.View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | android.view.View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR;
            d.setSystemUiVisibility("light".equals(t) ? (f | lightBits) : (f & ~lightBits));
        } catch (Exception ignored) {}
    }
}
