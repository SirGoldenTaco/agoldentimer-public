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
});
contextBridge.exposeInMainWorld("trayOpt", (v) => ipcRenderer.invoke("tray-opt", v));
contextBridge.exposeInMainWorld("agVault", { get: (k) => ipcRenderer.sendSync("ag-vault", "get", String(k)), set: (k, v) => ipcRenderer.sendSync("ag-vault", "set", String(k), v == null ? "" : String(v)), safe: () => ipcRenderer.sendSync("ag-vault", "safe") });      // secrets, kept encrypted (home.js)
