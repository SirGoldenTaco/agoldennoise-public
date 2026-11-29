# aGoldenNoise

Makes one long noise file (brown, pink, white and more) that loops with no gap or click. Put it on a USB key and let your speakers play it on repeat.

Free and open source. The downloads are built from the code in this repository by GitHub, and you can check that yourself (see [Checking it yourself](#checking-it-yourself)).

## Preview

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-make-dark.png"><img src="docs/screenshots/noise-make-dark.png" width="420" alt="Make a sound"></a><br><b>Make a sound</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-make-light.png"><img src="docs/screenshots/noise-make-light.png" width="420" alt="Light theme"></a><br><b>Light theme</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-settings-dark.png"><img src="docs/screenshots/noise-settings-dark.png" width="420" alt="Settings"></a><br><b>Settings</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-phone-amoled.png"><img src="docs/screenshots/noise-phone-amoled.png" width="220" alt="On Android (AMOLED)"></a><br><b>On Android (AMOLED)</b></td></tr>
</table>

<sub>The screenshots are the app's own interface made from this code (the small *Web* / *Android* label next to its name is the preview mode they were taken in).</sub>

## What it does

- **Seven sounds:** Deep, Brown, Pink, Grey, White, Blue and Violet, with a *Colour* slider (dB per octave).
- **Texture and shape:** Smooth, Flat, Velvet or Crackle with *Density*; filter steepness and character.
- **🎲 Randomize, 〰 Nudge, Reset:** and lock any setting (right-click / long-press) so Randomize leaves it alone; **▶ Listen** to a preview.
- **Sound codes:** every sound has a code like `AGN1-…`: copy it to keep or share it, paste one to get its settings back. A custom sound's file is named after its code.
- **History:** with ★ favorites.
- **Any length, seamless:** 1, 8, 10, 12 or 24 hours or your own length, as MP3, high-quality MP3 or WAV.
- **My speakers (optional):** add yours by hand or look up their specifications (with your own Claude API key); *Make it safe* keeps Randomize and Nudge inside what's safe for them.
- **Updates:** *Check for updates* (Settings → Updates; Android: pull down). *Check for updates when the app opens* is optional.
- **Your look:** Light, Dark and AMOLED themes, text size, tray options (Windows, off).

**Everything starts off.** Every switch in Settings is off the first time you open it, and the app doesn't go online until you press something. The theme follows your device's light / dark setting until you pick one.
The speaker limits (*Keep Randomize and Nudge inside what's safe for the speakers in use*) and every per-speaker lock start off too.

## Download and run

### Windows 10 / 11 (64-bit)
1. Download **`aGoldenNoise.exe`** from the [latest release](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest).
2. Run it. Nothing to install.
3. The file isn't code-signed (that costs money every year), so Windows may say *"Windows protected your PC"*: click **More info → Run anyway**. To be sure the file is really built from this code, see [Checking it yourself](#checking-it-yourself).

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
| **Changes to Windows** | None. |
| **Administrator rights** | Never asked for. |

### Android
| | |
|---|---|
| **Reads** | Nothing outside its own settings. |
| **Writes** | The noise file where you save it, and its own private storage. |
| **Permissions** | Internet (update checks and the speaker lookup); install its own updates (Android asks). |

## What it sends over the internet

**By itself:** nothing. It only checks for updates when you press *Check for updates* (Windows) or pull down (Android), or each time it opens if you turn on *Check for updates when the app opens*.

- **On Windows,** the built-in spell checker is off, so no spelling dictionary is downloaded when the app opens.

Everything else happens only when you use the feature:

- **Update checks:** `api.github.com`: this repo's newest release, and its download when you update.
- **Look up specs (optional):** the speaker brand / model you typed to `api.anthropic.com` (with Claude's web search) and your own Claude API key.

That's the complete list of addresses in the code. There's no account, no ads, no analytics and no log server. A Claude API key, if you add one, stays on your device and goes only to `api.anthropic.com` (each answer costs a few cents on your own Claude Console account).

## Checking it yourself

- **The code:** everything the app runs is in this repo (`desktop/` and `web/` for Windows, `android/` for Android).
- **Built by GitHub:** every release is made by GitHub Actions from this code ([`.github/workflows/build.yml`](.github/workflows/build.yml)), on GitHub's own machines; nothing is uploaded by hand. Each release names the commit and links to the exact build.
- **Signed attestations:** GitHub signs a record of which build made each file. With the [GitHub CLI](https://cli.github.com):
  ```
  gh attestation verify aGoldenNoise.exe -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.apk -R SirGoldenTaco/agoldennoise-public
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
  Android (JDK 17, Android SDK, Gradle 8.9):
  ```
  cd android
  gradle :app:assembleRelease
  ```

## Removing it

**Windows:** Close it (also from the tray), delete `aGoldenNoise.exe`, then `%APPDATA%\aGoldenNoise`. The noise files you made stay where you saved them.

**Android:** uninstall it like any app (long-press its icon → Uninstall); its data goes with it.

## Notes

- Windows 10 / 11 (64-bit) and Android 8 or newer.
- Long WAV files are very big (hundreds of MB per hour); MP3 is much smaller.
- MP3 encoding uses lamejs (LGPL, see `web/lamejs-LICENSE.txt`).
- A hobby project, provided as is, without warranty.
- Found a bug? [Open an issue](../../issues/new/choose) (keep personal details out of it). A security problem? See [SECURITY.md](.github/SECURITY.md).

## What changed

See [CHANGELOG.md](CHANGELOG.md). Each release also lists the files changed since the one before, with a link to the line-by-line comparison.

## Licence

[MIT](LICENSE).

## About

Makes one long brown, pink or white noise file that loops with no gap or click, on Windows and Android. No account, no tracking.
