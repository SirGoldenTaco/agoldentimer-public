package com.agolden.flipfuse;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

/**
 * After the phone restarts (or the app is updated) Android has forgotten every alarm. The running timers are kept
 * in the app's own storage, so they are set again here, and the watchdog brings the app back. This also runs right
 * after a restart, before the phone is unlocked (LOCKED_BOOT_COMPLETED), from a copy in device-protected storage, so
 * alarms ring then too.
 */
public class BootReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context c, Intent i) {
        // updated by itself: open again, like it was before the update 
        if (i != null && Intent.ACTION_MY_PACKAGE_REPLACED.equals(i.getAction())) {
            try {
                android.content.SharedPreferences ff = c.getSharedPreferences("ff", Context.MODE_PRIVATE);
                long asked = ff.getLong("reopenAfterUpdate", 0);
                if (asked > 0 && System.currentTimeMillis() - asked < 15 * 60 * 1000L) {
                    ff.edit().remove("reopenAfterUpdate").apply();
                    // Android 10+ quietly ignores an app opening itself from the background; with root, "am start" isn't
                    boolean done = false;
                    try { Process p = Runtime.getRuntime().exec(new String[]{"su", "-c", "am start -n " + c.getPackageName() + "/" + MainActivity.class.getName()}); done = p.waitFor() == 0; } catch (Exception ignored) { }
                    if (!done) try { c.startActivity(new Intent(c, MainActivity.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)); } catch (Exception ignored) { }
                }
            } catch (Exception ignored) { }
        }
        try {
            // LOCKED_BOOT_COMPLETED comes before the first unlock: then only the copy in device-protected storage can be read
            android.content.SharedPreferences sp = AlarmReceiver.prefs(c);
            JSONArray a = new JSONArray(sp.getString("scheduled", sp.getString("widgetTimers", "[]")));   // timers and alarms
            long now = System.currentTimeMillis();
            List<Long> at = new ArrayList<>();
            List<String> labels = new ArrayList<>();
            for (int k = 0; k < a.length(); k++) {
                JSONObject o = a.getJSONObject(k);
                if (o.optLong("at") > now) { at.add(o.getLong("at")); labels.add(o.optString("label", "")); }
            }
            if (at.isEmpty()) return;
            long[] t = new long[at.size()];
            for (int k = 0; k < t.length; k++) t[k] = at.get(k);
            AlarmReceiver.scheduleMany(c, t, labels.toArray(new String[0]));
            if (AlarmReceiver.unlocked(c) && KeepService.wanted(c) && KeepService.next(c)[0] > 0) {   // only for timers, not alarms at a set time
                Intent s = new Intent(c, KeepService.class).setAction("boot");
                if (Build.VERSION.SDK_INT >= 26) c.startForegroundService(s); else c.startService(s);
            }
        } catch (Exception ignored) { }
    }
}
