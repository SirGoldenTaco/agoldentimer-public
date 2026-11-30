## What changed

- **Fixed: alarms.** Cancelling an alarm's countdown now turns the alarm off (it used to come straight back, a day later). An alarm's card shows when it rings, with the day.
- **New: Start setup.** The first time you open the app, and once after this update, a short setup goes through every setting, one screen at a time. Nothing changes unless you change it; **Skip the start setup** leaves everything as it is. Settings → Start setup → **Run the start setup again** shows it again.
- **New, off: Ask before quitting.** The X (when it doesn't close to the tray) and **Quit** ask first.
- **New: Settings → Danger zone** (folded until you open it): **Reset the app**, **Uninstall** and **Uninstall and delete its settings**. Each button must be pressed 3 times, then the app asks once more and shows what will be deleted. Uninstall removes the app's own file, its own folder in `%LOCALAPPDATA%\Programs` if it was installed there (in an unzipped copy: only the files on the app's own list, written when it was built, that are still exactly as they were: same name, size and SHA-256), its Start menu shortcuts and starting with Windows. Folders go only if nothing else is left in them. What only works once the app has closed is done by one plain, visible command window; no script file, nothing hidden. Files you saved with the app always stay. On Android, Uninstall opens Android's own uninstall screen (the app asks for permission to show it, nothing more).
- **Fixed:** the X now does only what **Close to the system tray** says (off: the X quits), even with **Tell me about updates** on.
- **The window's position is kept in the app's own settings** (no `.tmp` folder next to the `.exe` anymore).
- **No PowerShell anymore.** Start with Windows uses Windows' own `reg.exe`; updating opens a visible window.
- **Fixed:** the top bar is readable in the Light theme.

No new internet connections.
