# What changed in aGoldenTimer

Newest first. Each release on GitHub also lists the files changed since the one before.

## 1.10

- **New look, the same as the other aGolden apps.** On a computer the Coin tab sits in three columns as tall as the window (the coin, dice or list; the random timer as a ring; today's flips and rolls), and **Timers & log** in three too: **Running** (a ring for each timer), **Start one** (preset tiles, **New timer** and alarms) and **Done** (four numbers: running, today, this week, finished this week; the charts and the log). On a phone or tablet the tabs are a bar along the bottom with icons, and each tab is shown at full size and scrolls (two columns side by side on a tablet). On a wide window Settings is a board: every group a card in 2 or 3 columns, one search on top that also finds near matches, Updates and the Danger zone across the bottom. **Where the app is** (Windows and Linux) shows the .exe (AppImage) with **Show** and **Move…**.
- **New on the Coin tab:** roll several dice at once and add or take away a number; **Best of 3, 5 or 7**; your own words for the two sides of the coin (Settings → Coin); **List**: your own lists to pick one from, with **Don't pick the same choice twice** (until the list is used up) and **Put all back**. The stats now count your calls won and your picks.
- **New kinds of timer:** **Until a time** (rings at a time of day), **Stopwatch** (counts up; **Lap** notes the time so far, and the laps go into the log's note) and **Sequence** (steps one per line, minutes then a name, as many times in a row as you like). **When it ends:** only ring, ring and start it again, or ring and then start one of your presets. Each preset can ring with its own alarm sound, and the next alarm shows under Alarms.
- **New: ⛶ Fullscreen** for a running timer or the random timer (Esc leaves). **Time's up** now shows big flip cards at 00:00 glowing red, with **Snooze 5 min** and **Start it again** (Space or Esc dismisses, S snoozes).
- **New in the log:** **Time per day** for 7 days, 30 days or a **Month** view, and a **daily goal** in minutes for each category (empty: none).
- **New on Windows and Linux, all off at first:** **▣ Small window** puts one timer in a small window that stays above your other windows (a game in a borderless window too). **Show the nearest timer on the taskbar icon, in the window title and in the tray.** **Keyboard shortcuts** that work from anywhere, even while a game is in front: *Flip, roll or pick*, *Start my last preset* and *Pause or resume everything*. None is set until you set one, and the app is told only when exactly that combination is pressed.
- **New: Settings → AI/Internet**, first in Settings. **Internet** starts off: while it's off nothing in the app goes online except update checks (they have their own switches). The **Who answers ✨** choices under it start at **Off**; this app has no ✨ button, so it never asks an AI anything.
- **New: Backup (Windows and Linux, off at first):** the save icon next to Settings. Copies of the app's settings, with your timers, presets and log, go to a folder (OneDrive, Google Drive and Dropbox folders work too), a USB key or WebDAV / Nextcloud (only while Internet is on), each change, once a day or only when you press. **Lock with a password** encrypts the copy, **Compare** shows what a copy would change and **Bring back** restores it (only the app's own settings, after a copy of how things are now).
- **New: Settings → Logs (Windows and Linux).** The app keeps a short list of its own errors on this computer only (`Settings\logs\errors.txt`, at most 512 KB); nothing is sent. **Export my logs** saves a copy with your user name, this computer's name, your home folder, email and internet addresses and keys taken out, and shows it before you save it.
- **Start setup:** a path of steps you can jump along, each step's settings as large cards with what you changed and Undo; fewer, fuller pages, and Back and Next always in view. On a computer, **Bring settings from another aGolden app** (off) takes its theme, language, aGoldenHub bar and window switches; only those small files are read, and nothing leaves the computer.
- **Updates:** **Check for updates** opens a screen with each step; what's happening now stays at the top. An update waits while a countdown runs or an alarm rings (installing restarts the app). An update download that is cut off, isn't a program, or doesn't fit on a full disk is refused and says why.
- **Big text and narrow windows:** text size is the window's real zoom now. The top row stays one row (the app's own things shorten first, then Check for updates and Settings become icons), 150%/200% text counts as a narrower window when the layout is picked (the Coin tab then shows one column at full size that scrolls, instead of shrinking), pop-ups and messages stay inside the window, and the Settings chips no longer cover the page. On a phone every tab fits at 180% text.
- **Touch screens:** the new tab bar along the bottom of a phone can be swiped left or right to change tabs too.
- **Android:** a tap on the floating bubble opens the app (a stray tap no longer stops a countdown); press and hold stops the timer it shows.
- **Fixed:** on Linux the top row said Windows. Rolls, Your number and Average no longer stop at 200. A link that no program (or no app on the phone) can open shows a message instead of crashing the app; on a phone without one of Android's settings screens, the app's own details page opens instead. A Settings card that was empty at first shows again once it's filled. The help for **Force update** no longer talks about Windows' command window on Linux and phones. In the tray or minimized, the drawing-only work rests (timers and alarms keep full speed), so the app uses much less of the computer.
- **Light theme:** cards, tiles and fields are light now instead of grey, and an alarm's switch no longer has a word over it.
- **Languages:** many messages, tooltips and settings that still showed in English are now translated in all 14 other languages (with a local AI model, then checked), and the coin's "make a call" now says it means your guess, not a phone call.

