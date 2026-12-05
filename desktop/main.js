// this app's own portable/AppImage settings: kept (checked) in self.js, removed from the environment so nothing it
// starts takes this app's file for its own
require("./self").clean();
const { app, BrowserWindow, ipcMain, shell, protocol, net } = require("electron");
require("electron").app.on("session-created", (s) => { try { s.setSpellCheckerEnabled(false); s.setSpellCheckerLanguages([]); } catch (e) {} });   // no spelling dictionary downloaded from Google when the app opens
require("electron").app.on("session-created", (s) => { try { s.setSpellCheckerEnabled(false); s.setSpellCheckerLanguages([]); } catch (e) {} });   // no spelling dictionary downloaded
require("./home").setup();      // everything in C:\Users\<you>\aGolden\aGoldenTimer (Settings, Files, bin), wherever the .exe is
const broughtOver = require("./oldhome").bringOver(["aGoldenTimer.exe"]);      // once: the timers, log and settings of the version before this one

// Ctrl + / Ctrl - / Ctrl 0 change the text size (each aGolden page handles it), instead of Electron's own zoom
app.on("web-contents-created", (_e, wc) => {
  wc.on("before-input-event", (e, i) => {
    if (i.type === "keyDown" && (i.control || i.meta) && !i.alt && ["+", "=", "-", "_", "0"].includes(i.key)) {
      e.preventDefault();
      wc.executeJavaScript(`window.agTextSize && agTextSize.key(${JSON.stringify(i.key)})`).catch(() => {});
    }
  });
});

const fs = require("fs");
const os = require("os");
const path = require("path");
const { spawn } = require("child_process");
const { pathToFileURL } = require("url");

const APP = "aGoldenTimer";
const RELEASES = "https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest";
const EXE_NAME = process.platform === "linux" ? "aGoldenTimer.AppImage" : "aGoldenTimer.exe";          // the file to download from a release
// The page keeps its timers, log and settings in the browser storage of this address (the same one the version before
// used, so what was copied over is found). Nothing listens on it: the app answers these requests itself, from its own files.
const HOST = require("./oldhome").host(), HOME_URL = "http://" + HOST + "/";

let exeAssetUrl = null;
let win = null;

function servePage() {
  const root = path.join(__dirname, "web");
  protocol.handle("http", (req) => {
    let u; try { u = new URL(req.url); } catch { return new Response("", { status: 400 }); }
    if (u.host !== HOST) return net.fetch(req, { bypassCustomProtocolHandlers: true });
    let rel = decodeURIComponent(u.pathname); if (rel === "/" || rel === "") rel = "/index.html";
    const file = path.normalize(path.join(root, rel));
    if (!file.startsWith(root + path.sep) || !fs.existsSync(file) || !fs.statSync(file).isFile()) return new Response("Not found", { status: 404 });
    return net.fetch(pathToFileURL(file).toString());
  });
}

