<!-- source-sha256: 8b0943316bad643dda2b970feefcc512bb8f321c770c57b36afab0e6e2681878 -->
> Deze pagina is automatisch vertaald en kan fouten bevatten. De Engelse pagina is de referentie: [README.md](README.md).

<p align="center"><img src="docs/screenshots/banner.png" alt="aGoldenNoise" width="100%"></p>

# aGoldenNoise

Maakt één lang geluidsbestand (bruin, roze, wit en meer) dat naadloos en zonder klikken in een lus speelt, op Windows, Linux en Android. Zet het op een USB-stick en laat je speakers het op herhaling afspelen.

Gratis en open source. De downloads worden gebouwd vanuit de code in deze repository door GitHub, en je kunt dat zelf controleren (zie [Zelf controleren](#checking-it-yourself)).

> [!WARNING]
> **Onjuist gebruikt, kan dit je speakers beschadigen.** Uren aan geluid, vooral bruin geluid met diepe bas, luid volume of een lage cutoff die lager is ingesteld dan wat je speakers kunnen afspelen, belast de woofer en de versterker zwaar. Ze kunnen oververhitten, ruisen of permanent beschadigd raken. Om veilig te blijven: voeg je speakers toe onder **Mijn speakers** en schakel *Houd Randomize en Nudge binnen wat veilig is voor de gebruikte speakers* in (standaard uit), of, zonder toegevoegde speakers, schakel *Houd de bas veilig wanneer er geen speakers zijn toegevoegd* in (Instellingen → Luidsprekers, standaard uit), begin met een laag volume en stop als je ruisen, trillen of vervorming hoort (laat ze afkoelen voordat je opnieuw speelt). Speakers die urenlang aan blijven, moeten in een open, luchtige plek staan. Je bent verantwoordelijk voor het volume en de instellingen die je kiest.

## Talen

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 talen: English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 and 繁體中文. Alle talen behalve English zijn vertaald met een lokaal AI-model en
daarna gecontroleerd: enkele regels kunnen in English blijven of iets stug overkomen. Correcties zijn welkom (open een issue).

De app opent in de taal van je apparaat als die beschikbaar is, anders in het Engels. **Instellingen → Taal** wijzigt dit op elk moment: een menu dat je kunt vouwen, met een zoekvak, waarbij elke taal in zijn eigen naam wordt geschreven. Alle tekst zit in de app zelf (`web/lang/`): er wordt niets online vertaald en er wordt niets gedownload.

## Speciale dank

- **Leyley** ([@ThatGirlLeyley](https://github.com/ThatGirlLeyley)): menselijk brein, testen & ideeën
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): menselijk brein, testen & ideeën
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): menselijk brein, testen & ideeën
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): menselijk brein, testen & ideeën

## Voorbeeld

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-make-dark.png"><img src="docs/screenshots/noise-make-dark.png" width="420" alt="Een geluid maken"></a><br><b>Een geluid maken</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-make-light.png"><img src="docs/screenshots/noise-make-light.png" width="420" alt="Licht thema"></a><br><b>Licht thema</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-settings-dark.png"><img src="docs/screenshots/noise-settings-dark.png" width="420" alt="Instellingen"></a><br><b>Instellingen</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-phone-amoled.png"><img src="docs/screenshots/noise-phone-amoled.png" width="220" alt="Op Android (AMOLED)"></a><br><b>Op Android (AMOLED)</b></td></tr>
</table>

<sub>De schermafbeeldingen zijn de eigen interface van de app, gemaakt met deze code (het kleine *Web* / *Android*-label naast de naam is de voorschouwmodus waarin ze zijn gemaakt).</sub>

## Eerste start

De eerste keer dat je het opent (en een keer na een update), loopt een korte **Startopstelling** door alle instellingen, scherm voor scherm. Er verandert niets tenzij jij iets verandert; **Startopstelling overslaan** laat alles zoals het is, en Instellingen → Startopstelling → **Startopstelling opnieuw uitvoeren** toont het opnieuw. **Vragen bij afsluiten** (Instellingen, uit) zorgt ervoor dat het X-icoon en Afsluiten eerst vragen.

## Wat het doet

- **Zeven geluiden:** Diep, Bruin, Roze, Grijs, Wit, Blauw en Violet, met een *Kleur*-schuifregelaar (dB per octaaf).
- **Textuur en vorm:** Glad, Plat, Velvet of Gekraak met *Dichtheid*; filtersteilheid en karakter.
- **🎲 Randomize, 〰 Nudge, Terugzetten:** en vergrendel elke instelling (rechtermuisknop / lang indrukken) zodat Randomize deze niet aanpast; **▶ Luister** naar een voorbeeld.
- **Geluidscodes:** elk geluid heeft een code zoals `AGN1-…`: kopieer deze om het te bewaren of te delen, plak er een om de instellingen terug te krijgen. Het bestand van een aangepast geluid is vernoemd naar de code.
- **Geschiedenis:** met ★ favorieten.
- **▶ Speel het af vanuit de app:** het tabblad Play speelt het huidige geluid af zonder bestand en blijft afspelen in het systeemvak: volume, ⛶ Volledig scherm en een slaptimer die uitfaded. **Speel op een schema, elke dag** (Uit): van één tijdstip naar een ander; de app moet draaien (het systeemvak telt), er is niets in Windows geïnstalleerd om deze te activeren. **Afkoelnotitie** (Uit): na 3 tot 5 uur zonder pauze suggereert het een pauze van 15 minuten, en stopt het geluid nooit zelfstandig.
- **Meng een tweede geluid** met het niveau, en **🔁 Hoor de naad van de lus** (de laatste 3 seconden direct in de eerste 3) voordat je een bestand maakt.
- **💾 Opslaan op USB:** kies je USB-stick één keer; daarna gaat het bestand direct daarop, zonder bestandskiezer (de app geeft dit aan als deze niet is aangesloten).
- **Elke lengte, naadloos:** 1, 8, 10, 12 of 24 uur of je eigen lengte, als MP3, hoogwaardige MP3 of WAV.
- **Mijn speakers (optioneel):** voeg de jouwe handmatig toe of zoek de specificaties op (✨ Specificaties opzoeken: een AI die het web kan doorzoeken, Claude met je eigen sleutel); *Maak het veilig* houdt Randomize en Nudge binnen wat veilig is voor hen.
- **✨ AI (optioneel, Uit: Instellingen → AI/Internet start op Uit).** ✨ Specificaties opzoeken vereist een die het web kan doorzoeken (Claude). Wie antwoordt is aan jou: **Claude** (je eigen sleutel, `api.anthropic.com`), **OpenRouter** (je eigen sleutel, `openrouter.ai`; gratis modellen worden uitgevoerd door providers die wat je verstuurt mogelijk bewaren, en de kaart zegt dit) of **Andere dienst** (elk OpenAI-compatibel adres en sleutel dat je intypt) of **Op deze PC** (Ollama op `127.0.0.1:11434`: niets verlaat je computer). Elke kaart zegt waar het naartoe gaat en wat er wordt verzonden.
- **AI blijft onzichtbaar totdat je het wilt.** Instellingen → **AI-functies tonen** start op Uit: totdat je het aanzet, wordt er nergens in de app iets over AI getoond, is elke AI-instelling uit, en wordt er nooit iets naar een AI verzonden.
- **Houd de bas veilig als er geen luidsprekers zijn toegevoegd (optioneel, Uit):** Instellingen → Luidsprekers. Als dit aan staat en er geen luidsprekers in gebruik zijn, snijden het voorbeeld en het bestand de diepste bas onder de 40 Hz (een regel onder **Maak het bestand** zegt dit); je eigen instelling voor Lage afsnijding wordt niet gewijzigd. Onder wat luidsprekers kunnen afspelen, maakt de diepste bas geen geluid en beweegt en verhit alleen de woofer.
- **Back-up (optioneel, Uit):** kopieën van de instellingen van deze app op de locaties die je kiest: een map (mappen van OneDrive, Google Drive en Dropbox werken ook), een USB-stick, of WebDAV / Nextcloud (een adres dat je intypt). Je sleutels komen in een kopie alleen als je deze vergrendelt met een wachtwoord (AES-256-GCM).
- **Instellingen → Logs:** de app bewaart een korte lijst met zijn eigen fouten alleen op deze computer (`Settings\logs\errors.txt`, maximaal 512 KB); er wordt niets verzonden. **Exporteer mijn logs** bewaart een kopie met je gebruikersnaam, de naam van deze computer, je thuismap, e-mail en internetadressen en sleutels eruit gehaald, en toont deze voordat je het opslaat.
- **Updates:** *Controleer op updates* (Instellingen → Updates; Android: omlaag vegen). *Controleer op updates bij het openen van de app* is optioneel. *Installeer direct als ik op Controleer op updates druk* (Instellingen → Updates, Uit) installeert een versie die een controle die je hebt gestart vindt.
- **Je uiterlijk:** Lichte, Donkere en AMOLED-thema's, tekstgrootte, beweging, systeemvakopties en *Start met Windows* (Linux: *Start wanneer ik inlog*), allemaal uit. Op Linux heeft het icoon in het systeemvak AppIndicator-ondersteuning nodig (op GNOME, een extensie).

**Alles staat standaard uit.** Elke schakelaar in Instellingen staat de eerste keer dat je de app opent uit, en de app gaat niet online totdat je iets aanraakt. Het thema volgt de lichte / donkere instelling van je apparaat totdat je er een kiest.
De luidsprekerbeperkingen (*Houd Randomize en Nudge binnen wat veilig is voor de gebruikte luidsprekers*), *Houd de bas veilig als er geen luidsprekers zijn toegevoegd* en elke vergrendeling per luidspreker staan ook standaard uit.

## Downloaden en uitvoeren

### Windows 10 / 11 (64-bit)
1. Download **`aGoldenNoise.exe`** van de [nieuwste release](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest).
2. Voer het uit. Er hoeft niets geïnstalleerd te worden.
3. Het bestand is niet code-ondertekend (dat kost elk jaar geld), dus Windows kan *"Windows heeft je pc beschermd"* tonen: klik op **Meer info → Alsnog uitvoeren**. Om zeker te zijn dat het bestand echt is gebouwd uit deze code, zie [Zelf controleren](#checking-it-yourself).

### Linux (64-bit)
1. Download **`aGoldenNoise.AppImage`** van de [nieuwste release](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest).
2. Maak het uitvoerbaar: rechtermuisknop → Eigenschappen → *Bestand als programma uitvoeren toestaan*, of `chmod +x aGoldenNoise.AppImage`.
3. Open het. Er hoeft niets geïnstalleerd te worden en er zijn geen beheerdersrechten nodig. Als het niet opent, start het dan vanuit een terminal om te zien waarom; sommige systemen hebben FUSE 2 nodig voor AppImages (Ubuntu 24.04 of nieuwer: `sudo apt install libfuse2t64`).

### Android 8 of nieuwer
1. Download **`aGoldenNoise.apk`** van de [nieuwste release](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest) op je telefoon.
2. Open het en geef je browser toestemming om apps te installeren wanneer Android dit vraagt.
3. Installeer. Updates komen uitsluitend uit deze repo.

Of installeer het via [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), die elke aGolden-app installeert en bijwerkt.

De .exe en de AppImage draaien vanuit elke map waarin je ze plaatst, en je kunt ze op elk moment verplaatsen: wat de app bewaart, staat in
zijn eigen map (zie [Waar het dingen bewaart](#where-it-keeps-things)), nooit ernaast.

## Waar het dingen bewaart

- **Windows:** alles wat de app bewaart, staat in één map van je eigen Windows-account, `C:\Users\<you>\aGolden\aGoldenNoise`:
  `Instellingen` (de instellingen, geschiedenis, favorieten, je speakers, je AI-sleutels als je er welke toevoegt, de USB-sleutel waarnaar Save to USB schrijft (`usb.json`), de foutenlijst (`logs`) en back-upkopieën die op deze computer worden bewaard) en, als de app een hulpprogramma nodig heeft, `bin` (gecontroleerd op basis van de SHA-256 vóór elke start; er wordt niets uitgevoerd vanuit een tijdelijke map). Alleen je account kan deze openen, dus elk account op een gedeelde PC heeft de zijne.
- **Linux:** hetzelfde, in `~/aGolden/aGoldenNoise`.
- **Android:** instellingen en sleutels blijven binnen de app; een ruisbestand gaat naar de locatie waar je het opslaat.
- **De .exe (of AppImage) kan in elke map staan** en je kunt hem op elk moment verplaatsen: niets hangt af van de locatie. Hij verplaatst zichzelf nooit.
- **Kom je van een eerdere versie:** de instellingen worden een keer hierheen verplaatst vanuit `%APPDATA%\aGoldenNoise` (Linux `~/.config/aGoldenNoise`);
  de oude map wordt alleen verwijderd nadat de kopie is gecontroleerd. Een bestandenmap die een eerdere versie gebruikte en nog steeds bestanden bevat, blijft in gebruik (niets verplaatst zichzelf).
- **Sleutels (je AI-sleutels) worden versleuteld bewaard:** op Windows met de eigen bescherming van Windows voor je account (DPAPI), op Linux in de systeemkeyring (zonder keyring: alleen terwijl de app draait, dus je voert hem de volgende keer opnieuw in), op Android in de Android Keystore.
  Een sleutel die een eerdere versie in platte tekst bewaarde, wordt versleuteld de eerste keer dat hij wordt gelezen.
- **Ruisbestanden** gaan naar de locatie waar je ze opslaat (de app suggereert je Muziekmap).

## Wat het op je PC raakt

### Windows
| | |
|---|---|
| **Leest** | Niets buiten de eigen instellingen. |
| **Notities van aGoldenHub** | Terwijl de app draait, kijkt het ongeveer twee keer per seconde naar twee kleine notitiebestanden in de eigen `Settings`-map: `quit.txt`, achtergelaten door [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) voordat het de app bijwerkt, deinstalleert of sluit, of door een tweede kopie van deze app wanneer je **Force close** kiest (de open kopie sluit dan op de normale manier), en `raise.txt`, achtergelaten door aGoldenHub wanneer je de app daar klikt terwijl deze al open is (die komt dan naar voren). De app verwijdert de notitie en leest niets uit; het verwijdert ook een achtergebleven notitie bij het opstarten. Er gaat niets online. |
| **Schrijft** | Het geluidsbestand waar je het opslaat (Windows suggereert je Muziekmap), en `C:\Users\<you>\aGolden\aGoldenNoise\Settings` (instellingen, geschiedenis, favorieten, je speakers, je Claude-sleutel als je er een toevoegt, versleuteld). |
| **Item in het menu Start** | Windows krijgt er een voor de app zodra die voor het eerst een melding toont. Bij elke start controleert de app of dit item (en een kopie die aan de taakbalk is vastgemaakt) de `.exe` opent die u bewaart, zodat het pictogram en het item ook na een update blijven werken. Verder wordt niets in het menu Start aangeraakt. |
| **Wijzigingen aan Windows** | Alleen als je *Start with Windows* aanzet: één item in de opstartlijst van je gebruiker (Taakbeheer → Opstarttoepassingen), verwijderd wanneer je het uitzet. |
| **Beheerdersrechten** | Worden nooit gevraagd. |

### Linux
| | |
|---|---|
| **Leest** | Niets buiten de eigen instellingen. |
| **Schrijft** | `~/aGolden/aGoldenNoise/Settings` (instellingen, geschiedenis, favorieten, je speakers, je Claude-sleutel als je er een toevoegt, versleuteld) en het geluidsbestand waar je het opslaat (het suggereert je Muziekmap). Tijdens een door jou gekozen update: het nieuwe `.AppImage` wordt gedownload naast de versie die je draait en daarover hernoemd. |
| **Wijzigingen aan je systeem** | Alleen als je *Start bij aanmelden* inschakelt: één bestand in `~/.config/autostart`, verwijderd als je het uitschakelt. |
| **Beheerdersrechten** | Worden nooit gevraagd. |

### Android
| | |
|---|---|
| **Leest** | Niets buiten de eigen instellingen. |
| **Schrijft** | Het geluidsbestand waar je het opslaat, en de eigen privé-opslag. Alleen met Back-up aan: kopieën van de instellingen in de map die je kiest. |
| **Machtigingen** | Internet (controles op updates en de zoekopdracht voor de speaker); installeren van eigen updates (Android vraagt hierom). |

## Wat het via internet verstuurt

**Op zichzelf:** niets. Het controleert alleen op updates wanneer je *Controleer op updates* (Windows en Linux) of omlaag trekt (Android), of elke keer dat het opent als je *Controleer op updates bij het openen van de app* inschakelt. Het installeert nooit vanzelf: je drukt op Update, tenzij je *Installeer direct wanneer ik Controleer op updates druk* inschakelt (dan installeert een controle die je start wat het vindt).

- **Op Windows** is de ingebouwde spellingscontrole uit, dus er wordt geen spellingswoordenboek gedownload wanneer de app opent.

Alles else gebeurt alleen wanneer je de functie gebruikt:

- **Updatecontroles:** `github.com`: waar het adres van de "nieuwste release" van deze repo naar wijst (dat is de nieuwste versie), en de gewone downloadlink van het bestand wanneer je update. GitHub telt geen van beide mee voor het uurlimiet; als het ooit "te veel" zegt, vertelt de app je het tijdstip om het opnieuw te proberen.
- **Specificaties opzoeken (optioneel):** het door jou getypte luidsprekermerk/model naar `api.anthropic.com` (met de webzoeken van Claude) en je eigen Claude API-sleutel.
- **✨ AI, wanneer je het gebruikt:** wat de ✨-knop zegt dat het verstuurt, gaat naar de AI die je hebt gekozen: `api.anthropic.com` (Claude), `openrouter.ai` (OpenRouter), het adres dat je hebt getypt (Andere dienst), of nergens buiten deze computer (Op deze PC, `127.0.0.1:11434`). **Test** en **Vernieuw** vragen die dienst om de lijst met modellen.
- **Back-up naar WebDAV / Nextcloud (alleen als je die plek toevoegt):** de kopie van de instellingen gaat naar het adres dat je hebt getypt, met de gebruikersnaam en appwachtwoord die je hebt gegeven.

- **De aGoldenHub-kaart en balk** (Instellingen → aGoldenHub): de kaart toont een van de andere openbare aGolden-apps, met een link naar
  [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public); **Toon de aGoldenHub-balk onderaan de app** (standaard uit) voegt een balk toe die door ze heen gaat. Beide zijn
  gewone links: er wordt niets geladen of verzonden totdat je erop klikt.

Dit is de volledige lijst met adressen in de code, met de adressen die je zelf typt. Er is geen account, geen advertenties, geen analyse en geen logserver. Een AI-sleutel, als je er een toevoegt, blijft op je apparaat en gaat alleen naar de dienst waartoe het behoort (een Claude-antwoord kost een paar cent op je eigen Claude Console-account).

## Pop-ups en commando-vensters

Elke vraag en bericht is een eigen pop-up van de app, in zijn eigen stijl. Een commando-venster wordt alleen in twee gevallen getoond, en een in-app pop-up zegt dit eerst, met wat het doet: terwijl een update wordt geïnstalleerd (**Update to v…**, **Force update**, of **Install right away when I press Check for updates**: het eigen commando-venster van Windows wacht tot de app is gesloten, plaatst de nieuwe versie ter vervanging van de oude .exe, opent de app opnieuw en sluit zichzelf), en voor **Reset the app** / **Uninstall** in de Danger zone (het voltooit de klus zodra de app is gesloten).

**Force close** (aangeboden als je een tweede kopie opent terwijl er al één open is): als de open kopie als beheerder draait en Windows het sluiten weigert, zegt een pop-up dit en vraagt het eerst. Pas na **Yes** start de app Windows PowerShell één keer, zonder venster, om Windows om beheerdersrechten te vragen (Windows toont zijn eigen vraag) en die kopie te sluiten; er wordt niets anders uitgevoerd. **No** laat alles zoals het is.

De vraag **Quit …?** (getoond wanneer **Ask before quitting** aan staat) heeft een **Don't ask again**-vakje: dit aanvinken en **Quit** indrukken zet **Ask before quitting** uit, en Instellingen zet het weer aan. Geen andere pop-up heeft zo'n vakje; de Danger zone en alles wat bestanden verplaatst of verwijdert, vraagt elke keer.

## Zelf controleren

- **De code:** alles wat de app uitvoert, staat in deze repo (`desktop/` en `web/` voor Windows en Linux, `android/` voor Android).
- **Gemaakt door GitHub:** elke release wordt door GitHub Actions gemaakt uit deze code ([`.github/workflows/build.yml`](.github/workflows/build.yml)), op de eigen machines van GitHub; er wordt niets handmatig geüpload. Elke release noemt de commit en bevat een link naar de exacte build.
- **Ondertekende attestaties:** GitHub ondertekent een record van welke build elk bestand heeft gemaakt. Met de [GitHub CLI](https://cli.github.com):

  ```
  gh attestation verify aGoldenNoise.exe -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.apk -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.AppImage -R SirGoldenTaco/agoldennoise-public
  ```

- **SHA-256 en VirusTotal:** elke release bevat de SHA-256 van elk bestand en een link naar de VirusTotal-scan (ongeveer 70 antivirus-engines).
- **Geen logserver:** de app heeft geen adres waarnaar logs of rapporten worden verzonden.
- **De Android-signeringskey** is uitsluitend voor de aGolden publieke edities; het certificaat noemt geen persoon (`CN=aGolden public edition`).
- **Zelf bouwen:** fork de repo en voer de *Build apps*-workflow uit, of op je PC:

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

## Het verwijderen

> ⚠️ **Terugzetten** en **Uninstall** zijn niet ongedaan te maken: ze verwijderen je geschiedenis, favorieten, opgesproken sprekers, je Claude-sleutel en de bijbehorende instellingen. **Bestanden die je hebt opgeslagen blijven behouden**, tenzij je het vakje hieronder aanvinkt.

**Via de app:** Instellingen → **Danger zone** (donkerrood, ingeklapt totdat je het opent). Druk drie keer op een knop, waarna de app
je nogmaals vraagt en precies toont wat er gaat en wat er blijft; er gebeurt niets tenzij je Ja zegt.

- **Terugzetten** leegt de `Settings`-map en opent deze opnieuw.
- **Uninstall** verwijdert de `Settings`- en `bin`-map, de snelkoppelingen en het opstarten met Windows (Linux: bij inloggen), en vertelt je
  waar de .exe zich bevindt (deze wordt alleen ook verwijderd als deze zich in de map van de app bevindt; anders moet je deze zelf verwijderen).
  **Ruisbestanden die je hebt gemaakt blijven behouden**, tenzij je **Ook mijn opgeslagen bestanden verwijderen (N bestanden, X MB)** aanvinkt (standaard niet aangevinkt). Een map die
  je zelf hebt gekozen, blijft altijd behouden. De map van de app wordt alleen verwijderd als er niets meer in overblijft.

**Handmatig:**

**Windows:** Sluit de app (ook via het systeemvak) en verwijder `aGoldenNoise.exe` waar je deze ook hebt geplaatst, daarna `C:\Users\<you>\aGolden\aGoldenNoise`
(de `Files`-map bevat wat je hebt opgeslagen: behoud deze als je dat wilt). Als je *Start with Windows* hebt ingeschakeld, schakel dit eerst uit.

**Linux:** Sluit de app (ook via het systeemvak) en verwijder `aGoldenNoise.AppImage`, daarna `~/aGolden/aGoldenNoise`. Als je *Start when I sign in* hebt ingeschakeld,
schakel dit eerst uit (of verwijder het bijbehorende bestand in `~/.config/autostart`). Een sleutel die in je systeemkeyring is opgeslagen, blijft daar totdat je deze
verwijdert met de keyring-app van je desktopomgeving.

**Android:** Instellingen → Danger zone → **Uninstall** (met hetzelfde vakje: als dit is aangevinkt, worden je opgeslagen bestanden in
`Documents/aGoldenApps/aGoldenNoise` direct verwijderd, zelfs als je de eigen uninstall van Android daarna annuleert), of verwijder de app
zoals elke andere app (lang op het pictogram drukken → Uninstall): de instellingen en sleutels gaan hiermee weg; bestanden die je hebt opgeslagen in
`Documents/aGoldenApps/aGoldenNoise` blijven behouden.

## Opmerkingen

- Windows 10 / 11 (64-bit), Linux (64-bit) en Android 8 of nieuwer.
- Lange WAV-bestanden zijn zeer groot (honderden MB per uur); MP3 is veel kleiner.
- MP3-codering gebruikt lamejs (LGPL, zie `web/lamejs-LICENSE.txt`).
- Een hobbyproject, verstrekt zoals het is, zonder garantie.
- Een bug gevonden? [Open een issue](../../issues/new/choose) (houd persoonlijke gegevens eruit). Een beveiligingsprobleem? Zie [SECURITY.md](.github/SECURITY.md). In de app: **Instellingen → Idee voorstellen of bug melden** (opent deze pagina; de app zelf verstuurt niets).

## Wat is er veranderd

Zie [CHANGELOG.md](CHANGELOG.md). Elke release bevat ook een lijst met de bestanden die sinds de vorige release zijn gewijzigd, met een link naar de regelsgewijze vergelijking.

## Licentie

[MIT](LICENSE).

## Over

Maakt één lang bruin, roze of wit ruisbestand dat naadloos en zonder klikken in een lus speelt, op Windows, Linux en Android. Geen account, geen tracking.
