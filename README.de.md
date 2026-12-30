<!-- source-sha256: 8b0943316bad643dda2b970feefcc512bb8f321c770c57b36afab0e6e2681878 -->
> Diese Seite wurde maschinell übersetzt und kann Fehler enthalten. Maßgeblich ist die englische Seite: [README.md](README.md).

<p align="center"><img src="docs/screenshots/banner.png" alt="aGoldenNoise" width="100%"></p>

# aGoldenNoise

Erstellt eine lange Rauschdatei (braun, rosa, weiß und mehr), die lückenlos und ohne Klicks in einer Schleife abspielt, auf Windows, Linux und Android. Legen Sie sie auf einen USB-Stick und lassen Sie Ihre Lautsprecher sie im Wiederholungsmodus abspielen.

Kostenlos und Open Source. Die Downloads werden von GitHub aus dem Code in diesem Repository erstellt, und Sie können das selbst überprüfen (siehe [Selbst überprüfen](#checking-it-yourself)).

> [!WARNING]
> **Bei falscher Verwendung kann dies Ihre Lautsprecher beschädigen.** Stundenlanges Rauschen, insbesondere braunes Rauschen mit tiefem Bass, lauter Lautstärke oder einem tiefen Grenzfrequenzwert, der niedriger eingestellt ist als die Wiedergabefähigkeit Ihrer Lautsprecher, belastet den Woofer und den Verstärker stark. Sie können überhitzen, knacken oder dauerhaft beschädigt werden. Um sicherzugehen: Fügen Sie Ihre Lautsprecher unter **Meine Lautsprecher** hinzu und aktivieren Sie *Randomize und Nudge innerhalb der für die verwendeten Lautsprecher sicheren Grenzen halten* (initial deaktiviert) oder, wenn keine Lautsprecher hinzugefügt wurden, aktivieren Sie *Bass sicher halten, wenn keine Lautsprecher hinzugefügt wurden* (Einstellungen → Lautsprecher, initial deaktiviert), starten Sie mit niedriger Lautstärke und stoppen Sie, wenn Sie Knacken, Klappern oder Verzerrungen hören (lassen Sie sie abkühlen, bevor Sie erneut abspielen). Lautsprecher, die stundenlang abgespielt werden, sollten an einem offenen, luftigen Ort stehen. Sie sind für die von Ihnen gewählte Lautstärke und Einstellungen verantwortlich.

## Sprachen

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 Sprachen: English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 and 繁體中文. Alle außer English wurden mit einem lokalen KI-Modell übersetzt und anschließend
geprüft: Einige Zeilen können auf English bleiben oder etwas steif klingen. Korrekturen sind willkommen (Issue öffnen).

Die App öffnet sich in der Sprache Ihres Geräts, sofern diese verfügbar ist, andernfalls auf Englisch. **Einstellungen → Sprache** ändert dies jederzeit: ein einklappbares Menü mit einem Suchfeld, wobei jede Sprache in ihrem eigenen Namen geschrieben ist. Jeder Text befindet sich in der App selbst (`web/lang/`): nichts wird online übersetzt und nichts wird heruntergeladen.

## Besonderer Dank

- **Leyley** ([@ThatGirlLeyley](https://github.com/ThatGirlLeyley)): menschliches Gehirn, Tests & Ideen
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): menschliches Gehirn, Tests & Ideen
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): menschliches Gehirn, Tests & Ideen
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): menschliches Gehirn, Tests & Ideen

## Vorschau

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-make-dark.png"><img src="docs/screenshots/noise-make-dark.png" width="420" alt="Einen Ton erstellen"></a><br><b>Einen Ton erstellen</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-make-light.png"><img src="docs/screenshots/noise-make-light.png" width="420" alt="Helles Design"></a><br><b>Helles Design</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-settings-dark.png"><img src="docs/screenshots/noise-settings-dark.png" width="420" alt="Einstellungen"></a><br><b>Einstellungen</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-phone-amoled.png"><img src="docs/screenshots/noise-phone-amoled.png" width="220" alt="Auf Android (AMOLED)"></a><br><b>Auf Android (AMOLED)</b></td></tr>
</table>

<sub>Die Screenshots zeigen die eigene Oberfläche der App, erstellt aus diesem Code (das kleine *Web* / *Android*-Label neben dem Namen gibt den Vorschau-Modus an, in dem sie aufgenommen wurden).</sub>

## Erster Start

Beim ersten Öffnen (und einmal nach einem Update) führt ein kurzes **Start setup** durch jede Einstellung, ein Bildschirm nach dem anderen. Es ändert sich nichts, es sei denn, Sie ändern es; **Start setup überspringen** lässt alles so, wie es ist, und Einstellungen → Start setup → **Start setup erneut ausführen** zeigt es erneut an. **Vor Beenden fragen** (Einstellungen, aus) sorgt dafür, dass das X und Beenden zuerst fragen.

## Was es tut

- **Sieben Klänge:** Tief, Braun, Pink, Grau, Weiß, Blau und Violett, mit einem *Farbe*-Regler (dB pro Oktave).
- **Textur und Form:** Gleichmäßig, Flach, Samtig oder Knistern mit *Dichte*; Filtersteilheit und Charakter.
- **🎲 Zufall, 〰 Feinjustierung, Zurücksetzen:** und Sperre jeder Einstellung (Rechtsklick / Langdruck), damit Zufall sie in Ruhe lässt; **▶ Anhören** einer Vorschau.
- **Klangcodes:** Jeder Klang hat einen Code wie `AGN1-…`: Kopieren Sie ihn, um ihn zu behalten oder zu teilen, fügen Sie einen ein, um seine Einstellungen wiederherzustellen. Die Datei eines benutzerdefinierten Klangs trägt seinen Code als Namen.
- **Verlauf:** mit ★ Favoriten.
- **▶ Direkt aus der App abspielen:** Der Tab „Play“ spielt den aktuellen Klang ohne Datei ab und läuft im System-Tray weiter: Lautstärke, ⛶ Vollbild und ein Sleep-Timer, der ausblendet. **Geplantes Abspielen, jeden Tag** (aus): von einer Zeit bis zu einer anderen; die App muss laufen (der Tray zählt), es wird nichts in Windows installiert, um sie zu wecken. **Kühlzeit-Hinweis** (aus): Nach 3 bis 5 Stunden ohne Unterbrechung schlägt er eine 15-minütige Pause vor und stoppt den Klang nie von selbst.
- **Einen zweiten Klang mischen** mit seinem Pegel, und **🔁 Die Naht der Schleife hören** (die letzten 3 Sekunden direkt in die ersten 3), bevor eine Datei erstellt wird.
- **💾 Auf USB speichern:** Wählen Sie Ihren USB-Stick einmal aus; danach geht die Datei direkt darauf, ohne Dateiauswahl (die App teilt es mit, wenn er nicht eingesteckt ist).
- **Jegliche Länge, nahtlos:** 1, 8, 10, 12 oder 24 Stunden oder Ihre eigene Länge, als MP3, hochqualitatives MP3 oder WAV.
- **Meine Lautsprecher (optional):** Fügen Sie Ihre manuell hinzu oder suchen Sie ihre Spezifikationen (✨ Spezifikationen anzeigen: eine KI, die das Web durchsuchen kann, Claude mit Ihrem eigenen Schlüssel); *Sicher machen* hält Zufall und Feinjustierung innerhalb dessen, was für sie sicher ist.
- **✨ KI (optional, aus: Einstellungen → KI/Internet startet auf Aus).** ✨ Spezifikationen anzeigen benötigt eine, die das Web durchsuchen kann (Claude). Wer antwortet, ist Ihre Wahl: **Claude** (Ihr eigener Schlüssel, `api.anthropic.com`), **OpenRouter** (Ihr eigener Schlüssel, `openrouter.ai`; kostenlose Modelle werden von Anbietern ausgeführt, die das, was Sie senden, möglicherweise aufbewahren, und die Karte sagt das), **Anderer Dienst** (jede OpenAI-kompatible Adresse und jeder Schlüssel, die Sie eingeben) oder **Auf diesem PC** (Ollama unter `127.0.0.1:11434`: nichts verlässt Ihren Computer). Jede Karte sagt, wohin es geht und was gesendet wird.
- **KI bleibt unsichtbar, bis Sie sie wollen.** Einstellungen → **KI-Funktionen anzeigen** startet aus: Bis Sie sie einschalten, zeigt sich nirgendwo in der App etwas über KI, jede KI-Einstellung ist aus, und es wird nie etwas an eine KI gesendet.
- **Bass sicher halten, wenn keine Lautsprecher hinzugefügt wurden (optional, aus):** Einstellungen → Lautsprecher. Während es aktiv ist und keine Lautsprecher in Verwendung sind, schneiden die Vorschau und die Datei den tiefsten Bass unter 40 Hz (eine Zeile unter **Datei erstellen** sagt das); Ihre eigene Einstellung für Tiefer Cut wird nicht geändert. Unter dem, was Lautsprecher abspielen können, macht der tiefste Bass keinen Klang und bewegt und erwärmt nur den Woofer.
- **Sicherung (optional, aus):** Kopien der Einstellungen dieser App an den Orten, die Sie wählen: ein Ordner (Ordner von OneDrive, Google Drive und Dropbox funktionieren auch), ein USB-Stick oder WebDAV / Nextcloud (eine Adresse, die Sie eingeben). Ihre Schlüssel gehen nur in eine Kopie, wenn Sie sie mit einem Passwort sperren (AES-256-GCM).
- **Einstellungen → Protokolle:** Die App führt eine kurze Liste ihrer eigenen Fehler nur auf diesem Computer (`Settings\logs\errors.txt`, maximal 512 KB); nichts wird gesendet. **Meine Protokolle exportieren** speichert eine Kopie mit Ihrem Benutzernamen, dem Namen dieses Computers, Ihrem Home-Ordner, E-Mail- und Internetadressen sowie Schlüsseln entfernt, und zeigt sie an, bevor Sie sie speichern.
- **Updates:** *Nach Updates suchen* (Einstellungen → Updates; Android: nach unten ziehen). *Beim Öffnen nach Updates suchen* ist optional. *Sofort installieren, wenn ich auf Nach Updates suchen drücke* (Einstellungen → Updates, aus) installiert eine Version, die eine von Ihnen gestartete Prüfung findet.
- **Ihr Look:** Light-, Dark- und AMOLED-Themen, Textgröße, Bewegung, Tray-Optionen und *Mit Windows starten* (Linux: *Beim Anmelden starten*), alles aus. Unter Linux benötigt das Tray-Symbol AppIndicator-Unterstützung (unter GNOME eine Erweiterung).

**Alles startet ausgeschaltet.** Jeder Schalter in Einstellungen ist beim ersten Öffnen deaktiviert, und die App geht nicht online, bis Sie etwas antippen. Das Thema folgt der Hell-/Dunkel-Einstellung Ihres Geräts, bis Sie eines auswählen.
Die Lautsprecherbegrenzungen (*Keep Randomize and Nudge inside what's safe for the speakers in use*), *Keep the bass safe when no speakers are added* und jede einzelne Lautsprecher-Sperre sind ebenfalls standardmäßig deaktiviert.

## Herunterladen und ausführen

### Windows 10 / 11 (64-Bit)
1. Laden Sie **`aGoldenNoise.exe`** von der [neuesten Version](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest) herunter.
2. Führen Sie es aus. Es muss nichts installiert werden.
3. Die Datei ist nicht code-signiert (das kostet jedes Jahr Geld), daher kann Windows die Meldung anzeigen: *„Windows hat Ihren PC geschützt“*: Klicken Sie auf **Weitere Informationen → Trotzdem ausführen**. Um sicherzustellen, dass die Datei tatsächlich aus diesem Code erstellt wurde, siehe [Selbst prüfen](#checking-it-yourself).

### Linux (64-bit)
1. Lade **`aGoldenNoise.AppImage`** von der [neuesten Version](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest) herunter.
2. Mache es ausführbar: Rechtsklick → Eigenschaften → *Datei als Programm ausführen erlauben*, oder `chmod +x aGoldenNoise.AppImage`.
3. Öffne es. Nichts zu installieren, keine Administratorrechte erforderlich. Falls es sich nicht öffnet, starte es aus einem Terminal, um den Grund zu sehen; einige Systeme benötigen FUSE 2 für AppImages (Ubuntu 24.04 oder neuer: `sudo apt install libfuse2t64`).

### Android 8 oder neuer
1. Lade **`aGoldenNoise.apk`** von der [neuesten Version](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest) auf dein Telefon herunter.
2. Öffne es und erlaube deinem Browser, Apps zu installieren, wenn Android danach fragt.
3. Installiere. Updates stammen ausschließlich aus diesem Repository.

Oder installiere es über [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), das jede aGolden-App installiert und aktualisiert.

Die .exe- und AppImage-Dateien werden aus jedem beliebigen Ordner ausgeführt, in den du sie legst, und können jederzeit verschoben werden: Was die App speichert, befindet sich in
eigenem Ordner (siehe [Wo es Dinge speichert](#where-it-keeps-things)), niemals daneben.

## Wo die App Daten speichert

- **Windows:** Alles, was die App speichert, befindet sich in einem einzigen Ordner deines Windows-Kontos, `C:\Users\<you>\aGolden\aGoldenNoise`:
  `Settings` (deren Einstellungen, Verlauf, Favoriten, deine Lautsprecher, deine AI-Keys, falls du welche hinzufügst, der USB-Stick, auf den Save to USB schreibt (`usb.json`), die Fehlerliste (`logs`) und Sicherungskopien, die auf diesem Computer aufbewahrt werden) und, falls die App ein Hilfsprogramm benötigt, `bin` (wird vor jedem Start anhand des
  SHA-256-Werts überprüft; es wird nichts aus einem temporären Ordner ausgeführt). Nur dein Konto kann darauf zugreifen, sodass jedes Konto
  auf einem geteilten PC seine eigenen Daten hat.
- **Linux:** Gleiches gilt, unter `~/aGolden/aGoldenNoise`.
- **Android:** Einstellungen und Keys bleiben innerhalb der App; eine Rauschen-Datei wird dort gespeichert, wo du sie speicherst.
- **Die .exe (oder AppImage) kann in jedem beliebigen Ordner liegen** und jederzeit verschoben werden: nichts hängt davon ab, wo sie sich befindet. Sie wird
  nie von selbst verschoben.
- **Kommst du von einer früheren Version:** deren Einstellungen werden einmalig von `%APPDATA%\aGoldenNoise` (Linux `~/.config/aGoldenNoise`) hierher verschoben;
  der alte Ordner wird erst entfernt, nachdem die Kopie überprüft wurde. Ein Dateien-Ordner, den eine frühere Version verwendet hat und der noch
  Dateien enthält, wird weiterhin verwendet (nichts wird von selbst verschoben).
- **Keys (deine AI-Keys) werden verschlüsselt gespeichert:** auf Windows mit der eigenen Schutzfunktion von Windows für dein Konto (DPAPI), auf Linux im
  System-Keyring (ohne Keyring: nur während die App läuft, sodass du sie beim nächsten Mal erneut eingibst), auf Android im Android Keystore.
  Ein Key, den eine frühere Version im Klartext gespeichert hat, wird beim ersten Lesen verschlüsselt.
- **Rauschen-Dateien** werden dort gespeichert, wo du sie speicherst (die App schlägt deinen Musikordner vor).

## Was es auf Ihrem PC berührt

### Windows
| | |
|---|---|
| **Reads** | Nichts außerhalb seiner eigenen Einstellungen. |
| **Notes from aGoldenHub** | Während die App läuft, sucht sie etwa zweimal pro Sekunde nach zwei kleinen Notizdateien in ihrem eigenen `Settings`-Ordner: `quit.txt`, die von [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) hinterlassen wird, bevor die App aktualisiert, deinstalliert oder geschlossen wird, oder von einer zweiten Kopie dieser App, wenn Sie deren **Force close** auswählen (die offene Kopie beendet sich dann auf die normale Weise), und `raise.txt`, die von aGoldenHub hinterlassen wird, wenn Sie die App dort anklicken, während sie bereits geöffnet ist (sie kommt in den Vordergrund). Die App löscht die Notiz und liest nichts daraus; sie löscht auch eine zurückgebliebene Notiz beim Start. Nichts wird online gesendet. |
| **Writes** | Die Noise-Datei, an dem Ort, an dem Sie sie speichern (Windows schlägt Ihren Musikordner vor), und `C:\Users\<you>\aGolden\aGoldenNoise\Settings` (Einstellungen, Verlauf, Favoriten, Ihre Lautsprecher, Ihr Claude-Schlüssel, falls Sie einen hinzufügen, verschlüsselt). |
| **Startmenü-Eintrag** | Windows bekommt einen für die App, wenn sie zum ersten Mal eine Meldung zeigt. Bei jedem Start prüft die App, ob dieser Eintrag (und eine an die Taskleiste angeheftete Kopie) die `.exe` öffnet, die Sie behalten, damit Symbol und Eintrag auch nach einem Update funktionieren. Sonst wird im Startmenü nichts angefasst. |
| **Changes to Windows** | Nur, wenn Sie *Start with Windows* aktivieren: Ein Eintrag in der Autostartliste Ihres Benutzers (Task Manager → Startprogramme), der entfernt wird, wenn Sie es deaktivieren. |
| **Administrator rights** | Wird nie angefordert. |

### Linux
| | |
|---|---|
| **Reads** | Nichts außerhalb seiner eigenen Einstellungen. |
| **Writes** | `~/aGolden/aGoldenNoise/Settings` (Einstellungen, Verlauf, Favoriten, deine Lautsprecher, dein Claude-Schlüssel, falls du einen hinzufügst, verschlüsselt) und die Rauschdatei, an dem Ort, an dem du sie speicherst (es wird dein Musikordner vorgeschlagen). Während ein von dir gewähltes Update installiert wird: Die neue `.AppImage` wird neben der laufenden heruntergeladen und darüber umbenannt. |
| **Changes to your system** | Nur, wenn du *Beim Anmelden starten* aktivierst: eine Datei in `~/.config/autostart`, die entfernt wird, wenn du es deaktivierst. |
| **Administrator rights** | Wird nie danach gefragt. |

### Android
| | |
|---|---|
| **Liest** | Nichts außerhalb seiner eigenen Einstellungen. |
| **Schreibt** | Die Noise-Datei, in der du sie speicherst, und seinen eigenen privaten Speicher. Nur bei eingeschaltetem Backup: Kopien seiner Einstellungen in dem Ordner, den du wählst. |
| **Berechtigungen** | Internet (Update-Prüfungen und die Sprecher-Suche); Installation eigener Updates (Android fragt nach). |

## Was über das Internet gesendet wird

**Von selbst:** nichts. Es prüft nur nach Updates, wenn du auf *Nach Updates suchen* drückst (Windows und Linux) oder nach unten ziehst (Android), oder jedes Mal beim Öffnen, wenn du *Beim Öffnen nach Updates suchen* aktivierst. Es installiert nie von selbst: Du drückst Update, es sei denn, du aktivierst *Sofort installieren, wenn ich auf Nach Updates suche drücke* (dann installiert eine von dir gestartete Prüfung das, was sie findet).

- **Auf Windows** ist der eingebaute Rechtschreibprüfer deaktiviert, sodass beim Öffnen der App kein Rechtschreibwörterbuch heruntergeladen wird.

Alles andere passiert nur, wenn du die Funktion nutzt:

- **Update-Prüfungen:** `github.com`: der Ort, auf den die Adresse „Neueste Version“ dieses Repositories zeigt (das ist die neueste Version), und der direkte Downloadlink der Datei, wenn du ein Update durchführst. GitHub zählt weder das eine noch das andere gegen sein stündliches Limit; falls es jemals „zu viele“ meldet, teilt dir die App die Uhrzeit mit, zu der du es erneut versuchen kannst.
- **Spezifikationen anzeigen (optional):** die eingegebene Lautsprecher-Marke / -Modell an `api.anthropic.com` (mit der Websuche von Claude) und deinen eigenen Claude-API-Schlüssel.
- **✨ KI, wenn du sie nutzt:** Was der ✨-Button als gesendet angibt, geht an die von dir gewählte KI: `api.anthropic.com` (Claude), `openrouter.ai` (OpenRouter), die Adresse, die du eingegeben hast (Andere Dienst), oder nirgendwo von diesem Computer (Auf diesem PC, `127.0.0.1:11434`). **Testen** und **Aktualisieren** fordern diesen Dienst um seine Liste der Modelle an.
- **Sicherung auf WebDAV / Nextcloud (nur, wenn du diesen Ort hinzufügst):** Die Kopie der Einstellungen geht an die Adresse, die du eingegeben hast, mit dem Benutzernamen und dem App-Passwort, die du angegeben hast.

- **Die aGoldenHub-Karte und -Leiste** (Einstellungen → aGoldenHub): Die Karte zeigt eine der anderen öffentlichen aGolden-Apps, mit einem Link zu
  [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public); **aGoldenHub-Leiste am unteren Rand der App anzeigen** (anfangs deaktiviert) fügt eine Leiste hinzu, die durch sie hindurchgeht. Beide sind
  einfache Links: Es wird nichts geladen oder gesendet, bis du auf einen klickst.

Das ist die vollständige Liste der Adressen im Code, einschließlich derer, die du selbst eingibst. Es gibt kein Konto, keine Werbung, keine Analysen und keinen Protokollierungsserver. Ein KI-Schlüssel, falls du einen hinzufügst, bleibt auf deinem Gerät und geht nur an den Dienst, dem er zugeordnet ist (eine Claude-Antwort kostet ein paar Cent auf deinem eigenen Claude-Console-Konto).

## Pop-ups and command windows

Jede Frage und jede Nachricht ist ein eigener Pop-up der App, mit eigenem Erscheinungsbild. Ein Befehlsfenster wird nur in zwei Fällen angezeigt, und ein Pop-up innerhalb der App sagt dies vorher, zusammen mit dem, was es tut: während eine Installation läuft (**Update to v…**, **Force update** oder **Install right away when I press Check for updates**: Die eigene Eingabeaufforderung von Windows wartet darauf, dass die App geschlossen wird, legt die neue Version anstelle der alten .exe ab, öffnet die App erneut und schließt sich selbst) und für **Reset the app** / **Uninstall** im Danger zone (es beendet die Aufgabe, sobald die App geschlossen wurde).

**Force close** (wird angeboten, wenn eine zweite Kopie geöffnet wird, während bereits eine geöffnet ist): Wenn die geöffnete Kopie als Administrator ausgeführt wird und Windows die Schließung verweigert, sagt ein Pop-up dies und fragt zuerst. Erst nach **Yes** startet die App Windows PowerShell einmalig, ohne Fenster, um Windows um Administratorrechte zu bitten (Windows zeigt seine eigene Frage) und diese Kopie zu schließen; es wird nichts anderes ausgeführt. **No** lässt alles so, wie es ist.

Die Frage **Quit …?** (wird angezeigt, wenn **Ask before quitting** aktiviert ist) hat ein Feld **Don't ask again**: Wenn dieses Feld angehakt und **Quit** gedrückt wird, wird **Ask before quitting** deaktiviert, und Einstellungen schaltet es wieder ein. Kein anderer Pop-up hat ein solches Feld; die Danger zone und alles, was Dateien verschiebt oder löscht, fragt jedes Mal.

## Selbst prüfen

- **Der Code:** Alles, was die App ausführt, befindet sich in diesem Repository (`desktop/` und `web/` für Windows und Linux, `android/` für Android).
- **Von GitHub erstellt:** Jedes Release wird von GitHub Actions aus diesem Code ([`.github/workflows/build.yml`](.github/workflows/build.yml)) auf den eigenen Maschinen von GitHub erstellt; nichts wird manuell hochgeladen. Jedes Release benennt den Commit und verlinkt auf den exakten Build.
- **Signierte Attestationen:** GitHub signiert einen Nachweis darüber, welcher Build jede Datei erstellt hat. Mit der [GitHub CLI](https://cli.github.com):

  ```
  gh attestation verify aGoldenNoise.exe -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.apk -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.AppImage -R SirGoldenTaco/agoldennoise-public
  ```

- **SHA-256 und VirusTotal:** Jede Version listet den SHA-256-Hash jeder Datei und verlinkt deren VirusTotal-Scan (ca. 70 Antiviren-Engines).
- **Kein Log-Server:** Die App hat keine Adresse, an die Logs oder Berichte gesendet werden.
- **Der Android-Signierungsschlüssel** gehört ausschließlich zu den öffentlichen Editionen von aGolden; sein Zertifikat nennt keine Person (`CN=aGolden public edition`).
- **Selbst bauen:** Fork das Repo und führe den *Build apps*-Workflow aus, oder auf deinem PC:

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

## Entfernen

> ⚠️ **Zurücksetzen** und **Deinstallieren** sind nicht rückgängig zu machen: Sie löschen Ihren Verlauf, Favoriten, gespeicherte Sprecher, Ihren Claude-Schlüssel und dessen Einstellungen. **Von Ihnen gespeicherte Dateien bleiben erhalten**, es sei denn, Sie aktivieren das Kästchen unten.

**Aus der App:** Einstellungen → **Gefahrenzone** (dunkelrot, eingeklappt, bis Sie sie öffnen). Drücken Sie eine Schaltfläche 3-mal, dann fragt die App noch einmal nach und zeigt genau an, was gelöscht und was behalten wird; es passiert nichts, es sei denn, Sie sagen Ja.

- **Zurücksetzen** leert den `Settings`-Ordner und öffnet ihn erneut.
- **Deinstallieren** entfernt `Settings` und `bin`, die Verknüpfungen und das Starten mit Windows (Linux: bei der Anmeldung), und teilt Ihnen dann mit, wo sich die .exe befindet (sie wird nur gelöscht, wenn sie sich im App-Ordner befindet; andernfalls löschen Sie sie selbst).
  **Von Ihnen erstellte Rauschen-Dateien bleiben erhalten**, es sei denn, Sie aktivieren **Auch meine gespeicherten Dateien löschen (N Dateien, X MB)** (anfänglich deaktiviert). Ein Ordner, den Sie selbst ausgewählt haben, bleibt immer erhalten. Der App-Ordner wird nur gelöscht, wenn nichts mehr darin übrig ist.

**Manuell:**

**Windows:** Schließen Sie die App (auch aus der Systemleiste) und löschen Sie `aGoldenNoise.exe`, wo auch immer Sie sie abgelegt haben, dann `C:\Users\<you>\aGolden\aGoldenNoise`
(der `Files`-Ordner darin enthält Ihre gespeicherten Dateien: behalten Sie ihn, wenn Sie ihn möchten). Wenn Sie *Mit Windows starten* aktiviert haben, deaktivieren Sie es zuerst.

**Linux:** Schließen Sie die App (auch aus der Systemleiste) und löschen Sie `aGoldenNoise.AppImage`, dann `~/aGolden/aGoldenNoise`. Wenn Sie *Beim Anmelden starten* aktiviert haben,
deaktivieren Sie es zuerst (oder löschen Sie die Datei in `~/.config/autostart`). Ein Schlüssel, der in Ihrem System-Schlüsselbund gespeichert ist, bleibt dort, bis Sie ihn
mit der Schlüsselbund-App Ihres Desktops entfernen.

**Android:** Einstellungen → Gefahrenzone → **Deinstallieren** (mit demselben Kästchen: wenn aktiviert, werden Ihre gespeicherten Dateien in
`Documents/aGoldenApps/aGoldenNoise` sofort gelöscht, selbst wenn Sie die eigene Android-Deinstallation anschließend abbrechen), oder deinstallieren Sie die App
wie jede andere (Icon lange drücken → Deinstallieren): Ihre Einstellungen und Schlüssel werden mit entfernt; Dateien, die Sie in
`Documents/aGoldenApps/aGoldenNoise` gespeichert haben, bleiben erhalten.

## Hinweise

- Windows 10 / 11 (64-Bit), Linux (64-Bit) und Android 8 oder neuer.
- Lange WAV-Dateien sind sehr groß (hunderte von MB pro Stunde); MP3 ist viel kleiner.
- Die MP3-Kodierung verwendet lamejs (LGPL, siehe `web/lamejs-LICENSE.txt`).
- Ein Hobbyprojekt, das ohne Gewähr bereitgestellt wird.
- Einen Fehler gefunden? [Erstelle ein Issue](../../issues/new/choose) (persönliche Daten bitte weglassen). Ein Sicherheitsproblem? Siehe [SECURITY.md](.github/SECURITY.md). In der App: **Einstellungen → Idee vorschlagen oder Fehler melden** (öffnet diese Seite; die App selbst sendet nichts).

## Was sich geändert hat

Siehe [CHANGELOG.md](CHANGELOG.md). Jede Release-Version listet außerdem die seit der vorherigen Version geänderten Dateien auf, mit einem Link zum zeilenweisen Vergleich.

## Lizenz

[MIT](LICENSE).

## Über die App

Erstellt eine lange Datei mit braunem, pinkem oder weißem Rauschen, die lückenlos und ohne Klickgeräusche in einer Endlosschleife abspielt – unter Windows, Linux und Android. Kein Konto, keine Verfolgung.
