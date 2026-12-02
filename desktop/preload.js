const { contextBridge, ipcRenderer } = require("electron");

contextBridge.exposeInMainWorld("native", {
  saveBegin: (name) => ipcRenderer.invoke("save-begin", name),
  saveAppend: (bytes) => ipcRenderer.invoke("save-append", bytes),
  saveFlush: (times) => ipcRenderer.invoke("save-flush", times),
  saveEnd: () => ipcRenderer.invoke("save-end"),
  saveCancel: () => ipcRenderer.invoke("save-cancel"),
  saveShow: () => ipcRenderer.invoke("save-show"),
  onSaveProgress: (cb) => ipcRenderer.on("save-progress", (_e, pct) => cb(pct)),
  version: () => ipcRenderer.invoke("app-version"),
  httpPost: (url, headers, body) => ipcRenderer.invoke("http-post", url, headers, body),
  checkUpdate: () => ipcRenderer.invoke("update-check"),
  installUpdate: () => ipcRenderer.invoke("update-install"),
  onUpdateProgress: (cb) => ipcRenderer.on("update-progress", (_e, pct) => cb(pct)),
});
contextBridge.exposeInMainWorld("trayOpt", (v) => ipcRenderer.invoke("tray-opt", v));
contextBridge.exposeInMainWorld("agVault", { get: (k) => ipcRenderer.sendSync("ag-vault", "get", String(k)), set: (k, v) => ipcRenderer.sendSync("ag-vault", "set", String(k), v == null ? "" : String(v)), safe: () => ipcRenderer.sendSync("ag-vault", "safe") });      // secrets, kept encrypted (home.js)