New internet connections only when you turn them on: WebDAV backups (Internet starts off), and an AI service you pick in Settings → AI/Internet, only to list its models or when you press *Test the connection* (AI starts at Off). Every new setting starts off.

## 1.9

- **Clean-up:** leftover lines meant for the developer's private copy were removed (9 calls to a sync step that doesn't exist in this public copy). They did nothing in this app and nothing was ever sent; nothing changes in how it works.

No new internet connections, and every setting stays off.

## 1.8

- **Languages:** the app now shows itself in 15 languages. It opens in your device's language when it has it, in English otherwise; Settings → Language changes it. Translated with a local AI model and checked; nothing is translated online.
- **Force close asks first:** if you open a second copy and choose Force close while the open copy runs as administrator, a pop-up now says Windows PowerShell would be started once, without a window, to ask Windows for administrator rights, and does it only after **Yes**. Since version 1.7 this step ran without that pop-up (Windows' own administrator prompt still asked first), and the page didn't mention it; the page now does.
- **Top row:** a thin line now sits after the platform name (Windows, Linux…), so the platform isn't taken for a tab. It stays halfway between the name and the first tab, also with bigger text.
- **Fixed: Settings could flicker.** Settings kept redrawing itself: the app rewrote its name and version in the top-left corner after every change on the page, and the rolling aGoldenHub line woke the Settings sections every few seconds. Both now happen only when something really changes, so Settings stays still.

No new internet connections, and every setting stays off.

## 1.7

- **New layout: nothing folds any more.** Every group of Settings and every card with a title is always open: no fold arrows, no Expand all / Collapse all. Two things stay folded on purpose: the Danger zone and the language list. Cards sit in columns, as many as fit (one on a narrow window, up to four on a wide one, never more columns than cards), and Settings uses the same columns, with its search box. Text and search boxes now have the app's own look instead of the system's.
- **The app can be asked to close itself.** When [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) updates, uninstalls or closes this app while it is open, it leaves a small note file (`quit.txt`) in this app's own `Settings` folder; the app sees it within half a second, deletes it and quits the normal way. **Force close**, when you open a second copy, uses the same note first, so it also works when the open copy runs as administrator. Nothing is read from the note and nothing goes online.
- **Update checks no longer count against GitHub's hourly limit.** The newest version is read from where this repo's plain "newest release" address on `github.com` points, and the download uses the file's plain link (before: `api.github.com`). If GitHub ever answers "too many", the app tells you the time to try again.
- **Removed:** unused code: the error-log calls, and code that handled the names of the developer's own copies of the apps. None of it did anything in this public copy.

No new internet connections (the update check now asks `github.com` instead of `api.github.com`), and every setting stays off.

## 1.6

- **Settings: search, Expand all, Collapse all.** Under the Settings title, a search box keeps only the groups of settings that hold the words you type (what you type stays in the app: nothing is saved or sent), and two buttons open or fold every group at once. While you search, a matching group is shown open even if it was folded.
- **Fixed: the aGoldenHub bar sat over the start setup.** With the bar turned on, it covered the setup's own buttons at the bottom. The bar now stays hidden until the start setup is closed.
- **Fixed: on a wide window, a start-setup step could squeeze into a narrow column,** with a second "Settings" title above it. In the start setup there is one column now, and no extra title or search row.
- **Fixed: on a wide window, Settings could leave a column almost empty.** A group of cards that the page keeps together counted as one block, so it all went to one column. Each card is placed by itself now.
- **(Windows) The open app can be asked to come to the front.** When [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) is used and you click this app there while it is already open, and Windows won't let the Hub bring the window up itself (the app sits in the tray, for example), the Hub leaves a small note file, `raise.txt`, in this app's own settings folder; the app sees it within half a second, deletes it, and brings its window up. No second copy is started for it. Nothing is read from the note and nothing goes online.
- **Settings: one title, in the same font as the other apps** (the app's own second title is gone), and the cards go in columns on a wide window like everywhere else.

No new internet connections, and every setting stays off.

## 1.5

- **The app uses the window's whole width** and adapts when you resize it, on every tab. Settings shows its cards in two or three columns on a wide window and in one on a narrow one.
- **Pop-ups are easier to read:** a line under the app's name, a bigger title and bigger buttons; files and folders are shown in their own boxes; a short text no longer gets a scroll bar.
- **Fixed: an empty tick box in pop-ups** that have no tick box.
- **The Quit question has a tick box: Don't ask again.** Ticking it and pressing Quit turns **Ask before quitting** off; Settings turns it back on. No other pop-up has it.
- **Fixed: Settings could show a group meant for another device** (a phone-only group on the PC).

No new internet connections, and every setting stays off.

## 1.4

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

## 1.3

- **Fixed: alarms.** Cancelling an alarm's countdown now turns the alarm off (it used to come straight back, a day later). An alarm's card shows when it rings, with the day.
- **New: Start setup.** The first time you open the app, and once after this update, a short setup goes through every setting, one screen at a time. Nothing changes unless you change it; **Skip the start setup** leaves everything as it is. Settings → Start setup → **Run the start setup again** shows it again.
- **New, off: Ask before quitting.** The X (when it doesn't close to the tray) and **Quit** ask first.
- **New: Settings → Danger zone** (folded until you open it): **Reset the app**, **Uninstall** and **Uninstall and delete its settings**. Each button must be pressed 3 times, then the app asks once more and shows what will be deleted. Uninstall removes the app's own file, its own folder in `%LOCALAPPDATA%\Programs` if it was installed there (in an unzipped copy: only the files on the app's own list, written when it was built, that are still exactly as they were: same name, size and SHA-256), its Start menu shortcuts and starting with Windows. Folders go only if nothing else is left in them. What only works once the app has closed is done by one plain, visible command window; no script file, nothing hidden. Files you saved with the app always stay. On Android, Uninstall opens Android's own uninstall screen (the app asks for permission to show it, nothing more).
- **Fixed:** the X now does only what **Close to the system tray** says (off: the X quits), even with **Tell me about updates** on.
- **The window's position is kept in the app's own settings** (no `.tmp` folder next to the `.exe` anymore).
- **No PowerShell anymore.** Start with Windows uses Windows' own `reg.exe`; updating opens a visible window.
- **Fixed:** the top bar is readable in the Light theme.

No new internet connections.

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
