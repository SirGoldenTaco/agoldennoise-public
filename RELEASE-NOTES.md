## What changed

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
