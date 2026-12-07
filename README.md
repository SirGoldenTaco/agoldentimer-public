# aGoldenTimer

Timers, alarms, a random timer, coin flips and dice, on Windows, Linux and Android. Everything stays on your device.

Free and open source. The downloads are built from the code in this repository by GitHub, and you can check that yourself (see [Checking it yourself](#checking-it-yourself)).

## Languages

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 languages: English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 and 繁體中文. All but English were translated with a local AI model and then
checked: a few lines may stay in English or read a little stiffly. Corrections welcome (open an issue).

The app opens in your device's language when it has it, in English otherwise. **Settings → Language** changes it any
time: a menu you can fold, with a search box, each language written in its own name. Every text is in the app itself
(`app/src/main/assets/lang/`): nothing is translated online and nothing is downloaded.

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
- **While a timer runs:** keep the screen awake, tray options (Windows and Linux); reopen the app if it's closed, a floating bubble and a home-screen widget (Android only: on a PC those switches don't show).
- **Keyboard:** **Space** flips or rolls, **Enter** starts / stops the timer.
- **Updates:** *Check for updates* (Windows) or pull down (Android). When one is found: **Install now** or **Later**; nothing downloads without a click. *Check for updates when the app opens* and *Install updates automatically* are optional (off): with both on, an update found when the app opens is installed without a press. *Install right away when I press Check for updates* (Settings → Updates, off) installs a version that a check you started finds.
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
3. Open it. Nothing to install, no administrator rights. If it doesn't open, start it from a terminal to see why; some systems need FUSE 2 for AppImages (Ubuntu 24.04 or newer: `sudo apt install libfuse2t64`).

### Android 7 or newer
1. Download **`aGoldenTimer.apk`** from the [latest release](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) on your phone.
2. Open it and allow your browser to install apps when Android asks.
3. Install. Updates come from this repo only.

Or install it from [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), which installs and updates every aGolden app.

The .exe and the AppImage run from any folder you put them in, and you can move them any time: what the app keeps is in
its own folder (see [Where it keeps things](#where-it-keeps-things)), never next to it.

## Where it keeps things

- **Windows:** everything the app keeps is in one folder of your own Windows account, `C:\Users\<you>\aGolden\aGoldenTimer`:
  `Settings` (your timers, alarms, log and settings), `Files` (what you save) and, if the app needs a helper program, `bin` (checked against its
  SHA-256 before every start; nothing is run from a temporary folder). Only your account can open it, so each account
  on a shared PC has its own.
- **Linux:** the same, in `~/aGolden/aGoldenTimer`.
- **Android:** timers and settings stay inside the app; files you save go to `Documents/aGoldenApps/aGoldenTimer`.
- **The .exe (or AppImage) can sit in any folder** and you can move it any time: nothing depends on where it is. It never
  moves by itself.

### Coming from an earlier version (1.3 or older) on a computer

The earlier version kept its data somewhere else. The first time this version opens, it copies your timers, log and
settings from there, and leaves the old folder exactly as it is:

- **Windows:** `%APPDATA%\aGoldenTimer.exe` (type that in the File Explorer address bar).
- **Linux:** `~/.local/share/aGoldenTimer`.

Once the new version shows your timers and log, that old folder is no longer used and can be deleted. The download is
bigger than before (the app now runs in the same shell as the other aGolden apps).

## What it touches on your PC

### Windows
| | |
|---|---|
| **Reads** | Only its own data, and the sound files you pick for alarms. |
| **Notes from aGoldenHub** | While the app runs, it looks about twice a second for two small note files in its own `Settings` folder: `quit.txt`, left by [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) before it updates, uninstalls or closes the app, or by a second copy of this app when you choose its **Force close** (the open copy then quits the normal way), and `raise.txt`, left by aGoldenHub when you click the app there while it is already open (it comes to the front). The app deletes the note and reads nothing from it; it also deletes a leftover one when it starts. Nothing goes online. |
| **Writes** | `C:\Users\<you>\aGolden\aGoldenTimer\Settings` (timers, alarms, log, settings) and `Files` beside it (what you save). While an update you chose installs: the new `.exe` next to the old one, swapped in place by Windows' own command prompt (see [Pop-ups and command windows](#pop-ups-and-command-windows)). |
| **Changes to Windows** | Only if you turn on *Start with Windows*: one entry in your user's startup list (Task Manager → Startup apps), removed when you turn it off. |
| **Administrator rights** | Never asked for. |

### Linux
| | |
|---|---|
| **Reads** | Only its own data, and the sound files you pick for alarms. |
| **Writes** | `~/aGolden/aGoldenTimer/Settings` (timers, alarms, log, settings) and `Files` beside it. While an update you chose installs: the new `.AppImage` next to the old one, swapped in place. |
| **Changes to your system** | Only if you turn on *Start when I sign in*: one file in `~/.config/autostart`, removed when you turn it off. |
| **Administrator rights** | Never asked for. |

### Android
| | |
|---|---|
| **Reads** | Only its own data, and the sound files you pick. |
| **Writes** | Its own private storage; files you save in `Documents/aGoldenApps/aGoldenTimer`. |
| **Permissions** | Internet; a foreground service and notifications (running timers and alarms); exact alarms; the full-screen alarm; display over other apps (floating bubble, *Pop up on top*); vibrate; run at startup (bring your alarms back after a restart); install its own updates (Android asks). |
| **Root (optional)** | Only if you allow it: reopens the app after the phone restarts, or if it was closed while a timer runs (`am start`). |

## What it sends over the internet

**By itself:** nothing. It only checks for updates when you press *Check for updates* (Windows and Linux) or pull down (Android), or each time it opens if you turn on *Check for updates when the app opens*. An update downloads only when you press **Install now**, or by itself if you turn on *Install updates automatically* (for the check when it opens) or *Install right away when I press Check for updates* (for a check you start).

Everything else happens only when you use the feature:

- **Update checks:** `github.com`: where this repo's "newest release" address points (that is the newest version), and the file's plain download link when you press **Install now**. GitHub doesn't count either one against its hourly limit; if it ever says "too many", the app tells you the time to try again.
- **Fonts:** none. Alfa Slab One, Barlow and JetBrains Mono are built into the app (SIL Open Font License, see [FONTS-LICENSE.md](FONTS-LICENSE.md)).

- **The aGoldenHub card and bar** (Settings → aGoldenHub): the card shows one of the other public aGolden apps, with a link to
  [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public); **Show the aGoldenHub bar at the bottom of the app** (off at first) adds a bar that goes through them. Both are
  plain links: nothing is loaded or sent until you click one.

That's the complete list of addresses in the code. There's no account, no ads, no analytics and no log server.

## Pop-ups and command windows

Every question and message is the app's own pop-up, in its own look. A command window shows only in two cases, and an
in-app pop-up says so first, with what it does: while an update installs (**Update to v…**, **Force update**, or
**Install right away when I press Check for updates**: Windows' own command prompt waits for the app to close, puts the
new version in place of the old .exe, opens the app again and closes itself), and for **Reset the app** / **Uninstall**
in the Danger zone (it finishes the job once the app has closed).

**Force close** (offered when you open a second copy while one is already open): if the open copy runs as administrator and Windows refuses to close it, a pop-up says so and asks first. Only after **Yes** does the app start Windows PowerShell once, without a window, to ask Windows for administrator rights (Windows shows its own question) and close that copy; nothing else is run. **No** leaves everything as it is.

The **Quit …?** question (shown when **Ask before quitting** is on) has a **Don't ask again** box: ticking it and pressing **Quit** turns **Ask before quitting** off, and Settings turns it back on. No other pop-up has such a box; the Danger zone and anything that moves or deletes files ask every time.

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
  xcopy /E /I ..\app\src\main\assets web
  npm install
  npm run dist
  ```
  Linux (Node.js 22):
  ```
  cd desktop
  cp -r ../app/src/main/assets web
  npm install
  npm run dist:linux
  ```
  Android (JDK 17, Android SDK, Gradle 8.9):
  ```
  gradle :app:assembleRelease
  ```

## Removing it

> ⚠️ **Reset the app** and **Uninstall** can't be undone: they delete your timers, alarms, their log and its settings. **Files you saved stay** unless you tick the box below.

**From the app:** Settings → **Danger zone** (dark red, folded until you open it). Press a button 3 times, then the app
asks once more and shows exactly what goes and what stays; nothing happens unless you say Yes.

- **Reset the app** empties its `Settings` folder and opens it again.
- **Uninstall** removes its `Settings` and `bin`, its shortcuts and starting with Windows (Linux: at sign-in), then tells you
  where the .exe is (it is deleted too only when it sits inside the app's folder; otherwise delete it yourself).
  **Files you saved stay**, unless you tick **Also delete my saved files (N files, X MB)** (unticked at first). A folder you
  picked yourself always stays. The app's folder goes only if nothing is left in it.

**By hand:**

**Windows:** Close it (also from the tray) and delete `aGoldenTimer.exe` wherever you put it, then `C:\Users\<you>\aGolden\aGoldenTimer`
(its `Files` folder holds what you saved: keep it if you want it). If you turned on *Start with Windows*, turn it off first. The earlier version's `%APPDATA%\aGoldenTimer.exe` folder can go too, if it's still there.

**Linux:** Close it (also from the tray) and delete `aGoldenTimer.AppImage`, then `~/aGolden/aGoldenTimer` (and the earlier version's `~/.local/share/aGoldenTimer`, if it's still there). If you turned on *Start when I sign in*,
turn it off first (or delete its file in `~/.config/autostart`).

**Android:** Settings → Danger zone → **Uninstall** (with the same box: when ticked, your saved files in
`Documents/aGoldenApps/aGoldenTimer` are deleted right away, even if you then cancel Android's own uninstall), or uninstall it
like any app (long-press its icon → Uninstall): its settings and keys go with it; files you saved in
`Documents/aGoldenApps/aGoldenTimer` stay.

## Notes

- Windows 10 / 11 (64-bit), Linux (64-bit) and Android 7 or newer.
- Alarms ring when the app is closed on Android; on Windows and Linux the app has to be running (in the tray is enough).
- A hobby project, provided as is, without warranty.
- Found a bug? [Open an issue](../../issues/new/choose) (keep personal details out of it). A security problem? See [SECURITY.md](.github/SECURITY.md).

## What changed

See [CHANGELOG.md](CHANGELOG.md). Each release also lists the files changed since the one before, with a link to the line-by-line comparison.

## Licence

[MIT](LICENSE).

## About

Timers, alarms, a random timer, coin flips and dice, on Windows, Linux and Android. Everything stays on your device. No account, no tracking.
