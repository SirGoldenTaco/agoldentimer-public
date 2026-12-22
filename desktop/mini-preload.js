const { contextBridge, ipcRenderer } = require("electron");
// the small always-on-top window: it shows what the main page sends and sends back which button was pressed
contextBridge.exposeInMainWorld("mini", {
  onData: (cb) => ipcRenderer.on("ff-mini-data", (_e, d) => cb(d)),
  act: (a) => ipcRenderer.send("ff-mini-act", String(a)),
});
