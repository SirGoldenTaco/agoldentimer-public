# aGoldenTimer

Timers, alarms, a random timer, coin flips and dice, on Windows, Linux and Android. Everything stays on your device.

Free and open source. The downloads are built from the code in this repository by GitHub, and you can check that yourself (see [Checking it yourself](#checking-it-yourself)).

## Special thanks

- **Leyley** ([@blankedblaze-a11y](https://github.com/blankedblaze-a11y)): human brain, testing & ideas
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): human brain, testing & ideas
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): human brain, testing & ideas
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): human brain, testing & ideas

## Preview

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-coin-dark.png"><img src="docs/screenshots/timer-coin-dark.png" width="420" alt="Coin, dice and random timer"></a><br><b>Coin, dice and random timer</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-timers-light.png"><img src="docs/screenshots/timer-timers-light.png" width="420" alt="Timers and log"></a><br><b>Timers and log</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-settings-dark.png"><img src="docs/screenshots/timer-settings-dark.png" width="420" alt="Settings (every option)"></a><br><b>Settings (every option)</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-phone-amoled.png"><img src="docs/screenshots/timer-phone-amoled.png" width="220" alt="On Android (AMOLED)"></a><br><b>On Android (AMOLED)</b></td></tr>
</table>

<sub>The screenshots are the app's own interface made from this code (the small *Web* / *Android* label next to its name is the preview mode they were taken in).</sub>

## First start

The first time you open it (and once after an update), a short **Start setup** goes through every setting, one screen at a time. Nothing changes unless you change it; **Skip the start setup** leaves everything as it is, and Settings → Start setup → **Run the start setup again** shows it again. **Ask before quitting** (Settings, off) makes the X and Quit ask first.

## What it does

- **Coin flip and dice:** d3 to d20: call heads or tails, *Best of 3*, a built-in coin sound or your own, stats and the last 10 flips and rolls.
- **Random timer:** goes off somewhere between a shortest and a longest time (quick ranges: 5–20 s, 30 s–3 min, 1–10 min, 10–30 min). Optional: keep the time secret, auto-repeat, start it when you win a flip or roll.
- **Timers:** several at once, presets (breaks, lunch, random, custom), categories and notes; *Save as preset* for your own.
- **Alarms:** by time and weekday; they ring even when the app is closed.
- **Timer log:** everything you timed, grouped by day, with search, categories, an archive, *Copy as CSV* and a *time by category* chart.
- **When time's up:** flash the screen, pop up on top, vibrate-only, your own alarm sounds (in order or at random), alarm volume.
- **While a timer runs:** keep the screen awake, reopen the app if it's closed, tray options (Windows), a floating bubble and a home-screen widget (Android).
- **Keyboard:** **Space** flips or rolls, **Enter** starts / stops the timer.
- **Updates:** *Check for updates* (Windows) or pull down (Android). When one is found: **Install now** or **Later**; nothing downloads without a click. *Auto-check on launch* and *Install updates automatically* are optional (off). *Install right away when I press Check for updates* (Settings → Updates, off) installs a version that a check you started finds.
- **Start with Windows** (Linux: *Start when I sign in*, optional, off): opens hidden when you sign in.
- **Your look:** Light, Dark and AMOLED themes, text size.
- **The coin sound:** "Coin Flip" by EricsSoundschmiede on [Freesound](https://freesound.org/people/EricsSoundschmiede/sounds/709261/), CC0 (public domain); see [SOUND-LICENSE.txt](SOUND-LICENSE.txt). Built into the app.

**Everything starts off.** Every switch in Settings is off the first time you open it, and the app doesn't go online until you press something. The theme follows your device's light / dark setting until you pick one.

## Download and run

### Windows 10 / 11 (64-bit)
1. Download **`aGoldenTimer.exe`** from the [latest release](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest).
2. Run it. Nothing to install.
3. The file isn't code-signed (that costs money every year), so Windows may say *"Windows protected your PC"*: click **More info → Run anyway**. To be sure the file is really built from this code, see [Checking it yourself](#checking-it-yourself).

### Linux (64-bit)
1. Download **`aGoldenTimer.AppImage`** from the [latest release](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest).
2. Make it runnable: right-click → Properties → *Allow executing file as program*, or `chmod +x aGoldenTimer.AppImage`.
3. Open it. Nothing to install, no administrator rights. It needs WebKitGTK, which most Linux desktops already have (Ubuntu / Debian: `sudo apt install libwebkit2gtk-4.1-0`). If it doesn't open, start it from a terminal to see why; some systems need FUSE 2 for AppImages (Ubuntu 24.04 or newer: `sudo apt install libfuse2t64`).

### Android 7 or newer
1. Download **`aGoldenTimer.apk`** from the [latest release](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) on your phone.
2. Open it and allow your browser to install apps when Android asks.
3. Install. Updates come from this repo only.

Or install it from [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), which installs and updates every aGolden app.

## What it touches on your PC

### Windows
| | |
|---|---|
| **Reads** | Only its own data, and the sound files you pick for alarms. |
| **Writes** | Its own data (timers, alarms, log, settings) in the app's WebView storage. While an update you chose installs: `aGoldenTimer.update.exe` and `aGoldenTimer.update.ps1` next to the `.exe`, removed afterwards. |
| **Changes to Windows** | Only if you turn on *Start with Windows*: one entry in your user's startup list (Task Manager → Startup apps), removed when you turn it off. |
| **Administrator rights** | Never asked for. |

### Linux
| | |
|---|---|
| **Reads** | Only its own data, and the sound files you pick for alarms. |
| **Writes** | Its own data (timers, alarms, log, settings) in its folder in `~/.local/share`. While an update you chose installs: the new `.AppImage` next to the old one, swapped in place. |
| **Changes to your system** | Only if you turn on *Start when I sign in*: one file in `~/.config/autostart`, removed when you turn it off. |
| **Administrator rights** | Never asked for. |

### Android
| | |
|---|---|
| **Reads** | Only its own data, and the sound files you pick. |
| **Writes** | Its own private storage. |
| **Permissions** | Internet; a foreground service and notifications (running timers and alarms); exact alarms; the full-screen alarm; display over other apps (floating bubble, *Pop up on top*); vibrate; run at startup (bring your alarms back after a restart); install its own updates (Android asks). |
| **Root (optional)** | Only if you allow it: reopens the app after the phone restarts, or if it was closed while a timer runs (`am start`). |

## What it sends over the internet

**By itself:** nothing. It only checks for updates when you press *Check for updates* (Windows and Linux) or pull down (Android), or each time it opens if you turn on *Auto-check on launch*. An update downloads only when you press **Install now**, or by itself if you turn on *Install updates automatically* (for the check when it opens) or *Install right away when I press Check for updates* (for a check you start).

Everything else happens only when you use the feature:

- **Update checks:** `api.github.com`: this repo's newest release, and its download when you press **Install now**.
- **Fonts:** none. Alfa Slab One, Barlow and JetBrains Mono are built into the app (SIL Open Font License, see [FONTS-LICENSE.md](FONTS-LICENSE.md)).

That's the complete list of addresses in the code. There's no account, no ads, no analytics and no log server. A Claude API key, if you add one, stays on your device and goes only to `api.anthropic.com` (each answer costs a few cents on your own Claude Console account).

## Checking it yourself

- **The code:** everything the app runs is in this repo (`desktop/` for Windows and Linux, `app/` for Android).
- **Built by GitHub:** every release is made by GitHub Actions from this code ([`.github/workflows/build.yml`](.github/workflows/build.yml)), on GitHub's own machines; nothing is uploaded by hand. Each release names the commit and links to the exact build.
- **Signed attestations:** GitHub signs a record of which build made each file. With the [GitHub CLI](https://cli.github.com):
  ```
  gh attestation verify aGoldenTimer.exe -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.apk -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.AppImage -R SirGoldenTaco/agoldentimer-public
  ```
- **SHA-256 and VirusTotal:** every release lists each file's SHA-256 and links its VirusTotal scan (about 70 antivirus engines).
- **No log server:** the app has no address to send logs or reports to.
- **The Android signing key** belongs to the aGolden public editions only; its certificate names no person (`CN=aGolden public edition`).
- **Build it yourself:** fork the repo and run the *Build apps* workflow, or on your PC:

  Windows (Node.js 22):
  ```
  cd desktop
  copy ..\app\src\main\assets\index.html app\index.html
  node inject.mjs
  npm install
  npx @neutralinojs/neu build --embed-resources --release
  node stamp.mjs
  ```
  Linux (Node.js 22, curl, jq):
  ```
  cd desktop
  cp ../app/src/main/assets/index.html app/index.html
  node inject.mjs
  npm install
  bash linux-appimage.sh aGoldenTimer aGoldenTimer
  ```
  Android (JDK 17, Android SDK, Gradle 8.9):
  ```
  gradle :app:assembleRelease
  ```

## Removing it

> ⚠️ **Reset the app** and **Uninstall and delete its settings** can't be undone: they delete your timers, alarms and their log. Plain **Uninstall** keeps them, so you get them back if you install the app again.

**From the app:** Settings → **Danger zone** (dark red, folded until you open it). Press a button 3 times, then the app asks once more and shows what will be deleted; nothing happens unless you say Yes. **Reset the app** deletes its settings and opens it again; **Uninstall** removes the app's own file (or, in an unzipped copy, only the files on its own list that are still exactly as built: same name, size and SHA-256), its Start menu shortcuts and starting with Windows; **Uninstall and delete its settings** does both. Folders go only if nothing else is left in them. One plain, visible command window does what only works once the app has closed. Files you saved with it always stay. On Android, Uninstall opens Android's own uninstall screen.

**By hand:**

**Windows:** Close it (also from the tray) and delete `aGoldenTimer.exe`. Its data goes with the app's WebView storage; [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public)'s Uninstall removes it all.

**Linux:** Close it (also from the tray) and delete `aGoldenTimer.AppImage`, then its folder in `~/.local/share` (aGoldenTimer). If you turned on *Start when I sign in*, turn it off first (or delete its file in `~/.config/autostart`).

**Android:** uninstall it like any app (long-press its icon → Uninstall); its data goes with it.

## Notes

- Windows 10 / 11 (64-bit), Linux (64-bit, with WebKitGTK) and Android 7 or newer.
- Alarms ring when the app is closed on Android; on Windows and Linux the app has to be running (in the tray is enough).
- A hobby project, provided as is, without warranty.
- Found a bug? [Open an issue](../../issues/new/choose) (keep personal details out of it). A security problem? See [SECURITY.md](.github/SECURITY.md).

## What changed

See [CHANGELOG.md](CHANGELOG.md). Each release also lists the files changed since the one before, with a link to the line-by-line comparison.

## Licence

[MIT](LICENSE).

## About

Timers, alarms, a random timer, coin flips and dice, on Windows, Linux and Android. Everything stays on your device. No account, no tracking.
