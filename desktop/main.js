// this app's own portable/AppImage settings: kept (checked) in self.js, removed from the environment so nothing it
// starts (apps it opens, tools, games) takes this app's file for its own
require("./self").clean();
const { app, BrowserWindow, ipcMain, shell, dialog } = require("electron");
require("electron").app.on("session-created", (s) => { try { s.setSpellCheckerEnabled(false); s.setSpellCheckerLanguages([]); } catch (e) {} });   // no spelling dictionary downloaded from Google when the app opens
require("./home").setup();      // everything in C:\Users\<you>\aGolden\<app> (Settings, Files, bin), wherever the .exe is; the old settings folder is moved there once
require("./backup").setup();      // Backup: the save icon next to Settings (kit backup.js)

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

const RELEASES = "https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest";
const EXE_NAME = process.platform === "linux" ? "aGoldenNoise.AppImage" : "aGoldenNoise.exe";          // the file to download from a release


let exeAssetUrl = null;

function createWindow() {
  const win = new BrowserWindow({ ...require("./frame").opts(),
    width: 480,
    height: 860,
    minWidth: 340, minHeight: 420,
    minHeight: 520,
    backgroundColor: "#14161a",
    title: "aGoldenNoise",
    autoHideMenuBar: true,
    icon: path.join(__dirname, "icon.png"),
    webPreferences: {
      preload: path.join(__dirname, "preload.js"),
      contextIsolation: true,
      nodeIntegration: false,
      sandbox: true,
      backgroundThrottling: false,     // the sound and the sleep timer keep going while the window is minimised
      autoplayPolicy: "no-user-gesture-required",
    },
  });

  // Links open in the default browser, never inside the app.
  win.webContents.setWindowOpenHandler(({ url }) => {
    if (url.startsWith("https://")) shell.openExternal(url);
    return { action: "deny" };
  });
  win.webContents.on("will-navigate", (e, url) => { if (String(url).split("#")[0] === String(win.webContents.getURL()).split("#")[0]) return;      // the page reloading itself (a new language): allowed
    if (!url.startsWith("file://")) {
      e.preventDefault();
      if (url.startsWith("https://")) shell.openExternal(url);
    }
  });

  win.loadFile(path.join(__dirname, "web", "index.html"));

  require("./tray").attach(win, { name: "aGoldenNoise", ui: {"row": "card", "spots": [["#aiCard", "after"]]} });   // the "Minimize to the system tray" switch
}

// ---- saving the sound file: you pick where (the USB key...), the page sends the bytes ----
const save = { fd: null, file: "", pending: [], stop: false };
function saveClose() { if (save.fd !== null) { try { fs.closeSync(save.fd); } catch {} save.fd = null; } }
/* Save to USB: the key is chosen once (its folder and which drive it is are kept in usb.json); after that the file goes
   straight onto it, with no picker. "Plugged in" = that folder is there and it is still the same drive. */
