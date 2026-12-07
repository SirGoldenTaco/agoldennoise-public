<!-- source-sha256: 8e72b625225a69d7c84dff6c1a2e6ad39999486294487f0c194f7aab0e85243c -->
> Questa pagina è stata tradotta automaticamente e può contenere errori. La pagina in inglese è il riferimento: [README.md](README.md).

# aGoldenNoise

Crea un lungo file audio di rumore (marrone, rosa, bianco e altro) che si ripete senza interruzioni o click, su Windows, Linux e Android. Mettilo su una chiavetta USB e lascia che i tuoi altoparlanti lo riproducano in loop.

Gratuito e open source. I download sono creati a partire dal codice in questo repository da GitHub, e puoi verificarlo tu stesso (vedi [Verificalo tu stesso](#checking-it-yourself)).

> [!WARNING]
> **Utilizzato in modo errato, questo può danneggiare i tuoi altoparlanti.** Ore di rumore, specialmente rumore marrone con bassi profondi, volume alto o un filtro passa-alto impostato al di sotto delle capacità dei tuoi altoparlanti, possono sollecitare fortemente il woofer e l'amplificatore. Questi possono surriscaldarsi, crepitare o danneggiarsi irreparabilmente. Per rimanere al sicuro: aggiungi i tuoi altoparlanti sotto **I miei altoparlanti** e attiva *Mantieni la casualizzazione e la variazione entro i limiti di sicurezza per gli altoparlanti in uso* (inizialmente disattivato), oppure, senza altoparlanti aggiunti, attiva *Mantieni i bassi sicuri quando non sono aggiunti altoparlanti* (Impostazioni → Altoparlanti, inizialmente disattivato), inizia con un volume basso e interrompi se senti crepitii, ronzii o distorsioni (lasciali raffreddare prima di riprodurre di nuovo). Gli altoparlanti lasciati in riproduzione per ore dovrebbero essere in un luogo aperto e ventilato. Sei responsabile del volume e delle impostazioni che scegli.

## Languages

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 lingue: English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 e 繁體中文. Tutte tranne l'inglese sono state tradotte con un modello AI locale e poi
verificate: alcune righe potrebbero rimanere in inglese o suonare un po' rigide. Benvenuti i suggerimenti (apri una segnalazione).

L'app si apre nella lingua del tuo dispositivo se disponibile, altrimenti in inglese. **Impostazioni → Lingua** la modifica in
qualsiasi momento: un menu che puoi comprimere, con una casella di ricerca, ogni lingua scritta nel suo nome. Ogni testo è all'interno dell'app stessa (`web/lang/`): nulla viene tradotto online e nulla viene scaricato.

## Ringraziamenti speciali

- **Leyley** ([@blankedblaze-a11y](https://github.com/blankedblaze-a11y)): cervello umano, test e idee
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): cervello umano, test e idee
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): cervello umano, test e idee
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): cervello umano, test e idee

## Anteprima

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-make-dark.png"><img src="docs/screenshots/noise-make-dark.png" width="420" alt="Crea un suono"></a><br><b>Crea un suono</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-make-light.png"><img src="docs/screenshots/noise-make-light.png" width="420" alt="Tema chiaro"></a><br><b>Tema chiaro</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-settings-dark.png"><img src="docs/screenshots/noise-settings-dark.png" width="420" alt="Impostazioni"></a><br><b>Impostazioni</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-phone-amoled.png"><img src="docs/screenshots/noise-phone-amoled.png" width="220" alt="Su Android (AMOLED)"></a><br><b>Su Android (AMOLED)</b></td></tr>
</table>

<sub>Gli screenshot rappresentano l'interfaccia dell'app creata con questo codice (la piccola etichetta *Web* / *Android* accanto al suo nome indica la modalità di anteprima in cui sono stati scattati).</sub>

## Primo avvio

La prima volta che lo apri (e una volta dopo un aggiornamento), una breve **Configurazione iniziale** ti guida attraverso ogni impostazione, una schermata alla volta. Nulla cambia a meno che tu non lo modifichi; **Salta la configurazione iniziale** lascia tutto invariato e Impostazioni → Configurazione iniziale → **Esegui nuovamente la configurazione iniziale** la mostra di nuovo. **Chiedi prima di uscire** (Impostazioni, disattivato) fa sì che la X e Uscita chiedano conferma prima di chiudere.

## Cosa fa

- **Seven sounds:** Deep, Brown, Pink, Grey, White, Blue e Violet, con uno slider *Colour* (dB per ottava).
- **Texture and shape:** Smooth, Flat, Velvet o Crackle con *Density*; inclinazione e carattere del filtro.
- **🎲 Randomize, 〰 Nudge, Reset:** e blocca qualsiasi impostazione (clic destro / pressione prolungata) in modo che Randomize la lasci inalterata; **▶ Listen** per un'anteprima.
- **Sound codes:** ogni suono ha un codice come `AGN1-…`: copialo per conservarlo o condividerlo, incollane uno per ripristinare le sue impostazioni. Il file di un suono personalizzato è nominato in base al suo codice.
- **History:** con ★ preferiti.
- **Any length, seamless:** 1, 8, 10, 12 o 24 ore o la tua durata personalizzata, come MP3, MP3 di alta qualità o WAV.
- **My speakers (optional):** aggiungili manualmente o cerca le loro specifiche (con la tua chiave API Claude); *Make it safe* mantiene Randomize e Nudge all'interno dei limiti di sicurezza per loro.
- **AI stays out of sight until you want it.** Settings → **Show AI features** inizia disattivato: finché non lo attivi, nulla relativo all'AI viene visualizzato in nessuna parte dell'app, ogni impostazione AI è disattivata e nulla viene mai inviato a un'AI.
- **Keep the bass safe when no speakers are added (optional, off):** Settings → Speakers. Quando è attivo e non sono in uso altoparlanti, l'anteprima e il file tagliano i bassi più profondi al di sotto dei 40 Hz (una riga sotto **Create the file** lo indica); la tua impostazione Low cut non viene modificata. Al di sotto di ciò che gli altoparlanti possono riprodurre, i bassi più profondi non producono suono e muovono e riscaldano solo il woofer.
- **Updates:** *Check for updates* (Settings → Updates; Android: scorri verso il basso). *Check for updates when the app opens* è opzionale. *Install right away when I press Check for updates* (Settings → Updates, off) installa una versione che un controllo avviato trova.
- **Your look:** Light, Dark e AMOLED themes, dimensione del testo, opzioni della tray e *Start with Windows* (Linux: *Start when I sign in*), tutti disattivati. Su Linux l'icona della tray richiede il supporto AppIndicator (su GNOME, un'estensione).

