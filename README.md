# aGoldenTimer

Timers, a stopwatch, alarms, a random timer, coin flips, dice and lists to pick from, on Windows, Linux and Android. Everything stays on your device.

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

- **Leyley** ([@ThatGirlLeyley](https://github.com/ThatGirlLeyley)): human brain, testing & ideas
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

The first time you open it (and once after an update), a short **Start setup** goes through every setting: a path of steps you can jump along, each step's settings as large cards with what you changed and **Undo**, Back and Next always in view. Nothing changes unless you change it; **Skip the start setup** leaves everything as it is, and Settings → Start setup → **Run the start setup again** shows it again. **Ask before quitting** (Settings, off) makes the X and Quit ask first.

On Windows and Linux, when another aGolden app on this computer has saved its choices, the start setup offers **Bring settings from another aGolden app** (off): it takes that app's theme, language, aGoldenHub bar and window switches. Only those apps' small `look.json` files are read, and nothing leaves the computer.

## What it does

- **Coin flip, dice and lists:** d3 to d20, several dice at once and a number to add or take away; call heads or tails, *Best of 3, 5 or 7*, your own words for the two sides of the coin (Settings → Coin), a built-in coin sound or your own. **List**: your own lists to pick one from, with *Don't pick the same choice twice* (until the list is used up) and *Put all back*. Stats (with your calls won and your picks) and the last 10 flips and rolls.
- **Random timer:** goes off somewhere between a shortest and a longest time (quick ranges: 5–20 s, 30 s–3 min, 1–10 min, 10–30 min). Optional: keep the time secret, auto-repeat, start it when you win a flip or roll.
- **Timers:** several at once, presets (breaks, lunch, random, custom), categories and notes; *Save as preset* for your own, each with its own alarm sound if you like. Kinds: a length, a random length in a range, **Until a time** (rings at a time of day), **Stopwatch** (counts up; *Lap* notes the time so far, and the laps go into the log's note) and **Sequence** (steps one per line, minutes then a name, as many times in a row as you like). **When it ends:** only ring, ring and start it again, or ring and then start one of your presets.
- **⛶ Fullscreen:** a running timer or the random timer takes the whole screen (Esc leaves).
- **Alarms:** by time and weekday; they ring even when the app is closed (Android). The next alarm shows under Alarms.
- **Timer log:** everything you timed, grouped by day, with search, categories, an archive, *Copy as CSV*, a *time by category* chart, *Time per day* (7 days, 30 days or a month view) and a **daily goal** in minutes for each category (empty: none).
- **When time's up:** big flip cards at 00:00 glowing red, with **Snooze 5 min** and **Start it again** (Space or Esc dismisses, S snoozes). Flash the screen, pop up on top, vibrate-only, your own alarm sounds (in order or at random), alarm volume.
- **While a timer runs:** keep the screen awake. Windows and Linux: tray options, **▣ Small window** (one timer in a small window that stays above your other windows, a game in a borderless window too) and *Show the nearest timer on the taskbar icon, in the window title and in the tray* (off). Android: reopen the app if it's closed, a floating bubble (a tap opens the app, press and hold stops the timer it shows) and a home-screen widget (on a PC those switches don't show).
- **Keyboard:** **Space** flips or rolls, **Enter** starts / stops the timer. Windows and Linux: **Keyboard shortcuts** (Settings) that work from anywhere, even while a game is in front: *Flip, roll or pick*, *Start my last preset* and *Pause or resume everything*. None is set until you set one. They are handed to the system's own hot-key service: the app is told only when exactly that combination is pressed, and no other key is watched.
- **Updates:** *Check for updates* (Windows and Linux) or pull down (Android); a screen shows each step, with what's happening now at the top. When one is found: **Install now** or **Later**; nothing downloads without a click. An update waits while a countdown runs or an alarm rings (installing restarts the app), and a download that is cut off, isn't a program, or doesn't fit on a full disk is refused and says why. *Check for updates when the app opens* and *Install updates automatically* are optional (off): with both on, an update found when the app opens is installed without a press. *Install right away when I press Check for updates* (Settings → Updates, off) installs a version that a check you started finds.
- **Start with Windows** (Linux: *Start when I sign in*, optional, off): opens hidden when you sign in.
- **Your look:** the same as the other aGolden apps. Light, Dark and AMOLED themes, text size (the window's real zoom: with big text the app lays itself out like a smaller window, and the top row stays one row). On a computer each tab sits in columns as tall as the window; on a phone or tablet the tabs are a bar along the bottom with icons, and each tab is shown at full size and scrolls. Swipe left or right to change tabs on a touch screen. In the tray or minimized, the drawing-only work rests (timers and alarms keep full speed).
- **Settings:** on a wide window every group is a card, in 2 or 3 columns, with one search on top (it also finds near matches), and Updates and the Danger zone across the bottom. **Where the app is** (Windows and Linux) shows the .exe (AppImage) with **Show** and **Move…** (Start with Windows and your shortcuts follow it).
- **Settings → AI/Internet:** first in Settings. **Internet** starts off: while it's off nothing in the app goes online except update checks (they have their own switches), and Backup's WebDAV copies wait. The **Who answers ✨** choices under it are the same in every aGolden app and start at **Off**; this app has no ✨ button, so it never asks an AI anything.
- **Backup (Windows and Linux, optional, off):** the save icon next to Settings. A copy of the app's settings, with your timers, presets and log (your keys only in a copy locked with a password), goes to the places you pick: **a folder** (OneDrive, Google Drive or Dropbox folders work too), **a USB key** (copied when it's plugged in) or **WebDAV / Nextcloud** (only while Internet is on), each change, once a day or only when you press. **Lock with a password** encrypts the copy (AES-256-GCM, key from your password with scrypt); **Compare** shows what a copy would change and **Bring back** restores it (only the app's own settings, after a copy of how things are now).
- **Logs (Windows and Linux):** the app keeps a short list of its own errors on this computer only (`Settings\logs\errors.txt`, at most 512 KB, one older file kept; Reset empties it). Nothing is sent. **Export my logs** saves a copy with personal details taken out first (your user name, this computer's name, your home folder, e-mail and internet addresses, keys) and shows it before you save it.
- **The coin sound:** "Coin Flip" by EricsSoundschmiede on [Freesound](https://freesound.org/people/EricsSoundschmiede/sounds/709261/), CC0 (public domain); see [SOUND-LICENSE.txt](SOUND-LICENSE.txt). Built into the app.

**Everything starts off.** Every switch in Settings is off the first time you open it, and the app doesn't go online until you press something. **Internet** (Settings → AI/Internet) starts off, **Who answers ✨** starts at **Off**, **Backup** is off, no keyboard shortcut is set, and logs are kept on this computer only. The theme follows your device's light / dark setting until you pick one.

## Download and run

### Windows 10 / 11 (64-bit)
1. Download **`aGoldenTimer.exe`** from the [latest release](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest).
2. Run it. Nothing to install.
3. The file isn't code-signed (that costs money every year), so Windows may say *"Windows protected your PC"*: click **More info → Run anyway**. To be sure the file is really built from this code, see [Checking it yourself](#checking-it-yourself).

### Linux (64-bit)
> **The Linux file is down for now.** The one for version 1.10 was taken down on December 22, 2026, because one of about 70 virus scanners flagged it. It looks like a false alarm, but it stays down until the cause is found and fixed. The steps below work again once it's back. [Details](https://github.com/SirGoldenTaco/agoldentimer-public/releases/tag/v1.10).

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
  `Settings` (your timers, alarms, log and settings, keys and passwords if you add any, encrypted, and `logs` with its own errors), `Files` (what you save), `Backups` (only if you use Backup) and, if the app needs a helper program, `bin` (checked against its
  SHA-256 before every start; nothing is run from a temporary folder). Only your account can open it, so each account
  on a shared PC has its own.
- **Linux:** the same, in `~/aGolden/aGoldenTimer`.
- **Android:** timers and settings stay inside the app; files you save go to `Documents/aGoldenApps/aGoldenTimer`.
- **The .exe (or AppImage) can sit in any folder** and you can move it any time: nothing depends on where it is. It never
  moves by itself. Settings → **Where the app is** → **Move…** does it for you: it copies the file to a folder you pick,
  points *Start with Windows* and your shortcuts (Desktop, Start menu, taskbar) at the new file, starts from there and
  deletes the old file. Your timers, log and settings stay where they are.
- **Keys and passwords (the WebDAV and Backup passwords, and an AI key if you add one) are kept encrypted:** on Windows with Windows' own protection for your account (DPAPI), on Linux in the
  system keyring (without a keyring: only while the app runs, so you enter it again next time).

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
| **Reads** | Only its own data, and the sound files you pick for alarms. When the start setup opens: the other aGolden apps' `Settings\look.json` (their theme, language, aGoldenHub bar and window switches), to offer **Bring settings from another aGolden app**; nothing else of theirs. |
| **Notes from aGoldenHub** | While the app runs, it looks about twice a second for two small note files in its own `Settings` folder: `quit.txt`, left by [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) before it updates, uninstalls or closes the app, or by a second copy of this app when you choose its **Force close** (the open copy then quits the normal way), and `raise.txt`, left by aGoldenHub when you click the app there while it is already open (it comes to the front). The app deletes the note and reads nothing from it; it also deletes a leftover one when it starts. Nothing goes online. |
| **Writes** | `C:\Users\<you>\aGolden\aGoldenTimer\Settings` (timers, alarms, log, settings, `look.json` with this app's theme, language and window switches, `logs` with its own errors) and `Files` beside it (what you save). With Backup on: `Backups` beside them, and the places you picked. While an update you chose installs: the new `.exe` next to the old one, swapped in place by Windows' own command prompt (see [Pop-ups and command windows](#pop-ups-and-command-windows)). With **Move…**: the .exe in the folder you picked (the old one is then deleted). |
| **Changes to Windows** | Only if you turn on *Start with Windows*: one entry in your user's startup list (Task Manager → Startup apps), removed when you turn it off. **Move…** points that entry and your own shortcuts to the app (Desktop, Start menu, taskbar) at the moved file. Keyboard shortcuts you set are registered with Windows' own hot-key service while the app runs, and let go when it quits. |
| **Administrator rights** | Never asked for. |

### Linux
| | |
|---|---|
| **Reads** | Only its own data, and the sound files you pick for alarms. When the start setup opens: the other aGolden apps' `Settings/look.json`, to offer **Bring settings from another aGolden app**; nothing else of theirs. |
| **Writes** | `~/aGolden/aGoldenTimer/Settings` (timers, alarms, log, settings, `look.json`, `logs`) and `Files` beside it. With Backup on: `Backups` beside them, and the places you picked. While an update you chose installs: the new `.AppImage` next to the old one, swapped in place. With **Move…**: the AppImage in the folder you picked (the old one is then deleted). |
| **Changes to your system** | Only if you turn on *Start when I sign in*: one file in `~/.config/autostart`, removed when you turn it off (**Move…** points it at the moved file). Keyboard shortcuts you set are registered with the desktop's own hot-key service while the app runs. |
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

- **Update checks:** Windows and Linux: `github.com`: where this repo's "newest release" address points (that is the newest version), and the file's plain download link when you press **Install now**. GitHub doesn't count either one against its hourly limit; if it ever says "too many", the app tells you the time to try again. Android: this repo's newest release on `api.github.com`, and the file's download link on `github.com` when you press **Install now**.
- **Fonts:** none. Alfa Slab One, Barlow and JetBrains Mono are built into the app (SIL Open Font License, see [FONTS-LICENSE.md](FONTS-LICENSE.md)).
- **WebDAV / Nextcloud** (Windows and Linux), only if you turned on Backup with a WebDAV place and Internet is on: the backup copy, to the address you typed (it must start with `https://`).
- **An AI service** (Settings → AI/Internet, starts at Off). This app has no ✨ button and never asks an AI anything. If you pick one there anyway, the card only asks it for its list of models (OpenRouter, Other service, On this PC) and, when you press *Test the connection*, sends a short test with your key. **Claude:** `api.anthropic.com`; **OpenRouter:** `openrouter.ai`; **Other service:** the address you typed; **On this PC (Ollama):** `127.0.0.1:11434`, which never leaves your computer.

- **The aGoldenHub card and bar** (Settings → aGoldenHub): the card shows one of the other public aGolden apps, with a link to
  [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public); **Show the aGoldenHub bar at the bottom of the app** (off at first) adds a bar that goes through them. Both are
  plain links: nothing is loaded or sent until you click one.

That's the complete list of addresses in the code. There's no account, no ads, no analytics and no log server. With **Internet** off (Settings → AI/Internet, off at first), only the update checks can go online, and only as described above.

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

> ⚠️ **Reset the app** and **Uninstall** can't be undone: they delete your timers, alarms, their log and its settings, with its keys and its error log. **Files you saved stay** unless you tick the box below, and so do Backup's copies (`Backups`, and the places you picked): delete them yourself if you want them gone.

**From the app:** Settings → **Danger zone** (dark red, folded until you open it). Press a button 3 times, then the app
asks once more and shows exactly what goes and what stays; nothing happens unless you say Yes.

- **Reset the app** empties its `Settings` folder and opens it again.
- **Uninstall** removes its `Settings` and `bin`, its shortcuts and starting with Windows (Linux: at sign-in), then tells you
  where the .exe is (it is deleted too only when it sits inside the app's folder; otherwise delete it yourself).
  **Files you saved stay**, unless you tick **Also delete my saved files (N files, X MB)** (unticked at first). A folder you
  picked yourself always stays, and so does `Backups` when it holds copies (the pop-up lists it under *These stay*). The app's folder goes only if nothing is left in it.

**By hand:**

**Windows:** Close it (also from the tray) and delete `aGoldenTimer.exe` wherever you put it, then `C:\Users\<you>\aGolden\aGoldenTimer`
(its `Files` folder holds what you saved and `Backups` Backup's copies: keep them if you want them). If you turned on *Start with Windows*, turn it off first. The earlier version's `%APPDATA%\aGoldenTimer.exe` folder can go too, if it's still there.

**Linux:** Close it (also from the tray) and delete `aGoldenTimer.AppImage`, then `~/aGolden/aGoldenTimer` (and the earlier version's `~/.local/share/aGoldenTimer`, if it's still there). If you turned on *Start when I sign in*,
turn it off first (or delete its file in `~/.config/autostart`).

**Android:** Settings → Danger zone → **Uninstall** (with the same box: when ticked, your saved files in
`Documents/aGoldenApps/aGoldenTimer` are deleted right away, even if you then cancel Android's own uninstall), or uninstall it
like any app (long-press its icon → Uninstall): its settings and keys go with it; files you saved in
`Documents/aGoldenApps/aGoldenTimer` stay.

## Notes

- Windows 10 / 11 (64-bit), Linux (64-bit) and Android 7 or newer.
- Alarms ring when the app is closed on Android; on Windows and Linux the app has to be running (in the tray is enough).
- Backup, Logs, **Where the app is**, the small window, the taskbar timer and keyboard shortcuts are on Windows and Linux only.
- A hobby project, provided as is, without warranty.
- Found a bug? [Open an issue](../../issues/new/choose) (keep personal details out of it). A security problem? See [SECURITY.md](.github/SECURITY.md).

## What changed

See [CHANGELOG.md](CHANGELOG.md). Each release also lists the files changed since the one before, with a link to the line-by-line comparison.

## Licence

[MIT](LICENSE).

## About

Timers, a stopwatch, alarms, a random timer, coin flips, dice and lists to pick from, on Windows, Linux and Android. Everything stays on your device. No account, no tracking.
