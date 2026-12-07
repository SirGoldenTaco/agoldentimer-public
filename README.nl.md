<!-- source-sha256: 79ae1c043eba983b9857cd87f9ee4b29e338df66091367e6360342478c11bf40 -->
> Deze pagina is automatisch vertaald en kan fouten bevatten. De Engelse pagina is de referentie: [README.md](README.md).

# aGoldenTimer

Timers, alarmen, een willekeurige timer, muntworpen en dobbelstenen, op Windows, Linux en Android. Alles blijft op je apparaat.

Gratis en open source. De downloads worden gebouwd van de code in deze repository door GitHub, en je kunt dat zelf controleren (zie [Controleer het zelf](#checking-it-yourself)).

## Languages

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 talen: Engels, Frans, Spaans, Duits, Portugees (Brazilië), Italiaans, Nederlands, Pools, Russisch,
Oekraïens, Turks, Japans, Koreaans, Vereenvoudigd Chinees en Traditioneel Chinees. Alle talen behalve Engels zijn vertaald met een lokaal AI-model en daarna gecontroleerd: enkele regels kunnen in het Engels blijven staan of wat stijf klinken. Correcties zijn welkom (open een issue).

De app opent in de taal van uw apparaat als deze beschikbaar is, anders in het Engels. **Instellingen → Taal** wijzigt dit op elk moment: een menu dat u kunt inklappen, met een zoekvak, waarbij elke taal in zijn eigen naam wordt weergegeven. Alle tekst bevindt zich in de app zelf (`app/src/main/assets/lang/`): er wordt niets online vertaald en niets gedownload.

## Speciale dank

- **Leyley** ([@blankedblaze-a11y](https://github.com/blankedblaze-a11y)): menselijk brein, testen & ideeën
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): menselijk brein, testen & ideeën
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): menselijk brein, testen & ideeën
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): menselijk brein, testen & ideeën

## Voorbeeld

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-coin-dark.png"><img src="docs/screenshots/timer-coin-dark.png" width="420" alt="Coin, dice and random timer"></a><br><b>Coin, dice and random timer</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-timers-light.png"><img src="docs/screenshots/timer-timers-light.png" width="420" alt="Timers and log"></a><br><b>Timers en logboek</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-settings-dark.png"><img src="docs/screenshots/timer-settings-dark.png" width="420" alt="Settings (every option)"></a><br><b>Instellingen (elke optie)</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-phone-amoled.png"><img src="docs/screenshots/timer-phone-amoled.png" width="220" alt="On Android (AMOLED)"></a><br><b>Op Android (AMOLED)</b></td></tr>
</table>

<sub>De screenshots zijn de eigen interface van de app, gemaakt met deze code (het kleine *Web* / *Android* label naast de naam geeft de preview-modus aan waarin ze zijn gemaakt).</sub>

## Eerste start

De eerste keer dat je het opent (en één keer na een update), doorloopt een korte **Start setup** elke instelling, één scherm per keer. Er verandert niets tenzij je het verandert; **Sla de start setup over** laat alles zoals het is, en Instellingen → Start setup → **Voer de start setup opnieuw uit** toont het opnieuw. **Vraag voor het afsluiten** (Instellingen, uit) zorgt ervoor dat de X en Afsluiten eerst om bevestiging vragen.

## Wat het doet

- **Coin flip and dice:** d3 to d20: roep kop of munt op, *Best of 3*, een ingebouwd muntgeluid of je eigen, statistieken en de laatste 10 flips en worpen.
- **Random timer:** gaat af ergens tussen een kortste en een langste tijd (snelle bereiken: 5–20 s, 30 s–3 min, 1–10 min, 10–30 min). Optioneel: houd de tijd geheim, herhaal automatisch, start het wanneer je een flip of worp wint.
- **Timers:** meerdere tegelijk, presets (pauzes, lunch, willekeurig, aangepast), categorieën en notities; *Opslaan als preset* voor je eigen.
- **Alarmen:** op tijd en weekdag; ze gaan af, zelfs als de app gesloten is.
- **Timer log:** alles wat je getimed, gegroepeerd per dag, met zoeken, categorieën, een archief, *Kopieer als CSV* en een *tijd per categorie* grafiek.
- **When time's up:** laat het scherm knipperen, pop-up bovenop, trillen-only, je eigen alarmgeluiden (in volgorde of willekeurig), alarmvolume.
- **While a timer runs:** houd het scherm aan, tray-opties (Windows en Linux); open de app opnieuw als deze gesloten is, een zwevende bubble en een startschermwidget (Android only: op een pc worden die schakelaars niet weergegeven).
- **Keyboard:** **Space** flipt of rolt, **Enter** start / stopt de timer.
- **Updates:** *Controleer op updates* (Windows) of omlaag trekken (Android). Wanneer er een gevonden wordt: **Nu installeren** of **Later**; er wordt niets gedownload zonder een klik. *Controleer op updates wanneer de app opent* en *Installeer updates automatisch* zijn optioneel (uit): met beide aan wordt een update die gevonden wordt wanneer de app opent geïnstalleerd zonder een druk op de knop. *Installeer direct wanneer ik op Controleer op updates druk* (Instellingen → Updates, uit) installeert een versie die een controle die je gestart hebt vindt.
- **Start with Windows** (Linux: *Start wanneer ik inlog*, optioneel, uit): opent verborgen wanneer je inlogt.
- **Your look:** Licht, Donker en AMOLED thema's, tekstgrootte.
- **The coin sound:** "Coin Flip" by EricsSoundschmiede on [Freesound](https://freesound.org/people/EricsSoundschmiede/sounds/709261/), CC0 (public domain); zie [SOUND-LICENSE.txt](SOUND-LICENSE.txt). Ingebouwd in de app.

**Everything starts off.** Elke schakelaar in Instellingen staat de eerste keer dat je het opent uit, en de app gaat niet online totdat je op iets drukt. Het thema volgt de licht / donker instelling van je apparaat totdat je er een kiest.

## Downloaden en uitvoeren

### Windows 10 / 11 (64-bit)
1. Download **`aGoldenTimer.exe`** van de [nieuwste release](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest).
2. Voer het uit. Er hoeft niets geïnstalleerd te worden.
3. Het bestand is niet code-ondertekend (dat kost elk jaar geld), dus Windows kan zeggen *"Windows heeft je PC beschermd"*: klik **Meer informatie → Desondanks uitvoeren**. Om er zeker van te zijn dat het bestand echt van deze code is gebouwd, bekijk [Het zelf controleren](#checking-it-yourself).

### Linux (64-bit)
1. Download **`aGoldenTimer.AppImage`** van de [nieuwste versie](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest).
2. Maak het uitvoerbaar: rechtsklik → Eigenschappen → *Sta toe dat het bestand als programma wordt uitgevoerd*, of `chmod +x aGoldenTimer.AppImage`.
3. Open het. Er hoeft niets te worden geïnstalleerd, geen beheerdersrechten nodig. Als het niet opent, start het dan vanaf een terminal om te zien waarom; sommige systemen hebben FUSE 2 nodig voor AppImages (Ubuntu 24.04 of nieuwer: `sudo apt install libfuse2t64`).

### Android 7 of nieuwer
1. Download **`aGoldenTimer.apk`** van de [nieuwste release](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) op je telefoon.
2. Open het en sta je browser toe apps te installeren wanneer Android dit vraagt.
3. Installeer. Updates komen enkel van deze repo.

Of installeer het via [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), dat elke aGolden app installeert en bijwerkt.

De .exe en de AppImage draaien vanaf elke map waarin je ze plaatst, en je kunt ze op elk moment verplaatsen: wat de app bewaart, staat in
zijn eigen map (zie [Where it keeps things](#where-it-keeps-things)), nooit ernaast.

## Waar het dingen bewaart

- **Windows:** alles wat de app bewaart, staat in één map van je eigen Windows-account, `C:\Users\<you>\aGolden\aGoldenTimer`:
  `Settings` (je timers, alarmen, logboek en instellingen), `Files` (wat je opslaat) en, als de app een helperprogramma nodig heeft, `bin` (gecontroleerd aan de hand van de
  SHA-256 vóór elke start; er wordt niets uitgevoerd vanuit een tijdelijke map). Alleen je account kan het openen, dus elk account
  op een gedeelde pc heeft zijn eigen.
- **Linux:** hetzelfde, in `~/aGolden/aGoldenTimer`.
- **Android:** timers en instellingen blijven binnen de app; bestanden die je opslaat, gaan naar `Documents/aGoldenApps/aGoldenTimer`.
- **De .exe (of AppImage) kan in elke map staan** en je kunt hem op elk moment verplaatsen: er hangt niets af van waar hij staat. Hij verplaatst zich nooit
  vanzelf.

### Overstappen van een eerdere versie (1.3 of ouder) op een computer

De eerdere versie bewaarde haar gegevens ergens anders. De eerste keer dat deze versie opent, kopieert ze je timers, je logboek en
je instellingen daarvandaan en laat ze de oude map precies zoals die is:

- **Windows:** `%APPDATA%\aGoldenTimer.exe` (type that in the File Explorer address bar).
- **Linux:** `~/.local/share/aGoldenTimer`.

Zodra de nieuwe versie je timers en logboek toont, wordt die oude map niet meer gebruikt en kan ze worden verwijderd. De download is groter dan voorheen (de app draait nu in dezelfde shell als de andere aGolden-apps).

## Waar het op uw PC mee in aanraking komt

### Windows
| | |
|---|---|
| **Leest** | Alleen zijn eigen gegevens, en de geluidsbestanden die je kiest voor alarmen. |
| **Notities van aGoldenHub** | Terwijl de app draait, zoekt hij ongeveer twee keer per seconde naar twee kleine notitiebestanden in zijn eigen `Settings` map: `quit.txt`, achtergelaten door [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) voordat hij de app bijwerkt, deïnstalleert of sluit, of door een tweede kopie van deze app wanneer je daar **Geforceerd sluiten** kiest (de geopende kopie sluit dan op de normale manier), en `raise.txt`, achtergelaten door aGoldenHub wanneer je daar op de app klikt terwijl deze al open is (hij komt naar voren). De app verwijdert de notitie en leest er niets uit; hij verwijdert ook een overgebleven notitie bij het opstarten. Er gaat niets online. |
| **Schrijft** | `C:\Users\<you>\aGolden\aGoldenTimer\Settings` (timers, alarmen, logboek, instellingen) en `Files` ernaast (wat je opslaat). Tijdens een update die je kiest: de nieuwe `.exe` naast de oude, verwisseld door de eigen opdrachtprompt van Windows (zie [Pop-ups en opdrachtvensters](#pop-ups-and-command-windows)). |
| **Wijzigingen aan Windows** | Alleen als je *Starten met Windows* inschakelt: één vermelding in de opstartlijst van je gebruiker (Taakbeheer → Opstartapps), verwijderd wanneer je het uitschakelt. |
| **Administratorrechten** | Nooit gevraagd. |

### Linux
| | |
|---|---|
| **Leest** | Alleen zijn eigen gegevens en de geluidsbestanden die je kiest voor alarmen. |
| **Schrijft** | `~/aGolden/aGoldenTimer/Settings` (timers, alarmen, logboek, instellingen) en `Bestanden` ernaast. Tijdens een update die je kiest installeert: de nieuwe `.AppImage` naast de oude, die ter plaatse wordt verwisseld. |
| **Wijzigingen aan je systeem** | Alleen als je *Start bij inloggen* inschakelt: één bestand in `~/.config/autostart`, verwijderd wanneer je het uitschakelt. |
| **Administratorrechten** | Nooit gevraagd. |

### Android
| | |
|---|---|
| **Leest** | Alleen zijn eigen gegevens en de geluidsbestanden die je kiest. |
| **Schrijft** | Zijn eigen privéopslag; bestanden die je opslaat in `Documents/aGoldenApps/aGoldenTimer`. |
| **Rechten** | Internet; een voorgrondservice en notificaties (lopende timers en alarmen); exacte alarmen; het volledige scherm alarm; weergave over andere apps (zwevend bubbeltje, *Toon bovenop*); trillen; opstarten (breng je alarmen terug na een herstart); zijn eigen updates installeren (Android vraagt). |
| **Root (optioneel)** | Alleen als je het toestaat: opent de app opnieuw na het opnieuw opstarten van de telefoon, of als deze werd gesloten terwijl een timer loopt (`am start`). |

## Wat het via het internet verstuurt

**Op zichzelf:** niets. Het controleert alleen op updates wanneer je op *Controleer op updates* (Windows en Linux) of naar beneden trekt (Android) drukt, of elke keer dat het opent als je *Controleer op updates bij het openen van de app* inschakelt. Een update wordt alleen gedownload wanneer je op **Nu installeren** drukt, of automatisch als je *Updates automatisch installeren* inschakelt (voor de controle bij het openen) of *Direct installeren wanneer ik op Controleer op updates druk* (voor een controle die je start).

Alles anders gebeurt alleen wanneer je de functie gebruikt:

- **Updatecontroles:** `github.com`: waar het adres van de "nieuwste release" van deze repo naar verwijst (dat is de nieuwste versie), en de directe downloadlink van het bestand wanneer je op **Nu installeren** drukt. GitHub telt geen van beide mee voor de uurgrens; als het ooit "te veel" zegt, laat de app je weten wanneer je het opnieuw kunt proberen.
- **Lettertypen:** geen. Alfa Slab One, Barlow en JetBrains Mono zijn ingebouwd in de app (SIL Open Font License, zie [FONTS-LICENSE.md](FONTS-LICENSE.md)).

- **De aGoldenHub kaart en balk** (Instellingen → aGoldenHub): de kaart toont een van de andere publieke aGolden apps, met een link naar
  [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public); **Toon de aGoldenHub balk onderaan de app** (standaard uitgeschakeld) voegt een balk toe die erdoorheen gaat. Beide zijn
  gewone links: er wordt niets geladen of verzonden totdat je op een klikt.

Dit is de volledige lijst van adressen in de code. Er is geen account, geen advertenties, geen analyses en geen logserver.

## Pop-ups en opdrachtvensters

Elke vraag en bericht is een eigen pop-up van de app, met een eigen uitstraling. Een opdrachtvenster verschijnt slechts in twee gevallen, en een pop-up in de app kondigt dit eerst aan, met wat het doet: tijdens de installatie van een update (**Update naar v…**, **Geforceerde update**, of **Direct installeren wanneer ik op Controleer op updates druk**: de eigen opdrachtprompt van Windows wacht tot de app sluit, plaatst de nieuwe versie in plaats van de oude .exe, opent de app opnieuw en sluit zichzelf), en voor **Reset de app** / **Verwijderen** in de Gevaarzone (het voltooit de taak zodra de app is gesloten).

**Geforceerd sluiten** (aangeboden wanneer je een tweede exemplaar opent terwijl er al één openstaat): als het openstaande exemplaar als administrator wordt uitgevoerd en Windows weigert het te sluiten, geeft een pop-up dit aan en vraagt het eerst. Pas na **Ja** start de app één keer Windows PowerShell zonder venster, om Windows om beheerdersrechten te vragen (Windows toont zijn eigen vraag) en dat exemplaar te sluiten; er wordt niets anders uitgevoerd. **Nee** laat alles zoals het is.

De vraag **Sluiten…?** (weergegeven wanneer **Vraag voor het sluiten** is ingeschakeld) heeft een vakje **Niet nogmaals vragen**: het aanvinken en drukken op **Sluiten** schakelt **Vraag voor het sluiten** uit, en Instellingen schakelt het weer in. Geen andere pop-up heeft zo'n vakje; de Gevaarzone en alles wat bestanden verplaatst of verwijdert vragen elke keer.

## Zelf controleren

- **The code:** alles waar de app op draait staat in deze repo (`desktop/` voor Windows en Linux, `app/` voor Android).
- **Built by GitHub:** elke release wordt gemaakt door GitHub Actions van deze code ([`.github/workflows/build.yml`](.github/workflows/build.yml)), op GitHub's eigen machines; er wordt niets handmatig geüpload. Elke release noemt de commit en linkt naar de exacte build.
- **Signed attestations:** GitHub ondertekent een overzicht van welke build elk bestand heeft gemaakt. Met de [GitHub CLI](https://cli.github.com):

  ```
  gh attestation verify aGoldenTimer.exe -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.apk -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.AppImage -R SirGoldenTaco/agoldentimer-public
  ```

- **SHA-256 en VirusTotal:** bij elke release staat de SHA-256 van elk bestand vermeld en een link naar de VirusTotal scan (ongeveer 70 antivirus engines).
- **Geen logserver:** de app heeft geen adres waarnaar logs of rapporten worden gestuurd.
- **De Android signing key** behoort uitsluitend tot de aGolden publieke edities; de certificaatnaam vermeldt geen persoon (`CN=aGolden public edition`).
- **Zelf bouwen:** fork de repo en voer de *Build apps* workflow uit, of op je PC:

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

> ⚠️ **Reset the app** en **Verwijderen** kunnen niet ongedaan gemaakt worden: ze verwijderen je timers, alarmen, hun logboek en de instellingen. **Bestanden die je hebt opgeslagen blijven behouden**, tenzij je de onderstaande vakje aanvinkt.

**Vanuit de app:** Instellingen → **Gevaarlijke zone** (donkerrood, ingeklapt tot je het opent). Druk 3 keer op een knop, dan vraagt de app het nog een keer en laat precies zien wat er gaat en wat er blijft; er gebeurt niets tenzij je Ja zegt.

- **Reset the app** leegt de `Settings` map en opent deze opnieuw.
- **Uninstall** verwijdert de `Settings` en `bin` mappen, de snelkoppelingen en bij het opstarten van Windows (Linux: bij inloggen), en vertelt je
  waar de .exe zich bevindt (deze wordt ook verwijderd, maar alleen als hij zich in de map van de app bevindt; anders moet je hem zelf verwijderen).
  **Files you saved stay**, tenzij je **Ook mijn opgeslagen bestanden verwijderen (N bestanden, X MB)** aanvinkt (standaard niet aangevinkt). Een map die je zelf hebt gekozen blijft altijd behouden. De map van de app verdwijnt alleen als er niets meer in zit.

**Handmatig:**

**Windows:** Sluit het (ook van het systeemvak) en verwijder `aGoldenTimer.exe` waar je het ook hebt geplaatst, en vervolgens `C:\Users\<you>\aGolden\aGoldenTimer`
(de `Files` map bevat wat je hebt opgeslagen: bewaar deze als je hem wilt behouden). Als je *Start with Windows* hebt ingeschakeld, schakel het dan eerst uit. De map `%APPDATA%\aGoldenTimer.exe` van de eerdere versie kan ook verwijderd worden, als deze nog bestaat.

**Linux:** Sluit het (ook van het systeemvak) en verwijder `aGoldenTimer.AppImage`, en vervolgens `~/aGolden/aGoldenTimer` (en de map `~/.local/share/aGoldenTimer` van de eerdere versie, als deze nog bestaat). Als je *Start when I sign in* hebt ingeschakeld,
schakel het dan eerst uit (of verwijder het bestand in `~/.config/autostart`).

**Android:** Instellingen → Gevaarlijke zone → **Uninstall** (met hetzelfde vakje: wanneer aangevinkt, worden je opgeslagen bestanden in
`Documents/aGoldenApps/aGoldenTimer` direct verwijderd, zelfs als je vervolgens de eigen verwijdering van Android annuleert), of verwijder het zoals elke app (houd het pictogram ingedrukt → Verwijderen): de instellingen en sleutels verdwijnen ermee; bestanden die je hebt opgeslagen in
`Documents/aGoldenApps/aGoldenTimer` blijven behouden.

## Notes

- Windows 10 / 11 (64-bit), Linux (64-bit) en Android 7 of nieuwer.
- Alarmen gaan af wanneer de app gesloten is op Android; op Windows en Linux moet de app actief zijn (in het systeemvak is voldoende).
- Een hobbyproject, aangeboden zoals het is, zonder garantie.
- Een bug gevonden? [Open een issue](../../issues/new/choose) (houd persoonlijke gegevens eruit). Een beveiligingsprobleem? Bekijk [SECURITY.md](.github/SECURITY.md).

## Wat er veranderd is

Zie [CHANGELOG.md](CHANGELOG.md). Elke release bevat ook een lijst met gewijzigde bestanden ten opzichte van de vorige, met een link naar de regel-voor-regel vergelijking.

## Licence

[MIT](LICENSE).

## About

Timers, alarmen, een willekeurige timer, muntworpen en dobbelstenen, op Windows, Linux en Android. Alles blijft op jouw apparaat. Geen account, geen tracking. ⏰🛡️
