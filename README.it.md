<!-- source-sha256: b7163be405a053b578472ce8ee429bb509ec3044e7892198678d4519cfcf9766 -->
> Questa pagina è stata tradotta automaticamente e può contenere errori. La pagina in inglese è il riferimento: [README.md](README.md).

# aGoldenTimer

Timer, un cronometro, sveglie, un timer casuale, lanci di moneta, dadi e liste da cui scegliere, su Windows, Linux e Android. Tutto rimane sul tuo dispositivo.

Gratuito e open source. I download vengono generati dal codice in questo repository da GitHub, e puoi verificarlo tu stesso (vedi [Verificarlo da soli](#checking-it-yourself)).

## Lingue

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 lingue: English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 and 繁體中文. Tutte tranne l'inglese sono state tradotte con un modello AI locale e poi
verificate: alcune righe potrebbero rimanere in inglese o risultare leggermente rigide. Le correzioni sono benvenute (apri un issue).

L'app si apre nella lingua del dispositivo, se disponibile, altrimenti in inglese. **Impostazioni → Lingua** la modifica in qualsiasi momento: un menu che puoi comprimere, con una casella di ricerca, in cui ogni lingua è scritta con il proprio nome. Tutto il testo è presente nell'app stessa (`app/src/main/assets/lang/`): nulla viene tradotto online e nulla viene scaricato.

## Ringraziamenti speciali

- **Leyley** ([@ThatGirlLeyley](https://github.com/ThatGirlLeyley)): cervello umano, test e idee
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): cervello umano, test e idee
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): cervello umano, test e idee
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): cervello umano, test e idee

## Anteprima

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-coin-dark.png"><img src="docs/screenshots/timer-coin-dark.png" width="420" alt="Moneta, dadi e timer casuale"></a><br><b>Moneta, dadi e timer casuale</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-timers-light.png"><img src="docs/screenshots/timer-timers-light.png" width="420" alt="Timer e registro"></a><br><b>Timer e registro</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-settings-dark.png"><img src="docs/screenshots/timer-settings-dark.png" width="420" alt="Impostazioni (ogni opzione)"></a><br><b>Impostazioni (ogni opzione)</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-phone-amoled.png"><img src="docs/screenshots/timer-phone-amoled.png" width="220" alt="Su Android (AMOLED)"></a><br><b>Su Android (AMOLED)</b></td></tr>
</table>

<sub>Le screenshot mostrano l'interfaccia dell'app creata da questo codice (il piccolo etichetta *Web* / *Android* accanto al suo nome indica la modalità di anteprima in cui sono state scattate).</sub>

## Primo avvio

La prima volta che lo apri (e una volta dopo un aggiornamento), una breve **Configurazione iniziale** passa in rassegna ogni impostazione: un percorso di passaggi in cui puoi saltare avanti e indietro, con le impostazioni di ogni passaggio presentate come grandi card che mostrano ciò che hai modificato e **Annulla**, con Indietro e Avanti sempre visibili. Nulla viene modificato a meno che tu non lo modifichi; **Salta la configurazione iniziale** lascia tutto com'è, e Impostazioni → Configurazione iniziale → **Esegui di nuovo la configurazione iniziale** la mostra di nuovo. **Chiedi prima di uscire** (Impostazioni, disattivato) fa sì che X e Esci chiedano prima.

Su Windows e Linux, quando un'altra app aGolden su questo computer ha salvato le sue scelte, la configurazione iniziale offre **Porta le impostazioni da un'altra app aGolden** (disattivato): prende il tema, la lingua, la barra aGoldenHub e gli interruttori delle finestre di quell'app. Vengono letti solo i piccoli file `look.json` di quelle app, e nulla lascia il computer.

## Cosa fa

- **Lancio della moneta, dadi e liste:** da d3 a d20, più dadi alla volta e un numero da aggiungere o sottrarre; chiama testa o croce, *Migliore di 3, 5 o 7*, le tue parole per i due lati della moneta (Impostazioni → Moneta), un suono di moneta integrato o il tuo. **Lista**: le tue liste da cui sceglierne una, con *Non scegliere la stessa opzione due volte* (finché la lista non si esaurisce) e *Rimetti tutto*. Statistiche (con le tue chiamate vinte e le tue scelte) e gli ultimi 10 lanci e tiri.
- **Timer casuale:** suona in un punto compreso tra un tempo minimo e un tempo massimo (intervalli rapidi: 5–20 s, 30 s–3 min, 1–10 min, 10–30 min). Opzionale: mantenere il tempo segreto, ripetizione automatica, avvio quando vinci un lancio o un tiro.
- **Timer:** più alla volta, predefiniti (pause, pranzo, casuale, personalizzato), categorie e note; *Salva come predefinito* per i tuoi, ciascuno con il proprio suono di sveglia se vuoi. Tipi: una durata, una durata casuale in un intervallo, **Fino a un orario** (suona a un orario specifico), **Cronometro** (conta al rialzo; *Lap* annota il tempo trascorso e i giri vanno nella nota del registro) e **Sequenza** (passaggi uno per riga, minuti poi un nome, quante volte di seguito vuoi). **Quando finisce:** solo suona, suona e lo riavvia, oppure suona e poi avvia uno dei tuoi predefiniti.
- **⛶ Schermo intero:** un timer in esecuzione o il timer casuale occupa tutto lo schermo (Esc esce).
- **Sveglie:** per orario e giorno della settimana; suonano anche quando l'app è chiusa (Android). La prossima sveglia viene mostrata sotto Sveglie.
- **Registro timer:** tutto ciò che hai cronometrato, raggruppato per giorno, con ricerca, categorie, un archivio, *Copia come CSV*, un grafico *tempo per categoria*, *Tempo per giorno* (vista 7 giorni, 30 giorni o mese) e un **obiettivo giornaliero** in minuti per ogni categoria (vuoto: nessuno).
- **Quando scade il tempo:** grandi carte di lancio a 00:00 che brillano di rosso, con **Pausa 5 min** e **Riavvia** (Space o Esc chiude, S mette in pausa). Lampeggia lo schermo, appare in primo piano, solo vibrazione, i tuoi suoni di sveglia (in ordine o a caso), volume della sveglia.
- **Durante l'esecuzione di un timer:** mantiene lo schermo attivo. Windows e Linux: opzioni nella barra di sistema, **▣ Finestra piccola** (un timer in una piccola finestra che resta sopra le altre finestre, anche un gioco in una finestra senza bordi) e *Mostra il timer più vicino sull'icona della barra delle applicazioni, nel titolo della finestra e nella barra di sistema* (spento). Android: riapre l'app se è chiusa, una bolla fluttuante (un tocco apre l'app, premere e tenere ferma ferma il timer mostrato) e un widget sulla schermata home (su un PC quegli interruttori non vengono mostrati).
- **Tastiera:** **Space** lancia o tira, **Enter** avvia / ferma il timer. Windows e Linux: **Scorciatoie da tastiera** (Impostazioni) che funzionano da ovunque, anche mentre un gioco è in primo piano: *Lancia, tira o scegli*, *Avvia il mio ultimo predefinito* e *Metti in pausa o riprendi tutto*. Nessuna è impostata finché non ne imposti una. Vengono affidate al servizio di tasti rapidi del sistema: l'app viene avvisata solo quando viene premuta esattamente quella combinazione e nessun altro tasto viene monitorato.
- **Aggiornamenti:** *Controlla aggiornamenti* (Windows e Linux) o trascina verso il basso (Android); una schermata mostra ogni passaggio, con ciò che sta accadendo ora in cima. Quando ne viene trovato uno: **Installa ora** o **Più tardi**; nulla viene scaricato senza un clic. Un aggiornamento aspetta mentre un conto alla rovescia è in corso o una sveglia suona (l'installazione riavvia l'app) e uno scaricamento interrotto, che non è un programma, o che non sta su un disco pieno viene rifiutato e dice perché. *Controlla aggiornamenti all'apertura dell'app* e *Installa automaticamente gli aggiornamenti* sono opzionali (spento): con entrambi attivi, un aggiornamento trovato all'apertura dell'app viene installato senza un clic. *Installa subito quando premo Controlla aggiornamenti* (Impostazioni → Aggiornamenti, spento) installa una versione che un controllo avviato da te trova.
- **Avvio con Windows** (Linux: *Avvio quando accedo*, opzionale, spento): si apre nascosto quando accedi.
- **Il tuo aspetto:** lo stesso delle altre app aGolden. Temi Chiaro, Scuro e AMOLED, dimensione del testo (lo zoom reale della finestra: con testo grande l'app si dispone come una finestra più piccola e la riga superiore resta una riga). Su un computer ogni scheda si trova in colonne alte quanto la finestra; su un telefono o tablet le schede sono una barra in basso con icone e ogni scheda viene mostrata a dimensione piena e scorre. Scorri a sinistra o a destra per cambiare scheda su uno schermo touch. Nella barra di sistema o minimizzata, il lavoro solo di disegno riposa (timer e sveglie mantengono la piena velocità).
- **Impostazioni:** in una finestra larga ogni gruppo è una scheda, in 2 o 3 colonne, con una ricerca in cima (trova anche corrispondenze approssimative) e Aggiornamenti e la Zona di pericolo in fondo. **Dove si trova l'app** (Windows e Linux) mostra il .exe (AppImage) con **Mostra** e **Sposta…** (Avvio con Windows e le tue scorciatoie lo seguono).
- **Impostazioni → AI/Internet:** prima nelle Impostazioni. **Internet** parte spento: mentre è spento nulla nell'app va online tranne i controlli degli aggiornamenti (che hanno i propri interruttori) e le copie WebDAV del Backup aspettano. Le scelte **Chi risponde ✨** sotto sono le stesse in ogni app aGolden e partono da **Spento**; questa app non ha un pulsante ✨, quindi non chiede mai nulla a un'AI.
- **Backup (Windows e Linux, opzionale, spento):** l'icona di salvataggio accanto a Impostazioni. Una copia delle impostazioni dell'app, con i tuoi timer, predefiniti e registro (le tue chiavi solo in una copia bloccata con una password), va nei luoghi che scegli: **una cartella** (funzionano anche cartelle OneDrive, Google Drive o Dropbox), **una chiavetta USB** (copiata quando è collegata) o **WebDAV / Nextcloud** (solo mentre Internet è acceso), a ogni modifica, una volta al giorno o solo quando premi. **Blocca con una password** cifra la copia (AES-256-GCM, chiave dalla tua password con scrypt); **Confronta** mostra cosa cambierebbe una copia e **Ripristina** la ripristina (solo le impostazioni dell'app, dopo una copia di come stanno le cose ora).
- **Log (Windows e Linux):** l'app mantiene una breve lista dei propri errori solo su questo computer (`Settings\logs\errors.txt`, al massimo 512 KB, un file più vecchio conservato; Reset lo svuota). Nulla viene inviato. **Esporta i miei log** salva una copia con i dettagli personali rimossi prima (il tuo nome utente, il nome di questo computer, la tua cartella home, indirizzi e-mail e internet, chiavi) e la mostra prima che tu la salvi.
- **Il suono della moneta:** "Coin Flip" di EricsSoundschmiede su [Freesound](https://freesound.org/people/EricsSoundschmiede/sounds/709261/), CC0 (dominio pubblico); vedi [SOUND-LICENSE.txt](SOUND-LICENSE.txt). Integrato nell'app.

**Tutto inizia spento.** Ogni interruttore in Impostazioni è spento la prima volta che lo apri, e l'app non va online finché non premi qualcosa. **Internet** (Impostazioni → AI/Internet) inizia spento, **Chi risponde ✨** inizia su **Spento**, **Backup** è spento, nessuna scorciatoia da tastiera è impostata e i log sono conservati solo su questo computer. Il tema segue l'impostazione chiaro / scuro del tuo dispositivo finché non ne scegli uno.

## Scarica ed esegui

### Windows 10 / 11 (64-bit)
1. Scarica **`aGoldenTimer.exe`** dalla [release più recente](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest).
2. Esegui il file. Non è necessario installare nulla.
3. Il file non è firmato digitalmente (un costo che si ripete ogni anno), quindi Windows potrebbe visualizzare il messaggio *"Windows ha protetto il tuo PC"*: fai clic su **Altre informazioni → Esegui comunque**. Per verificare che il file sia stato effettivamente compilato da questo codice, consulta [Verifica personale](#checking-it-yourself).

### Linux (64-bit)
> **Il file per Linux per ora non è disponibile.** Quello della versione 1.10 è stato rimosso il 22 dicembre 2026 perché uno di circa 70 antivirus lo ha segnalato. Sembra un falso allarme, ma resta rimosso finché la causa non sarà trovata e corretta. I passaggi qui sotto funzioneranno di nuovo quando tornerà. [Dettagli](https://github.com/SirGoldenTaco/agoldentimer-public/releases/tag/v1.10).

1. Scarica **`aGoldenTimer.AppImage`** dalla [ultima release](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest).
2. Rendilo eseguibile: tasto destro → Proprietà → *Consenti esecuzione file come programma*, oppure `chmod +x aGoldenTimer.AppImage`.
3. Aprilo. Niente da installare, nessun diritto di amministratore. Se non si apre, avvialo da un terminale per vedere il motivo; alcuni sistemi necessitano di FUSE 2 per gli AppImage (Ubuntu 24.04 o versioni successive: `sudo apt install libfuse2t64`).

### Android 7 o versioni successive
1. Scarica **`aGoldenTimer.apk`** dalla [ultima release](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) sul tuo telefono.
2. Aprilo e consenti al browser di installare le app quando Android lo richiede.
3. Installa. Gli aggiornamenti provengono solo da questo repository.

Oppure installalo da [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), che installa e aggiorna ogni app aGolden.

Il file .exe e l'AppImage vengono eseguiti da qualsiasi cartella in cui li metti e puoi spostarli in qualsiasi momento: ciò che l'app conserva si trova nella sua cartella (vedi [Dove conserva le cose](#where-it-keeps-things)), mai accanto ad essa.

## Dove conserva i dati

- **Windows:** tutto ciò che l'app conserva si trova in una singola cartella del tuo account Windows, `C:\Users\<you>\aGolden\aGoldenTimer`:
  `Settings` (i tuoi timer, sveglie, registro e impostazioni, chiavi e password se ne aggiungi, cifrate, e `logs` con i relativi errori), `Files` (ciò che salvi), `Backups` (solo se usi Backup) e, se l'app ha bisogno di un programma ausiliario, `bin` (verificato tramite SHA-256 prima di ogni avvio; nulla viene eseguito da una cartella temporanea). Solo il tuo account può aprirla, quindi ogni account
  su un PC condiviso ha la propria.
- **Linux:** lo stesso, in `~/aGolden/aGoldenTimer`.
- **Android:** timer e impostazioni restano all'interno dell'app; i file che salvi vanno in `Documents/aGoldenApps/aGoldenTimer`.
- **Il .exe (o AppImage) può stare in qualsiasi cartella** e puoi spostarlo in qualsiasi momento: nulla dipende dalla sua posizione. Non si
  sposta mai da solo. Impostazioni → **Dove si trova l'app** → **Sposta…** lo fa per te: copia il file in una cartella che scegli,
  punta *Avvia con Windows* e i tuoi collegamenti (Desktop, menu Start, barra delle applicazioni) al nuovo file, avvia da lì e
  elimina il file vecchio. I tuoi timer, registro e impostazioni restano dove sono.
- **Chiavi e password (le password di WebDAV e Backup, e una chiave AI se ne aggiungi una) sono conservate cifrate:** su Windows con la protezione nativa di Windows per il tuo account (DPAPI), su Linux nel
  keyring di sistema (senza keyring: solo mentre l'app è in esecuzione, quindi la inserisci di nuovo la volta successiva).

### Se arrivi da una versione precedente (1.3 o più vecchia) su un computer

La versione precedente conservava i dati in un'altra posizione. La prima volta che questa versione viene aperta, copia i tuoi timer, il registro e le impostazioni da lì, lasciando la vecchia cartella esattamente com'era:

- **Windows:** `%APPDATA%\aGoldenTimer.exe` (digita questo percorso nella barra degli indirizzi di Esplora file).
- **Linux:** `~/.local/share/aGoldenTimer`.

Una volta che la nuova versione mostra i tuoi timer e il registro, la vecchia cartella non viene più utilizzata e può essere eliminata. Il download è più grande rispetto a prima (l'app ora viene eseguita nella stessa shell delle altre app aGolden).

## Cosa tocca sul tuo PC

### Windows
| | |
|---|---|
| **Lettura** | Solo i propri dati e i file audio selezionati per gli allarmi. All'apertura della configurazione iniziale: `Settings\look.json` delle altre app aGolden (il loro tema, lingua, barra aGoldenHub e interruttori finestra), per offrire **Porta impostazioni da un'altra app aGolden**; nient'altro di loro. |
| **Note da aGoldenHub** | Durante l'esecuzione, l'app cerca circa due volte al secondo due piccoli file di nota nella propria cartella `Settings`: `quit.txt`, lasciato da [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) prima di aggiornare, disinstallare o chiudere l'app, o da una seconda copia di questa app quando si sceglie **Forza chiusura** (la copia aperta si chiude quindi nel modo normale), e `raise.txt`, lasciato da aGoldenHub quando si fa clic sull'app lì mentre è già aperta (viene portata in primo piano). L'app elimina la nota e non legge nulla da essa; elimina anche una nota residua all'avvio. Nulla viene inviato online. |
| **Scrittura** | `C:\Users\<you>\aGolden\aGoldenTimer\Settings` (timer, allarmi, registro, impostazioni, `look.json` con il tema, la lingua e gli interruttori finestra di questa app, `logs` con i suoi errori) e `Files` accanto (ciò che si salva). Con il backup attivo: `Backups` accanto, e le posizioni scelte. Durante l'installazione di un aggiornamento scelto: il nuovo `.exe` accanto a quello vecchio, sostituito in loco dal prompt dei comandi di Windows (vedi [Finestre pop-up e comandi](#pop-ups-and-command-windows)). Con **Sposta…**: il .exe nella cartella scelta (quello vecchio viene quindi eliminato). |
| **Modifiche a Windows** | Solo se si attiva *Avvia con Windows*: una voce nell'elenco di avvio dell'utente (Gestione attività → App di avvio), rimossa quando si disattiva. **Sposta…** punta quella voce e le proprie scorciatoie (Desktop, menu Start, barra delle applicazioni) al file spostato. Le scorciatoie da tastiera impostate vengono registrate con il servizio di tasti rapidi di Windows durante l'esecuzione dell'app e rilasciate quando si chiude. |
| **Permessi di amministratore** | Mai richiesti. |

### Linux
| | |
|---|---|
| **Reads** | Solo i propri dati e i file audio che scegli per gli allarmi. Quando si apre la configurazione iniziale: i `Settings/look.json` delle altre app aGolden, per offrire **Porta le impostazioni da un'altra app aGolden**; nient'altro delle altre app. |
| **Writes** | `~/aGolden/aGoldenTimer/Settings` (timer, allarmi, registro, impostazioni, `look.json`, `logs`) e `Files` accanto. Con il Backup attivo: `Backups` accanto a questi, e le posizioni che hai scelto. Durante l'installazione di un aggiornamento scelto: il nuovo `.AppImage` accanto a quello vecchio, sostituito in loco. Con **Sposta…**: l'AppImage nella cartella che hai scelto (quello vecchio viene poi eliminato). |
| **Changes to your system** | Solo se attivi *Avvia quando accedo*: un file in `~/.config/autostart`, rimosso quando lo disattivi (**Sposta…** lo punta al file spostato). Le scorciatoie da tastiera che imposti vengono registrate con il servizio di tasti rapidi del desktop mentre l'app è in esecuzione. |
| **Administrator rights** | Mai richieste. |

### Android
| | |
|---|---|
| **Lettura** | Solo i propri dati e i file audio che selezioni. |
| **Scrittura** | La propria area di archiviazione privata; i file che salvi in `Documents/aGoldenApps/aGoldenTimer`. |
| **Permessi** | Internet; un servizio in primo piano e notifiche (timer e sveglie in esecuzione); sveglie precise; sveglia a schermo intero; visualizzazione sopra le altre app (bolla fluttuante, *Mostra in primo piano*); vibrazione; avvio all'accensione (ripristina le sveglie dopo un riavvio); installazione dei propri aggiornamenti (Android lo richiede). |
| **Root (facoltativo)** | Solo se lo consenti: riapre l'app dopo il riavvio del telefono, o se è stata chiusa mentre un timer è in esecuzione (`am start`). |

## Cosa invia su Internet

**Da solo:** niente. Controlla gli aggiornamenti solo quando premi *Controlla aggiornamenti* (Windows e Linux) o fai lo scorrimento verso il basso (Android), oppure ogni volta che si apre se attivi *Controlla aggiornamenti all'apertura dell'app*. Un aggiornamento viene scaricato solo quando premi **Installa ora**, o da solo se attivi *Install automaticamente gli aggiornamenti* (per il controllo all'apertura) o *Installa subito quando premo Controlla aggiornamenti* (per un controllo avviato da te).

Tutto il resto avviene solo quando usi la funzione:

- **Controlli aggiornamenti:** Windows e Linux: `github.com`: l'indirizzo del "nuovo rilascio" di questo repository (cioè la versione più recente) e il link di download diretto del file quando premi **Installa ora**. GitHub non conta nessuno dei due contro il limite orario; se mai dice "troppi", l'app ti indica l'ora in cui riprovare. Android: il nuovo rilascio di questo repository su `api.github.com` e il link di download del file su `github.com` quando premi **Installa ora**.
- **Font:** nessuno. Alfa Slab One, Barlow e JetBrains Mono sono integrati nell'app (SIL Open Font License, vedi [FONTS-LICENSE.md](FONTS-LICENSE.md)).
- **WebDAV / Nextcloud** (Windows e Linux), solo se hai attivato il Backup con un luogo WebDAV e Internet è acceso: la copia di backup, all'indirizzo che hai digitato (deve iniziare con `https://`).
- **Un servizio AI** (Impostazioni → AI/Internet, parte da Spento). Questa app non ha un pulsante ✨ e non chiede mai nulla a un'AI. Se comunque ne selezioni uno lì, la scheda gli chiede solo la sua lista di modelli (OpenRouter, Altro servizio, Su questo PC) e, quando premi *Testa la connessione*, invia un breve test con la tua chiave. **Claude:** `api.anthropic.com`; **OpenRouter:** `openrouter.ai`; **Altro servizio:** l'indirizzo che hai digitato; **Su questo PC (Ollama):** `127.0.0.1:11434`, che non lascia mai il tuo computer.

- **La scheda e la barra aGoldenHub** (Impostazioni → aGoldenHub): la scheda mostra una delle altre app pubbliche aGolden, con un link a
  [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public); **Mostra la barra aGoldenHub in fondo all'app** (spenta all'inizio) aggiunge una barra che le attraversa. Entrambe sono
  semplici link: nulla viene caricato o inviato finché non ne clicchi uno.

Questa è la lista completa degli indirizzi nel codice. Non c'è account, non ci sono pubblicità, non c'è analisi e non c'è server di log. Con **Internet** spento (Impostazioni → AI/Internet, spento all'inizio), solo i controlli aggiornamenti possono andare online, e solo come descritto sopra.

## Finestre pop-up e finestre di comando

Ogni domanda e messaggio è un pop-up dell'app, con il suo aspetto. Una finestra di comando viene mostrata solo in due casi, e un pop-up in-app lo comunica prima, specificando cosa fa: durante l'installazione di un aggiornamento (**Aggiorna a v…**, **Forza aggiornamento** o **Installa subito quando premo Cerca aggiornamenti**: il prompt dei comandi di Windows attende che l'app si chiuda, sostituisce la vecchia .exe con la nuova versione, riapre l'app e si chiude da solo) e per **Reimposta l'app** / **Disinstalla** nella Zona di pericolo (completa l'operazione una volta chiusa l'app).

**Chiudi forzatamente** (proposto quando si apre una seconda copia mentre una è già aperta): se la copia aperta viene eseguita come amministratore e Windows rifiuta di chiuderla, un pop-up lo comunica e chiede prima. Solo dopo **Sì** l'app avvia Windows PowerShell una volta, senza finestra, per richiedere a Windows i diritti di amministratore (Windows mostra la sua domanda) e chiudere quella copia; non viene eseguito nient'altro. **No** lascia tutto com'è.

La domanda **Uscire …?** (mostrata quando **Chiedi prima di uscire** è attivo) ha una casella **Non chiedere più**: spuntandola e premendo **Esci** si disattiva **Chiedi prima di uscire**, e Impostazioni lo riattiva. Nessun altro pop-up ha una casella del genere; la Zona di pericolo e qualsiasi operazione che sposti o elimini file chiede ogni volta.

## Verificalo tu stesso

- **Il codice:** tutto ciò che l'app esegue si trova in questo repository (`desktop/` per Windows e Linux, `app/` per Android).
- **Creato da GitHub:** ogni rilascio viene effettuato da GitHub Actions a partire da questo codice ([`.github/workflows/build.yml`](.github/workflows/build.yml)), sulle macchine di GitHub; nulla viene caricato manualmente. Ogni rilascio indica il commit e collega alla build esatta.
- **Attestazioni firmate:** GitHub firma un registro che indica quale build ha creato ciascun file. Con la [GitHub CLI](https://cli.github.com):

  ```
  gh attestation verify aGoldenTimer.exe -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.apk -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.AppImage -R SirGoldenTaco/agoldentimer-public
  ```

- **SHA-256 and VirusTotal:** ogni release elenca lo SHA-256 di ciascun file e collega la sua scansione VirusTotal (circa 70 motori antivirus).
- **Nessun server di log:** l'app non ha un indirizzo a cui inviare log o report.
- **La chiave di firma Android** appartiene solo alle edizioni pubbliche di aGolden; il suo certificato non nomina alcuna persona (`CN=aGolden public edition`).
- **Compila tu stesso:** fork del repository ed esegui il workflow *Build apps*, oppure sul tuo PC:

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

## Rimuoverlo

> ⚠️ **Reset the app** e **Uninstall** non possono essere annullati: eliminano i tuoi timer, sveglie, il loro registro e le relative impostazioni, con le relative chiavi e il registro degli errori. **I file che hai salvato restano** a meno che non spunti la casella qui sotto, e così anche le copie di Backup (`Backups`, e le posizioni che hai scelto): eliminali tu stesso se vuoi che vengano rimossi.

**Dall'app:** Impostazioni → **Danger zone** (rosso scuro, ripiegato finché non lo apri). Premi un pulsante 3 volte, poi l'app
chiede una volta in più e mostra esattamente cosa viene rimosso e cosa resta; non succede nulla a meno che non tu dica Sì.

- **Reset the app** svuota la sua cartella `Settings` e la riapre.
- **Uninstall** rimuove le sue cartelle `Settings` e `bin`, i suoi collegamenti e l'avvio con Windows (Linux: all'accesso), poi ti dice
  dove si trova il .exe (viene eliminato anche solo quando si trova all'interno della cartella dell'app; altrimenti eliminalo tu stesso).
  **I file che hai salvato restano**, a meno che non spunti **Also delete my saved files (N files, X MB)** (non spuntata inizialmente). Una cartella che
  hai scelto tu resta sempre, e così anche `Backups` quando contiene copie (il pop-up la elenca sotto *These stay*). La cartella dell'app viene rimossa solo se non resta nulla al suo interno.

**A mano:**

**Windows:** Chiudilo (anche dalla tray) ed elimina `aGoldenTimer.exe` ovunque lo hai messo, poi `C:\Users\<you>\aGolden\aGoldenTimer`
(la sua cartella `Files` contiene ciò che hai salvato e `Backups` le copie di Backup: conservali se li vuoi). Se hai attivato *Start with Windows*, disattivalo prima. La cartella `%APPDATA%\aGoldenTimer.exe` della versione precedente può essere rimossa anche, se è ancora lì.

**Linux:** Chiudilo (anche dalla tray) ed elimina `aGoldenTimer.AppImage`, poi `~/aGolden/aGoldenTimer` (e la `~/.local/share/aGoldenTimer` della versione precedente, se è ancora lì). Se hai attivato *Start when I sign in*,
disattivalo prima (oppure elimina il suo file in `~/.config/autostart`).

**Android:** Impostazioni → Danger zone → **Uninstall** (con la stessa casella: quando spuntata, i tuoi file salvati in
`Documents/aGoldenApps/aGoldenTimer` vengono eliminati immediatamente, anche se poi annulli la disinstallazione di Android), oppure disinstallalo
come qualsiasi altra app (long-press sulla sua icona → Uninstall): le sue impostazioni e chiavi vengono rimosse con esso; i file che hai salvato in
`Documents/aGoldenApps/aGoldenTimer` restano.

## Note

- Windows 10 / 11 (64-bit), Linux (64-bit) e Android 7 o versioni successive.
- Le Sveglie suonano quando l'app è chiusa su Android; su Windows e Linux l'app deve essere in esecuzione (è sufficiente che sia nella tray).
- Backup, Logs, **Where the app is**, la finestra piccola, il timer nella barra delle applicazioni e le scorciatoie da tastiera sono disponibili solo su Windows e Linux.
- Un progetto hobbistico, fornito così com'è, senza garanzie.
- Hai trovato un bug? [Apri un issue](../../issues/new/choose) (non includere dettagli personali). Un problema di sicurezza? Vedi [SECURITY.md](.github/SECURITY.md).

## Cosa è cambiato

Vedi [CHANGELOG.md](CHANGELOG.md). Ogni rilascio elenca anche i file modificati rispetto al precedente, con un link al confronto riga per riga.

## Licenza

[MIT](LICENSE).

## Informazioni

Timer, un cronometro, sveglie, un timer casuale, lanci di moneta, dadi e liste da cui scegliere, su Windows, Linux e Android. Tutto rimane sul tuo dispositivo. Nessun account, nessun tracciamento.
