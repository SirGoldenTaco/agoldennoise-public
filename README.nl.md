<!-- source-sha256: 8e72b625225a69d7c84dff6c1a2e6ad39999486294487f0c194f7aab0e85243c -->
> Deze pagina is automatisch vertaald en kan fouten bevatten. De Engelse pagina is de referentie: [README.md](README.md).

# aGoldenNoise

Maakt één lang geluidsbestand (bruin, roze, wit en meer) dat naadloos herhaald wordt, zonder pauzes of klikken, op Windows, Linux en Android. Zet het op een USB-stick en laat je speakers het in een lus afspelen.

Gratis en open source. De downloads zijn gebouwd vanuit de code in dit repository door GitHub, en je kunt dat zelf controleren (zie [Checking it yourself](#checking-it-yourself)).

> [!WARNING]
> **Bij verkeerd gebruik kan dit je speakers beschadigen.** Urenlange ruis, vooral bruine ruis met diepe bas, luid volume of een lage cut die lager is dan wat je speakers aankunnen, forceren de woofer en de versterker hard. Ze kunnen oververhit raken, kraken of permanent beschadigd raken. Om veilig te blijven: voeg je speakers toe onder **My speakers** en zet *Keep Randomize and Nudge inside what's safe for the speakers in use* aan (eerst uitgeschakeld), of, zonder speakers toegevoegd, zet *Keep the bass safe when no speakers are added* aan (Instellingen → Speakers, eerst uitgeschakeld), begin met een laag volume en stop als je kraken, rammelen of vervorming hoort (laat ze afkoelen voordat je verder speelt). Speakers die urenlang spelen moeten op een open, luchtige plek staan. Je bent verantwoordelijk voor het volume en de instellingen die je kiest.

## Languages

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 talen: Engels, Frans, Spaans, Duits, Portugees (Brazilië), Italiaans, Nederlands, Pools, Russisch,
Oekraïens, Turks, Japans, Koreaans, Vereenvoudigd Chinees en Traditioneel Chinees. Alle talen behalve Engels zijn vertaald met een lokaal AI-model en vervolgens gecontroleerd: enkele regels kunnen in het Engels blijven staan of wat stijfjes klinken. Correcties zijn welkom (open een issue).

De app opent in de taal van uw apparaat als deze beschikbaar is, anders in het Engels. **Instellingen → Taal** wijzigt dit op elk moment: een menu dat u kunt inklappen, met een zoekvak, waarbij elke taal in zijn eigen naam wordt weergegeven. Alle tekst bevindt zich in de app zelf (`web/lang/`): er wordt niets online vertaald en niets gedownload.

## Speciale dank

- **Leyley** ([@blankedblaze-a11y](https://github.com/blankedblaze-a11y)): menselijk brein, testen & ideeën
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): menselijk brein, testen & ideeën
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): menselijk brein, testen & ideeën
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): menselijk brein, testen & ideeën

## Voorbeeld

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-make-dark.png"><img src="docs/screenshots/noise-make-dark.png" width="420" alt="Geluid maken"></a><br><b>Geluid maken</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-make-light.png"><img src="docs/screenshots/noise-make-light.png" width="420" alt="Licht thema"></a><br><b>Licht thema</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-settings-dark.png"><img src="docs/screenshots/noise-settings-dark.png" width="420" alt="Instellingen"></a><br><b>Instellingen</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-phone-amoled.png"><img src="docs/screenshots/noise-phone-amoled.png" width="220" alt="Op Android (AMOLED)"></a><br><b>Op Android (AMOLED)</b></td></tr>
</table>

<sub>De screenshots zijn de eigen interface van de app, gemaakt met deze code (het kleine *Web* / *Android* label naast de naam geeft de preview-modus aan waarin ze zijn gemaakt).</sub>

## Eerste start

De eerste keer dat je het opent (en één keer na een update), doorloopt een korte **Start setup** elke instelling, één scherm per keer. Er verandert niets tenzij je het verandert; **Sla de start setup over** laat alles zoals het is, en Instellingen → Start setup → **Voer de start setup opnieuw uit** toont het opnieuw. **Vraag voor het afsluiten** (Instellingen, uit) zorgt ervoor dat de X en Afsluiten eerst om bevestiging vragen.

## Wat het doet

- **Seven sounds:** Diep, Bruin, Roze, Grijs, Wit, Blauw en Violet, met een *Kleur* schuifregelaar (dB per octaaf).
- **Texture and shape:** Glad, Plat, Velvet of Knetter met *Dichtheid*; filtersteilheid en karakter.
- **🎲 Randomize, 〰 Nudge, Reset:** en vergrendel elke instelling (rechtsklik / lang indrukken) zodat Randomize deze ongemoeid laat; **▶ Luister** naar een voorbeeld.
- **Sound codes:** elk geluid heeft een code zoals `AGN1-…`: kopieer deze om te bewaren of te delen, plak er een om de instellingen terug te krijgen. Het bestand van een aangepast geluid is vernoemd naar de code.
- **History:** met ★ favorieten.
- **Any length, seamless:** 1, 8, 10, 12 of 24 uur of je eigen lengte, als MP3, MP3 van hoge kwaliteit of WAV.
- **My speakers (optional):** voeg de jouwe handmatig toe of zoek hun specificaties op (met je eigen Claude API key); *Maak het veilig* houdt Randomize en Nudge binnen wat veilig is voor hen.
- **AI stays out of sight until you want it.** Settings → **Show AI features** staat standaard uit: totdat je het inschakelt, verschijnt er nergens AI in de app, staat elke AI-instelling uit en wordt er nooit iets naar een AI gestuurd.
- **Keep the bass safe when no speakers are added (optional, off):** Settings → Speakers. Wanneer het is ingeschakeld en er geen speakers in gebruik zijn, knipt het voorbeeld en het bestand de diepste bas onder 40 Hz af (er staat een regel onder **Create the file**); je Low cut instelling zelf wordt niet gewijzigd. Onder wat speakers kunnen afspelen, maakt de diepste bas geen geluid en beweegt en verwarmt alleen de woofer.
- **Updates:** *Check for updates* (Settings → Updates; Android: naar beneden trekken). *Check for updates when the app opens* is optioneel. *Install right away when I press Check for updates* (Settings → Updates, off) installeert een versie die een controle die je bent gestart vindt.
- **Your look:** Licht, Donker en AMOLED thema's, tekstgrootte, tray-opties en *Start with Windows* (Linux: *Start when I sign in*), allemaal uit. Op Linux heeft het tray-icoon AppIndicator-ondersteuning nodig (op GNOME, een extensie).

**Everything starts off.** Elke schakelaar in Settings staat de eerste keer dat je het opent uit, en de app gaat niet online totdat je op iets drukt. Het thema volgt de licht/donker-instelling van je apparaat totdat je er een kiest.
De speakerlimieten (*Keep Randomize and Nudge inside what's safe for the speakers in use*), *Keep the bass safe when no speakers are added* en elke per-speaker-vergrendeling staan ook uit.

## Downloaden en uitvoeren

### Windows 10 / 11 (64-bit)
1. Download **`aGoldenNoise.exe`** van de [nieuwste release](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest).
2. Voer het uit. Er hoeft niets geïnstalleerd te worden.
3. Het bestand is niet code-ondertekend (dat kost elk jaar geld), dus Windows kan zeggen *"Windows heeft je PC beschermd"*: klik **Meer informatie → Desondanks uitvoeren**. Om er zeker van te zijn dat het bestand daadwerkelijk van deze code is gebouwd, zie [Zelf controleren](#checking-it-yourself).

### Linux (64-bit)
1. Download **`aGoldenNoise.AppImage`** van de [nieuwste versie](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest).
2. Maak het uitvoerbaar: rechtsklik → Eigenschappen → *Sta toe dat het bestand als programma wordt uitgevoerd*, of `chmod +x aGoldenNoise.AppImage`.
3. Open het. Er is niets te installeren, geen beheerdersrechten nodig. Als het niet opent, start het dan vanaf een terminal om te zien waarom; sommige systemen hebben FUSE 2 nodig voor AppImages (Ubuntu 24.04 of nieuwer: `sudo apt install libfuse2t64`).

### Android 8 of nieuwer
1. Download **`aGoldenNoise.apk`** van de [nieuwste release](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest) op je telefoon.
2. Open het en sta je browser toe apps te installeren wanneer Android dit vraagt.
3. Installeer. Updates komen enkel van deze repo.

Of installeer het via [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), dat elke aGolden app installeert en bijwerkt.

De .exe en de AppImage draaien vanaf elke map die je kiest, en je kunt ze op elk moment verplaatsen: de app bewaart alles in
zijn eigen map (zie [Where it keeps things](#where-it-keeps-things)), nooit ernaast.

## Waar het dingen bewaart

- **Windows:** alles wat de app bewaart, staat in één map van je eigen Windows-account, `C:\Users\<you>\aGolden\aGoldenNoise`:
  `Settings` (de instellingen, geschiedenis, favorieten, je speakers, je Claude key als je die toevoegt) en, als de app een helperprogramma nodig heeft, `bin` (gecontroleerd aan de hand van de
  SHA-256 vóór elke start; er wordt niets uitgevoerd vanuit een tijdelijke map). Alleen je account kan het openen, dus elk account
  op een gedeelde pc heeft zijn eigen.
- **Linux:** hetzelfde, in `~/aGolden/aGoldenNoise`.
- **Android:** instellingen en keys blijven binnen de app; een noise-bestand gaat naar waar je het opslaat.
- **Het .exe (of AppImage) kan in elke map staan** en je kunt het op elk moment verplaatsen: er hangt niets af van waar het staat. Het verplaatst zichzelf nooit.
- **Van een eerdere versie:** de instellingen worden hier één keer verplaatst vanuit `%APPDATA%\aGoldenNoise` (Linux `~/.config/aGoldenNoise`);
  de oude map wordt pas verwijderd nadat de kopie is gecontroleerd. Een map met bestanden die een eerdere versie gebruikte en die nog bestanden bevat, blijft gebruikt worden (er wordt niets zelf verplaatst).
- **Keys (je Claude API key) worden versleuteld bewaard:** op Windows met de eigen bescherming van Windows voor je account (DPAPI), op Linux in de
  systeem keyring (zonder keyring: alleen terwijl de app draait, dus je voert het de volgende keer opnieuw in), op Android in de Android Keystore.
  Een key die in een eerdere versie in platte tekst werd bewaard, wordt de eerste keer dat deze wordt gelezen versleuteld.
- **Noise-bestanden** gaan naar waar je ze opslaat (het stelt je Muziekmap voor).

## Waar het op je PC mee in aanraking komt

### Windows
| | |
|---|---|
| **Leest** | Niets buiten de eigen instellingen. |
| **Notities van aGoldenHub** | Terwijl de app draait, zoekt hij ongeveer twee keer per seconde naar twee kleine notitiebestanden in zijn eigen `Settings` map: `quit.txt`, achtergelaten door [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) voordat hij de app bijwerkt, verwijdert of sluit, of door een tweede kopie van deze app wanneer je daar **Geforceerd sluiten** kiest (de geopende kopie sluit dan op de normale manier), en `raise.txt`, achtergelaten door aGoldenHub wanneer je daar op de app klikt terwijl deze al open is (hij komt naar voren). De app verwijdert de notitie en leest er niets van; hij verwijdert ook een achtergebleven bestand bij het opstarten. Er gaat niets online. |
| **Schrijft** | Het geluidsbestand waar je het opslaat (Windows stelt je Muziekmap voor), en `C:\Users\<you>\aGolden\aGoldenNoise\Settings` (instellingen, geschiedenis, favorieten, je speakers, je Claude sleutel als je die toevoegt, versleuteld). |
| **Wijzigingen aan Windows** | Alleen als je *Starten met Windows* inschakelt: één item in de opstartlijst van je gebruiker (Taakbeheer → Opstartapps), verwijderd wanneer je het uitschakelt. |
| **Administratorrechten** | Nooit gevraagd. |

### Linux
| | |
|---|---|
| **Leest** | Niets buiten de eigen instellingen. |
| **Schrijft** | `~/aGolden/aGoldenNoise/Settings` (instellingen, geschiedenis, favorieten, je speakers, je Claude sleutel als je die toevoegt, versleuteld), en het geluidsbestand waar je het opslaat (het stelt je Muziekmap voor). Tijdens een update die je kiest: de nieuwe `.AppImage` wordt naast de huidige gedownload en overschrijft deze. |
| **Wijzigingen aan je systeem** | Alleen als je *Start bij inloggen* inschakelt: één bestand in `~/.config/autostart`, verwijderd wanneer je het uitschakelt. |
| **Administratorrechten** | Nooit gevraagd. |

### Android
| | |
|---|---|
| **Leest** | Niets buiten de eigen instellingen. |
| **Schrijft** | Het ruisbestand waarin je het opslaat, en zijn eigen privéopslag. |
| **Rechten** | Internet (voor updatecontroles en het zoeken naar een luidspreker); installeren van eigen updates (Android vraagt). |

## Wat het via het internet verstuurt

**Op zichzelf:** niets. Het controleert alleen op updates wanneer je op *Controleren op updates* drukt (Windows en Linux) of omlaag trekt (Android), of elke keer dat het opent als je *Controleren op updates bij het openen van de app* inschakelt. Het installeert nooit zelf: je drukt op Bijwerken, tenzij je *Direct installeren wanneer ik op Controleren op updates druk* inschakelt (dan installeert een controle die je start wat het vindt).

- **Op Windows** is de ingebouwde spellingcontrole uitgeschakeld, dus er wordt geen spellingwoordenboek gedownload wanneer de app opent.

Alles anders gebeurt alleen wanneer je de functie gebruikt:

- **Updatecontroles:** `github.com`: waar het adres van de "nieuwste release" van deze repo naar verwijst (dat is de nieuwste versie), en de directe downloadlink van het bestand wanneer je bijwerkt. GitHub rekent geen van beide mee voor de uurgrens; als het ooit "te veel" zegt, laat de app je weten wanneer je het opnieuw kunt proberen.
- **Specificaties opzoeken (optioneel):** het merk/model van de luidspreker dat je hebt ingetypt naar `api.anthropic.com` (met de webzoekopdracht van Claude) en je eigen Claude API-sleutel.

- **De aGoldenHub-kaart en -balk** (Instellingen → aGoldenHub): de kaart toont een van de andere publieke aGolden-apps, met een link naar [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public); **Toon de aGoldenHub-balk onderaan de app** (standaard uitgeschakeld) voegt een balk toe die erdoorheen gaat. Beide zijn gewone links: er wordt niets geladen of verzonden totdat je op een klikt.

Dit is de volledige lijst van adressen in de code. Er is geen account, geen advertenties, geen analyses en geen logserver. Een Claude API-sleutel, als je die toevoegt, blijft op je apparaat en gaat alleen naar `api.anthropic.com` (elk antwoord kost een paar cent op je eigen Claude Console-account).

## Pop-ups en opdrachtvensters

Elke vraag en bericht is een eigen pop-up van de app, met een eigen uitstraling. Een opdrachtvenster verschijnt slechts in twee gevallen, en een pop-up in de app kondigt dit eerst aan, met wat het doet: tijdens de installatie van een update (**Update naar v…**, **Geforceerde update**, of **Direct installeren wanneer ik op Controleer op updates druk**: de eigen opdrachtprompt van Windows wacht tot de app sluit, plaatst de nieuwe versie in plaats van de oude .exe, opent de app opnieuw en sluit zichzelf), en voor **App resetten** / **Verwijderen** in de Gevaarzone (het voltooit de taak zodra de app is gesloten).

**Geforceerd sluiten** (aangeboden wanneer je een tweede exemplaar opent terwijl er al één openstaat): als het openstaande exemplaar als administrator wordt uitgevoerd en Windows weigert het te sluiten, geeft een pop-up dit aan en vraagt het eerst. Pas na **Ja** start de app één keer Windows PowerShell zonder venster, om Windows om beheerdersrechten te vragen (Windows toont zijn eigen vraag) en dat exemplaar te sluiten; er wordt niets anders uitgevoerd. **Nee** laat alles zoals het is.

De vraag **Sluiten…?** (weergegeven wanneer **Vraag voor het sluiten** is ingeschakeld) heeft een vakje **Niet nogmaals vragen**: het aanvinken en drukken op **Sluiten** schakelt **Vraag voor het sluiten** uit, en Instellingen schakelt het weer in. Geen andere pop-up heeft zo'n vakje; de Gevaarzone en alles wat bestanden verplaatst of verwijdert vragen elke keer.

## Zelf controleren

- **The code:** alles waar de app op draait staat in deze repo (`desktop/` en `web/` voor Windows en Linux, `android/` voor Android).
- **Gebouwd door GitHub:** elke release wordt gemaakt door GitHub Actions vanuit deze code ([`.github/workflows/build.yml`](.github/workflows/build.yml)), op de eigen machines van GitHub; er wordt niets handmatig geüpload. Elke release noemt de commit en linkt naar de exacte build.
- **Ondertekende verklaringen:** GitHub ondertekent een overzicht van welke build elk bestand heeft gemaakt. Met de [GitHub CLI](https://cli.github.com):

  ```
  gh attestation verify aGoldenNoise.exe -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.apk -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.AppImage -R SirGoldenTaco/agoldennoise-public
  ```

- **SHA-256 en VirusTotal:** bij elke release staat de SHA-256 van elk bestand vermeld en een link naar de VirusTotal scan (ongeveer 70 antivirus engines) (L1).
- **Geen logserver:** de app heeft geen adres waarnaar logs of rapporten worden gestuurd.
- **De Android signing key** behoort uitsluitend tot de aGolden publieke edities; het certificaat vermeldt geen persoon (`CN=aGolden public edition`).
- **Zelf bouwen:** fork de repo en voer de *Build apps* workflow uit, of op uw PC:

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

> ⚠️ **Reset the app** en **Verwijderen** kunnen niet ongedaan gemaakt worden: ze verwijderen je geschiedenis, favorieten, opgeslagen sprekers, je Claude sleutel en de instellingen. **Bestanden die je hebt opgeslagen blijven bestaan** tenzij je de onderstaande vakje aanvinkt.

**Vanuit de app:** Instellingen → **Gevaarlijke zone** (donkerrood, ingeklapt tot je het opent). Druk 3 keer op een knop, dan vraagt de app het nog een keer en laat precies zien wat er gaat en wat er blijft; er gebeurt niets tenzij je Ja zegt.

- **Reset the app** leegt de `Settings` map en opent deze opnieuw.
- **Uninstall** verwijdert de `Settings` en `bin` mappen, de snelkoppelingen en bij het opstarten van Windows (Linux: bij inloggen), en vertelt je
  waar de .exe zich bevindt (die wordt ook verwijderd als hij zich in de map van de app bevindt; anders moet je hem zelf verwijderen).
  **Geluidsbestanden die je hebt gemaakt blijven bestaan**, tenzij je **Ook mijn opgeslagen bestanden verwijderen (N bestanden, X MB)** aanvinkt (standaard niet aangevinkt). Een map die je zelf hebt gekozen blijft altijd bestaan. De map van de app verdwijnt alleen als er niets meer in zit.

**Handmatig:**

**Windows:** Sluit het (ook van het systeemvak) en verwijder `aGoldenNoise.exe` waar je het ook hebt geplaatst, en verwijder vervolgens `C:\Users\<you>\aGolden\aGoldenNoise`
(de `Files` map bevat wat je hebt opgeslagen: bewaar deze als je hem wilt behouden). Als je *Starten met Windows* hebt ingeschakeld, schakel dit dan eerst uit.

**Linux:** Sluit het (ook van het systeemvak) en verwijder `aGoldenNoise.AppImage`, en vervolgens `~/aGolden/aGoldenNoise`. Als je *Starten bij inloggen* hebt ingeschakeld,
schakel dit dan eerst uit (of verwijder het bestand in `~/.config/autostart`). Een sleutel die in je systeem keyring is opgeslagen, blijft daar totdat je hem verwijdert met de keyring-app van je desktopomgeving.

**Android:** Instellingen → Gevaarlijke zone → **Verwijderen** (met hetzelfde vakje: wanneer aangevinkt, worden je opgeslagen bestanden in
`Documents/aGoldenApps/aGoldenNoise` direct verwijderd, zelfs als je vervolgens de eigen verwijderingsprocedure van Android annuleert), of verwijder het zoals elke andere app (houd het pictogram ingedrukt → Verwijderen): de instellingen en sleutels verdwijnen hiermee; bestanden die je hebt opgeslagen in
`Documents/aGoldenApps/aGoldenNoise` blijven bestaan.

## Notes

- Windows 10 / 11 (64-bits), Linux (64-bits) en Android 8 of nieuwer.
- Lange WAV-bestanden zijn erg groot (honderden MB per uur); MP3 is veel kleiner.
- MP3-codering gebruikt lamejs (LGPL, zie `web/lamejs-LICENSE.txt`).
- Een hobbyproject, aangeboden zoals het is, zonder garantie.
- Een bug gevonden? [Maak een issue aan](../../issues/new/choose) (houd persoonlijke gegevens eruit). Een beveiligingsprobleem? Bekijk [SECURITY.md](.github/SECURITY.md).

## Wat er veranderd is

Bekijk [CHANGELOG.md](CHANGELOG.md). Elke release bevat ook een lijst met de gewijzigde bestanden ten opzichte van de vorige versie, met een link naar de regel-voor-regel vergelijking.

## Licence

[MIT-licentie](LICENSE).

## About

Maakt één lang bestand met bruin, roze of wit geluid dat lusvormig afspeelt zonder onderbreking of klik, op Windows, Linux en Android. Geen account, geen tracking.
