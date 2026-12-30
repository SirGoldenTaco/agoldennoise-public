# What changed in aGoldenNoise

Newest first. Each release on GitHub also lists the files changed since the one before.

## 1.14.0

- **New window (Windows and Linux).** The app draws its own window now: the name, the menu and the window buttons hang from the frame, in place of the plain title bar. Moving it, resizing it and dragging it to an edge of the screen work as before. The one difference on Windows 11: resting the mouse on the maximize button no longer shows its layout choices; **Win + Z** still does.
- **New: Motion** (**Settings → Display → Motion**): Full, Calm or Off. Buttons light up as the mouse comes near, pages slide the way you go, and pop-ups open from the button you pressed. It starts **Off**, and stays off while your system's own animations are off.
- **New: Settings → Suggest or report a bug.** Two buttons open this app's page on GitHub in your browser, where you write and send it yourself. The app itself sends nothing.
- **On a phone with 1.13, download this version by hand once.** That version carried a wrong number on Android, so it never sees an update. From this one on it finds them again. (Windows and Linux weren't affected.)
- **Windows' firewall keeps its answer after an update** (from this version on): every version unpacks to the same folder, so it's asked at most once more.
- **Easier to read:** in the Light theme the text on gold buttons is white now instead of dark, and the Danger zone in the list beside Settings can be read.
- **Version numbers have three parts now:** a new last number is a small update, the middle one a medium update, the first one a big update.
- **Clean-up:** code nothing used any more is gone.

No new internet connections, and every new setting starts off.

## 1.13

- **Fixed on Android: a black page on phones whose Android System WebView is old** (version 114 or before), and sometimes after Android restarted the screen. If yours is black now, the app can't update itself: install this version by hand once.
- **Fixed (Windows): the taskbar icon no longer goes blank after an update.** Windows took the icon from a Start menu entry that pointed at the old version's temporary folder. The entry now follows the .exe you keep, and starts the app again when you click it.
- **Backup on your own server (WebDAV / Nextcloud): your computer and your phone list each other's copies.** Any of them can be compared or brought back. It also keeps only the number of copies you chose there.

No new internet connections, and every new setting starts off.

## 1.12

- **Check for updates works again on Windows and Linux.** In 1.9, 1.10 and 1.11 it always said it couldn't reach GitHub, whatever your connection. Those can't update themselves: close the app, download this version by hand once, and from then on it updates itself. (Android wasn't affected.)
- **A new version opens as the new version (Windows),** also when an older one is still open. Before, it started the old one again; now the app asks to close the older one first.
- **Android: the new look.** Flat panels and line icons, with the tabs at the bottom, or down the side on a tablet.
- **New on Android: Backup, off.** Copies of this app's settings in the app itself, in a folder you pick, or on your own server (WebDAV / Nextcloud). **Compare** shows what's different; **Bring back** puts a copy back.
- **Backup:** one button per copy; Bring back shows first what would change.
- **Easier to read:** in the Light theme every button can be read, and the main button of a pop-up is gold in every theme.
- **Its own icon next to its name,** in the app and on its cards.
- **Android:** the ✕ to clear a search box only shows when there is something to clear.
- **Settings say things once:** doubled rows, buttons and lines are gone.

No new internet connections that start by themselves, and every new setting starts off.

## 1.11

- **New: the Play tab.** Plays the current sound from the app, with no file and no key, and keeps playing in the system tray: ▶ Play / ⏸ Pause, ⛶ Fullscreen, volume, and a **sleep timer** that fades out at the end.
- **New: Play on a schedule, every day (off).** From one time to another, the app starts the current sound and stops it. The app has to be running (the system tray counts): nothing is installed in Windows to wake it.
- **New: cool-down note (off).** After 3 to 5 hours without a stop (from the speakers in use; 4 hours when none are added), the Play tab suggests a 15 minute pause. It never stops the sound by itself.
- **New: Mix a second sound,** with its level (10% is a hint of it, 60% is mostly it).
- **New: 🔁 Hear the loop seam.** Plays the last 3 seconds of the loop straight into its first 3, so you hear the join before making the file.
- **New: 💾 Save to USB.** Choose your USB key once; after that the file is written straight onto it, with no file picker. If it isn't plugged in (or it's another key), the app says so. Which key it is stays in `Settings\usb.json`.
- **New: AI choices (Settings → AI/Internet), starting at Off.** ✨ Look up specs uses the AI picked there and needs one that can search the web (Claude, with your own key). It sends the brand and model you typed, nothing else. **On this PC (Ollama)**, **OpenRouter** and **Other service** are in the list too. Settings → **Show AI features** still starts off.
- **New: Backup, off.** Copies of this app's settings in the places you pick: a folder (OneDrive, Google Drive and Dropbox folders work too), a USB key, or WebDAV / Nextcloud (an address you type). Your keys go in a copy only when you lock it with a password (AES-256-GCM).
- **New: Settings → Logs.** The app keeps a short list of its own errors on this computer only (`Settings\logs\errors.txt`, at most 512 KB); nothing is sent. **Export my logs** saves a copy with your user name, this computer's name, your home folder, email and internet addresses and keys taken out, and shows it before you save it.
- **Smoother:** sounds and files are made in the background (the page no longer stutters while building), and Cancel stops at once.
- **Big text:** text size is the window's real zoom now; the top row stays one row, and pop-ups, Settings, the Make panels and the Play tab stay inside the window. Settings search also finds near matches. Press a picture preview to see it bigger.
- **Fixed:** a version like 2.0 shows as 2.0, not v2; Play during the sleep timer's fade keeps playing.
- **Languages:** many messages, tooltips and settings that still showed in English are now translated in all 14 other languages (with a local AI model, then checked).

No new internet connections that start by themselves, and every new setting starts off.

## 1.10

- **Languages:** the app now shows itself in 15 languages. It opens in your device's language when it has it, in English otherwise; Settings → Language changes it. Translated with a local AI model and checked; nothing is translated online.
- **Force close asks first:** if you open a second copy and choose Force close while the open copy runs as administrator, a pop-up now says Windows PowerShell would be started once, without a window, to ask Windows for administrator rights, and does it only after **Yes**. Since version 1.9 this step ran without that pop-up (Windows' own administrator prompt still asked first), and the page didn't mention it; the page now does.
- **Top row:** a thin line now sits after the platform name (Windows, Linux…), so the platform isn't taken for a tab. It stays halfway between the name and the first tab, also with bigger text.
- **Fixed: Settings could flicker.** Settings kept redrawing itself: the app rewrote its name and version in the top-left corner after every change on the page, and the rolling aGoldenHub line woke the Settings sections every few seconds. Both now happen only when something really changes, so Settings stays still.

No new internet connections, and every setting stays off.

## 1.9

- **New layout: nothing folds any more.** Every group of Settings and every card with a title is always open: no fold arrows, no Expand all / Collapse all. Two things stay folded on purpose: the Danger zone and the language list. Cards sit in columns, as many as fit (one on a narrow window, up to four on a wide one, never more columns than cards), and Settings uses the same columns, with its search box. Text and search boxes now have the app's own look instead of the system's.
- **New: Settings → Show AI features (off at first).** Until you turn it on, nothing about AI shows anywhere in the app, every AI setting is off and nothing is sent to an AI; the start setup shows only this switch.
- **The app can be asked to close itself.** When [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) updates, uninstalls or closes this app while it is open, it leaves a small note file (`quit.txt`) in this app's own `Settings` folder; the app sees it within half a second, deletes it and quits the normal way. **Force close**, when you open a second copy, uses the same note first, so it also works when the open copy runs as administrator. Nothing is read from the note and nothing goes online.
- **Update checks no longer count against GitHub's hourly limit.** The newest version is read from where this repo's plain "newest release" address on `github.com` points, and the download uses the file's plain link (before: `api.github.com`). If GitHub ever answers "too many", the app tells you the time to try again.
- **Removed:** unused code: the error-log calls, and code that handled the names of the developer's own copies of the apps. None of it did anything in this public copy.

No new internet connections (the update check now asks `github.com` instead of `api.github.com`), and every setting stays off.

## 1.8

- **Settings: search, Expand all, Collapse all.** Under the Settings title, a search box keeps only the groups of settings that hold the words you type (what you type stays in the app: nothing is saved or sent), and two buttons open or fold every group at once. While you search, a matching group is shown open even if it was folded.
- **Fixed: the aGoldenHub bar sat over the start setup.** With the bar turned on, it covered the setup's own buttons at the bottom. The bar now stays hidden until the start setup is closed.
- **Fixed: on a wide window, a start-setup step could squeeze into a narrow column,** with a second "Settings" title above it. In the start setup there is one column now, and no extra title or search row.
- **Fixed: on a wide window, Settings could leave a column almost empty.** A group of cards that the page keeps together counted as one block, so it all went to one column. Each card is placed by itself now.
- **(Windows) The open app can be asked to come to the front.** When [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) is used and you click this app there while it is already open, and Windows won't let the Hub bring the window up itself (the app sits in the tray, for example), the Hub leaves a small note file, `raise.txt`, in this app's own settings folder; the app sees it within half a second, deletes it, and brings its window up. No second copy is started for it. Nothing is read from the note and nothing goes online.
- **Fixed: with the aGoldenHub bar turned on, the bottom of the page sat under the bar.** The page ends above it now.

No new internet connections, and every setting stays off.

## 1.7

- **The app uses the window's whole width** and adapts when you resize it, on every tab. Settings shows its cards in two or three columns on a wide window and in one on a narrow one.
- **Pop-ups are easier to read:** a line under the app's name, a bigger title and bigger buttons; files and folders are shown in their own boxes; a short text no longer gets a scroll bar.
- **Fixed: an empty tick box in pop-ups** that have no tick box.
- **The Quit question has a tick box: Don't ask again.** Ticking it and pressing Quit turns **Ask before quitting** off; Settings turns it back on. No other pop-up has it.
- **Fixed: Settings could show a group meant for another device** (a phone-only group on the PC).

No new internet connections, and every setting stays off.

## 1.6

- **Changed: everything the app keeps is in one folder,** `C:\Users\<you>\aGolden\aGoldenNoise` (Linux `~/aGolden/aGoldenNoise`): `Settings`, `Files` and, if it needs one, its helper program in `bin` (checked against its SHA-256 before every start). Your settings are moved there once from `%APPDATA%\aGoldenNoise` (Linux `~/.config/aGoldenNoise`); the old folder is removed only after the copy is checked.
- **Changed:** the .exe and the AppImage run from any folder, and you can move them any time; the app never moves itself.
- **Changed: your Claude API key is kept encrypted** (Windows: DPAPI; Linux: the system keyring, or only while the app runs if there's none; Android: the Android Keystore). One kept in plain text by an earlier version is encrypted the first time it's read.
- **Changed: Danger zone.** **Uninstall** now also removes the app's settings, and **keeps your saved files** unless you tick **Also delete my saved files (N files, X MB)** (unticked). **Reset the app** empties only its settings. A folder you picked yourself always stays.
- **Changed:** every pop-up is the app's own, in its look. A command window (while an update installs, or for Reset / Uninstall) is announced first by a pop-up saying what it does.
- **New: Settings → aGoldenHub:** a card showing one of the other public aGolden apps, with a link to [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), and **Show the aGoldenHub bar at the bottom of the app** (off). Plain links: nothing is loaded or sent.
- **Changed: Settings** is one panel with a card per group; each group's title folds it (remembered on this device).
- **Fixed:** opening the app right after closing it no longer says it's already open: it waits a few seconds and opens.
- **Changed:** the Claude key and the tray switches have their own Claude and Window cards in Settings.

No new internet connections, and every setting stays off (the new aGoldenHub bar too).

## 1.5

- **New: Keep the bass safe when no speakers are added** (Settings → Speakers, off at first). When on, the preview and the file cut the deepest bass below 40 Hz until you add your speakers, so hours of noise can't overheat them; a line under **Create the file** says when it applies, and your Low cut setting itself isn't changed.
- **Page:** a warning at the top about what hours of noise can do to speakers, and how to stay safe.

## 1.4

- **Fixed:** when opened from another app (for example [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public)), the app could take that app's file for its own: its Danger zone showed the wrong file, and Uninstall or a self-update could have acted on it. It now always checks and uses its own file.

## 1.3

- **New: Start setup.** The first time you open the app, and once after this update, a short setup goes through every setting, one screen at a time. Nothing changes unless you change it; **Skip the start setup** leaves everything as it is. Settings → Start setup → **Run the start setup again** shows it again.
- **New, off: Ask before quitting.** The X (when it doesn't close to the tray) and **Quit** ask first.
- **New: Settings → Danger zone** (folded until you open it): **Reset the app**, **Uninstall** and **Uninstall and delete its settings**. Each button must be pressed 3 times, then the app asks once more and shows what will be deleted. Uninstall removes the app's own file, its own folder in `%LOCALAPPDATA%\Programs` if it was installed there (in an unzipped copy: only the files on the app's own list, written when it was built, that are still exactly as they were: same name, size and SHA-256), its Start menu shortcuts and starting with Windows. Folders go only if nothing else is left in them. What only works once the app has closed is done by one plain, visible command window; no script file, nothing hidden. Files you saved with the app always stay. On Android, Uninstall opens Android's own uninstall screen (the app asks for permission to show it, nothing more).
- **Fixed:** the top bar is readable in the Light theme.

No new internet connections.

## 1.2

- **New: Linux (64-bit).** Download `aGoldenNoise.AppImage` from the release, make it runnable and open it; nothing to install, no administrator rights. Built by GitHub on its own Linux machine, with its SHA-256, a build attestation and a VirusTotal scan on the release page, like the Windows and Android files.
- **New, off: Start with Windows** (Linux: **Start when I sign in**). On: it opens hidden when you sign in (in the tray if one of the tray switches is on). Off: nothing is added to your startup list.
- **New, off: Install right away when I press Check for updates** (Settings → Updates). On: a new version found by a check you start installs at once. Off (the default): the app only says what it found and waits for you to press Update.

## 1.1 — first public release

- **First public release:** one long noise file that loops with no gap or click: Deep, Brown, Pink, Grey, White, Blue or Violet, with colour, texture, density and shape.
- **Everything starts off:** nothing is on until you choose it, and the app doesn't go online until you press something.
- **Randomize, Nudge, Reset:** with lockable settings (all unlocked at first), and a preview to listen to.
- **Sound codes and history:** keep, share and reload an exact sound; favorites.
- **Any length:** 1 to 24 hours or your own, as MP3, high-quality MP3 or WAV.
- **My speakers (optional):** add them by hand or look up their specifications with your own Claude API key; keeping Randomize and Nudge safe for them is optional (off).
- **Privacy:** everything is made on your device; nothing is uploaded.
- **Updates:** only when you press Check for updates (or pull down on Android), or when it opens if you turn that on.
- **Your look:** Light, Dark and AMOLED themes (follows your device until you pick one), text size, tray options (Windows). On Windows the spell checker is off.
