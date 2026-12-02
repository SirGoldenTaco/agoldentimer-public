/* aGoldenTimer only. Until this version the Windows app ran in a small runtime that kept the timers, the log and the
 * settings in its own browser storage (%APPDATA%\aGoldenTimer.exe\EBWebView, or a ".WebView2" folder beside the
 * .exe). The first time this version starts with nothing of its own yet, that storage is copied into
 * C:\Users\<you>\aGolden\aGoldenTimer\Settings, so everything is still there. The old folder is never changed or deleted.
 * Linux: the earlier version kept the same things in one small database file
 * (~/.local/share/<name>/localstorage/http_localhost_47813.localstorage); linuxItems() reads it and the page's storage
 * is filled from it once, before the page starts (preload.js). That file is never changed or deleted either.
 *   require("./oldhome").bringOver(names)   right after home.setup(), before the app is ready */
"use strict";
const { app } = require("electron");
const fs = require("fs"), path = require("path");
const PORT = 47813;
/** The address the page is opened at: the one its saved storage belongs to. */
exports.host = function () { try { const h = fs.readFileSync(path.join(app.getPath("userData"), "page-host.txt"), "utf8").trim(); if (/^(localhost|127\.0\.0\.1):\d+$/.test(h)) return h; } catch {} return "localhost:" + PORT; };

exports.bringOver = function (names) {
  if (process.platform !== "win32") return "";
  try {
    const dest = path.join(app.getPath("userData"), "Local Storage", "leveldb"), note = path.join(app.getPath("userData"), "moved-from-old-timer.txt");
    if (fs.existsSync(note) || (fs.existsSync(dest) && fs.readdirSync(dest).length)) return "";
    const roam = process.env.APPDATA || "", local = process.env.LOCALAPPDATA || "", exe = require("./self").file() || process.execPath;
    const tail = path.join("EBWebView", "Default", "Local Storage", "leveldb"), places = [];
    for (const n of names) { places.push(path.join(roam, n, tail), path.join(local, n, tail)); }
    for (const n of names) places.push(path.join(path.dirname(exe), n + ".WebView2", tail));
    // the one used last
    let best = "", when = 0;
    for (const p of places) { try { const fsn = fs.readdirSync(p).filter((f) => /\.(ldb|log)$/.test(f)); if (!fsn.length) continue; const t = Math.max(...fsn.map((f) => fs.statSync(path.join(p, f)).mtimeMs)); if (t > when) { when = t; best = p; } } catch {} }          // this copy's own earlier version only (the names given), the place used last
    if (!best) return "";
    fs.mkdirSync(dest, { recursive: true });
    for (const f of fs.readdirSync(best)) { if (f === "LOCK") continue; fs.copyFileSync(path.join(best, f), path.join(dest, f)); }
    fs.writeFileSync(note, "Timers, log and settings copied from " + best + " on " + new Date().toISOString() + "\r\n");
    // which address the old version's page had (its storage belongs to that address): kept, so this version opens the same one
    try {
      const seen = {};
      for (const f of fs.readdirSync(dest)) { if (!/\.(ldb|log)$/.test(f)) continue; const t = fs.readFileSync(path.join(dest, f)).toString("latin1"); for (const m of t.matchAll(/_http:\/\/((?:localhost|127\.0\.0\.1):\d{2,5})/g)) seen[m[1]] = (seen[m[1]] || 0) + 1; }
      const top = Object.keys(seen).sort((a, b) => seen[b] - seen[a])[0];
      if (top) fs.writeFileSync(path.join(app.getPath("userData"), "page-host.txt"), top);
    } catch {}
    return best;
  } catch { return ""; }
};

/* Linux: what the earlier version kept (every key and its text), or null when there is nothing to bring over or it was
 * already done. The page's storage is filled from it by preload.js, which then calls linuxDone(). */
const lnote = () => path.join(app.getPath("userData"), "moved-from-old-timer.txt");
exports.linuxItems = function (names) {
  if (process.platform !== "linux") return null;
  try {
    if (fs.existsSync(lnote())) return null;
    const os = require("os"), base = process.env.XDG_DATA_HOME || path.join(os.homedir(), ".local", "share");
    let best = "", when = 0;
    for (const n of names) {
      const d = path.join(base, n, "localstorage"); let fsn = []; try { fsn = fs.readdirSync(d); } catch { continue; }
      for (const f of fsn) { if (!/^http_(localhost|127\.0\.0\.1)_\d+\.localstorage$/.test(f)) continue; const t = fs.statSync(path.join(d, f)).mtimeMs; if (t > when) { when = t; best = path.join(d, f); } }
    }
    if (!best) return null;
    const { DatabaseSync } = require("node:sqlite");
    const tmp = path.join(app.getPath("userData"), "old-timer.localstorage");          // read from a copy: the old file is never opened for writing
    fs.mkdirSync(path.dirname(tmp), { recursive: true }); fs.copyFileSync(best, tmp);
    for (const x of ["-wal", "-shm"]) { try { fs.copyFileSync(best + x, tmp + x); } catch {} }
    const db = new DatabaseSync(tmp), out = {};
    for (const r of db.prepare("SELECT key, value FROM ItemTable").all()) {
      const v = r.value; out[String(r.key)] = typeof v === "string" ? v : Buffer.from(v).toString("utf16le");
    }
    db.close(); for (const x of ["", "-wal", "-shm"]) { try { fs.unlinkSync(tmp + x); } catch {} }
    return Object.keys(out).length ? { from: best, items: out } : null;
  } catch { return null; }
};
exports.linuxDone = function (from) { try { fs.writeFileSync(lnote(), "Timers, log and settings copied from " + String(from) + " on " + new Date().toISOString() + "\n"); } catch {} };
