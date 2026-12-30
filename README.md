<p align="center"><img src="docs/screenshots/banner.png" alt="aGoldenNoise" width="100%"></p>

# aGoldenNoise

Makes one long noise file (brown, pink, white and more) that loops with no gap or click, on Windows, Linux and Android. Put it on a USB key and let your speakers play it on repeat.

Free and open source. The downloads are built from the code in this repository by GitHub, and you can check that yourself (see [Checking it yourself](#checking-it-yourself)).

> [!WARNING]
> **Used the wrong way, this can damage your speakers.** Hours of noise, especially brown noise with deep bass, loud volume or a low cut set lower than your speakers can play, push the woofer and the amplifier hard. They can overheat, crackle or be damaged for good. To stay safe: add your speakers under **My speakers** and turn on *Keep Randomize and Nudge inside what's safe for the speakers in use* (off at first), or, without speakers added, turn on *Keep the bass safe when no speakers are added* (Settings → Speakers, off at first), start at a low volume, and stop if you hear crackling, rattling or distortion (let them cool down before playing again). Speakers left playing for hours should be in an open, airy spot. You are responsible for the volume and settings you choose.

## Languages

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 languages: English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 and 繁體中文. All but English were translated with a local AI model and then
checked: a few lines may stay in English or read a little stiffly. Corrections welcome (open an issue).

The app opens in your device's language when it has it, in English otherwise. **Settings → Language** changes it any
time: a menu you can fold, with a search box, each language written in its own name. Every text is in the app itself
(`web/lang/`): nothing is translated online and nothing is downloaded.

## Special thanks

- **Leyley** ([@ThatGirlLeyley](https://github.com/ThatGirlLeyley)): human brain, testing & ideas
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): human brain, testing & ideas
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): human brain, testing & ideas
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): human brain, testing & ideas

## Preview

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-make-dark.png"><img src="docs/screenshots/noise-make-dark.png" width="420" alt="Make a sound"></a><br><b>Make a sound</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-make-light.png"><img src="docs/screenshots/noise-make-light.png" width="420" alt="Light theme"></a><br><b>Light theme</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-settings-dark.png"><img src="docs/screenshots/noise-settings-dark.png" width="420" alt="Settings"></a><br><b>Settings</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-phone-amoled.png"><img src="docs/screenshots/noise-phone-amoled.png" width="220" alt="On Android (AMOLED)"></a><br><b>On Android (AMOLED)</b></td></tr>
</table>

<sub>The screenshots are the app's own interface made from this code (the small *Web* / *Android* label next to its name is the preview mode they were taken in).</sub>

## First start

The first time you open it (and once after an update), a short **Start setup** goes through every setting, one screen at a time. Nothing changes unless you change it; **Skip the start setup** leaves everything as it is, and Settings → Start setup → **Run the start setup again** shows it again. **Ask before quitting** (Settings, off) makes the X and Quit ask first.

## What it does

- **Seven sounds:** Deep, Brown, Pink, Grey, White, Blue and Violet, with a *Colour* slider (dB per octave).
- **Texture and shape:** Smooth, Flat, Velvet or Crackle with *Density*; filter steepness and character.
- **🎲 Randomize, 〰 Nudge, Reset:** and lock any setting (right-click / long-press) so Randomize leaves it alone; **▶ Listen** to a preview.
- **Sound codes:** every sound has a code like `AGN1-…`: copy it to keep or share it, paste one to get its settings back. A custom sound's file is named after its code.
- **History:** with ★ favorites.
- **▶ Play it from the app:** the Play tab plays the current sound with no file and keeps playing in the system tray: volume, ⛶ Fullscreen and a sleep timer that fades out. **Play on a schedule, every day** (off): from one time to another; the app has to be running (the tray counts), nothing is installed in Windows to wake it. **Cool-down note** (off): after 3 to 5 hours without a stop it suggests a 15 minute pause, and never stops the sound by itself.
- **Mix a second sound** with its level, and **🔁 Hear the loop seam** (the last 3 seconds straight into the first 3) before making a file.
- **💾 Save to USB:** choose your USB key once; after that the file goes straight onto it, with no file picker (the app says so when it isn't plugged in).
- **Any length, seamless:** 1, 8, 10, 12 or 24 hours or your own length, as MP3, high-quality MP3 or WAV.
- **My speakers (optional):** add yours by hand or look up their specifications (✨ Look up specs: an AI that can search the web, Claude with your own key); *Make it safe* keeps Randomize and Nudge inside what's safe for them.
- **✨ AI (optional, off: Settings → AI/Internet starts at Off).** ✨ Look up specs needs one that can search the web (Claude). Who answers is your pick: **Claude** (your own key, `api.anthropic.com`), **OpenRouter** (your own key, `openrouter.ai`; free models are run by providers that may keep what you send, and the card says so), **Other service** (any OpenAI-compatible address and key you type) or **On this PC** (Ollama at `127.0.0.1:11434`: nothing leaves your computer). Each card says where it goes and what is sent.
- **AI stays out of sight until you want it.** Settings → **Show AI features** starts off: until you turn it on, nothing about AI shows anywhere in the app, every AI setting is off, and nothing is ever sent to an AI.
- **Keep the bass safe when no speakers are added (optional, off):** Settings → Speakers. While it's on and no speakers are in use, the preview and the file cut the deepest bass below 40 Hz (a line under **Create the file** says so); your Low cut setting itself isn't changed. Below what speakers can play, the deepest bass makes no sound and only moves and heats the woofer.
- **Backup (optional, off):** copies of this app's settings in the places you pick: a folder (OneDrive, Google Drive and Dropbox folders work too), a USB key, or WebDAV / Nextcloud (an address you type). Your keys go in a copy only when you lock it with a password (AES-256-GCM).
- **Settings → Logs:** the app keeps a short list of its own errors on this computer only (`Settings\logs\errors.txt`, at most 512 KB); nothing is sent. **Export my logs** saves a copy with your user name, this computer's name, your home folder, email and internet addresses and keys taken out, and shows it before you save it.
- **Updates:** *Check for updates* (Settings → Updates; Android: pull down). *Check for updates when the app opens* is optional. *Install right away when I press Check for updates* (Settings → Updates, off) installs a version that a check you started finds.
- **Your look:** Light, Dark and AMOLED themes, text size, motion, tray options and *Start with Windows* (Linux: *Start when I sign in*), all off. On Linux the tray icon needs AppIndicator support (on GNOME, an extension).

**Everything starts off.** Every switch in Settings is off the first time you open it, and the app doesn't go online until you press something. The theme follows your device's light / dark setting until you pick one.
The speaker limits (*Keep Randomize and Nudge inside what's safe for the speakers in use*), *Keep the bass safe when no speakers are added* and every per-speaker lock start off too.

## Download and run

### Windows 10 / 11 (64-bit)
1. Download **`aGoldenNoise.exe`** from the [latest release](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest).
2. Run it. Nothing to install.
3. The file isn't code-signed (that costs money every year), so Windows may say *"Windows protected your PC"*: click **More info → Run anyway**. To be sure the file is really built from this code, see [Checking it yourself](#checking-it-yourself).

### Linux (64-bit)
1. Download **`aGoldenNoise.AppImage`** from the [latest release](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest).
2. Make it runnable: right-click → Properties → *Allow executing file as program*, or `chmod +x aGoldenNoise.AppImage`.
3. Open it. Nothing to install, no administrator rights. If it doesn't open, start it from a terminal to see why; some systems need FUSE 2 for AppImages (Ubuntu 24.04 or newer: `sudo apt install libfuse2t64`).

### Android 8 or newer
1. Download **`aGoldenNoise.apk`** from the [latest release](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest) on your phone.
2. Open it and allow your browser to install apps when Android asks.
3. Install. Updates come from this repo only.

Or install it from [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), which installs and updates every aGolden app.

The .exe and the AppImage run from any folder you put them in, and you can move them any time: what the app keeps is in
its own folder (see [Where it keeps things](#where-it-keeps-things)), never next to it.

## Where it keeps things

- **Windows:** everything the app keeps is in one folder of your own Windows account, `C:\Users\<you>\aGolden\aGoldenNoise`:
  `Settings` (its settings, history, favorites, your speakers, your AI keys if you add any, which USB key Save to USB writes to (`usb.json`), its error list (`logs`) and backup copies kept on this computer) and, if the app needs a helper program, `bin` (checked against its
  SHA-256 before every start; nothing is run from a temporary folder). Only your account can open it, so each account
  on a shared PC has its own.
- **Linux:** the same, in `~/aGolden/aGoldenNoise`.
- **Android:** settings and keys stay inside the app; a noise file goes where you save it.
- **The .exe (or AppImage) can sit in any folder** and you can move it any time: nothing depends on where it is. It never
  moves by itself.
- **Coming from an earlier version:** its settings are moved here once from `%APPDATA%\aGoldenNoise` (Linux `~/.config/aGoldenNoise`);
  the old folder is removed only after the copy is checked. A files folder an earlier version used that still holds
  files keeps being used (nothing moves by itself).
- **Keys (your AI keys) are kept encrypted:** on Windows with Windows' own protection for your account (DPAPI), on Linux in the
  system keyring (without a keyring: only while the app runs, so you enter it again next time), on Android in the Android Keystore.
  One an earlier version kept in plain text is encrypted the first time it's read.
- **Noise files** go where you save them (it suggests your Music folder).

## What it touches on your PC

### Windows
| | |
|---|---|
| **Reads** | Nothing outside its own settings. |
| **Notes from aGoldenHub** | While the app runs, it looks about twice a second for two small note files in its own `Settings` folder: `quit.txt`, left by [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) before it updates, uninstalls or closes the app, or by a second copy of this app when you choose its **Force close** (the open copy then quits the normal way), and `raise.txt`, left by aGoldenHub when you click the app there while it is already open (it comes to the front). The app deletes the note and reads nothing from it; it also deletes a leftover one when it starts. Nothing goes online. |
| **Writes** | The noise file where you save it (Windows suggests your Music folder), and `C:\Users\<you>\aGolden\aGoldenNoise\Settings` (settings, history, favorites, your speakers, your Claude key if you add one, encrypted). |
| **Start menu entry** | Windows gets one for the app the first time it shows a notice. At each start the app checks that this entry (and a copy pinned to the taskbar) opens the `.exe` you keep, so its icon and the entry still work after an update. Nothing else in the Start menu is touched. |
| **Changes to Windows** | Only if you turn on *Start with Windows*: one entry in your user's startup list (Task Manager → Startup apps), removed when you turn it off. |
| **Administrator rights** | Never asked for. |

### Linux
| | |
|---|---|
| **Reads** | Nothing outside its own settings. |
| **Writes** | `~/aGolden/aGoldenNoise/Settings` (settings, history, favorites, your speakers, your Claude key if you add one, encrypted), and the noise file where you save it (it suggests your Music folder). While an update you chose installs: the new `.AppImage` is downloaded next to the one you run and renamed over it. |
| **Changes to your system** | Only if you turn on *Start when I sign in*: one file in `~/.config/autostart`, removed when you turn it off. |
| **Administrator rights** | Never asked for. |

### Android
| | |
|---|---|
| **Reads** | Nothing outside its own settings. |
| **Writes** | The noise file where you save it, and its own private storage. Only with Backup on: copies of its settings in the folder you pick. |
| **Permissions** | Internet (update checks and the speaker lookup); install its own updates (Android asks). |

## What it sends over the internet

**By itself:** nothing. It only checks for updates when you press *Check for updates* (Windows and Linux) or pull down (Android), or each time it opens if you turn on *Check for updates when the app opens*. It never installs by itself: you press Update, unless you turn on *Install right away when I press Check for updates* (then a check you start installs what it finds).

- **On Windows,** the built-in spell checker is off, so no spelling dictionary is downloaded when the app opens.

Everything else happens only when you use the feature:

- **Update checks:** `github.com`: where this repo's "newest release" address points (that is the newest version), and the file's plain download link when you update. GitHub doesn't count either one against its hourly limit; if it ever says "too many", the app tells you the time to try again.
- **Look up specs (optional):** the speaker brand / model you typed to `api.anthropic.com` (with Claude's web search) and your own Claude API key.
- **✨ AI, when you use it:** what the ✨ button says it sends goes to the AI you picked: `api.anthropic.com` (Claude), `openrouter.ai` (OpenRouter), the address you typed (Other service), or nowhere off this computer (On this PC, `127.0.0.1:11434`). **Test** and **Refresh** ask that service for its list of models.
- **Backup to WebDAV / Nextcloud (only if you add that place):** the settings copy goes to the address you typed, with the user name and app password you gave.

- **The aGoldenHub card and bar** (Settings → aGoldenHub): the card shows one of the other public aGolden apps, with a link to
  [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public); **Show the aGoldenHub bar at the bottom of the app** (off at first) adds a bar that goes through them. Both are
  plain links: nothing is loaded or sent until you click one.

That's the complete list of addresses in the code, with the ones you type yourself. There's no account, no ads, no analytics and no log server. An AI key, if you add one, stays on your device and goes only to the service it belongs to (a Claude answer costs a few cents on your own Claude Console account).

## Pop-ups and command windows

Every question and message is the app's own pop-up, in its own look. A command window shows only in two cases, and an
in-app pop-up says so first, with what it does: while an update installs (**Update to v…**, **Force update**, or
**Install right away when I press Check for updates**: Windows' own command prompt waits for the app to close, puts the
new version in place of the old .exe, opens the app again and closes itself), and for **Reset the app** / **Uninstall**
in the Danger zone (it finishes the job once the app has closed).

**Force close** (offered when you open a second copy while one is already open): if the open copy runs as administrator and Windows refuses to close it, a pop-up says so and asks first. Only after **Yes** does the app start Windows PowerShell once, without a window, to ask Windows for administrator rights (Windows shows its own question) and close that copy; nothing else is run. **No** leaves everything as it is.

The **Quit …?** question (shown when **Ask before quitting** is on) has a **Don't ask again** box: ticking it and pressing **Quit** turns **Ask before quitting** off, and Settings turns it back on. No other pop-up has such a box; the Danger zone and anything that moves or deletes files ask every time.

## Checking it yourself

- **The code:** everything the app runs is in this repo (`desktop/` and `web/` for Windows and Linux, `android/` for Android).
- **Built by GitHub:** every release is made by GitHub Actions from this code ([`.github/workflows/build.yml`](.github/workflows/build.yml)), on GitHub's own machines; nothing is uploaded by hand. Each release names the commit and links to the exact build.
- **Signed attestations:** GitHub signs a record of which build made each file. With the [GitHub CLI](https://cli.github.com):
  ```
  gh attestation verify aGoldenNoise.exe -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.apk -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.AppImage -R SirGoldenTaco/agoldennoise-public
  ```
- **SHA-256 and VirusTotal:** every release lists each file's SHA-256 and links its VirusTotal scan (about 70 antivirus engines).
- **No log server:** the app has no address to send logs or reports to.
- **The Android signing key** belongs to the aGolden public editions only; its certificate names no person (`CN=aGolden public edition`).
- **Build it yourself:** fork the repo and run the *Build apps* workflow, or on your PC:

  Windows (Node.js 22):
  ```
  cd desktop
  xcopy /E /I ..\web web
  npm install
  npm run dist
  ```
  Linux (Node.js 22):
  ```
  cd desktop
  cp -r ../web web
  npm install
  npm run dist:linux
  ```
  Android (JDK 17, Android SDK, Gradle 8.9):
  ```
  cd android
  gradle :app:assembleRelease
  ```

## Removing it

> ⚠️ **Reset the app** and **Uninstall** can't be undone: they delete your history, favorites, saved speakers, your Claude key and its settings. **Files you saved stay** unless you tick the box below.

**From the app:** Settings → **Danger zone** (dark red, folded until you open it). Press a button 3 times, then the app
asks once more and shows exactly what goes and what stays; nothing happens unless you say Yes.

- **Reset the app** empties its `Settings` folder and opens it again.
- **Uninstall** removes its `Settings` and `bin`, its shortcuts and starting with Windows (Linux: at sign-in), then tells you
  where the .exe is (it is deleted too only when it sits inside the app's folder; otherwise delete it yourself).
  **Noise files you made stay**, unless you tick **Also delete my saved files (N files, X MB)** (unticked at first). A folder you
  picked yourself always stays. The app's folder goes only if nothing is left in it.

**By hand:**

**Windows:** Close it (also from the tray) and delete `aGoldenNoise.exe` wherever you put it, then `C:\Users\<you>\aGolden\aGoldenNoise`
(its `Files` folder holds what you saved: keep it if you want it). If you turned on *Start with Windows*, turn it off first.

**Linux:** Close it (also from the tray) and delete `aGoldenNoise.AppImage`, then `~/aGolden/aGoldenNoise`. If you turned on *Start when I sign in*,
turn it off first (or delete its file in `~/.config/autostart`). A key kept in your system keyring stays there until you remove
it with your desktop's keyring app.

**Android:** Settings → Danger zone → **Uninstall** (with the same box: when ticked, your saved files in
`Documents/aGoldenApps/aGoldenNoise` are deleted right away, even if you then cancel Android's own uninstall), or uninstall it
like any app (long-press its icon → Uninstall): its settings and keys go with it; files you saved in
`Documents/aGoldenApps/aGoldenNoise` stay.

## Notes

- Windows 10 / 11 (64-bit), Linux (64-bit) and Android 8 or newer.
- Long WAV files are very big (hundreds of MB per hour); MP3 is much smaller.
- MP3 encoding uses lamejs (LGPL, see `web/lamejs-LICENSE.txt`).
- A hobby project, provided as is, without warranty.
- Found a bug? [Open an issue](../../issues/new/choose) (keep personal details out of it). A security problem? See [SECURITY.md](.github/SECURITY.md). In the app: **Settings → Suggest or report a bug** (it opens this page; the app itself sends nothing).

## What changed

See [CHANGELOG.md](CHANGELOG.md). Each release also lists the files changed since the one before, with a link to the line-by-line comparison.

## Licence

[MIT](LICENSE).

## About

Makes one long brown, pink or white noise file that loops with no gap or click, on Windows, Linux and Android. No account, no tracking.
