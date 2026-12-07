<!-- source-sha256: 8e72b625225a69d7c84dff6c1a2e6ad39999486294487f0c194f7aab0e85243c -->
> Diese Seite wurde maschinell übersetzt und kann Fehler enthalten. Maßgeblich ist die englische Seite: [README.md](README.md).

# aGoldenNoise

Erstellt eine lange Rauschdatei (braun, rosa, weiß und mehr), die ohne Lücke oder Klicken wiederholt wird, unter Windows, Linux und Android. Lege sie auf einen USB-Stick und lass deine Lautsprecher sie in Endlosschleife abspielen.

Kostenlos und Open Source. Die Downloads werden aus dem Code in diesem Repository von GitHub erstellt, und du kannst das selbst überprüfen (siehe [Checking it yourself](#checking-it-yourself)).

> [!WARNING]
> **Bei falscher Anwendung kann dies deine Lautsprecher beschädigen.** Stundenlanger Lärm, insbesondere braunes Rauschen mit tiefen Bässen, hohe Lautstärke oder ein niedriger Cut, der unter das Abspielspektrum deiner Lautsprecher fällt, belasten den Tieftöner und den Verstärker stark. Diese können überhitzen, knistern oder dauerhaft beschädigt werden. Um sicher zu bleiben: Füge deine Lautsprecher unter **My speakers** hinzu und aktiviere *Keep Randomize and Nudge inside what's safe for the speakers in use* (zuerst deaktiviert), oder, ohne hinzugefügte Lautsprecher, aktiviere *Keep the bass safe when no speakers are added* (Einstellungen → Speakers, zuerst deaktiviert), beginne mit einer niedrigen Lautstärke und stoppe, wenn du Knistern, Rasseln oder Verzerrungen hörst (lass sie abkühlen, bevor du wieder abspielst). Lautsprecher, die stundenlang laufen, sollten an einem offenen, luftigen Ort stehen. Du bist für die von dir gewählte Lautstärke und die Einstellungen verantwortlich.

## Languages

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 Sprachen: Englisch, Französisch, Spanisch, Deutsch, Portugiesisch (Brasilien), Italienisch, Niederländisch, Polnisch, Russisch,
Ukrainisch, Türkisch, Japanisch, Koreanisch, Vereinfachtes Chinesisch und Traditionelles Chinesisch. Alle außer Englisch wurden mit einem lokalen KI-Modell übersetzt und dann überprüft: Einige Zeilen können auf Englisch bleiben oder etwas steif klingen. Korrekturen sind willkommen (öffnen Sie ein Issue).

Die App öffnet sich in der Sprache Ihres Geräts, falls vorhanden, andernfalls auf Englisch. **Einstellungen → Sprache** ändert dies jederzeit: ein einklappbares Menü mit einem Suchfeld, in dem jede Sprache in ihrem eigenen Namen angezeigt wird. Jeder Text befindet sich direkt in der App (`web/lang/`): Nichts wird online übersetzt und nichts heruntergeladen.

## Besonderer Dank

- **Leyley** ([@blankedblaze-a11y](https://github.com/blankedblaze-a11y)): menschliches Gehirn, Tests & Ideen
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): menschliches Gehirn, Tests & Ideen
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): menschliches Gehirn, Tests & Ideen
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): menschliches Gehirn, Tests & Ideen

## Vorschau

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-make-dark.png"><img src="docs/screenshots/noise-make-dark.png" width="420" alt="Make a sound"></a><br><b>Ton erzeugen</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-make-light.png"><img src="docs/screenshots/noise-make-light.png" width="420" alt="Light theme"></a><br><b>Helles Design</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-settings-dark.png"><img src="docs/screenshots/noise-settings-dark.png" width="420" alt="Settings"></a><br><b>Einstellungen</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-phone-amoled.png"><img src="docs/screenshots/noise-phone-amoled.png" width="220" alt="On Android (AMOLED)"></a><br><b>Auf Android (AMOLED)</b></td></tr>
</table>

<sub>Die Screenshots zeigen die eigene Oberfläche der App, die mit diesem Code erstellt wurde (die kleine *Web* / *Android*-Beschriftung neben dem Namen zeigt den Vorschaumodus an, in dem sie aufgenommen wurden).</sub>

## Erster Start

Wenn Sie die App zum ersten Mal öffnen (und einmal nach einem Update), führt ein kurzer **Ersteinrichtungsprozess** Sie durch jede Einstellung, jeweils auf einem eigenen Bildschirm. Nichts ändert sich, es sei denn, Sie ändern es selbst; **Ersteinrichtung überspringen** lässt alles unverändert, und Einstellungen → Ersteinrichtung → **Ersteinrichtung erneut ausführen** zeigt sie erneut an. **Vor dem Beenden fragen** (Einstellungen, deaktiviert) bewirkt, dass das X und Beenden zuerst nachfragen.

## Was es kann

- **Sieben Klänge:** Tief, Braun, Pink, Grau, Weiß, Blau und Violett, mit einem *Farb*-Schieberegler (dB pro Oktave).
- **Textur und Form:** Glatt, Flach, Samtig oder Knistern mit *Dichte*; Filtersteilheit und Charakter.
- **🎲 Zufällig, 〰 Anpassen, Zurücksetzen:** und eine Einstellung sperren (Rechtsklick / lange Berührung), damit Zufällig sie unverändert lässt; **▶ Vorschau** anhören.
- **Soundcodes:** Jeder Sound hat einen Code wie `AGN1-…`: Kopieren Sie ihn, um ihn zu speichern oder zu teilen, fügen Sie ihn ein, um seine Einstellungen wiederherzustellen. Die Datei eines benutzerdefinierten Sounds wird nach seinem Code benannt.
- **Verlauf:** mit ★ Favoriten.
- **Beliebige Länge, nahtlos:** 1, 8, 10, 12 oder 24 Stunden oder Ihre eigene Länge, als MP3, MP3 in hoher Qualität oder WAV.
- **Meine Lautsprecher (optional):** Fügen Sie Ihre manuell hinzu oder suchen Sie deren Spezifikationen (mit Ihrem eigenen Claude API-Schlüssel); *Sicher machen* hält Zufällig und Anpassen innerhalb dessen, was für sie sicher ist.
- **KI bleibt verborgen, bis Sie sie wünschen.** Einstellungen → **KI-Funktionen anzeigen** beginnt ausgeschaltet: Bis Sie sie einschalten, wird nirgendwo in der App etwas über KI angezeigt, jede KI-Einstellung ist deaktiviert und nichts wird jemals an eine KI gesendet.
- **Bass schützen, wenn keine Lautsprecher hinzugefügt wurden (optional, deaktiviert):** Einstellungen → Lautsprecher. Wenn dies aktiviert ist und keine Lautsprecher verwendet werden, schneidet die Vorschau und die Datei die tiefsten Bässe unter 40 Hz ab (eine Zeile unter **Datei erstellen** sagt dies); Ihre eigene Einstellung für niedrige Frequenzen wird nicht geändert. Unterhalb dessen, was Lautsprecher wiedergeben können, erzeugt der tiefste Bass keinen Ton und bewegt bzw. erwärmt nur den Tieftöner.
- **Updates:** *Nach Updates suchen* (Einstellungen → Updates; Android: herunterziehen). *Beim Öffnen der App nach Updates suchen* ist optional. *Sofort installieren, wenn ich Nach Updates suchen drücke* (Einstellungen → Updates, deaktiviert) installiert eine Version, die ein von Ihnen gestarteter Check findet.
- **Ihr Aussehen:** Helle, Dunkle und AMOLED-Themes, Textgröße, Tray-Optionen und *Mit Windows starten* (Linux: *Beim Anmelden starten*), alles deaktiviert. Unter Linux benötigt das Tray-Symbol AppIndicator-Unterstützung (auf GNOME eine Erweiterung).

**Alles beginnt ausgeschaltet.** Jeder Schalter in den Einstellungen ist beim ersten Öffnen deaktiviert, und die App geht erst online, wenn Sie auf etwas drücken. Das Theme folgt der Licht-/Dunkel-Einstellung Ihres Geräts, bis Sie eines auswählen.
Die Lautsprechergrenzen (*Zufällig und Anpassen innerhalb dessen halten, was für die verwendeten Lautsprecher sicher ist*), *Bass schützen, wenn keine Lautsprecher hinzugefügt wurden* und jede Lautsprecher-Sperre sind ebenfalls deaktiviert.

## Herunterladen und ausführen

### Windows 10 / 11 (64-bit)
1. Lade **`aGoldenNoise.exe`** von der [neuesten Version](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest) herunter.
2. Führe sie aus. Es muss nichts installiert werden.
3. Die Datei ist nicht code-signiert (das kostet jedes Jahr Geld), daher kann Windows *"Windows hat deinen PC geschützt"* anzeigen: klicke auf **Weitere Informationen → Trotzdem ausführen**. Um sicherzustellen, dass die Datei wirklich aus diesem Code erstellt wurde, sieh dir [die manuelle Überprüfung](#checking-it-yourself) an.

### Linux (64-bit)
1. Lade **`aGoldenNoise.AppImage`** von der [neuesten Version](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest) herunter.
2. Mache sie ausführbar: Rechtsklick → Eigenschaften → *Datei als Programm ausführbar erlauben*, oder `chmod +x aGoldenNoise.AppImage`.
3. Öffne sie. Es ist nichts zu installieren, keine Administratorrechte erforderlich. Wenn sie sich nicht öffnet, starte sie über ein Terminal, um die Ursache zu sehen; einige Systeme benötigen FUSE 2 für AppImages (Ubuntu 24.04 oder neuer: `sudo apt install libfuse2t64`).

### Android 8 oder neuer
1. Lade **`aGoldenNoise.apk`** von der [neuesten Version](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest) auf dein Handy herunter.
2. Öffne sie und erlaube deinem Browser, Apps zu installieren, wenn Android dich dazu auffordert.
3. Installiere. Updates kommen nur von diesem Repository.

Oder installiere es über [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), das alle aGolden Apps installiert und aktualisiert.

Die .exe und die AppImage laufen von jedem Ordner, in den du sie legst, und du kannst sie jederzeit verschieben: Die App speichert ihre Daten in
einem eigenen Ordner (siehe [Wo es die Daten speichert](#where-it-keeps-things)), niemals neben der ausführbaren Datei.

## Wo es Dinge speichert

- **Windows:** alles, was die App speichert, befindet sich in einem Ordner Ihres Windows-Kontos, `C:\Users\<you>\aGolden\aGoldenNoise`:
  `Settings` (seine Einstellungen, Historie, Favoriten, Ihre Lautsprecher, Ihr Claude-Schlüssel, falls Sie einen hinzufügen) und, falls die App ein Hilfsprogramm benötigt, `bin` (vor jedem Start anhand seines
  SHA-256 geprüft; nichts wird aus einem temporären Ordner ausgeführt). Nur Ihr Konto kann darauf zugreifen, sodass jedes Konto
  auf einem gemeinsam genutzten PC sein eigenes hat.
- **Linux:** das Gleiche, in `~/aGolden/aGoldenNoise`.
- **Android:** Einstellungen und Schlüssel bleiben innerhalb der App; eine Rauschdatei wird dort gespeichert, wo Sie sie speichern.
- **Die .exe (oder AppImage) kann in jedem Ordner liegen** und Sie können sie jederzeit verschieben: nichts hängt davon ab, wo sie sich befindet. Sie bewegt sich niemals
  von selbst.
- **Von einer früheren Version kommend:** Seine Einstellungen werden einmal von `%APPDATA%\aGoldenNoise` (Linux `~/.config/aGoldenNoise`) hierher verschoben;
  der alte Ordner wird erst nach der Prüfung der Kopie entfernt. Ein Ordner mit Dateien, der von einer früheren Version verwendet wurde und noch Dateien enthält, wird weiterhin verwendet (nichts bewegt sich von selbst).
- **Schlüssel (Ihr Claude API-Schlüssel) werden verschlüsselt gespeichert:** unter Windows mit dem eigenen Schutz von Windows für Ihr Konto (DPAPI), unter Linux im
  System-Schlüsselbund (ohne Schlüsselbund: nur während der Ausführung der App, sodass Sie ihn beim nächsten Mal erneut eingeben müssen), unter Android im Android Keystore.
  Ein Schlüssel, der in einer früheren Version im Klartext gespeichert wurde, wird beim ersten Lesen verschlüsselt.
- **Rauschdateien** werden dort gespeichert, wo Sie sie speichern (es wird Ihr Musikordner vorgeschlagen).

## Was auf Ihrem PC betroffen ist

### Windows
| | |
|---|---|
| **Liest** | Nichts außerhalb seiner eigenen Einstellungen. |
| **Hinweise von aGoldenHub** | Während die App läuft, sucht sie etwa zweimal pro Sekunde nach zwei kleinen Notizdateien in ihrem eigenen `Settings`-Ordner: `quit.txt`, die von [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) vor der Aktualisierung, Deinstallation oder Schließung der App hinterlegt wird, oder von einer zweiten Kopie dieser App, wenn Sie dort **Erzwungenes Schließen** wählen (die geöffnete Kopie schließt sich dann auf normalem Weg), und `raise.txt`, die von aGoldenHub hinterlegt wird, wenn Sie dort auf die App klicken, während sie bereits geöffnet ist (sie wird dann in den Vordergrund gebracht). Die App löscht die Notiz und liest nichts daraus; sie löscht auch eine verbleibende Notiz beim Start. Nichts wird online übertragen. |
| **Schreibt** | Die Rauschdatei, in der Sie sie speichern (Windows schlägt Ihren Musikordner vor), und `C:\Users\<you>\aGolden\aGoldenNoise\Settings` (Einstellungen, Verlauf, Favoriten, Ihre Lautsprecher, Ihr Claude-Schlüssel, falls Sie einen hinzufügen, verschlüsselt). |
| **Änderungen an Windows** | Nur wenn Sie *Mit Windows starten* aktivieren: ein Eintrag in der Startliste Ihres Benutzers (Task-Manager → Autostart-Apps), der entfernt wird, wenn Sie ihn deaktivieren. |
| **Administratorrechte** | Werden niemals angefordert. |

### Linux
| | |
|---|---|
| **Liest** | Nichts außerhalb seiner eigenen Einstellungen. |
| **Schreibt** | `~/aGolden/aGoldenNoise/Settings` (Einstellungen, Verlauf, Favoriten, Ihre Lautsprecher, Ihr Claude-Schlüssel, falls Sie einen hinzufügen, verschlüsselt) und die Rauschdatei, in der Sie sie speichern (es wird Ihr Musikordner vorgeschlagen). Während eines von Ihnen gewählten Updates: Die neue `.AppImage` wird neben der aktuell ausgeführten heruntergeladen und überschreibt diese. |
| **Änderungen an Ihrem System** | Nur, wenn Sie *Beim Anmelden starten* aktivieren: Eine Datei in `~/.config/autostart`, die beim Deaktivieren entfernt wird. |
| **Administratorrechte** | Werden niemals angefordert. |

### Android
| | |
|---|---|
| **Liest** | Nichts außerhalb seiner eigenen Einstellungen. |
| **Schreibt** | Die Rauschdatei, in der Sie sie speichern, und seinen eigenen privaten Speicher. |
| **Berechtigungen** | Internet (für Update-Prüfungen und die Suche nach dem Lautsprecher); Installation eigener Updates (Android fragt). |

## Was es über das Internet sendet

**Von selbst:** nichts. Es prüft nur auf Aktualisierungen, wenn Sie *Nach Aktualisierungen suchen* (Windows und Linux) oder herunterziehen (Android) drücken, oder jedes Mal, wenn es sich öffnet, wenn Sie *Beim Öffnen der App nach Aktualisierungen suchen* aktivieren. Es installiert niemals von selbst: Sie drücken auf Aktualisieren, es sei denn, Sie aktivieren *Sofort installieren, wenn ich nach Aktualisierungen suche* (dann installiert eine von Ihnen gestartete Prüfung, was sie findet).

- **Unter Windows** ist die integrierte Rechtschreibprüfung deaktiviert, sodass beim Öffnen der App kein Rechtschreibwörterbuch heruntergeladen wird.

Alles andere geschieht nur, wenn Sie die Funktion verwenden:

- **Aktualisierungsprüfungen:** `github.com`: wohin die Adresse der "neuesten Version" dieses Repositories zeigt (also die neueste Version) und der direkte Download-Link der Datei, wenn Sie aktualisieren. GitHub zählt keines von beidem gegen sein stündliches Limit; wenn es jemals "zu viele" anzeigt, teilt die App Ihnen die Zeit mit, zu der Sie es erneut versuchen können.
- **Spezifikationen nachschlagen (optional):** die von Ihnen eingegebene Marke/das Modell des Lautsprechers an `api.anthropic.com` (mit der Websuche von Claude) und Ihren eigenen Claude API-Schlüssel.

- **Die aGoldenHub-Karte und -Leiste** (Einstellungen → aGoldenHub): Die Karte zeigt eine der anderen öffentlichen aGolden-Apps mit einem Link zu [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public); **Zeigen Sie die aGoldenHub-Leiste am unteren Rand der App an** (standardmäßig deaktiviert) fügt eine Leiste hinzu, die durch diese geht. Beides sind einfache Links: nichts wird geladen oder gesendet, bis Sie auf einen klicken.

Dies ist die vollständige Liste der Adressen im Code. Es gibt kein Konto, keine Werbung, keine Analyse und keinen Log-Server. Ein Claude API-Schlüssel, falls Sie einen hinzufügen, verbleibt auf Ihrem Gerät und wird nur an `api.anthropic.com` gesendet (jede Antwort kostet ein paar Cent auf Ihrem eigenen Claude Console-Konto).

## Pop-ups und Befehlsfenster

Jede Frage und Nachricht erscheint in einem eigenen Pop-up-Fenster mit individuellem Design. Ein Befehlsfenster wird nur in zwei Fällen angezeigt, und ein Pop-up innerhalb der App informiert Sie vorher darüber, was passiert: während einer Aktualisierung (**Update auf v…**, **Erzwungene Aktualisierung** oder **Sofort aktualisieren, wenn ich auf „Nach Updates suchen“ drücke**: die eigene Eingabeaufforderung von Windows wartet, bis die App geschlossen ist, ersetzt die alte .exe-Datei durch die neue, öffnet die App erneut und schließt sich dann selbst) und bei **App zurücksetzen** / **Deinstallieren** im Gefahrenbereich (es führt den Vorgang aus, sobald die App geschlossen wurde).

**Erzwungenes Schließen** (angeboten, wenn Sie eine zweite Kopie öffnen, während bereits eine geöffnet ist): Wenn die geöffnete Kopie als Administrator ausgeführt wird und Windows das Schließen verweigert, wird dies in einem Pop-up-Fenster angezeigt und Sie werden zuerst gefragt. Erst nach Bestätigung mit **Ja** startet die App einmalig Windows PowerShell ohne Fenster, um Windows um Administratorrechte (Windows zeigt eine eigene Abfrage an) zu bitten und diese Kopie zu schließen; nichts anderes wird ausgeführt. **Nein** belässt alles beim Alten.

Die Frage **Beenden…?** (angezeigt, wenn **Vor dem Beenden fragen** aktiviert ist) verfügt über ein Kontrollkästchen **Nicht erneut fragen**: Wenn Sie dieses aktivieren und auf **Beenden** klicken, wird **Vor dem Beenden fragen** deaktiviert, und die Einstellungen können es wieder aktivieren. Kein anderes Pop-up-Fenster verfügt über ein solches Kontrollkästchen; der Gefahrenbereich und alles, was Dateien verschiebt oder löscht, fragen jedes Mal.

## Selbst nachprüfen

- **The code:** alles, was die App ausführt, befindet sich in diesem Repository (`desktop/` und `web/` für Windows und Linux, `android/` für Android).
- **Built by GitHub:** jede Version wird von GitHub Actions aus diesem Code ([`.github/workflows/build.yml`](.github/workflows/build.yml)) auf den eigenen Maschinen von GitHub erstellt; nichts wird manuell hochgeladen. Jede Version nennt den Commit und verlinkt zum genauen Build.
- **Signed attestations:** GitHub signiert einen Nachweis, welche Build-Version welche Datei erstellt hat. Mit der [GitHub CLI](https://cli.github.com):

  ```
  gh attestation verify aGoldenNoise.exe -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.apk -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.AppImage -R SirGoldenTaco/agoldennoise-public
  ```

- **SHA-256 und VirusTotal:** Bei jeder Veröffentlichung werden die SHA-256-Werte jeder Datei aufgelistet und Links zu den VirusTotal-Scans bereitgestellt (ca. 70 Antiviren-Engines).
- **Kein Log-Server:** Die App hat keine Adresse, an die Protokolle oder Berichte gesendet werden.
- **Der Android-Signierschlüssel** gehört ausschließlich den öffentlichen aGolden-Editionen; sein Zertifikat nennt keine Person (`CN=aGolden public edition`).
- **Selbst erstellen:** Forken Sie das Repository und führen Sie den Workflow *Apps erstellen* aus oder auf Ihrem PC:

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

> ⚠️ **Setze die App zurück** und **Deinstallieren** lassen sich nicht rückgängig machen: Sie löschen Ihren Verlauf, Ihre Favoriten, Ihre gespeicherten Sprecher, Ihren Claude-Schlüssel und dessen Einstellungen. **Gespeicherte Dateien bleiben** erhalten, es sei denn, Sie aktivieren das Kontrollkästchen unten.

**In der App:** Einstellungen → **Gefahrenzone** (dunkelrot, zusammengeklappt, bis Sie sie öffnen). Drücken Sie dreimal auf eine Schaltfläche, dann fragt die App noch einmal nach und zeigt genau, was gelöscht und was erhalten bleibt; nichts passiert, bis Sie Ja sagen.

- **Setze die App zurück** leert ihren `Settings`-Ordner und öffnet ihn erneut.
- **Deinstallieren** entfernt ihre `Settings`- und `bin`-Ordner, ihre Verknüpfungen und beim Start von Windows (Linux: bei der Anmeldung), dann wird Ihnen
  angezeigt, wo sich die .exe befindet (sie wird ebenfalls gelöscht, wenn sie sich im Ordner der App befindet; andernfalls löschen Sie sie selbst).
  **Von Ihnen erstellte Noise-Dateien bleiben** erhalten, es sei denn, Sie aktivieren **Auch meine gespeicherten Dateien löschen (N Dateien, X MB)** (standardmäßig deaktiviert). Ein Ordner, den Sie selbst ausgewählt haben, bleibt immer erhalten. Der Ordner der App wird nur gelöscht, wenn sich nichts mehr darin befindet.

**Manuell:**

**Windows:** Schließen Sie sie (auch aus dem Infobereich) und löschen Sie `aGoldenNoise.exe` dort, wo Sie sie gespeichert haben, dann `C:\Users\<you>\aGolden\aGoldenNoise`
(ihr `Files`-Ordner enthält, was Sie gespeichert haben: behalten Sie ihn, wenn Sie ihn möchten). Wenn Sie *Start mit Windows* aktiviert haben, deaktivieren Sie es zuerst.

**Linux:** Schließen Sie sie (auch aus dem Infobereich) und löschen Sie `aGoldenNoise.AppImage`, dann `~/aGolden/aGoldenNoise`. Wenn Sie *Beim Anmelden starten* aktiviert haben,
deaktivieren Sie es zuerst (oder löschen Sie die Datei in `~/.config/autostart`). Ein Schlüssel, der in Ihrem System-Schlüsselbund gespeichert ist, bleibt dort, bis Sie
ihn mit der Schlüsselbund-App Ihres Desktops entfernen.

**Android:** Einstellungen → Gefahrenzone → **Deinstallieren** (mit demselben Kontrollkästchen: wenn aktiviert, werden Ihre gespeicherten Dateien in
`Documents/aGoldenApps/aGoldenNoise` sofort gelöscht, auch wenn Sie dann die Deinstallation durch Android abbrechen), oder deinstallieren Sie sie
wie jede andere App (langes Drücken auf das Symbol → Deinstallieren): ihre Einstellungen und Schlüssel gehen dabei verloren; Dateien, die Sie in
`Documents/aGoldenApps/aGoldenNoise` gespeichert haben, bleiben erhalten.

## Notes

- Windows 10 / 11 (64-Bit), Linux (64-Bit) und Android 8 oder neuer.
- Lange WAV-Dateien sind sehr groß (Hunderte von MB pro Stunde); MP3 ist viel kleiner.
- Die MP3-Kodierung verwendet lamejs (LGPL, siehe `web/lamejs-LICENSE.txt`).
- Ein Hobbyprojekt, wie es ist, ohne Garantie.
- Einen Fehler gefunden? [Eröffne ein Issue](../../issues/new/choose) (halte persönliche Daten davon fern). Ein Sicherheitsproblem? Siehe [SECURITY.md](.github/SECURITY.md).

## Was sich geändert hat

Sieh dir [CHANGELOG.md](CHANGELOG.md) an. Jede Version listet auch die geänderten Dateien seit der vorherigen Version auf, mit einem Link zum zeilenweisen Vergleich.

## Licence

[MIT](LICENSE).

## About

Erstellt eine lange, durchgängige Datei mit braunem, rosa oder weißem Rauschen ohne Lücke oder Knacken, für Windows, Linux und Android. Keine Kontoerstellung, keine Nachverfolgung.
