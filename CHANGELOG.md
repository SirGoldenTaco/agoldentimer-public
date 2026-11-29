# What changed in aGoldenTimer

Newest first. Each release on GitHub also lists the files changed since the one before.

## 1.2 — first public release of the clean version

- **Clean start:** version 1.1 was taken down because its built-in coin sound came from a game and wasn't ours to share. This version replaces it with **"Coin Flip" by EricsSoundschmiede** (CC0, public domain, credited in `SOUND-LICENSE.txt`); you can still pick your own sound. The repository was recreated so the old sound isn't in its history.
- **New: Linux (64-bit).** Download `aGoldenTimer.AppImage` from the release, make it runnable and open it; nothing to install, no administrator rights. Built by GitHub on its own Linux machine, with its SHA-256, a build attestation and a VirusTotal scan on the release page, like the Windows and Android files. It needs WebKitGTK, which most Linux desktops already have.
- **New, off: Start with Windows** (Linux: **Start when I sign in**). On: it opens hidden when you sign in (in the tray if one of the tray switches is on). Off: nothing is added to your startup list.
- **New, off: Install right away when I press Check for updates** (Settings → Updates). On: a new version found by a check you start installs at once. Off (the default): the app only says what it found and waits for you to press Update.
- **Everything 1.1 had is still here:** coin flip and dice, the random timer, timers and alarms, the timer log, and every switch still starts off.

## 1.1 — first public release (taken down: its coin sound wasn't ours to share; replaced by 1.2)

- **First public release:** coin flip and dice (d3 to d20) with calls, Best of 3, your own sound, stats and the last 10 results.
- **Everything starts off:** every switch in Settings is off until you choose it, and the app doesn't go online until you press something.
- **Random timer:** between a shortest and a longest time, with quick ranges; optional secret mode, auto-repeat and auto-start when you win a flip.
- **Timers and alarms:** several timers at once with presets, categories and notes; alarms by time and weekday that ring even when the app is closed (Android).
- **Timer log:** with search, archive, Copy as CSV and a time-by-category chart; optional grouping by day and notes.
- **When time's up (optional):** flash, pop up on top, vibrate-only, your own alarm sounds and volume.
- **While a timer runs (optional):** keep the screen awake, reopen if closed, tray options (Windows), floating bubble (Android); home-screen widget (Android).
- **Updates:** only when you press Check for updates (Windows) or pull down (Android); when one is found, Install now or Later. Auto-check on launch and Install updates automatically are optional.
- **Fonts:** built into the app (SIL Open Font License), so nothing is loaded from the internet when it opens.