function createWindow() {
  win = new BrowserWindow({
    width: 1100, height: 860, minWidth: 460, minHeight: 500, title: APP, autoHideMenuBar: true, backgroundColor: "#14161a",
    icon: path.join(__dirname, "icon.png"),
    webPreferences: { preload: path.join(__dirname, "preload.js"), contextIsolation: true, nodeIntegration: false, sandbox: true,
      backgroundThrottling: false,          // timers keep counting and alarms ring while the window is minimized or in the tray
      autoplayPolicy: "no-user-gesture-required" },
  });
  try { win.removeMenu(); } catch (e) {}
  win.webContents.setWindowOpenHandler(({ url }) => { if (/^https:\/\//.test(url)) shell.openExternal(url); return { action: "deny" }; });
  // The app never leaves its own page: a dropped file or a link must not replace it
  win.webContents.on("will-navigate", (e, url) => { if (String(url).split("#")[0].split("?")[0] === HOME_URL) return;
    e.preventDefault(); if (/^https:\/\//.test(url)) shell.openExternal(url); });
  win.loadURL(HOME_URL);
  require("./tray").attach(win, { name: APP, ui: { "row": "toggle", "spots": [["#bubbleWrap", "after"]] } });   // tray switches, Start with Windows, Ask before quitting, Danger zone
}

// Linux, once: what the earlier version kept, handed to the page before it starts (it fills its own storage with it)
const NAMES_OLD = ["aGoldenTimer"];
ipcMain.on("ff-old", (e) => { e.returnValue = require("./oldhome").linuxItems(NAMES_OLD); });
ipcMain.on("ff-old-done", (e, from) => { require("./oldhome").linuxDone(from); e.returnValue = true; });
ipcMain.on("ff-info", (e) => { e.returnValue = { version: parseInt(String(app.getVersion()).split(".")[1], 10) || 0, platform: process.platform, broughtOver: !!broughtOver }; });
ipcMain.handle("ff-open", (_e, url) => { if (/^https:\/\//.test(String(url))) shell.openExternal(String(url)); return true; });

// An alarm rings: the window comes up maximized and stays on top; when the ringing stops it goes back exactly as it was.
let before = null;
ipcMain.handle("ff-raise", (_e, on) => {
  if (!win || win.isDestroyed()) return false;
  try {
    if (on && !before) {
      before = { max: win.isMaximized(), min: win.isMinimized(), vis: win.isVisible(), bounds: win.getNormalBounds() };
      win.show(); if (win.isMinimized()) win.restore(); win.maximize(); win.setAlwaysOnTop(true, "screen-saver"); win.focus();
    } else if (!on && before) {
      const b = before; before = null;
      win.setAlwaysOnTop(false);
      if (!b.max) { win.unmaximize(); try { win.setBounds(b.bounds); } catch (e) {} }
      if (b.min) win.minimize();
      if (!b.vis) win.hide();
    }
  } catch (e) {}
  return true;
});

const parts = (v) => String(v).replace(/^v/, "").split(".").map((x) => parseInt(x, 10) || 0);
function newer(a, b) {
  const x = parts(a), y = parts(b);
  for (let i = 0; i < 3; i++) if ((x[i] || 0) !== (y[i] || 0)) return (x[i] || 0) > (y[i] || 0);
  return false;
}
const ghHeaders = (accept) => ({
  Accept: accept,
    "User-Agent": "aGoldenTimer-Windows",
  "X-GitHub-Api-Version": "2022-11-28",
});

ipcMain.handle("update-check", async () => {
  const current = app.getVersion(), page = RELEASES;
  // the newest version from where the release page's address points (not counted against GitHub's hourly limit)
  try {
    const res = await fetch(page, { redirect: "manual", headers: { "User-Agent": APP } });
    if (res.status === 429) return { ok: false, error: "rate-limit", reset: Math.floor(Date.now() / 1000) + (Number(res.headers.get("retry-after")) || 3600), current };
    const loc = res.headers.get("location") || "", v = /\/releases\/tag\/v?([^/?#]+)$/.exec(loc);
    if (!v) return { ok: false, error: res.status === 404 || /\/releases\/?$/.test(loc) ? "http-404" : "http-" + res.status, current };
    const latest = v[1];
    exeAssetUrl = page.replace(/\/releases\/latest$/, "/releases/download/v" + latest + "/" + EXE_NAME);          // the plain download link (not counted either)
    return { ok: true, current, latest, available: newer(latest, current) };
  } catch { return { ok: false, error: "network", current }; }
});
ipcMain.handle("update-install", async (e) => {
  // The portable exe's real location; not set when running unpackaged.
  const target = require("./self").file();          // the exe (Windows) or the AppImage (Linux) you run
  if (!target) return { ok: false, error: "not-portable" };
  if (!exeAssetUrl) return { ok: false, error: "no-asset" };
  try {
    // GitHub redirects the asset to its file host, which must be fetched without the token.
    let res = await fetch(exeAssetUrl, { headers: { "User-Agent": APP }, redirect: "manual" });          // the plain download link: no key, not counted
    if (res.status >= 300 && res.status < 400) {
      res = await fetch(res.headers.get("location"));
    }
    if (!res.ok) return { ok: false, error: "http-" + res.status };

    const total = Number(res.headers.get("content-length")) || 0;
    const tmp = path.join(os.tmpdir(), "aGoldenTimer-update.exe");
    const out = fs.createWriteStream(tmp);
    // A full or locked disk must fail the update (reported like any other), not crash the app.
    let writeErr = null;
    out.on("error", (err) => { writeErr = err; });
    const reader = res.body.getReader();
    let done = 0, last = -1;
    for (;;) {
      if (writeErr) { reader.cancel().catch(() => {}); throw writeErr; }
      const { done: end, value } = await reader.read();
      if (end) break;
      out.write(Buffer.from(value));
      done += value.length;
      if (total) {
        const pct = Math.floor((done * 100) / total);
        if (pct !== last) { last = pct; e.sender.send("update-progress", pct); }
      }
    }
    await new Promise((r, j) => {
      if (writeErr) return j(writeErr);
      out.once("error", j);
      out.end(() => (writeErr ? j(writeErr) : r()));
    });

    if (process.platform === "linux") {           // Linux: a new file next to the AppImage, renamed over it, then started
      const next = target + ".new"; fs.copyFileSync(tmp, next); fs.chmodSync(next, 0o755); fs.renameSync(next, target); try { fs.unlinkSync(tmp); } catch {}
      spawn(target, [], { detached: true, stdio: "ignore" }).unref(); setTimeout(() => app.quit(), 300); return { ok: true };
    }
    // Swap the exe once this app has closed, then start the new version.
    const script = path.join(os.tmpdir(), "aGoldenTimer-update.cmd");
    fs.writeFileSync(
      script,
      [
        "@echo off",
        "set tries=0",
        ":wait",
        "timeout /t 1 /nobreak >nul",
        `copy /y "${tmp}" "${target}" >nul 2>&1 && goto run`,
        "set /a tries+=1",
        "if %tries% lss 60 goto wait",
        "exit /b 1",
        ":run",
        `start "" "${target}"`,
        `del "${tmp}"`,
        'del "%~f0"',
      ].join("\r\n")
    );
    spawn("cmd.exe", ["/c", script], { detached: true, stdio: "ignore", windowsHide: true }).unref();
    setTimeout(() => app.quit(), 300);
    return { ok: true };
  } catch (err) {
    return { ok: false, error: err && err.syscall ? "write" : "network" };
  }
});

if (!require("./single").claim(app, APP)) return;      // one copy at a time: a second one offers to show or force-close the open one
app.on("second-instance", () => { if (win) { if (win.isMinimized()) win.restore(); win.show(); win.focus(); } });      // also brings it back from the tray
app.whenReady().then(() => { servePage(); createWindow(); });
app.on("window-all-closed", () => app.quit());
