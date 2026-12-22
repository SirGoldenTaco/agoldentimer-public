<!-- source-sha256: b7163be405a053b578472ce8ee429bb509ec3044e7892198678d4519cfcf9766 -->
> Deze pagina is automatisch vertaald en kan fouten bevatten. De Engelse pagina is de referentie: [README.md](README.md).

# aGoldenTimer

Timers, een stopwatch, alarmen, een willekeurige timer, muntwerpen, dobbelstenen en lijsten om uit te kiezen, op Windows, Linux en Android. Alles blijft op je apparaat.

Gratis en open source. De downloads worden gebouwd vanuit de code in deze repository door GitHub, en je kunt dat zelf controleren (zie [Zelf controleren](#checking-it-yourself)).

## Talen

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 talen: English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 and 繁體中文. Alle talen behalve Engels zijn vertaald met een lokaal AI-model en vervolgens
gecontroleerd: enkele regels kunnen in het Engels blijven of wat stug klinken. Correcties zijn welkom (open een issue).

De app opent in de taal van je apparaat als deze beschikbaar is, anders in het Engels. **Instellingen → Taal** wijzigt dit op elk moment: een menu dat je kunt inklappen, met een zoekvak, waarbij elke taal in de eigen naam wordt weergegeven. Alle tekst bevindt zich in de app zelf (`app/src/main/assets/lang/`): er wordt niets online vertaald en er wordt niets gedownload.

## Speciale dank

- **Leyley** ([@ThatGirlLeyley](https://github.com/ThatGirlLeyley)): menselijk brein, testen & ideeën
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): menselijk brein, testen & ideeën
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): menselijk brein, testen & ideeën
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): menselijk brein, testen & ideeën

## Voorbeeld

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-coin-dark.png"><img src="docs/screenshots/timer-coin-dark.png" width="420" alt="Munt, dobbelstenen en willekeurige timer"></a><br><b>Munt, dobbelstenen en willekeurige timer</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-timers-light.png"><img src="docs/screenshots/timer-timers-light.png" width="420" alt="Timers en log"></a><br><b>Timers en log</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-settings-dark.png"><img src="docs/screenshots/timer-settings-dark.png" width="420" alt="Instellingen (elke optie)"></a><br><b>Instellingen (elke optie)</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-phone-amoled.png"><img src="docs/screenshots/timer-phone-amoled.png" width="220" alt="Op Android (AMOLED)"></a><br><b>Op Android (AMOLED)</b></td></tr>
</table>

<sub>De schermafbeeldingen zijn de eigen interface van de app, gemaakt met deze code (het kleine *Web* / *Android*-label naast de naam is de voorschouwmodus waarin ze zijn gemaakt).</sub>

## Eerste start

De eerste keer dat je het opent (en een keer na een update), gaat een korte **Start setup** door alle instellingen: een pad van stappen waar je doorheen kunt springen, met de instellingen van elke stap als grote kaarten met wat je hebt gewijzigd en **Ongedaan maken**, Terug en Volgende altijd zichtbaar. Er verandert niets tenzij jij het wijzigt; **Start setup overslaan** laat alles zoals het is, en Instellingen → Start setup → **Start setup opnieuw uitvoeren** toont het opnieuw. **Vragen bij afsluiten** (Instellingen, uit) zorgt ervoor dat het kruisje en Afsluiten eerst vragen.

Op Windows en Linux, wanneer een andere aGolden-app op deze computer zijn keuzes heeft opgeslagen, biedt de start setup **Instellingen overnemen van een andere aGolden-app** (uit) aan: deze neemt het thema, de taal, de aGoldenHub-balk en de vensterschakelaars van die app over. Er worden alleen de kleine `look.json`-bestanden van die apps gelezen, en er verlaat niets de computer.

## Wat het doet

- **Muntworp, dobbelen en lijsten:** d3 tot d20, meerdere dobbelstenen tegelijk en een getal om op te tellen of af te trekken; roep kop of munt, *Best of 3, 5 or 7*, je eigen woorden voor de twee kanten van de munt (Instellingen → Munt), een ingebouwde muntsound of je eigen. **Lijst**: je eigen lijsten om er eentje uit te kiezen, met *Kies dezelfde keuze niet twee keer* (tot de lijst op is) en *Zet alles terug*. Statistieken (met je gewonnen roepen en je keuzes) en de laatste 10 worpen en rollen.
- **Willekeurige timer:** gaat af ergens tussen een kortste en een langste tijd (snelle bereiken: 5–20 s, 30 s–3 min, 1–10 min, 10–30 min). Optioneel: houd de tijd geheim, herhaal automatisch, start hem als je een worp of rol wint.
- **Timers:** meerdere tegelijk, presets (pauzes, lunch, willekeurig, aangepast), categorieën en notities; *Opslaan als preset* voor je eigen, elk met zijn eigen alarmsound als je wilt. Soorten: een duur, een willekeurige duur binnen een bereik, **Tot een tijd** (ringt op een tijdstip van de dag), **Stopwatch** (telt op; *Lap* noteert de tijd tot nu toe, en de lappen gaan in de notitie van het logboek) en **Volgorde** (stappen, één per regel, minuten dan een naam, zo vaak op rij als je wilt). **Wanneer het eindigt:** alleen ringen, ringen en opnieuw starten, of ringen en dan een van je presets starten.
- **⛶ Volledig scherm:** een lopende timer of de willekeurige timer neemt het hele scherm in (Esc verlaat).
- **Alarmen:** op tijd en dag van de week; ze ringen zelfs wanneer de app gesloten is (Android). Het volgende alarm wordt onder Alarmen getoond.
- **Timer logboek:** alles wat je getimed hebt, gegroepeerd per dag, met zoekfunctie, categorieën, een archief, *Kopiëren als CSV*, een *tijd per categorie*-grafiek, *Tijd per dag* (7 dagen, 30 dagen of maandweergave) en een **dagdoel** in minuten voor elke categorie (leeg: geen).
- **Als de tijd om is:** grote flipkaarten op 00:00 die rood gloeien, met **Nog 5 min uitstellen** en **Opnieuw starten** (Space of Esc sluit, S stelt uit). Flits het scherm, toon bovenaan, alleen vibreren, je eigen alarmsounds (in volgorde of willekeurig), alarmvolume.
- **Tijdens het lopen van een timer:** houd het scherm wakker. Windows en Linux: systeemvakopties, **▣ Klein venster** (één timer in een klein venster dat boven je andere vensters blijft, ook een spel in een venster zonder rand) en *Toon de dichtstbijzijnde timer op het taakbalkpictogram, in de venstertitel en in het systeemvak* (uit). Android: heropen de app als deze gesloten is, een zwevende bubble (een tik opent de app, ingedrukt houden stopt de timer die deze toont) en een widgetscherm op het startscherm (op een PC worden die schakelaars niet getoond).
- **Toetsenbord:** **Space** worpt of rolt, **Enter** start / stopt de timer. Windows en Linux: **Sneltoetsen** (Instellingen) die overal werken, zelfs terwijl een spel voorop staat: *Werp, rol of kies*, *Start mijn laatste preset* en *Pauzeer of hervat alles*. Er is niets ingesteld totdat je er een instelt. Ze worden doorgegeven aan de eigen hotkey-service van het systeem: de app wordt alleen geïnformeerd wanneer precies die combinatie wordt ingedrukt, en geen andere toets wordt bewaakt.
- **Updates:** *Controleer op updates* (Windows en Linux) of omlaag vegen (Android); een scherm toont elke stap, met wat er nu gebeurt bovenaan. Wanneer er een wordt gevonden: **Nu installeren** of **Later**; er wordt niets gedownload zonder een klik. Een update wacht terwijl een aftelling loopt of een alarm ringt (installeren herstart de app), en een download die wordt afgebroken, geen programma is, of niet past op een vol disk wordt geweigerd en zegt waarom. *Controleer op updates bij het openen van de app* en *Updates automatisch installeren* zijn optioneel (uit): met beide aan, wordt een update die wordt gevonden wanneer de app opent geïnstalleerd zonder een druk. *Direct installeren wanneer ik op Controleer op updates druk* (Instellingen → Updates, uit) installeert een versie die een controle die je start vindt.
- **Starten met Windows** (Linux: *Start wanneer ik inlog*, optioneel, uit): opent verborgen wanneer je inlogt.
- **Je uiterlijk:** hetzelfde als de andere aGolden apps. Lichte, Donkere en AMOLED-thema's, tekstgrootte (de echte zoom van het venster: met grote tekst legt de app zichzelf uit als een kleiner venster, en de bovenste rij blijft één rij). Op een computer zit elke tab in kolommen zo hoog als het venster; op een telefoon of tablet zijn de tabs een balk langs de onderkant met pictogrammen, en wordt elke tab in volledige grootte getoond en gescrollt. Veeg naar links of rechts om van tab te wisselen op een touchscherm. In het systeemvak of geminimaliseerd rust het alleen-tekenen werk (timers en alarmen houden vol tempo).
- **Instellingen:** in een breed venster is elke groep een kaart, in 2 of 3 kolommen, met één zoekbalk bovenaan (vindt ook nabije matches), en Updates en het Gevaarzone-gedeelte over de onderkant. **Waar de app staat** (Windows en Linux) toont de .exe (AppImage) met **Toon** en **Verplaatsen…** (Starten met Windows en je sneltoetsen volgen het).
- **Instellingen → AI/Internet:** eerst in Instellingen. **Internet** staat uit: terwijl het uit is, gaat niets in de app online behalve updatecontroles (die hebben hun eigen schakelaars), en WebDAV-kopieën van Backup wachten. De **Wie antwoordt ✨**-opties eronder zijn hetzelfde in elke aGolden app en starten op **Uit**; deze app heeft geen ✨-knop, dus het vraagt nooit iets aan een AI.
- **Backup (Windows en Linux, optioneel, uit):** het bewaarpictogram naast Instellingen. Een kopie van de instellingen van de app, met je timers, presets en logboek (je sleutels alleen in een met een wachtwoord vergrendelde kopie), gaat naar de locaties die je kiest: **een map** (OneDrive-, Google Drive- of Dropbox-mappen werken ook), **een USB-stick** (gekopieerd wanneer deze is aangesloten) of **WebDAV / Nextcloud** (alleen terwijl Internet aan is), elke wijziging, een keer per dag of alleen wanneer je drukt. **Vergrendelen met een wachtwoord** versleutelt de kopie (AES-256-GCM, sleutel uit je wachtwoord met scrypt); **Vergelijken** toont wat een kopie zou wijzigen en **Terughalen** herstelt het (alleen de eigen instellingen van de app, na een kopie van hoe het nu is).
- **Logboeken (Windows en Linux):** de app houdt een korte lijst van zijn eigen fouten bij op deze computer alleen (`Settings\logs\errors.txt`, maximaal 512 KB, één oudere bestand bewaard; Reset leegt het). Er wordt niets verzonden. **Mijn logboeken exporteren** bewaart een kopie met eerst persoonlijke details eruit gehaald (je gebruikersnaam, de naam van deze computer, je thuismap, e-mail- en internetadressen, sleutels) en toont deze voordat je hem bewaart.
- **De muntsound:** "Coin Flip" door EricsSoundschmiede op [Freesound](https://freesound.org/people/EricsSoundschmiede/sounds/709261/), CC0 (publiek domein); zie [SOUND-LICENSE.txt](SOUND-LICENSE.txt). Ingebouwd in de app.

**Alles begint uitgeschakeld.** Elke schakelaar in Instellingen staat de eerste keer dat je de app opent op uit, en de app gaat niet online totdat je iets indrukt. **Internet** (Instellingen → AI/Internet) begint uitgeschakeld, **Wie antwoordt ✨** begint op **Uit**, **Backup** staat uit, er is geen sneltoets ingesteld en logboeken worden alleen op deze computer bewaard. Het thema volgt de lichte/donkere instelling van je apparaat totdat je er zelf een kiest.

## Downloaden en starten

### Windows 10 / 11 (64-bit)
1. Download **`aGoldenTimer.exe`** van de [nieuwste release](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest).
2. Voer het uit. Er hoeft niets geïnstalleerd te worden.
3. Het bestand is niet code-ondertekend (dat kost elk jaar geld), dus Windows kan *"Windows heeft je pc beschermd"* tonen: klik op **Meer info → Alsnog uitvoeren**. Om zeker te zijn dat het bestand echt is gebouwd uit deze code, zie [Zelf controleren](#checking-it-yourself).

### Linux (64-bit)
> **Het Linux-bestand is voorlopig weggehaald.** Dat van versie 1.10 is op 22 december 2026 weggehaald, omdat een van de ongeveer 70 virusscanners het heeft gemeld. Het lijkt vals alarm, maar het blijft weg tot de oorzaak gevonden en opgelost is. De stappen hieronder werken weer zodra het terug is. [Details](https://github.com/SirGoldenTaco/agoldentimer-public/releases/tag/v1.10).

1. Download **`aGoldenTimer.AppImage`** van de [laatste release](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest).
2. Maak het uitvoerbaar: rechtermuisknop → Eigenschappen → *Bestand als programma uitvoeren*, of `chmod +x aGoldenTimer.AppImage`.
3. Open het. Niets te installeren, geen beheerdersrechten nodig. Als het niet opent, start het dan vanuit een terminal om de reden te zien; sommige systemen hebben FUSE 2 nodig voor AppImages (Ubuntu 24.04 of nieuwer: `sudo apt install libfuse2t64`).

### Android 7 or newer
1. Download **`aGoldenTimer.apk`** from de [nieuwste release](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) op je telefoon.
2. Open het en geef je browser toestemming om apps te installeren wanneer Android dit vraagt.
3. Installeer. Updates komen uitsluitend vanuit deze repo.

Of installeer het via [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), die elke aGolden-app installeert en bijwerkt.

De .exe en de AppImage draaien vanuit elke map waarin je ze plaatst, en je kunt ze op elk moment verplaatsen: wat de app bewaart, staat in
zijn eigen map (zie [Waar het dingen bewaart](#where-it-keeps-things)), nooit ernaast.

## Waar het zijn gegevens bewaart

- **Windows:** alles wat de app bewaart, staat in één map van je eigen Windows-account, `C:\Users\<you>\aGolden\aGoldenTimer`:
  `Settings` (je timers, alarmen, log en instellingen, sleutels en wachtwoorden als je er welke toevoegt, versleuteld, en `logs` met de eigen fouten), `Files` (wat je opslaat), `Backups` (alleen als je Backup gebruikt) en, als de app een hulpprogramma nodig heeft, `bin` (gecontroleerd op de
  SHA-256 vóór elke start; er wordt niets uitgevoerd vanuit een tijdelijke map). Alleen je account kan het openen, dus elk account
  op een gedeelde PC heeft het zijne.
- **Linux:** hetzelfde, in `~/aGolden/aGoldenTimer`.
- **Android:** timers en instellingen blijven binnen de app; bestanden die je opslaat gaan naar `Documents/aGoldenApps/aGoldenTimer`.
- **De .exe (of AppImage) kan in elke map staan** en je kunt hem op elk moment verplaatsen: niets hangt af van waar hij staat. Hij verplaatst
  zich nooit zelf. Instellingen → **Waar de app staat** → **Verplaatsen…** doet het voor je: hij kopieert het bestand naar een map die je kiest,
  wijst *Start met Windows* en je snelkoppelingen (Bureaublad, Startmenu, taakbalk) naar het nieuwe bestand, start vanaf daar en
  verwijdert het oude bestand. Je timers, log en instellingen blijven waar ze zijn.
- **Sleutels en wachtwoorden (de WebDAV- en Backup-wachtwoorden, en een AI-sleutel als je er een toevoegt) worden versleuteld bewaard:** op Windows met de eigen bescherming van Windows voor je account (DPAPI), op Linux in de
  systeemkeyring (zonder keyring: alleen terwijl de app draait, dus je voert het de volgende keer opnieuw in).

### Overstappen van een eerdere versie (1.3 of ouder) op een computer

De eerdere versie bewaarde zijn gegevens op een andere locatie. De eerste keer dat deze versie wordt geopend, kopieert deze je timers, logboek en instellingen van daar, en laat de oude map ongewijzigd:

- **Windows:** `%APPDATA%\aGoldenTimer.exe` (typ dit in de adresbalk van Verkenner).
- **Linux:** `~/.local/share/aGoldenTimer`.

Zodra de nieuwe versie je timers en logboek toont, wordt die oude map niet meer gebruikt en kan deze worden verwijderd. De download is groter dan voorheen (de app draait nu in dezelfde shell als de andere aGolden-apps).

## Wat het op je pc aanraakt

### Windows
| | |
|---|---|
| **Leest** | Alleen zijn eigen gegevens en de geluidsbestanden die u kiest voor alarmen. Wanneer de startopzet opent: de `Settings\look.json` van de andere aGolden-apps (hun thema, taal, aGoldenHub-balk en vensterschakelaars), om **Instellingen overnemen uit een andere aGolden-app** aan te bieden; niets anders van hun kant. |
| **Notities van aGoldenHub** | Terwijl de app draait, kijkt hij ongeveer twee keer per seconde naar twee kleine notitiebestanden in zijn eigen `Settings`-map: `quit.txt`, achtergelaten door [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) voordat hij de app bijwerkt, deinstalleert of sluit, of door een tweede kopie van deze app wanneer u **Force close** kiest (de open kopie sluit dan op de normale manier), en `raise.txt`, achtergelaten door aGoldenHub wanneer u de app daar klikt terwijl deze al open is (hij komt naar voren). De app verwijdert de notitie en leest niets uit; hij verwijdert ook een achtergebleven notitie bij het opstarten. Niets gaat online. |
| **Schrijft** | `C:\Users\<you>\aGolden\aGoldenTimer\Settings` (timers, alarmen, logboek, instellingen, `look.json` met het thema, de taal en de vensterschakelaars van deze app, `logs` met zijn eigen fouten) en `Files` ernaast (wat u opslaat). Met Backup aan: `Backups` ernaast, en de locaties die u hebt gekozen. Tijdens een door u gekozen update: de nieuwe `.exe` naast de oude, ter plaatse verwisseld door het eigen opdrachtregelvenster van Windows (zie [Pop-ups en opdrachtvensters](#pop-ups-and-command-windows)). Met **Move…**: de .exe in de map die u hebt gekozen (de oude wordt dan verwijderd). |
| **Wijzigingen aan Windows** | Alleen als u *Start met Windows* inschakelt: één item in de opstartlijst van uw gebruiker (Taakbeheer → Opstartprogramma's), verwijderd wanneer u het uitschakelt. **Move…** wijst dat item en uw eigen snelkoppelingen naar de app (Bureaublad, Startmenu, taakbalk) naar het verplaatste bestand. Toetsenbordafkortingen die u instelt, worden geregistreerd bij de eigen sneltoetsenservice van Windows terwijl de app draait, en losgelaten wanneer hij afsluit. |
| **Beheerdersrechten** | Nooit gevraagd. |

### Linux
| | |
|---|---|
| **Leest** | Alleen zijn eigen gegevens en de geluidsbestanden die u kiest voor alarmen. Wanneer de startopmaak wordt geopend: de `Instellingen/look.json` van de andere aGolden-apps, om **Instellingen overnemen uit een andere aGolden-app** aan te bieden; niets anders van hen. |
| **Schrijft** | `~/aGolden/aGoldenTimer/Instellingen` (timers, alarmen, logboek, instellingen, `look.json`, `logs`) en `Bestanden` ernaast. Met Back-up aan: `Backups` ernaast, en de locaties die u hebt gekozen. Tijdens het installeren van een door u gekozen update: het nieuwe `.AppImage` naast het oude, ter plekke verwisseld. Met **Verplaatsen…**: het AppImage in de map die u hebt gekozen (het oude wordt dan verwijderd). |
| **Wijzigingen aan uw systeem** | Alleen als u *Start wanneer ik inlog* inschakelt: één bestand in `~/.config/autostart`, verwijderd wanneer u het uitschakelt (**Verplaatsen…** wijst het naar het verplaatste bestand). Sneltoetsen die u instelt, worden geregistreerd bij de eigen sneltoetsenservice van het bureaublad terwijl de app draait. |
| **Beheerdersrechten** | Worden nooit gevraagd. |

### Android
| | |
|---|---|
| **Leest** | Alleen zijn eigen gegevens en de geluidsbestanden die u kiest. |
| **Schrijft** | Naar zijn eigen privé-opslag; bestanden die u opslaat in `Documents/aGoldenApps/aGoldenTimer`. |
| **Machtigingen** | Internet; een voorgrondservice en meldingen (lopende timers en alarmen); exacte alarmen; het volledig scherm alarm; weergeven boven andere apps (zwevende bubble, *Pop up on top*); trillen; starten bij opstarten (brengt uw alarmen terug na een herstart); installeren van eigen updates (Android vraagt hierom). |
| **Root (optioneel)** | Alleen als u het toestaat: heropent de app na een herstart van de telefoon, of als deze werd gesloten terwijl een timer liep (`am start`). |

## Wat het via internet verstuurt

**Op zichzelf:** niets. Het controleert alleen op updates wanneer je op *Controleer op updates* drukt (Windows en Linux) of omlaag trekt (Android), of elke keer dat het opent als je *Controleer op updates bij het openen van de app* aanzet. Een update wordt alleen gedownload wanneer je op **Nu installeren** drukt, of op zichzelf als je *Updates automatisch installeren* aanzet (voor de controle bij het openen) of *Direct installeren wanneer ik op Controleer op updates druk* (voor een controle die je start).

Alles andere gebeurt alleen wanneer je de functie gebruikt:

- **Updatecontroles:** Windows en Linux: `github.com`: waar het adres van de "nieuwste release" van deze repo naartoe wijst (dat is de nieuwste versie), en de gewone downloadlink van het bestand wanneer je op **Nu installeren** drukt. GitHub telt geen van beide mee voor het uurlimiet; als het ooit "te veel" zegt, vertelt de app je het tijdstip om het opnieuw te proberen. Android: de nieuwste release van deze repo op `api.github.com`, en de downloadlink van het bestand op `github.com` wanneer je op **Nu installeren** drukt.
- **Lettertypen:** geen. Alfa Slab One, Barlow en JetBrains Mono zijn ingebouwd in de app (SIL Open Font License, zie [FONTS-LICENSE.md](FONTS-LICENSE.md)).
- **WebDAV / Nextcloud** (Windows en Linux), alleen als je Backup met een WebDAV-locatie en Internet aan hebt gezet: de back-upkopie, naar het adres dat je hebt ingetypt (het moet beginnen met `https://`).
- **Een AI-dienst** (Instellingen → AI/Internet, start op Uit). Deze app heeft geen ✨-knop en vraagt nooit iets aan een AI. Als je er toch een kiest, vraagt de kaart alleen om de lijst met modellen (OpenRouter, Andere dienst, Op deze PC) en, wanneer je op *Test de verbinding* drukt, stuurt het een korte test met je sleutel. **Claude:** `api.anthropic.com`; **OpenRouter:** `openrouter.ai`; **Andere dienst:** het adres dat je hebt ingetypt; **Op deze PC (Ollama):** `127.0.0.1:11434`, wat nooit je computer verlaat.

- **De aGoldenHub-kaart en -balk** (Instellingen → aGoldenHub): de kaart toont een van de andere openbare aGolden-apps, met een link naar
  [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public); **Toon de aGoldenHub-balk onderaan de app** (standaard uit) voegt een balk toe die door ze heen gaat. Beide zijn
  gewone links: er wordt niets geladen of verzonden totdat je erop klikt.

Dit is de volledige lijst met adressen in de code. Er is geen account, geen advertenties, geen analytics en geen logserver. Met **Internet** uit (Instellingen → AI/Internet, standaard uit), kunnen alleen de updatecontroles online gaan, en alleen zoals hierboven beschreven.

## Pop-ups en commando-vensters

Elke vraag en melding is een eigen pop-up van de app, met een eigen uiterlijk. Een commando-venster wordt alleen in twee gevallen getoond, en een in-app pop-up zegt dit eerst, met wat het doet: terwijl een update wordt geïnstalleerd (**Update to v…**, **Force update**, of **Install right away when I press Check for updates**: het eigen commando-venster van Windows wacht tot de app is gesloten, plaatst de nieuwe versie ter vervanging van de oude .exe, opent de app opnieuw en sluit zichzelf), en voor **Reset the app** / **Uninstall** in de Danger zone (het voltooit het werk nadat de app is gesloten).

**Force close** (aangeboden wanneer je een tweede kopie opent terwijl er al een open is): als de open kopie als beheerder draait en Windows het sluiten weigert, zegt een pop-up dit en vraagt het eerst. Pas na **Ja** start de app Windows PowerShell één keer, zonder venster, om Windows om beheerdersrechten te vragen (Windows toont zijn eigen vraag) en die kopie te sluiten; er wordt niets anders uitgevoerd. **Nee** laat alles zoals het is.

De vraag **Quit …?** (getoond wanneer **Ask before quitting** is ingeschakeld) heeft een **Don't ask again**-vakje: als je dit aanvinkt en **Quit** indrukt, wordt **Ask before quitting** uitgeschakeld, en Instellingen schakelt het weer in. Geen andere pop-up heeft zo'n vakje; de Danger zone en alles dat bestanden verplaatst of verwijdert, vraagt elke keer.

## Zelf controleren

- **De code:** alles wat de app uitvoert, staat in deze repo (`desktop/` voor Windows en Linux, `app/` voor Android).
- **Gemaakt door GitHub:** elke release wordt door GitHub Actions gemaakt uit deze code ([`.github/workflows/build.yml`](.github/workflows/build.yml)), op de eigen machines van GitHub; er wordt niets handmatig geüpload. Elke release noemt de commit en bevat een link naar de exacte build.
- **Ondertekende attestaties:** GitHub ondertekent een record van welke build elk bestand heeft gemaakt. Met de [GitHub CLI](https://cli.github.com):

  ```
  gh attestation verify aGoldenTimer.exe -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.apk -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.AppImage -R SirGoldenTaco/agoldentimer-public
  ```

- **SHA-256 and VirusTotal:** elke release bevat de SHA-256 van elk bestand en een link naar de VirusTotal-scan (ongeveer 70 antivirusengines).
- **Geen logserver:** de app heeft geen adres om logs of rapporten naar te sturen.
- **De Android-signeringsleutel** is uitsluitend voor de aGolden publieke edities; het certificaat noemt geen persoon (`CN=aGolden public edition`).
- **Zelf bouwen:** fork de repo en voer de *Build apps*-workflow uit, of op je PC:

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

## Verwijderen

> ⚠️ **Reset the app** en **Uninstall** zijn onomkeerbaar: ze verwijderen je timers, alarmen, hun logboek en instellingen, inclusief sleutels en foutlogboek. **Bestanden die je hebt opgeslagen blijven behouden**, tenzij je het vakje hieronder aanvinkt, net als de kopieën van Backup (`Backups` en de locaties die je hebt gekozen): verwijder deze zelf als je ze weg wilt.

**Via de app:** Instellingen → **Danger zone** (donkerrood, ingeklapt tot je het opent). Druk 3 keer op een knop, waarna de app
nog één keer vraagt en precies toont wat er gaat en wat blijft; er gebeurt niets tenzij je Ja zegt.

- **Reset the app** leegt de `Settings`-map en opent deze opnieuw.
- **Uninstall** verwijdert de `Settings`- en `bin`-map, de snelkoppelingen en het opstarten met Windows (Linux: bij inloggen), en geeft daarna aan
  waar de .exe staat (deze wordt alleen verwijderd als deze zich in de map van de app bevindt; anders verwijder je deze zelf).
  **Bestanden die je hebt opgeslagen blijven behouden**, tenzij je **Ook mijn opgeslagen bestanden verwijderen (N bestanden, X MB)** aanvinkt (standaard niet aangevinkt). Een map die
  je zelf hebt gekozen blijft altijd behouden, net als `Backups` als deze kopieën bevat (het pop-upvenster vermeldt dit onder *Deze blijven*). De map van de app wordt alleen verwijderd als er niets meer in overblijft.

**Handmatig:**

**Windows:** Sluit de app (ook via het systeemvak) en verwijder `aGoldenTimer.exe` waar je deze ook hebt geplaatst, daarna `C:\Users\<you>\aGolden\aGoldenTimer`
(de `Files`-map bevat wat je hebt opgeslagen en `Backups` de kopieën van Backup: bewaar deze als je ze wilt). Als je *Start with Windows* hebt ingeschakeld, schakel dit dan eerst uit. De map `%APPDATA%\aGoldenTimer.exe` van de eerdere versie kan ook weg, als deze nog aanwezig is.

**Linux:** Sluit de app (ook via het systeemvak) en verwijder `aGoldenTimer.AppImage`, daarna `~/aGolden/aGoldenTimer` (en `~/.local/share/aGoldenTimer` van de eerdere versie, als deze nog aanwezig is). Als je *Start when I sign in* hebt ingeschakeld,
schakel dit dan eerst uit (of verwijder het bestand in `~/.config/autostart`).

**Android:** Instellingen → Danger zone → **Uninstall** (met hetzelfde vakje: als dit is aangevinkt, worden je opgeslagen bestanden in
`Documents/aGoldenApps/aGoldenTimer` direct verwijderd, zelfs als je de eigen uninstall van Android daarna annuleert), of verwijder de app
zoals elke andere app (lang op het pictogram drukken → Uninstall): de instellingen en sleutels gaan er mee weg; bestanden die je hebt opgeslagen in
`Documents/aGoldenApps/aGoldenTimer` blijven behouden.

## Notities

- Windows 10 / 11 (64-bit), Linux (64-bit) en Android 7 of nieuwer.
- Alarmen gaan af als de app gesloten is op Android; op Windows en Linux moet de app draaien (in de tray is voldoende).
- Backup, Logs, **Waar de app staat**, het kleine venster, de taakbalktimer en sneltoetsen zijn alleen op Windows en Linux.
- Een hobbyproject, geleverd zoals het is, zonder garantie.
- Een bug gevonden? [Open een issue](../../issues/new/choose) (houd persoonlijke gegevens eruit). Een beveiligingsprobleem? Zie [SECURITY.md](.github/SECURITY.md).

## Wat er veranderd is

Zie [CHANGELOG.md](CHANGELOG.md). Elke release bevat ook een lijst met de bestanden die sinds de vorige release zijn gewijzigd, met een link naar de regel-voor-regelvergelijking.

## Licentie

[MIT](LICENSE).

## Over

Timers, een stopwatch, alarmen, een willekeurige timer, muntgooien, dobbelstenen en lijsten om uit te kiezen, op Windows, Linux en Android. Alles blijft op je apparaat. Geen account, geen tracking.
