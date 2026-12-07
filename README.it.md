<!-- source-sha256: 79ae1c043eba983b9857cd87f9ee4b29e338df66091367e6360342478c11bf40 -->
> Questa pagina è stata tradotta automaticamente e può contenere errori. La pagina in inglese è il riferimento: [README.md](README.md).

# aGoldenTimer

Timer, sveglie, un timer casuale, lanci di moneta e dadi, su Windows, Linux e Android. Tutto rimane sul tuo dispositivo.

Gratuito e open source. I download sono creati a partire dal codice in questo repository da GitHub, e puoi verificarlo tu stesso (vedi [Verificalo tu stesso](#checking-it-yourself)).

## Languages

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 lingue: English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 e 繁體中文. Tutte tranne l'inglese sono state tradotte con un modello AI locale e poi
verificate: alcune righe potrebbero rimanere in inglese o risultare un po' rigide. Benvenuti i suggerimenti (apri una segnalazione).

L'app si apre nella lingua del tuo dispositivo se disponibile, altrimenti in inglese. **Settings → Language** la modifica in
qualsiasi momento: un menu pieghevole, con una casella di ricerca, ogni lingua scritta nel suo nome. Ogni testo è contenuto all'interno dell'app stessa (`app/src/main/assets/lang/`): nulla viene tradotto online e nulla viene scaricato.

## Ringraziamenti speciali

- **Leyley** ([@blankedblaze-a11y](https://github.com/blankedblaze-a11y)): cervello umano, test e idee
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): cervello umano, test e idee
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): cervello umano, test e idee
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): cervello umano, test e idee

## Anteprima

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-coin-dark.png"><img src="docs/screenshots/timer-coin-dark.png" width="420" alt="Coin, dice and random timer"></a><br><b>Coin, dice and random timer</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-timers-light.png"><img src="docs/screenshots/timer-timers-light.png" width="420" alt="Timers and log"></a><br><b>Timer e registro</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-settings-dark.png"><img src="docs/screenshots/timer-settings-dark.png" width="420" alt="Settings (every option)"></a><br><b>Impostazioni (ogni opzione)</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-phone-amoled.png"><img src="docs/screenshots/timer-phone-amoled.png" width="220" alt="On Android (AMOLED)"></a><br><b>Su Android (AMOLED)</b></td></tr>
</table>

<sub>Gli screenshot rappresentano l'interfaccia dell'app creata con questo codice (la piccola etichetta *Web* / *Android* accanto al suo nome indica la modalità di anteprima in cui sono stati scattati).</sub>

## Primo avvio

La prima volta che lo apri (e una volta dopo un aggiornamento), una breve **Configurazione iniziale** ti guida attraverso ogni impostazione, una schermata alla volta. Nulla cambia a meno che tu non lo modifichi; **Salta la configurazione iniziale** lascia tutto invariato e Impostazioni → Configurazione iniziale → **Esegui di nuovo la configurazione iniziale** la mostra nuovamente. **Chiedi prima di uscire** (Impostazioni, disattivato) fa sì che la X e Uscita chiedano conferma prima di chiudere.

## Cosa fa

- **Coin flip and dice:** d3 to d20: chiama testa o croce, *Best of 3*, un suono integrato per la moneta o uno personalizzato, statistiche e gli ultimi 10 lanci e tiri.
- **Random timer:** si attiva tra un tempo minimo e massimo (intervalli rapidi: 5–20 s, 30 s–3 min, 1–10 min, 10–30 min). Opzionale: mantieni il tempo segreto, ripetizione automatica, avvialo quando vinci un lancio o un tiro.
- **Timers:** diversi contemporaneamente, preimpostazioni (pause, pranzo, casuale, personalizzato), categorie e note; *Salva come preimpostazione* per i tuoi.
- **Alarms:** per ora e giorno della settimana; suonano anche quando l'app è chiusa.
- **Timer log:** tutto ciò che hai cronometrato, raggruppato per giorno, con ricerca, categorie, un archivio, *Copia come CSV* e un grafico *tempo per categoria*.
- **When time's up:** lampeggia lo schermo, appare in primo piano, vibrazione esclusiva, suoni di allarme personalizzati (in ordine o casuali), volume dell'allarme.
- **While a timer runs:** mantieni lo schermo attivo, opzioni della barra delle applicazioni (Windows e Linux); riapri l'app se è chiusa, una bolla fluttuante e un widget per la schermata iniziale (Android solo: su PC questi interruttori non vengono visualizzati).
- **Keyboard:** **Space** lancia o tira, **Enter** avvia / interrompe il timer.
- **Updates:** *Check for updates* (Windows) o trascina verso il basso (Android). Quando viene trovato un aggiornamento: **Installa ora** o **Più tardi**; nulla viene scaricato senza un clic. *Check for updates when the app opens* e *Install updates automatically* sono opzionali (disattivati): con entrambi attivati, un aggiornamento trovato all'apertura dell'app viene installato senza una pressione. *Install right away when I press Check for updates* (Settings → Updates, off) installa una versione che un controllo da te avviato trova.
- **Start with Windows** (Linux: *Start when I sign in*, optional, off): si apre nascosta all'avvio.
- **Your look:** Temi Chiaro, Scuro e AMOLED, dimensione del testo.
- **The coin sound:** "Coin Flip" by EricsSoundschmiede on [Freesound](https://freesound.org/people/EricsSoundschmiede/sounds/709261/), CC0 (public domain); vedi [SOUND-LICENSE.txt](SOUND-LICENSE.txt). Integrato nell'app.

**Everything starts off.** Ogni interruttore nelle Impostazioni è disattivato la prima volta che apri l'app, e l'app non si connette a internet finché non premi qualcosa. Il tema segue l'impostazione chiara / scura del tuo dispositivo finché non ne scegli uno.

## Scarica ed esegui

### Windows 10 / 11 (64-bit)
1. Scarica **`aGoldenTimer.exe`** dall'[ultima versione](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest).
2. Esegui il file. Non è necessario installare nulla.
3. Il file non è firmato digitalmente (questo ha un costo annuale), quindi Windows potrebbe visualizzare *"Windows ha protetto il tuo PC"*: fai clic su **Maggiori informazioni → Esegui comunque**. Per assicurarti che il file sia effettivamente compilato da questo codice, consulta [Verificalo tu stesso](#checking-it-yourself).

### Linux (64-bit)
1. Scarica **`aGoldenTimer.AppImage`** dalla [ultima versione](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest).
2. Rendilo eseguibile: clic destro → Proprietà → *Consenti l'esecuzione del file come programma*, oppure `chmod +x aGoldenTimer.AppImage`.
3. Aprilo. Non c'è nulla da installare, non sono necessari diritti di amministratore. Se non si apre, avvialo da terminale per vedere il motivo; alcuni sistemi necessitano di FUSE 2 per le AppImage (Ubuntu 24.04 o successivo: `sudo apt install libfuse2t64`).

### Android 7 o successivo
1. Scarica **`aGoldenTimer.apk`** dall’[ultima versione](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) sul tuo telefono.
2. Aprilo e consenti al tuo browser di installare app quando Android lo richiede.
3. Installa. Gli aggiornamenti provengono solo da questo repository.

Oppure installalo da [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), che installa e aggiorna ogni app aGolden.

L’eseguibile .exe e l’AppImage funzionano da qualsiasi cartella in cui li metti e puoi spostarli in qualsiasi momento: ciò che l’app conserva è nella
sua cartella (vedi [Dove salva i dati](#where-it-keeps-things)), mai accanto ad essa.

## Dove salva i dati

- **Windows:** tutto ciò che l'app salva si trova in una cartella del tuo account Windows, `C:\Users\<you>\aGolden\aGoldenTimer`:
  `Settings` (i tuoi timer, allarmi, log e impostazioni), `Files` (ciò che salvi) e, se l'app necessita di un programma di supporto, `bin` (verificato tramite SHA-256 prima di ogni avvio; nulla viene eseguito da una cartella temporanea). Solo il tuo account può accedervi, quindi ogni account su un PC condiviso ha il proprio.
- **Linux:** lo stesso, in `~/aGolden/aGoldenTimer`.
- **Android:** timer e impostazioni rimangono all'interno dell'app; i file salvati vengono salvati in `Documents/aGoldenApps/aGoldenTimer`.
- **L' .exe (o AppImage) può essere posizionato in qualsiasi cartella** e puoi spostarlo in qualsiasi momento: nulla dipende da dove si trova. Non si sposta mai da solo.

### Provenendo da una versione precedente (1.3 o precedente) su un computer

La versione precedente conservava i suoi dati in un'altra posizione. La prima volta che questa versione si apre, copia i tuoi timer, log e
impostazioni da lì, lasciando intatta la vecchia cartella:

- **Windows:** `%APPDATA%\aGoldenTimer.exe` (digita questo nella barra degli indirizzi di Esplora File).
- **Linux:** `~/.local/share/aGoldenTimer`.

Una volta che la nuova versione mostra i tuoi timer e log, quella vecchia cartella non viene più utilizzata e può essere eliminata. Il download è
più grande rispetto a prima (l'app ora viene eseguita nello stesso ambiente delle altre app aGolden).

## Cosa tocca sul tuo PC

### Windows
| | |
|---|---|
| **Legge** | Solo i propri dati e i file audio che scegli per le sveglie. |
| **Note da aGoldenHub** | Mentre l'app è in esecuzione, cerca circa due volte al secondo due piccoli file di notifica nella propria cartella `Settings`: `quit.txt`, lasciato da [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) prima di aggiornare, disinstallare o chiudere l'app, oppure da una seconda copia di questa app quando scegli **Chiudi forzatamente** (la copia aperta si chiude quindi normalmente), e `raise.txt`, lasciato da aGoldenHub quando fai clic sull'app lì mentre è già aperta (si porta in primo piano). L'app elimina la nota e non legge nulla da essa; elimina anche un residuo all'avvio. Nulla viene inviato online. |
| **Scrive** | `C:\Users\<you>\aGolden\aGoldenTimer\Settings` (timer, sveglie, log, impostazioni) e `Files` accanto (ciò che salvi). Durante un aggiornamento che scegli: il nuovo `.exe` accanto a quello vecchio, sostituito al suo posto dal prompt dei comandi di Windows (vedi [Finestre a comparsa e comandi](#pop-ups-and-command-windows)). |
| **Modifiche a Windows** | Solo se attivi *Avvia con Windows*: una voce nella lista di avvio del tuo utente (Task Manager → App di avvio), rimossa quando lo disattivi. |
| **Diritti di amministratore** | Mai richiesti. |

### Linux
| | |
|---|---|
| **Legge** | Solo i propri dati e i file audio che scegli per le sveglie. |
| **Scrive** | `~/aGolden/aGoldenTimer/Settings` (timer, sveglie, log, impostazioni) e `Files` accanto. Durante un aggiornamento che hai scelto: la nuova `.AppImage` viene installata accanto a quella vecchia, sostituendola. |
| **Modifiche al tuo sistema** | Solo se attivi *Avvia all'accesso*: un file in `~/.config/autostart`, rimosso quando lo disattivi. |
| **Privilegi di amministratore** | Non richiesti mai. |

### Android
| | |
|---|---|
| **Legge** | Solo i propri dati e i file audio che selezioni. |
| **Scrive** | Il suo spazio di archiviazione privato; i file che salvi in `Documents/aGoldenApps/aGoldenTimer`. |
| **Permessi** | Internet; un servizio in primo piano e notifiche (timer e allarmi in esecuzione); allarmi precisi; l'allarme a schermo intero; visualizzazione sopra altre app (bolla mobile, *Appare in primo piano*); vibrazione; esecuzione all'avvio (riporta i tuoi allarmi dopo un riavvio); installa i propri aggiornamenti (chiede Android). |
| **Root (opzionale)** | Solo se lo permetti: riapre l'app dopo il riavvio del telefono, o se è stata chiusa mentre un timer è in esecuzione (`am start`). |

## Cosa invia su internet

**Di per sé:** nulla. Controlla gli aggiornamenti solo quando premi *Verifica aggiornamenti* (Windows e Linux) o effettui un pull-down (Android), oppure ogni volta che si apre se attivi *Verifica aggiornamenti all'avvio dell'app*. Un aggiornamento viene scaricato solo quando premi **Installa ora**, o automaticamente se attivi *Installa automaticamente gli aggiornamenti* (per il controllo all'avvio) o *Installa subito quando premo Verifica aggiornamenti* (per un controllo che avvii tu).

Tutto il resto accade solo quando utilizzi la funzione:

- **Controlli aggiornamenti:** `github.com`: dove punta l'indirizzo "rilascio più recente" di questo repository (cioè l'ultima versione), e il link di download diretto del file quando premi **Installa ora**. GitHub non conta nessuno dei due ai fini del limite orario; se dovesse mai indicare "troppe richieste", l'app ti comunica quando riprovare.
- **Font:** nessuno. Alfa Slab One, Barlow e JetBrains Mono sono integrati nell'app (SIL Open Font License, vedi [FONTS-LICENSE.md](FONTS-LICENSE.md)).

- **La card e la barra di aGoldenHub** (Impostazioni → aGoldenHub): la card mostra una delle altre app aGolden pubbliche, con un link a [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public); **Mostra la barra di aGoldenHub nella parte inferiore dell'app** (disattivata inizialmente) aggiunge una barra che le attraversa. Entrambi sono link semplici: nulla viene caricato o inviato finché non ne clicchi uno.

Questa è la lista completa degli indirizzi nel codice. Non c'è account, pubblicità, analisi o server di log.

## Pop-up e finestre di comando

Ogni domanda e messaggio è una pop-up propria dell'app, con il suo aspetto personalizzato. Una finestra di comando appare solo in due casi, e una pop-up interna lo comunica prima, spiegando cosa fa: durante l'installazione di un aggiornamento (**Aggiorna a v…**, **Aggiorna forzatamente**, o **Installa subito quando premo Controlla aggiornamenti**: il prompt dei comandi di Windows attende la chiusura dell'app, sostituisce il vecchio file .exe con la nuova versione, riapre l'app e si chiude), e per **Ripristina l'app** / **Disinstalla** nella Zona Pericolosa (completa l'operazione una volta che l'app è stata chiusa).

**Chiudi forzatamente** (proposto quando si apre una seconda copia mentre una è già aperta): se la copia aperta è in esecuzione come amministratore e Windows rifiuta di chiuderla, una pop-up lo comunica e chiede conferma. Solo dopo aver premuto **Sì** l'app avvia Windows PowerShell una sola volta, senza finestra, per richiedere a Windows i diritti di amministratore (Windows mostra la sua domanda) e chiudere quella copia; non viene eseguito altro. **No** lascia tutto invariato.

La domanda **Vuoi uscire…?** (visualizzata quando **Chiedi prima di uscire** è attivo) ha una casella **Non chiedere più**: selezionandola e premendo **Esci** disattiva **Chiedi prima di uscire**, e le Impostazioni lo riattivano. Nessun'altra pop-up ha una casella del genere; la Zona Pericolosa e qualsiasi operazione che sposti o elimini file chiedono conferma ogni volta.

## Verificalo tu stesso

- **The code:** tutto il codice su cui si basa l'app è presente in questo repository (`desktop/` per Windows e Linux, `app/` per Android).
- **Built by GitHub:** ogni release è creata da GitHub Actions a partire da questo codice ([`.github/workflows/build.yml`](.github/workflows/build.yml)), sulle macchine di GitHub; nulla viene caricato manualmente. Ogni release indica il commit e fornisce un collegamento al build specifico.
- **Signed attestations:** GitHub firma un record di quale build ha generato ogni file. Con il [GitHub CLI](https://cli.github.com):

  ```
  gh attestation verify aGoldenTimer.exe -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.apk -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.AppImage -R SirGoldenTaco/agoldentimer-public
  ```

- **SHA-256 e VirusTotal:** ogni release elenca l'SHA-256 di ogni file e collega la scansione VirusTotal (circa 70 motori antivirus).
- **Nessun server di log:** l'app non ha indirizzi a cui inviare log o report.
- **La chiave di firma Android** appartiene solo alle edizioni pubbliche di aGolden; il suo certificato non riporta il nome di alcuna persona (`CN=aGolden public edition`).
- **Compilalo tu stesso:** effettua il fork del repository ed esegui il workflow *Build apps*, oppure sul tuo PC:

  Windows (Node.js 22):

  ```
  cd desktop
  xcopy /E /I ..\app\src\main\assets web
  npm install
  npm run dist
  ```

Linux (Node.js 22):

  ```
  cd desktop
  cp -r ../app/src/main/assets web
  npm install
  npm run dist:linux
  ```

Android (JDK 17, Android SDK, Gradle 8.9):

  ```
  gradle :app:assembleRelease
  ```

## Removing it

> ⚠️ **Reset the app** e **Uninstall** non possono essere annullati: cancellano i tuoi timer, le sveglie, il loro registro e le impostazioni. **I file che hai salvato rimangono** a meno che tu non spunti la casella qui sotto.

**Dall'app:** Impostazioni → **Zona pericolosa** (rosso scuro, ripiegata finché non la apri). Premi un pulsante 3 volte, quindi l'app
ti chiede conferma una volta e mostra esattamente cosa va e cosa rimane; nulla accade finché non dici Sì.

- **Reset the app** svuota la sua cartella `Settings` e la riapre.
- **Uninstall** rimuove le sue cartelle `Settings` e `bin`, le sue scorciatoie e l'avvio con Windows (Linux: all'accesso), quindi ti
  indica dove si trova il .exe (viene eliminato solo se si trova all'interno della cartella dell'app; altrimenti, eliminalo tu stesso).
  **I file che hai salvato rimangono**, a meno che tu non spunti **Elimina anche i miei file salvati (N file, X MB)** (deselezionata all'inizio). Una cartella che
  hai scelto tu rimane sempre. La cartella dell'app viene eliminata solo se non è rimasto nulla al suo interno.

**Manualmente:**

**Windows:** Chiudilo (anche dalla barra delle applicazioni) ed elimina `aGoldenTimer.exe` ovunque tu l'abbia messo, quindi `C:\Users\<you>\aGolden\aGoldenTimer`
(la sua cartella `Files` contiene ciò che hai salvato: conservala se la vuoi). Se hai attivato *Avvia con Windows*, disattivala prima. La cartella della versione precedente `%APPDATA%\aGoldenTimer.exe` può essere eliminata, se è ancora presente.

**Linux:** Chiudilo (anche dalla barra delle applicazioni) ed elimina `aGoldenTimer.AppImage`, quindi `~/aGolden/aGoldenTimer` (e la cartella della versione precedente `~/.local/share/aGoldenTimer`, se è ancora presente). Se hai attivato *Avvia all'accesso*,
disattivala prima (o elimina il suo file in `~/.config/autostart`).

**Android:** Impostazioni → Zona pericolosa → **Uninstall** (con la stessa casella: quando selezionata, i tuoi file salvati in
`Documents/aGoldenApps/aGoldenTimer` vengono eliminati immediatamente, anche se poi annulli la disinstallazione di Android), oppure disinstallalo
come qualsiasi altra app (tieni premuta l'icona → Disinstalla): le sue impostazioni e le chiavi vengono eliminate insieme ad esso; i file che hai salvato in
`Documents/aGoldenApps/aGoldenTimer` rimangono.

## Notes

- Windows 10 / 11 (64-bit), Linux (64-bit) e Android 7 o versioni successive.
- Le sveglie suonano quando l'app è chiusa su Android; su Windows e Linux l'app deve essere in esecuzione (nella barra di sistema è sufficiente).
- Un progetto hobby, fornito così com'è, senza garanzia.
- Trovato un bug? [Apri una segnalazione](../../issues/new/choose) (evita di includere dettagli personali). Un problema di sicurezza? Consulta [SECURITY.md](.github/SECURITY.md).

## Cosa è cambiato

See [CHANGELOG.md](CHANGELOG.md). Ogni rilascio elenca anche i file modificati rispetto a quello precedente, con un link al confronto riga per riga.

## Licence

[MIT](LICENSE).

## About

Timer, sveglie, un timer casuale, lanci di monete e dadi, su Windows, Linux e Android. Tutto rimane sul tuo dispositivo. Nessun account, nessun tracciamento. ⏰🛡️
