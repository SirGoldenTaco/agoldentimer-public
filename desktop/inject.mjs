// Adds the desktop-only bits to the page before it's packed into the exe:
// Neutralino's client library and the version/token the updater uses.
import fs from 'fs';
const p = 'app/index.html';
let s = fs.readFileSync(p, 'utf8');
const cfg = { version: parseInt(process.env.GITHUB_RUN_NUMBER || '0', 10), token: process.env.UPDATE_TOKEN || '' };
const tag = '<script src="js/neutralino.js"></script>\n<script>window.FF_DESKTOP=' + JSON.stringify(cfg) + ';</script>\n';
const i = s.indexOf('<script>');
if (i < 0) throw new Error('main script not found');
s = s.slice(0, i) + tag + s.slice(i);
fs.writeFileSync(p, s);
console.log('desktop page ready, version 1.' + cfg.version + (cfg.token ? ' with update token' : ' WITHOUT update token'));
