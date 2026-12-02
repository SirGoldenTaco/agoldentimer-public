## What changed

- **Changed: the Windows and Linux app now runs in the same shell as the other aGolden apps.** Everything it keeps is in one folder, `C:\Users\<you>\aGolden\aGoldenTimer` (Linux `~/aGolden/aGoldenTimer`). The first time it opens, your timers, log and settings are copied over from the earlier version (Windows: `%APPDATA%\aGoldenTimer.exe`; Linux: `~/.local/share/aGoldenTimer`); that old folder is left exactly as it is and can be deleted once the new version shows your timers. The download is bigger than before.
- **Changed:** same black and gold colours as the other aGolden apps; the version shows next to the name at the top left.
- **Changed:** the .exe and the AppImage run from any folder, and you can move them any time; the app never moves itself.
- **Changed: Danger zone.** **Uninstall** now also removes the app's settings, and **keeps your saved files** unless you tick **Also delete my saved files (N files, X MB)** (unticked). **Reset the app** empties only its settings. A folder you picked yourself always stays.
- **Changed (Android):** files you save go to `Documents/aGoldenApps/aGoldenTimer` (older folders are moved there once); on Android, ticking the Uninstall box deletes them right away, even if you then cancel Android's own uninstall.
- **Changed:** every pop-up is the app's own, in its look. A command window (while an update installs, or for Reset / Uninstall) is announced first by a pop-up saying what it does.
- **New: Settings → aGoldenHub:** a card showing one of the other public aGolden apps, with a link to [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), and **Show the aGoldenHub bar at the bottom of the app** (off). Plain links: nothing is loaded or sent.
- **Changed: Settings** is one panel with a card per group; each group's title folds it (remembered on this device).
- **Fixed:** opening the app right after closing it no longer says it's already open: it waits a few seconds and opens.
- **Fixed:** two phone-only switches (*Reopen the app if it's closed while a timer runs*, *Floating bubble*) and *Vibrate-only alarm notification* showed on Windows and Linux, where they did nothing; they no longer show there.
- **Changed:** *Auto-check on launch* is now called **Check for updates when the app opens**. **Install updates automatically** (off): with both on, an update found when the app opens is installed without a press.

No new internet connections, and every setting stays off (the new aGoldenHub bar too).