const usbFile = () => path.join(app.getPath("userData"), "usb.json");
const usbRead = () => { try { return JSON.parse(fs.readFileSync(usbFile(), "utf8")) || {}; } catch { return {}; } };
function usbState() {
  const u = usbRead(); if (!u.path) return { path: "" };
  let present = false, free = 0;
  try { const st = fs.statSync(u.path); present = st.isDirectory() && (u.dev == null || String(st.dev) === String(u.dev)); } catch {}
  if (present) { try { const f = fs.statfsSync(u.path); free = Number(f.bavail) * Number(f.bsize); } catch {} }
  const root = path.parse(u.path).root, name = process.platform === "win32" ? root.replace(/\\$/, "") : path.basename(u.path) || u.path;
  return { path: u.path, name, present, free };
}
ipcMain.handle("usb-get", () => usbState());
ipcMain.handle("usb-choose", async (e) => {
  const r = await dialog.showOpenDialog(BrowserWindow.fromWebContents(e.sender), { title: "Choose your USB key (or a folder on it)", properties: ["openDirectory"] });
  if (r.canceled || !r.filePaths[0]) return { ok: false };
  let dev = null; try { dev = String(fs.statSync(r.filePaths[0]).dev); } catch {}
  try { fs.writeFileSync(usbFile(), JSON.stringify({ path: r.filePaths[0], dev })); } catch { return { ok: false }; }
  return { ok: true };
});
ipcMain.handle("save-begin", async (e, name, to) => {
  saveClose(); save.pending = []; save.stop = false;
  const ext = path.extname(name).slice(1) || "mp3";
  if (to === "usb") {
    const u = usbState(); if (!u.path || !u.present) return { ok: false, error: "nokey" };
    const safe = String(name).replace(/[<>:"/\\|?*\x00-\x1f]/g, "_"), base = safe.slice(0, safe.length - ext.length - 1);
    let file = path.join(u.path, safe); for (let k = 2; fs.existsSync(file) && k < 200; k++) file = path.join(u.path, base + " (" + k + ")." + ext);      // never writes over a file that is already there
    try { save.fd = fs.openSync(file, "w"); save.file = file; return { ok: true, path: file }; } catch { return { ok: false, error: "open" }; }
  }
  const r = await dialog.showSaveDialog(BrowserWindow.fromWebContents(e.sender), {
    title: "Save the sound file (pick your USB key to put it straight on it)",
    defaultPath: path.join(app.getPath("music"), name),
    filters: [{ name: ext.toUpperCase() + " audio", extensions: [ext] }],
  });
  if (r.canceled || !r.filePath) return { ok: false, error: "cancelled" };
  try { save.fd = fs.openSync(r.filePath, "w"); save.file = r.filePath; return { ok: true, path: r.filePath }; }
  catch { return { ok: false, error: "open" }; }
});
ipcMain.handle("save-append", (_e, bytes) => { save.pending.push(Buffer.from(bytes.buffer, bytes.byteOffset, bytes.byteLength)); return true; });
// writes the waiting piece that many times in a row, then forgets it
ipcMain.handle("save-flush", async (e, times) => {
  const d = Buffer.concat(save.pending); save.pending = [];
  try {
    let last = -1;
    for (let k = 0; k < times; k++) {
      if (save.stop || save.fd === null) return { ok: false, error: "stopped" };
      await new Promise((res, rej) => fs.write(save.fd, d, 0, d.length, null, (err) => (err ? rej(err) : res())));
      const pct = Math.floor(((k + 1) * 100) / times);
      if (times > 1 && pct !== last) { last = pct; e.sender.send("save-progress", pct); }
    }
    return { ok: true };
  } catch (err) { return { ok: false, error: err && err.code === "ENOSPC" ? "full" : err && err.code === "EFBIG" ? "toobig" : "write" }; }
});
ipcMain.handle("save-end", () => { try { if (save.fd !== null) fs.fsyncSync(save.fd); } catch {} saveClose(); return { ok: true }; });
ipcMain.handle("save-cancel", async () => {
  save.stop = true; await new Promise((r) => setTimeout(r, 300)); saveClose(); save.pending = [];
  try { if (save.file) fs.unlinkSync(save.file); } catch {} save.file = ""; return true;
});
ipcMain.handle("save-show", () => { if (save.file) shell.showItemInFolder(save.file); return true; });

ipcMain.handle("app-version", () => app.getVersion());
// The speaker lookup asks Claude from here (a page loaded from a file can't always reach the API). Only that one address.
ipcMain.handle("http-post", async (_e, url, headers, body) => {
  if (!/^https:\/\/api\.anthropic\.com\//.test(String(url))) return { ok: false, error: "not-allowed" };
  try {
    const r = await fetch(url, { method: "POST", headers: headers || {}, body: String(body || ""), signal: AbortSignal.timeout(180000) });
    return { ok: true, status: r.status, body: await r.text() };
  } catch (e) { return { ok: false, error: "network" }; }
});

const parts = (v) => String(v).replace(/^v/, "").split(".").map((x) => parseInt(x, 10) || 0);
function newer(a, b) {
  const x = parts(a), y = parts(b);
  for (let i = 0; i < 3; i++) if ((x[i] || 0) !== (y[i] || 0)) return (x[i] || 0) > (y[i] || 0);
  return false;
}
const ghHeaders = (accept) => ({
  Accept: accept,
    "User-Agent": "aGoldenNoise-Windows",
  "X-GitHub-Api-Version": "2022-11-28",
});

ipcMain.handle("update-check", async () => {
  const current = app.getVersion(), page = RELEASES;
  // the newest version from where the release page's address points (not counted against GitHub's hourly limit)
  try {
    const res = await fetch(page, { redirect: "manual", headers: { "User-Agent": "aGoldenNoise" } });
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
    let res = await fetch(exeAssetUrl, { headers: { "User-Agent": "aGoldenNoise" }, redirect: "manual" });          // the plain download link: no key, not counted
    if (res.status >= 300 && res.status < 400) {
      res = await fetch(res.headers.get("location"));
    }
    if (!res.ok) return { ok: false, error: "http-" + res.status };

    const total = Number(res.headers.get("content-length")) || 0;
    const tmp = path.join(os.tmpdir(), "aGoldenNoise-update.exe");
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
    // the whole program or nothing (12-17 sweep): a dropped connection must never copy a cut-off file over the app
    { let sz = -1, mz = ""; try { sz = fs.statSync(tmp).size; const fd = fs.openSync(tmp, "r"), b = Buffer.alloc(2); fs.readSync(fd, b, 0, 2, 0); fs.closeSync(fd); mz = b.toString("latin1"); } catch {}
      if (sz <= 0 || (total && sz !== total) || mz !== (process.platform === "linux" ? "\x7fE" : "MZ")) { try { fs.rmSync(tmp, { force: true }); } catch {} return { ok: false, error: "incomplete" }; } }
    if (/[%^&|<>!"]/.test(target) || /[%^&|<>!"]/.test(os.tmpdir())) return { ok: false, error: "odd-path" };      // these break the update script
    const script = path.join(os.tmpdir(), "aGoldenNoise-update.cmd");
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

if (!require("./single").claim(app, "aGoldenNoise")) return;      // one copy at a time: a second one offers to show or force-close the open one
app.on("second-instance", () => { const w = BrowserWindow.getAllWindows()[0]; if (w) { if (w.isMinimized()) w.restore(); w.show(); w.focus(); } });
app.commandLine.appendSwitch("autoplay-policy", "no-user-gesture-required");   // the schedule (Settings → Play) starts the sound with no click
app.whenReady().then(createWindow);
app.on("window-all-closed", () => app.quit());
