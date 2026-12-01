# aGoldenNoise

Makes one long noise file (brown, pink, white and more) that loops with no gap or click, on Windows, Linux and Android. Put it on a USB key and let your speakers play it on repeat.

Free and open source. The downloads are built from the code in this repository by GitHub, and you can check that yourself (see [Checking it yourself](#checking-it-yourself)).

> [!WARNING]
> **Used the wrong way, this can damage your speakers.** Hours of noise, especially brown noise with deep bass, loud volume or a low cut set lower than your speakers can play, push the woofer and the amplifier hard. They can overheat, crackle or be damaged for good. To stay safe: add your speakers under **My speakers** and turn on *Keep Randomize and Nudge inside what's safe for the speakers in use* (off at first), or, without speakers added, turn on *Keep the bass safe when no speakers are added* (Settings → Speakers, off at first), start at a low volume, and stop if you hear crackling, rattling or distortion (let them cool down before playing again). Speakers left playing for hours should be in an open, airy spot. You are responsible for the volume and settings you choose.

## Special thanks

- **Leyley** ([@blankedblaze-a11y](https://github.com/blankedblaze-a11y)): human brain, testing & ideas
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
- **Any length, seamless:** 1, 8, 10, 12 or 24 hours or your own length, as MP3, high-quality MP3 or WAV.
- **My speakers (optional):** add yours by hand or look up their specifications (with your own Claude API key); *Make it safe* keeps Randomize and Nudge inside what's safe for them.
- **Keep the bass safe when no speakers are added (optional, off):** Settings → Speakers. While it's on and no speakers are in use, the preview and the file cut the deepest bass below 40 Hz (a line under **Create the file** says so); your Low cut setting itself isn't changed. Below what speakers can play, the deepest bass makes no sound and only moves and heats the woofer.
- **Updates:** *Check for updates* (Settings → Updates; Android: pull down). *Check for updates when the app opens* is optional. *Install right away when I press Check for updates* (Settings → Updates, off) installs a version that a check you started finds.
- **Your look:** Light, Dark and AMOLED themes, text size, tray options and *Start with Windows* (Linux: *Start when I sign in*), all off. On Linux the tray icon needs AppIndicator support (on GNOME, an extension).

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

## What it touches on your PC

### Windows
| | |
|---|---|
| **Reads** | Nothing outside its own settings. |
| **Writes** | The noise file where you save it (Windows suggests your Music folder), and `%APPDATA%\aGoldenNoise` (settings, history, favorites, your speakers, your Claude key if you add one). |
| **Changes to Windows** | Only if you turn on *Start with Windows*: one entry in your user's startup list (Task Manager → Startup apps), removed when you turn it off. |
| **Administrator rights** | Never asked for. |

### Linux
| | |
|---|---|
| **Reads** | Nothing outside its own settings. |
| **Writes** | `~/.config/aGoldenNoise` (settings, history, favorites, your speakers, your Claude key if you add one), and the noise file where you save it (it suggests your Music folder). While an update you chose installs: the new `.AppImage` is downloaded next to the one you run and renamed over it. |
| **Changes to your system** | Only if you turn on *Start when I sign in*: one file in `~/.config/autostart`, removed when you turn it off. |
| **Administrator rights** | Never asked for. |

### Android
| | |
|---|---|
| **Reads** | Nothing outside its own settings. |
| **Writes** | The noise file where you save it, and its own private storage. |
| **Permissions** | Internet (update checks and the speaker lookup); install its own updates (Android asks). |

## What it sends over the internet

**By itself:** nothing. It only checks for updates when you press *Check for updates* (Windows and Linux) or pull down (Android), or each time it opens if you turn on *Check for updates when the app opens*. It never installs by itself: you press Update, unless you turn on *Install right away when I press Check for updates* (then a check you start installs what it finds).

- **On Windows,** the built-in spell checker is off, so no spelling dictionary is downloaded when the app opens.

Everything else happens only when you use the feature:

- **Update checks:** `api.github.com`: this repo's newest release, and its download when you update.
- **Look up specs (optional):** the speaker brand / model you typed to `api.anthropic.com` (with Claude's web search) and your own Claude API key.

That's the complete list of addresses in the code. There's no account, no ads, no analytics and no log server. A Claude API key, if you add one, stays on your device and goes only to `api.anthropic.com` (each answer costs a few cents on your own Claude Console account).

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

> ⚠️ **Reset the app** and **Uninstall and delete its settings** can't be undone: they delete your history, favorites, saved speakers and your Claude key if you added one (noise files you saved stay). Plain **Uninstall** keeps them, so you get them back if you install the app again.

**From the app:** Settings → **Danger zone** (dark red, folded until you open it). Press a button 3 times, then the app asks once more and shows what will be deleted; nothing happens unless you say Yes. **Reset the app** deletes its settings and opens it again; **Uninstall** removes the app's own file (or, in an unzipped copy, only the files on its own list that are still exactly as built: same name, size and SHA-256), its Start menu shortcuts and starting with Windows; **Uninstall and delete its settings** does both. Folders go only if nothing else is left in them. One plain, visible command window does what only works once the app has closed. Files you saved with it always stay. On Android, Uninstall opens Android's own uninstall screen.

**By hand:**

**Windows:** Close it (also from the tray), delete `aGoldenNoise.exe`, then `%APPDATA%\aGoldenNoise`. The noise files you made stay where you saved them.

**Linux:** Close it (also from the tray) and delete `aGoldenNoise.AppImage`, then `~/.config/aGoldenNoise`. If you turned on *Start when I sign in*, turn it off first (or delete its file in `~/.config/autostart`).

**Android:** uninstall it like any app (long-press its icon → Uninstall); its data goes with it.

## Notes

- Windows 10 / 11 (64-bit), Linux (64-bit) and Android 8 or newer.
- Long WAV files are very big (hundreds of MB per hour); MP3 is much smaller.
- MP3 encoding uses lamejs (LGPL, see `web/lamejs-LICENSE.txt`).
- A hobby project, provided as is, without warranty.
- Found a bug? [Open an issue](../../issues/new/choose) (keep personal details out of it). A security problem? See [SECURITY.md](.github/SECURITY.md).

## What changed

See [CHANGELOG.md](CHANGELOG.md). Each release also lists the files changed since the one before, with a link to the line-by-line comparison.

## Licence

[MIT](LICENSE).

## About

Makes one long brown, pink or white noise file that loops with no gap or click, on Windows, Linux and Android. No account, no tracking.
