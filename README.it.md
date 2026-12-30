<!-- source-sha256: 8b0943316bad643dda2b970feefcc512bb8f321c770c57b36afab0e6e2681878 -->
> Questa pagina è stata tradotta automaticamente e può contenere errori. La pagina in inglese è il riferimento: [README.md](README.md).

<p align="center"><img src="docs/screenshots/banner.png" alt="aGoldenNoise" width="100%"></p>

# aGoldenNoise

Crea un unico file di rumore lungo (bruno, rosa, bianco e altri) che si ripete in loop senza interruzioni né clic, su Windows, Linux e Android. Mettilo su una chiavetta USB e lascia che i tuoi altoparlanti lo riproducano in loop.

Gratuito e open source. I download sono generati dal codice in questo repository da GitHub, e puoi verificarlo tu stesso (vedi [Verificarlo tu stesso](#checking-it-yourself)).

> [!WARNING]
> **Usato in modo improprio, questo può danneggiare i tuoi altoparlanti.** Ore di rumore, in particolare il rumore bruno con bassi profondi, un volume alto o un taglio basso impostato più in basso di quanto i tuoi altoparlanti possano riprodurre, mettono a dura prova il woofer e l'amplificatore. Possono surriscaldarsi, produrre crepitii o subire danni permanenti. Per restare al sicuro: aggiungi i tuoi altoparlanti sotto **I miei altoparlanti** e attiva *Mantieni Randomize e Nudge entro i limiti di sicurezza per gli altoparlanti in uso* (disattivato inizialmente), oppure, senza altoparlanti aggiunti, attiva *Mantieni i bassi sicuri quando non sono stati aggiunti altoparlanti* (Impostazioni → Altoparlanti, disattivato inizialmente), inizia con un volume basso e fermati se senti crepitii, vibrazioni o distorsioni (lasciali raffreddare prima di riprodurre di nuovo). Gli altoparlanti lasciati in riproduzione per ore dovrebbero trovarsi in un punto aperto e arieggiato. Sei responsabile del volume e delle impostazioni che scegli.

## Lingue

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 lingue: English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 and 繁體中文. Tutte tranne l'inglese sono state tradotte con un modello AI locale e poi
verificate: alcune righe potrebbero restare in inglese o risultare un po' rigide. Le correzioni sono benvenute (apri un issue).

L'app si apre nella lingua del tuo dispositivo, se disponibile, altrimenti in inglese. **Impostazioni → Language** la modifica in qualsiasi momento: un menu che puoi piegare, con una casella di ricerca, ogni lingua scritta nel proprio nome. Tutto il testo è nell'app stessa (`web/lang/`): nulla viene tradotto online e nulla viene scaricato.

## Ringraziamenti speciali

- **Leyley** ([@ThatGirlLeyley](https://github.com/ThatGirlLeyley)): cervello umano, test e idee
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): cervello umano, test e idee
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): cervello umano, test e idee
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): cervello umano, test e idee

## Anteprima

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-make-dark.png"><img src="docs/screenshots/noise-make-dark.png" width="420" alt="Crea un suono"></a><br><b>Crea un suono</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-make-light.png"><img src="docs/screenshots/noise-make-light.png" width="420" alt="Tema chiaro"></a><br><b>Tema chiaro</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-settings-dark.png"><img src="docs/screenshots/noise-settings-dark.png" width="420" alt="Impostazioni"></a><br><b>Impostazioni</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-phone-amoled.png"><img src="docs/screenshots/noise-phone-amoled.png" width="220" alt="Su Android (AMOLED)"></a><br><b>Su Android (AMOLED)</b></td></tr>
</table>

<sub>Le screenshot mostrano l'interfaccia dell'app creata da questo codice (la piccola etichetta *Web* / *Android* accanto al suo nome indica la modalità di anteprima in cui sono state scattate).</sub>

## Primo avvio

La prima volta che lo apri (e una volta dopo un aggiornamento), una breve **Configurazione iniziale** ti guida attraverso ogni impostazione, uno schermo alla volta. Nulla viene modificato a meno che tu non lo modifichi; **Salta la configurazione iniziale** lascia tutto come è, e Impostazioni → Configurazione iniziale → **Esegui di nuovo la configurazione iniziale** la mostra di nuovo. **Chiedi prima di uscire** (Impostazioni, disattivato) fa sì che X e Chiedi prima di uscire chiedano prima.

## Cosa fa

- **Sette suoni:** Profondo, Marrone, Rosa, Grigio, Bianco, Blu e Viola, con uno slider *Colore* (dB per ottava).
- **Tessitura e forma:** Liscio, Piatto, Velluto o Crepitio con *Densità*; ripidezza e carattere del filtro.
- **🎲 Randomize, 〰 Nudge, Ripristina:** e blocca qualsiasi impostazione (tasto destro / pressione prolungata) in modo che Randomize la lasci intatta; **▶ Ascolta** un'anteprima.
- **Codici del suono:** ogni suono ha un codice come `AGN1-…`: copialo per conservarlo o condividerlo, incollane uno per ripristinare le sue impostazioni. Il file di un suono personalizzato prende il nome dal suo codice.
- **Cronologia:** con preferiti ★.
- **▶ Riprodurla dall'app:** la scheda Play riproduce il suono corrente senza file e continua a riprodurre nella tray di sistema: volume, ⛶ Schermo intero e un timer di spegnimento che attenua gradualmente. **Riproduci su un orario, ogni giorno** (spento): da un orario a un altro; l'app deve essere in esecuzione (la tray conta), nulla viene installato in Windows per svegliarla. **Nota sul raffreddamento** (spento): dopo 3 o 5 ore senza interruzione suggerisce una pausa di 15 minuti e non interrompe mai il suono da solo.
- **Mescola un secondo suono** con il suo livello, e **🔁 Ascolta la giuntura del loop** (gli ultimi 3 secondi direttamente nei primi 3) prima di creare un file.
- **💾 Salva su USB:** scegli la tua chiavetta USB una volta; dopo di che il file va direttamente su di essa, senza selettore di file (l'app lo dice quando non è collegata).
- **Qualsiasi lunghezza, senza giunture:** 1, 8, 10, 12 o 24 ore o la tua lunghezza personalizzata, come MP3, MP3 di alta qualità o WAV.
- **I miei altoparlanti (facoltativo):** aggiungi i tuoi manualmente o cerca le loro specifiche (✨ Cerca specifiche: un'AI che può cercare sul web, Claude con la tua chiave); *Rendilo sicuro* mantiene Randomize e Nudge entro ciò che è sicuro per loro.
- **✨ AI (facoltativo, spento: Impostazioni → AI/Internet parte da Spento).** ✨ Cerca specifiche ne richiede una che possa cercare sul web (Claude). Chi risponde è a tua scelta: **Claude** (la tua chiave, `api.anthropic.com`), **OpenRouter** (la tua chiave, `openrouter.ai`; i modelli gratuiti sono eseguiti da provider che potrebbero conservare ciò che invii, e la carta lo dice), **Altro servizio** (qualsiasi indirizzo e chiave compatibile con OpenAI che digiti) o **Su questo PC** (Ollama su `127.0.0.1:11434`: nulla lascia il tuo computer). Ogni carta dice dove va e cosa viene inviato.
- **L'AI resta fuori dalla vista finché non la vuoi.** Impostazioni → **Mostra funzioni AI** parte da Spento: finché non la attivi, nulla riguardo all'AI appare da qualche parte nell'app, ogni impostazione AI è spenta e nulla viene mai inviato a un'AI.
- **Mantieni i bassi sicuri quando non vengono aggiunti altoparlanti (facoltativo, spento):** Impostazioni → Altoparlanti. Mentre è attivo e non vengono utilizzati altoparlanti, l'anteprima e il file tagliano i bassi più profondi sotto i 40 Hz (una riga sotto **Crea il file** lo dice); la tua impostazione Taglio basso in sé non viene modificata. Sotto ciò che gli altoparlanti possono riprodurre, i bassi più profondi non producono suono e si muovono solo riscaldando il woofer.
- **Backup (facoltativo, spento):** copie delle impostazioni di questa app nei luoghi che scegli: una cartella (le cartelle di OneDrive, Google Drive e Dropbox funzionano anche), una chiavetta USB, o WebDAV / Nextcloud (un indirizzo che digiti). Le tue chiavi vanno in una copia solo quando la blocchi con una password (AES-256-GCM).
- **Impostazioni → Log:** l'app mantiene una breve lista dei propri errori solo su questo computer (`Settings\logs\errors.txt`, al massimo 512 KB); nulla viene inviato. **Esporta i miei log** salva una copia con il tuo nome utente, il nome di questo computer, la tua cartella home, l'email e gli indirizzi internet e le chiavi rimossi, e la mostra prima che tu la salvi.
- **Aggiornamenti:** *Controlla aggiornamenti* (Impostazioni → Aggiornamenti; Android: trascina verso il basso). *Controlla aggiornamenti all'apertura dell'app* è facoltativo. *Installa subito quando premo Controlla aggiornamenti* (Impostazioni → Aggiornamenti, spento) installa una versione che un controllo avviato da te trova.
- **Il tuo aspetto:** temi Light, Dark e AMOLED, dimensione del testo, movimento, opzioni della tray e *Avvia con Windows* (Linux: *Avvia quando mi accedo*), tutti spenti. Su Linux l'icona della tray richiede il supporto AppIndicator (su GNOME, un'estensione).

**Tutto parte spento.** Ogni interruttore in Impostazioni è disattivato la prima volta che apri l'app, e l'app non va online finché non premi qualcosa. Il tema segue l'impostazione chiaro / scuro del tuo dispositivo finché non ne scegli uno.
I limiti degli altoparlanti (*Keep Randomize and Nudge inside what's safe for the speakers in use*), *Keep the bass safe when no speakers are added* e ogni blocco per singolo altoparlante partono anch'essi disattivati.

## Scarica ed esegui

### Windows 10 / 11 (64-bit)
1. Scarica **`aGoldenNoise.exe`** dalla [ultima release](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest).
2. Esegui il file. Non è necessario installare nulla.
3. Il file non è firmato digitalmente (un costo che si ripete ogni anno), quindi Windows potrebbe visualizzare il messaggio *"Windows ha protetto il tuo PC"*: clicca su **Altre informazioni → Esegui comunque**. Per verificare che il file sia stato effettivamente compilato da questo codice, consulta [Verifica manuale](#checking-it-yourself).

### Linux (64-bit)
1. Scarica **`aGoldenNoise.AppImage`** dall'[ultima release](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest).
2. Rendilo eseguibile: tasto destro → Proprietà → *Consenti esecuzione file come programma*, oppure `chmod +x aGoldenNoise.AppImage`.
3. Aprilo. Niente da installare, nessun diritto di amministratore. Se non si apre, avvialo da un terminale per vedere il motivo; alcuni sistemi necessitano di FUSE 2 per gli AppImage (Ubuntu 24.04 o versioni successive: `sudo apt install libfuse2t64`).

### Android 8 o versioni successive
1. Scarica **`aGoldenNoise.apk`** dalla [ultima release](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest) sul tuo telefono.
2. Aprilo e consenti al browser di installare le app quando Android lo richiede.
3. Installa. Gli aggiornamenti provengono esclusivamente da questo repository.

Oppure installalo da [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), che installa e aggiorna ogni app aGolden.

Il file .exe e l'AppImage vengono eseguiti da qualsiasi cartella in cui li collochi e possono essere spostati in qualsiasi momento: ciò che l'app conserva si trova nella sua cartella dedicata (vedi [Dove conserva i dati](#where-it-keeps-things)), mai accanto ad essa.

## Dove conserva i dati

- **Windows:** tutto ciò che l'app conserva si trova in una singola cartella del tuo account Windows, `C:\Users\<you>\aGolden\aGoldenNoise`:
  `Impostazioni` (le sue impostazioni, la cronologia, i preferiti, i tuoi altoparlanti, le tue chiavi AI se ne aggiungi, la chiavetta USB a cui Save to USB scrive (`usb.json`), la sua lista degli errori (`logs`) e le copie di backup conservate su questo computer) e, se l'app ha bisogno di un programma di supporto, `bin` (verificato tramite SHA-256 prima di ogni avvio; nulla viene eseguito da una cartella temporanea). Solo il tuo account può aprirla, quindi ogni account su un PC condiviso ha la propria.
- **Linux:** lo stesso, in `~/aGolden/aGoldenNoise`.
- **Android:** le impostazioni e le chiavi restano all'interno dell'app; un file di rumore viene salvato dove lo scegli tu.
- **Il .exe (o AppImage) può trovarsi in qualsiasi cartella** e puoi spostarlo in qualsiasi momento: nulla dipende dalla sua posizione. Non si sposta mai da solo.
- **Se provieni da una versione precedente:** le sue impostazioni vengono spostate qui una sola volta da `%APPDATA%\aGoldenNoise` (Linux `~/.config/aGoldenNoise`);
  la vecchia cartella viene rimossa solo dopo che la copia è stata verificata. Una cartella file usata da una versione precedente che contiene ancora
  file continua a essere utilizzata (nulla si sposta da solo).
- **Le chiavi (le tue chiavi AI) sono conservate in forma cifrata:** su Windows con la protezione nativa di Windows per il tuo account (DPAPI), su Linux nel
  keyring di sistema (senza keyring: solo mentre l'app è in esecuzione, quindi dovrai reinserirle la prossima volta), su Android nell'Android Keystore.
  Una chiave conservata in testo semplice da una versione precedente viene cifrata la prima volta che viene letta.
- **I file di rumore** vengono salvati dove li scegli tu (l'app suggerisce la cartella Musica).

## Cosa modifica sul tuo PC

### Windows
| | |
|---|---|
| **Reads** | Nulla al di fuori delle proprie impostazioni. |
| **Notes from aGoldenHub** | Mentre l'app è in esecuzione, cerca circa due volte al secondo due piccoli file di nota nella propria cartella `Impostazioni`: `quit.txt`, lasciato da [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) prima di aggiornare, disinstallare o chiudere l'app, o da una seconda copia di questa app quando scegli **Force close** (la copia aperta si chiude quindi nel modo normale), e `raise.txt`, lasciato da aGoldenHub quando fai clic sull'app lì mentre è già aperta (viene portata in primo piano). L'app elimina la nota e non ne legge nulla; elimina anche una nota residua all'avvio. Nulla viene inviato online. |
| **Writes** | Il file di rumore in cui lo salvi (Windows suggerisce la cartella Musica) e `C:\Users\<you>\aGolden\aGoldenNoise\Settings` (impostazioni, cronologia, preferiti, i tuoi altoparlanti, la tua chiave Claude se ne aggiungi una, cifrata). |
| **Voce del menu Start** | Windows ne riceve una per l'app la prima volta che mostra un avviso. A ogni avvio l'app controlla che questa voce (e una copia aggiunta alla barra delle applicazioni) apra il file `.exe` che conservi, così l'icona e la voce funzionano anche dopo un aggiornamento. Nient'altro nel menu Start viene toccato. |
| **Changes to Windows** | Solo se attivi *Start with Windows*: una voce nell'elenco di avvio del tuo utente (Gestione attività → App di avvio), rimossa quando la disattivi. |
| **Administrator rights** | Mai richieste. |

### Linux
| | |
|---|---|
| **Reads** | Nulla al di fuori delle proprie impostazioni. |
| **Writes** | `~/aGolden/aGoldenNoise/Settings` (impostazioni, cronologia, preferiti, i tuoi altoparlanti, la tua chiave Claude se ne aggiungi una, crittografata) e il file del rumore in cui lo salvi (suggerisce la cartella Musica). Durante l'installazione di un aggiornamento scelto da te: il nuovo `.AppImage` viene scaricato accanto a quello in esecuzione e rinominato al suo posto. |
| **Changes to your system** | Solo se attivi *Start when I sign in*: un file in `~/.config/autostart`, rimosso quando lo disattivi. |
| **Administrator rights** | Mai richieste. |

### Android
| | |
|---|---|
| **Lettura** | Nulla al di fuori delle proprie impostazioni. |
| **Scrittura** | Il file audio in cui viene salvato e la propria area di archiviazione privata. Solo con il backup attivo: copie delle sue impostazioni nella cartella che scegli. |
| **Permessi** | Internet (verifica degli aggiornamenti e ricerca del dispositivo audio); installazione dei propri aggiornamenti (Android lo richiede). |

## Cosa invia su internet

**Da solo:** nulla. Controlla gli aggiornamenti solo quando premi *Controlla aggiornamenti* (Windows e Linux) o trascini verso il basso (Android), oppure ogni volta che si apre se attivi *Controlla aggiornamenti all'apertura dell'app*. Non si installa mai da solo: premi Aggiorna, a meno che non attivi *Installa subito quando premo Controlla aggiornamenti* (in tal caso un controllo avviato da te installa ciò che trova).

- **Su Windows,** il correttore ortografico integrato è disattivato, quindi nessun dizionario ortografico viene scaricato all'apertura dell'app.

Tutto il resto avviene solo quando usi la funzione:

- **Controlli aggiornamenti:** `github.com`: l'indirizzo del "nuovo rilascio" di questo repository (cioè la versione più recente) e il link di download diretto del file quando aggiorni. GitHub non conteggia nessuno dei due contro il limite orario; se dovesse mai dire "troppi", l'app ti indica l'ora in cui riprovare.
- **Cerca specifiche (facoltativo):** il marchio/modello del diffusore che hai digitato a `api.anthropic.com` (con la ricerca web di Claude) e la tua chiave API Claude personale.
- **✨ AI, quando la usi:** ciò che il pulsante ✨ indica come inviato va all'AI che hai scelto: `api.anthropic.com` (Claude), `openrouter.ai` (OpenRouter), l'indirizzo che hai digitato (Altro servizio) o da nessuna parte fuori da questo computer (Su questo PC, `127.0.0.1:11434`). **Test** e **Aggiorna** chiedono a quel servizio la sua lista di modelli.
- **Backup su WebDAV / Nextcloud (solo se aggiungi quel luogo):** la copia delle impostazioni va all'indirizzo che hai digitato, con il nome utente e la password dell'app che hai fornito.

- **La scheda e la barra aGoldenHub** (Impostazioni → aGoldenHub): la scheda mostra una delle altre app pubbliche aGolden, con un link a
  [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public); **Mostra la barra aGoldenHub in fondo all'app** (disattivata all'inizio) aggiunge una barra che le attraversa. Entrambe sono
  semplici link: nulla viene caricato o inviato finché non ne clicchi uno.

Questa è l'elenco completo degli indirizzi nel codice, con quelli che digiti tu stesso. Non ci sono account, pubblicità, analisi né server di log. Una chiave AI, se ne aggiungi una, resta sul tuo dispositivo e va solo al servizio a cui appartiene (una risposta di Claude costa pochi centesimi sul tuo account Claude Console personale).

## Finestre pop-up e finestre di comando

Ogni domanda e messaggio è un pop-up dell'app, con il suo aspetto. Una finestra di comando viene mostrata solo in due casi, e un pop-up in-app lo comunica prima, specificando cosa fa: durante l'installazione di un aggiornamento (**Aggiorna a v…**, **Forza aggiornamento** o **Installa subito quando premo Controlla aggiornamenti**: il prompt dei comandi di Windows attende che l'app si chiuda, sostituisce la vecchia .exe con la nuova versione, riapre l'app e si chiude da solo) e per **Ripristina l'app** / **Disinstalla** nella Zona di pericolo (completa l'operazione una volta chiusa l'app).

**Forza chiusura** (proposta quando si apre una seconda copia mentre una è già aperta): se la copia aperta viene eseguita come amministratore e Windows rifiuta di chiuderla, un pop-up lo comunica e chiede prima. Solo dopo **Sì** l'app avvia Windows PowerShell una volta, senza finestra, per richiedere a Windows i diritti di amministratore (Windows mostra la sua domanda) e chiudere quella copia; non viene eseguito nient'altro. **No** lascia tutto com'è.

La domanda **Uscire…?** (mostrata quando **Chiedi prima di uscire** è attivo) ha una casella **Non chiedere più**: spuntandola e premendo **Esci** disattiva **Chiedi prima di uscire**, e Impostazioni la riattiva. Nessun altro pop-up ha una casella del genere; la Zona di pericolo e qualsiasi operazione che sposta o elimina file chiede ogni volta.

## Verificarlo da soli

- **Il codice:** tutto ciò che l'app esegue si trova in questo repository (`desktop/` e `web/` per Windows e Linux, `android/` per Android).
- **Compilato da GitHub:** ogni rilascio viene creato da GitHub Actions a partire da questo codice ([`.github/workflows/build.yml`](.github/workflows/build.yml)), sulle macchine di GitHub; nulla viene caricato manualmente. Ogni rilascio indica il commit e collega alla build esatta.
- **Attestazioni firmate:** GitHub firma un registro che indica quale build ha creato ciascun file. Con la [GitHub CLI](https://cli.github.com):

  ```
  gh attestation verify aGoldenNoise.exe -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.apk -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.AppImage -R SirGoldenTaco/agoldennoise-public
  ```

- **SHA-256 and VirusTotal:** ogni release elenca l'SHA-256 di ciascun file e collega la sua scansione VirusTotal (circa 70 motori antivirus).
- **Nessun server di log:** l'app non ha un indirizzo a cui inviare log o report.
- **La chiave di firma Android** appartiene solo alle edizioni pubbliche di aGolden; il suo certificato non nomina alcuna persona (`CN=aGolden public edition`).
- **Compila tu stesso:** fork del repository ed esegui il workflow *Build apps*, oppure sul tuo PC:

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

## Rimuoverlo

> ⚠️ **Ripristina** e **Disinstalla** non possono essere annullati: eliminano la cronologia, i preferiti, i speaker salvati, la chiave Claude e le relative impostazioni. **I file che hai salvato restano** a meno che non spunti la casella qui sotto.

**Dall'app:** Impostazioni → **Danger zone** (rosso scuro, ripiegata finché non la apri). Premi un pulsante 3 volte, poi l'app
chiede una volta in più e mostra esattamente cosa viene eliminato e cosa resta; non succede nulla a meno che non tu dica Sì.

- **Ripristina** svuota la cartella `Settings` e la riapre.
- **Disinstalla** rimuove le sue cartelle `Settings` e `bin`, i suoi collegamenti e l'avvio con Windows (Linux: all'accesso), poi ti dice
  dove si trova il .exe (viene eliminato anche solo se si trova all'interno della cartella dell'app; altrimenti eliminalo tu).
  **I file di Rumore che hai creato restano**, a meno che non spunti **Elimina anche i miei file salvati (N file, X MB)** (non spuntata all'inizio). Una cartella che
  hai scelto tu resta sempre. La cartella dell'app viene eliminata solo se non contiene più nulla.

**A mano:**

**Windows:** Chiudilo (anche dalla tray) ed elimina `aGoldenNoise.exe` ovunque l'abbia messo, poi `C:\Users\<you>\aGolden\aGoldenNoise`
(la sua cartella `Files` contiene ciò che hai salvato: tienila se la vuoi). Se hai attivato *Avvia con Windows*, disattivalo prima.

**Linux:** Chiudilo (anche dalla tray) ed elimina `aGoldenNoise.AppImage`, poi `~/aGolden/aGoldenNoise`. Se hai attivato *Avvia quando accedo*,
disattivalo prima (oppure elimina il suo file in `~/.config/autostart`). Una chiave conservata nel keyring di sistema resta lì finché non la rimuovi
con l'app del keyring del tuo desktop.

**Android:** Impostazioni → Danger zone → **Disinstalla** (con la stessa casella: se spuntata, i tuoi file salvati in
`Documents/aGoldenApps/aGoldenNoise` vengono eliminati immediatamente, anche se poi annulli la disinstallazione di Android), oppure disinstallalo
come qualsiasi altra app (lungo-pressione sulla sua icona → Disinstalla): le sue impostazioni e chiavi vengono rimosse con esso; i file che hai salvato in
`Documents/aGoldenApps/aGoldenNoise` restano.

## Note

- Windows 10 / 11 (64-bit), Linux (64-bit) e Android 8 o versioni successive.
- I file WAV lunghi sono molto grandi (centinaia di MB all'ora); MP3 è molto più piccolo.
- La codifica MP3 utilizza lamejs (LGPL, vedi `web/lamejs-LICENSE.txt`).
- Un progetto hobbistico, fornito così com'è, senza garanzie.
- Hai trovato un bug? [Apri un issue](../../issues/new/choose) (non includere dati personali). Un problema di sicurezza? Vedi [SECURITY.md](.github/SECURITY.md). Nell'app: **Impostazioni → Suggerisci un'idea o segnala un bug** (apre questa pagina; l'app non invia nulla).

## Cosa è cambiato

Consulta [CHANGELOG.md](CHANGELOG.md). Ogni rilascio elenca anche i file modificati rispetto al precedente, con un link al confronto riga per riga.

## Licenza

[MIT](LICENSE).

## Informazioni

Crea un unico file lungo di rumore marrone, rosa o bianco che si ripete senza interruzioni o clic, su Windows, Linux e Android. Nessun account, nessun tracciamento.