**Everything starts off.** Ogni interruttore in Settings è disattivato la prima volta che lo apri, e l'app non si connette online finché non premi qualcosa. Il tema segue l'impostazione chiara/scura del tuo dispositivo finché non ne scegli uno.
I limiti degli altoparlanti (*Keep Randomize and Nudge inside what's safe for the speakers in use*), *Keep the bass safe when no speakers are added* e ogni blocco per altoparlante iniziano anch'essi disattivati.

## Scarica ed esegui

### Windows 10 / 11 (64-bit)
1. Scarica **`aGoldenNoise.exe`** dall'[ultima versione](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest).
2. Esegui il file. Non è necessario installare nulla.
3. Il file non è firmato digitalmente (questo ha un costo annuale), quindi Windows potrebbe mostrare *"Windows ha protetto il tuo PC"*: clicca **Maggiori informazioni → Esegui comunque**. Per assicurarti che il file sia effettivamente compilato da questo codice, consulta [Verificalo tu stesso](#checking-it-yourself).

### Linux (64-bit)
1. Scarica **`aGoldenNoise.AppImage`** dal [rilascio più recente](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest).
2. Rendilo eseguibile: clic destro → Proprietà → *Consenti l'esecuzione del file come programma*, oppure `chmod +x aGoldenNoise.AppImage`.
3. Aprilo. Non c'è nulla da installare, non sono necessari diritti di amministratore. Se non si apre, avvialo da un terminale per capire perché; alcuni sistemi necessitano di FUSE 2 per le AppImage (Ubuntu 24.04 o successivo: `sudo apt install libfuse2t64`).

### Android 8 o versioni successive
1. Scarica **`aGoldenNoise.apk`** dall'[ultima versione](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest) sul tuo telefono.
2. Aprilo e consenti al tuo browser di installare app quando Android lo richiede.
3. Installa. Gli aggiornamenti provengono solo da questo repository.

Oppure installalo da [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), che installa e aggiorna ogni app aGolden.

Il file .exe e l'AppImage vengono eseguiti da qualsiasi cartella in cui li metti e puoi spostarli in qualsiasi momento: ciò che l'app conserva è nella
sua cartella (vedi [Dove salva i dati](#where-it-keeps-things)), mai accanto ad essa.

## Dove salva i dati

- **Windows:** tutto ciò che l'app salva si trova in una cartella del tuo account Windows, `C:\Users\<you>\aGolden\aGoldenNoise`:
  `Settings` (le sue impostazioni, cronologia, preferiti, i tuoi altoparlanti, la tua chiave Claude se ne aggiungi una) e, se l'app necessita di un programma di supporto, `bin` (verificato con il suo
  SHA-256 prima di ogni avvio; nulla viene eseguito da una cartella temporanea). Solo il tuo account può aprirla, quindi ogni account
  su un PC condiviso ha la propria.
- **Linux:** lo stesso, in `~/aGolden/aGoldenNoise`.
- **Android:** impostazioni e chiavi rimangono all'interno dell'app; un file audio viene salvato dove lo salvi tu.
- **L' .exe (o AppImage) può essere posizionato in qualsiasi cartella** e puoi spostarlo in qualsiasi momento: nulla dipende da dove si trova. Non si sposta
  mai da solo.
- **Provenendo da una versione precedente:** le sue impostazioni vengono spostate qui una volta da `%APPDATA%\aGoldenNoise` (Linux `~/.config/aGoldenNoise`);
  la vecchia cartella viene rimossa solo dopo che la copia è stata verificata. Una cartella di file che una versione precedente utilizzava e che contiene ancora
  file continua a essere utilizzata (nulla si sposta da solo).
- **Le chiavi (la tua chiave API Claude) sono conservate in forma crittografata:** su Windows con la protezione nativa di Windows per il tuo account (DPAPI), su Linux nel
  portachiavi di sistema (senza portachiavi: solo durante l'esecuzione dell'app, quindi dovrai reinserirla la prossima volta), su Android in Android Keystore.
  Una chiave di una versione precedente conservata in testo semplice viene crittografata la prima volta che viene letta.
- **I file audio** vengono salvati dove li salvi tu (suggerisce la cartella Musica).

## Cosa tocca sul tuo PC

### Windows
| | |
|---|---|
| **Letture** | Nulla al di fuori delle proprie impostazioni. |
| **Note da aGoldenHub** | Mentre l'app è in esecuzione, cerca circa due volte al secondo due piccoli file di notifica nella propria cartella `Settings`: `quit.txt`, lasciato da [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) prima di aggiornare, disinstallare o chiudere l'app, oppure da una seconda copia di questa app quando scegli **Forza chiusura** (la copia aperta si chiude quindi normalmente), e `raise.txt`, lasciato da aGoldenHub quando fai clic sull'app lì mentre è già aperta (si porta in primo piano). L'app elimina la nota e non legge nulla da essa; elimina anche un residuo all'avvio. Nulla viene inviato online. |
| **Scritture** | Il file di rumore dove lo salvi (Windows suggerisce la cartella Musica), e `C:\Users\<you>\aGolden\aGoldenNoise\Settings` (impostazioni, cronologia, preferiti, i tuoi altoparlanti, la tua chiave Claude se ne aggiungi una, criptati). |
| **Modifiche a Windows** | Solo se attivi *Avvia con Windows*: una voce nella lista di avvio del tuo utente (Task Manager → App di avvio), rimossa quando lo disattivi. |
| **Diritti di amministratore** | Non richiesti mai. |

### Linux
| | |
|---|---|
| **Reads** | Nulla al di fuori delle sue impostazioni. |
| **Writes** | `~/aGolden/aGoldenNoise/Settings` (impostazioni, cronologia, preferiti, i tuoi altoparlanti, la tua chiave Claude se la aggiungi, criptato), e il file di rumore dove lo salvi (suggerisce la cartella Musica). Durante un aggiornamento che hai scelto: la nuova `.AppImage` viene scaricata accanto a quella in esecuzione e la sovrascrive. |
| **Changes to your system** | Solo se attivi *Avvia all'accesso*: un file in `~/.config/autostart`, rimosso quando lo disattivi. |
| **Administrator rights** | Non richiesti mai. |

### Android
| | |
|---|---|
| **Legge** | Nulla al di fuori delle sue impostazioni. |
| **Scrive** | Il file di rumore dove lo salvi, e il suo spazio di archiviazione privato. |
| **Permessi** | Internet (controlli aggiornamenti e ricerca altoparlante); installa i propri aggiornamenti (Android lo chiede). |

## Cosa invia su internet

**Di per sé:** nulla. Controlla gli aggiornamenti solo quando premi *Verifica aggiornamenti* (Windows e Linux) o effettui un pull-down (Android), oppure ogni volta che si apre se attivi *Verifica aggiornamenti all'apertura dell'app*. Non si installa mai da solo: premi Aggiorna, a meno che tu non attivi *Installa subito quando premo Verifica aggiornamenti* (in tal caso, un controllo che avvii installa ciò che trova).

- **Su Windows,** il correttore ortografico integrato è disattivato, quindi nessun dizionario ortografico viene scaricato all'apertura dell'app.

Tutto il resto accade solo quando utilizzi la funzione:

- **Controlli aggiornamenti:** `github.com`: dove punta l'indirizzo "release più recente" di questo repository (cioè l'ultima versione) e il link di download diretto del file quando aggiorni. GitHub non conta nessuno dei due ai fini del limite orario; se dovesse mai indicare "troppe richieste", l'app ti comunica quando riprovare.
- **Ricerca specifiche (opzionale):** la marca / il modello dell'altoparlante che hai digitato su `api.anthropic.com` (con la ricerca web di Claude) e la tua chiave API Claude.

- **La card e la barra aGoldenHub** (Impostazioni → aGoldenHub): la card mostra una delle altre app aGolden pubbliche, con un link a [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public); **Mostra la barra aGoldenHub nella parte inferiore dell'app** (disattivata inizialmente) aggiunge una barra che le attraversa. Entrambi sono link semplici: nulla viene caricato o inviato finché non ne clicchi uno.

Questa è la lista completa degli indirizzi nel codice. Non c'è account, pubblicità, analisi o server di log. Una chiave API Claude, se la aggiungi, rimane sul tuo dispositivo e va solo a `api.anthropic.com` (ogni risposta costa pochi centesimi sul tuo account Claude Console).

## Pop-up e finestre di comando

Ogni domanda e messaggio è una pop-up propria dell'app, con il suo aspetto personalizzato. Una finestra di comando appare solo in due casi, e una pop-up interna lo comunica prima, spiegando cosa fa: durante l'installazione di un aggiornamento (**Aggiorna a v…**, **Forza aggiornamento**, o **Installa subito quando premo Controlla aggiornamenti**: il prompt dei comandi di Windows attende la chiusura dell'app, sostituisce il vecchio file .exe con la nuova versione, riapre l'app e si chiude), e per **Ripristina l'app** / **Disinstalla** nella Zona Pericolosa (completa l'operazione una volta che l'app è stata chiusa).

**Chiudi forzatamente** (proposto quando si apre una seconda copia mentre una è già aperta): se la copia aperta è in esecuzione come amministratore e Windows rifiuta di chiuderla, una pop-up lo comunica e chiede conferma. Solo dopo aver selezionato **Sì** l'app avvia Windows PowerShell una sola volta, senza finestra, per chiedere a Windows i diritti di amministratore (Windows mostra la sua richiesta) e chiudere quella copia; non viene eseguito altro. **No** lascia tutto invariato.

La domanda **Vuoi uscire…?** (visualizzata quando **Chiedi prima di uscire** è attivo) ha una casella **Non chiedere più**: selezionandola e premendo **Esci** disattiva **Chiedi prima di uscire**, e le Impostazioni lo riattivano. Nessun'altra pop-up ha una casella del genere; la Zona Pericolosa e qualsiasi operazione che sposti o elimini file chiedono conferma ogni volta.

## Verificalo tu stesso

- **The code:** tutto il codice su cui si basa l'app è presente in questo repository (`desktop/` e `web/` per Windows e Linux, `android/` per Android).
- **Built by GitHub:** ogni release è creata da GitHub Actions a partire da questo codice ([`.github/workflows/build.yml`](.github/workflows/build.yml)), sulle macchine di GitHub; nulla viene caricato manualmente. Ogni release indica il commit e fornisce un collegamento al build esatto.
- **Signed attestations:** GitHub firma un record di quale build ha generato ogni file. Con il [GitHub CLI](https://cli.github.com):

  ```
  gh attestation verify aGoldenNoise.exe -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.apk -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.AppImage -R SirGoldenTaco/agoldennoise-public
  ```

- **SHA-256 e VirusTotal:** ogni release elenca l'SHA-256 di ogni file e collega la scansione VirusTotal (circa 70 motori antivirus).
- **Nessun server di log:** l'app non ha indirizzi a cui inviare log o report.
- **La chiave di firma Android** appartiene solo alle edizioni pubbliche di aGolden; il suo certificato non riporta il nome di alcuna persona (`CN=aGolden public edition`).
- **Compilalo tu stesso:** esegui il fork del repository ed esegui il workflow *Build apps*, oppure sul tuo PC:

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

> ⚠️ **Reset the app** e **Uninstall** non possono essere annullati: cancellano la cronologia, i preferiti, gli speaker salvati, la tua chiave Claude e le sue impostazioni. **I file che hai salvato rimangono** a meno che tu non spunti la casella qui sotto.

**Dall'app:** Impostazioni → **Zona pericolosa** (rosso scuro, ripiegata finché non la apri). Premi un pulsante 3 volte, poi l'app
ti chiede ancora una volta e mostra esattamente cosa va e cosa rimane; nulla accade finché non dici Sì.

- **Reset the app** svuota la sua cartella `Settings` e la riapre.
- **Uninstall** rimuove le sue cartelle `Settings` e `bin`, le sue scorciatoie e all'avvio con Windows (Linux: all'accesso), poi ti
  indica dove si trova il .exe (viene eliminato solo se si trova all'interno della cartella dell'app; altrimenti eliminalo tu stesso).
  **I file di rumore che hai creato rimangono**, a meno che tu non spunti **Elimina anche i miei file salvati (N file, X MB)** (deselezionata all'inizio). Una cartella che
  hai scelto tu rimane sempre. La cartella dell'app va solo se non è rimasto nulla al suo interno.

**Manualmente:**

**Windows:** Chiudila (anche dalla barra delle applicazioni) ed elimina `aGoldenNoise.exe` ovunque tu l'abbia messo, poi `C:\Users\<you>\aGolden\aGoldenNoise`
(la sua cartella `Files` contiene ciò che hai salvato: conservala se la vuoi). Se hai attivato *Avvia con Windows*, disattivala prima.

**Linux:** Chiudila (anche dalla barra delle applicazioni) ed elimina `aGoldenNoise.AppImage`, poi `~/aGolden/aGoldenNoise`. Se hai attivato *Avvia all'accesso*,
disattivala prima (o elimina il suo file in `~/.config/autostart`). Una chiave conservata nel portachiavi del tuo sistema rimane lì finché non la rimuovi
con l'app portachiavi del tuo desktop.

**Android:** Impostazioni → Zona pericolosa → **Uninstall** (con la stessa casella: quando spuntata, i tuoi file salvati in
`Documents/aGoldenApps/aGoldenNoise` vengono eliminati immediatamente, anche se poi annulli la disinstallazione di Android), oppure disinstallala
come qualsiasi app (tieni premuta l'icona → Disinstalla): le sue impostazioni e le chiavi vengono eliminate insieme ad essa; i file che hai salvato in
`Documents/aGoldenApps/aGoldenNoise` rimangono.

## Notes

- Windows 10 / 11 (64-bit), Linux (64-bit) e Android 8 o versioni successive.
- I file WAV lunghi sono molto grandi (centinaia di MB per ora); MP3 è molto più piccolo.
- La codifica MP3 utilizza lamejs (LGPL, vedi `web/lamejs-LICENSE.txt`).
- Un progetto hobby, fornito così com'è, senza garanzia.
- Trovato un bug? [Apri una segnalazione](../../issues/new/choose) (evita di includere dettagli personali). Un problema di sicurezza? Vedi [SECURITY.md](.github/SECURITY.md).

## Cosa è cambiato

See [CHANGELOG.md](CHANGELOG.md). Ogni rilascio elenca anche i file modificati rispetto a quello precedente, con un link al confronto riga per riga.

## Licence

[MIT](LICENSE).

## About

Crea un singolo file di rumore bianco, rosa o marrone che si ripete senza interruzioni o clic, su Windows, Linux e Android. Nessun account, nessun tracciamento.
