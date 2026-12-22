const { contextBridge, ipcRenderer } = require("electron");

// what the page calls the desktop app: its version number (1.<n>) and that it runs in the shared desktop shell
// Linux, once: the timers, log and settings of the earlier version go into this page's storage before the page starts
// (only when this version has nothing of its own yet; the old file is left as it is)
try {
  const old = ipcRenderer.sendSync("ff-old");
  if (old && old.items && location.protocol === "http:") {
    let mine = false; for (let i = 0; i < localStorage.length; i++) if (/^ff\./.test(localStorage.key(i))) { mine = true; break; }
    if (!mine) for (const k of Object.keys(old.items)) { try { localStorage.setItem(k, old.items[k]); } catch (e) {} }
    ipcRenderer.sendSync("ff-old-done", old.from);
  }
} catch (e) {}
const info = ipcRenderer.sendSync("ff-info");
contextBridge.exposeInMainWorld("FF_DESKTOP", { electron: true, version: info.version, platform: info.platform });
contextBridge.exposeInMainWorld("ffNative", {
  checkUpdate: () => ipcRenderer.invoke("update-check"),
  installUpdate: () => ipcRenderer.invoke("update-install"),
  onUpdateProgress: (cb) => ipcRenderer.on("update-progress", (_e, pct) => cb(pct)),
  raise: (on) => ipcRenderer.invoke("ff-raise", !!on),          // an alarm rings: the window comes up, maximized, on top; back after
  openExternal: (url) => ipcRenderer.invoke("ff-open", String(url)),
  progress: (o) => ipcRenderer.invoke("ff-progress", o),          // the nearest timer on the taskbar icon and in the tray tooltip
  keys: (map) => ipcRenderer.invoke("ff-keys", map),              // keyboard shortcuts that work from anywhere (none until set)
  onKey: (cb) => ipcRenderer.on("ff-key", (_e, k) => cb(k)),
  mini: (open) => ipcRenderer.invoke("ff-mini", !!open),          // the small window that stays on top
  miniData: (d) => ipcRenderer.send("ff-mini-data", d),
  onMiniAct: (cb) => ipcRenderer.on("ff-mini-act", (_e, a) => cb(a)),
  onMiniClosed: (cb) => ipcRenderer.on("ff-mini-closed", () => cb()),
});
contextBridge.exposeInMainWorld("ffAway", (cb) => ipcRenderer.on("ff-away", (_e, v) => cb(!!v)));      // hidden in the tray or minimized
contextBridge.exposeInMainWorld("trayOpt", (v) => ipcRenderer.invoke("tray-opt", v));
contextBridge.exposeInMainWorld("agVault", { get: (k) => ipcRenderer.sendSync("ag-vault", "get", String(k)), set: (k, v) => ipcRenderer.sendSync("ag-vault", "set", String(k), v == null ? "" : String(v)), safe: () => ipcRenderer.sendSync("ag-vault", "safe") });      // secrets, kept encrypted (home.js)
/* Backup (kit backup.js): the save icon next to Settings */
try { const { contextBridge: cbBk, ipcRenderer: irBk } = require("electron"); cbBk.exposeInMainWorld("agBackup", { view: () => irBk.invoke("ag-backup-view"), set: (o) => irBk.invoke("ag-backup-set", o), run: (p, w) => irBk.invoke("ag-backup-run", p, w), list: () => irBk.invoke("ag-backup-list"), compare: (id, p) => irBk.invoke("ag-backup-compare", id, p), restore: (id, g, p) => irBk.invoke("ag-backup-restore", id, g, p), pick: (w) => irBk.invoke("ag-backup-pick", w), openHere: () => irBk.invoke("ag-backup-open"), onChange: (cb) => irBk.on("ag-backup-change", () => cb()) }); } catch (e) {}
/* Settings → Text size (kit zoom-preload.txt, 12-19): the window's real zoom, so the page lays out like a smaller window and
   its rules for narrow windows see the bigger text; without this the page falls back to CSS zoom */
try { const { contextBridge: cbZm, webFrame: wfZm } = require("electron"); cbZm.exposeInMainWorld("agPageZoom", (z) => { const n = Number(z); if (!(n >= 0.5 && n <= 3)) return false; wfZm.setZoomFactor(n); return true; }); } catch (e) {}
