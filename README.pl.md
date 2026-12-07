<!-- source-sha256: 79ae1c043eba983b9857cd87f9ee4b29e338df66091367e6360342478c11bf40 -->
> Ta strona została przetłumaczona maszynowo i może zawierać błędy. Wersją odniesienia jest strona po angielsku: [README.md](README.md).

# aGoldenTimer

Timery, alarmy, timer losowy, rzuty monetą i kostkami, na Windows, Linux i Android. Wszystko pozostaje na Twoim urządzeniu.

Darmowy i otwarty kod źródłowy. Pliki do pobrania są budowane z kodu w tym repozytorium przez GitHub, i możesz to sprawdzić sam (zobacz [Sprawdzenie tego samodzielnie](#checking-it-yourself)).

## Languages

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 języków: English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 i 繁體中文. Wszystkie poza angielskim zostały przetłumaczone za pomocą lokalnego modelu AI, a następnie sprawdzone: kilka linii może pozostać w języku angielskim lub brzmieć nieco sztywno. Poprawki mile widziane (otwórz zgłoszenie).

Aplikacja otwiera się w języku urządzenia, jeśli go posiada, w przeciwnym razie w języku angielskim. **Ustawienia → Język** zmienia go w dowolnym momencie: menu, które można zwinąć, z polem wyszukiwania, każdy język zapisany własną nazwą. Każdy tekst znajduje się w samej aplikacji (`app/src/main/assets/lang/`): nic nie jest tłumaczone online i nic nie jest pobierane.

## Specjalne podziękowania

- **Leyley** ([@blankedblaze-a11y](https://github.com/blankedblaze-a11y)): mózg, testy i pomysły
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): mózg, testy i pomysły
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): mózg, testy i pomysły
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): mózg, testy i pomysły

## Podgląd

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-coin-dark.png"><img src="docs/screenshots/timer-coin-dark.png" width="420" alt="Coin, dice and random timer"></a><br><b>Moneta, kostka i losowy licznik</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-timers-light.png"><img src="docs/screenshots/timer-timers-light.png" width="420" alt="Timers and log"></a><br><b>Liczniki i dziennik</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-settings-dark.png"><img src="docs/screenshots/timer-settings-dark.png" width="420" alt="Settings (every option)"></a><br><b>Ustawienia (każda opcja)</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-phone-amoled.png"><img src="docs/screenshots/timer-phone-amoled.png" width="220" alt="On Android (AMOLED)"></a><br><b>Na Androidzie (AMOLED)</b></td></tr>
</table>

<sub>Zrzuty ekranu przedstawiają własny interfejs aplikacji, utworzony z tego kodu (mała etykieta *Web* / *Android* obok jej nazwy wskazuje tryb podglądu, w którym zostały wykonane).</sub>

## Pierwsze uruchomienie

Za pierwszym uruchomieniem (i raz po aktualizacji) krótki **Start setup** przeprowadzi Cię przez każde ustawienie, ekran po ekranie. Nic się nie zmieni, chyba że to zmienisz; **Pomiń start setup** pozostawi wszystko bez zmian, a Ustawienia → Start setup → **Uruchom start setup ponownie** wyświetli go ponownie. **Zapytaj przed zamknięciem** (Ustawienia, wyłączone) spowoduje, że X i Zamknij najpierw poproszą o potwierdzenie.

## Co to robi

- **Rzut monetą i kostką:** d3 do d20: wywołaj orła lub reszkę, *Najlepszy z 3*, wbudowany dźwięk monety lub własny, statystyki i 10 ostatnich rzutów i wyników.
- **Losowy timer:** uruchamia się gdzieś pomiędzy najkrótszym a najdłuższym czasem (szybkie zakresy: 5–20 s, 30 s–3 min, 1–10 min, 10–30 min). Opcjonalnie: zachowaj czas w tajemnicy, automatyczne powtarzanie, uruchom go po wygranej w rzucie monetą lub kostką.
- **Timery:** kilka jednocześnie, ustawienia predefiniowane (przerwy, lunch, losowe, niestandardowe), kategorie i notatki; *Zapisz jako ustawienie predefiniowane* dla własnych.
- **Alarmy:** przez czas i dzień tygodnia; dzwonią nawet, gdy aplikacja jest zamknięta.
- **Dziennik timerów:** wszystko, co mierzono, pogrupowane według dnia, z wyszukiwaniem, kategoriami, archiwum, *Kopiuj jako CSV* i wykresem *czas według kategorii*.
- **Po upływie czasu:** migaj ekranem, wyskakuj na wierzch, tylko wibracje, własne dźwięki alarmów (w kolejności lub losowo), głośność alarmu.
- **Podczas działania timera:** utrzymuj ekran włączony, opcje paska zadań (Windows i Linux); ponownie otwórz aplikację, jeśli jest zamknięta, pływające okienko i widget na ekranie głównym (tylko Android: na komputerze te przełączniki nie są wyświetlane).
- **Klawiatura:** **Spacja** rzuca monetą lub kostką, **Enter** uruchamia / zatrzymuje timer.
- **Aktualizacje:** *Sprawdź dostępność aktualizacji* (Windows) lub przeciągnij w dół (Android). Po znalezieniu: **Zainstaluj teraz** lub **Później**; nic nie pobiera się bez kliknięcia. *Sprawdzaj dostępność aktualizacji przy uruchomieniu aplikacji* i *Instaluj aktualizacje automatycznie* są opcjonalne (wyłączone): przy obu włączonych, znaleziona aktualizacja przy uruchomieniu aplikacji jest instalowana bez naciśnięcia. *Zainstaluj od razu po naciśnięciu Sprawdź dostępność aktualizacji* (Ustawienia → Aktualizacje, wyłączone) instaluje wersję, którą znalazło sprawdzenie, które uruchomiłeś.
- **Uruchom z Windowsem** (Linux: *Uruchom przy logowaniu*, opcjonalne, wyłączone): otwiera się ukryty po zalogowaniu.
- **Twój wygląd:** Jasny, ciemny i motyw AMOLED, rozmiar tekstu.
- **Dźwięk monety:** "Coin Flip" autorstwa EricsSoundschmiede na [Freesound](https://freesound.org/people/EricsSoundschmiede/sounds/709261/), CC0 (domena publiczna); zobacz [SOUND-LICENSE.txt](SOUND-LICENSE.txt). Wbudowany w aplikację.

**Wszystko zaczyna się wyłączone.** Każdy przełącznik w Ustawieniach jest wyłączony za pierwszym uruchomieniem aplikacji, a aplikacja nie łączy się z Internetem, dopóki nie naciśniesz czegokolwiek. Motyw podąża za ustawieniem jasnego / ciemnego twojego urządzenia, dopóki nie wybierzesz własnego.

## Pobierz i uruchom

### Windows 10 / 11 (64-bit)
1. Pobierz **`aGoldenTimer.exe`** z [najnowszej wersji](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest).
2. Uruchom. Nic nie trzeba instalować.
3. Plik nie jest podpisany cyfrowo (to kosztuje pieniądze każdego roku), więc Windows może wyświetlić komunikat *"Windows chroni twój komputer"*: kliknij **Więcej informacji → Uruchom mimo wszystko**. Aby upewnić się, że plik został rzeczywiście zbudowany z tego kodu, zobacz [Sprawdzenie samodzielnie](#checking-it-yourself).

### Linux (64-bit)
1. Pobierz **`aGoldenTimer.AppImage`** z [najnowszej wersji](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest).
2. Uczyń go wykonywalnym: prawy przycisk myszy → Właściwości → *Zezwól na uruchamianie pliku jako programu*, lub `chmod +x aGoldenTimer.AppImage`.
3. Otwórz go. Nic nie trzeba instalować, nie są wymagane uprawnienia administratora. Jeśli się nie otwiera, uruchom go z terminala, aby zobaczyć przyczynę; niektóre systemy potrzebują FUSE 2 dla AppImages (Ubuntu 24.04 lub nowsze: `sudo apt install libfuse2t64`).

### Android 7 lub nowszy
1. Pobierz plik **`aGoldenTimer.apk`** z [najnowszej wersji](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) na swój telefon.
2. Otwórz go i zezwól przeglądarce na instalowanie aplikacji, gdy Android o to zapyta.
3. Zainstaluj. Aktualizacje pobierane są tylko z tego repozytorium.

Lub zainstaluj go z [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), który instaluje i aktualizuje wszystkie aplikacje aGolden.

Plik .exe i AppImage uruchamiają się z dowolnego folderu, w którym je umieścisz, i możesz je przenieść w dowolnym momencie: aplikacja przechowuje dane w
swoim własnym folderze (zobacz [Gdzie przechowuje dane](#where-it-keeps-things)), nigdy obok niego.

## Gdzie przechowuje dane

- **Windows:** wszystko, co aplikacja przechowuje, znajduje się w jednym folderze w Twoim koncie Windows, `C:\Users\<you>\aGolden\aGoldenTimer`:
  `Settings` (Twoje timery, alarmy, logi i ustawienia), `Files` (to, co zapisujesz) i, jeśli aplikacja potrzebuje programu pomocniczego, `bin` (sprawdzany pod kątem jego
  SHA-256 przed każdym uruchomieniem; nic nie jest uruchamiane z folderu tymczasowego). Tylko Twoje konto może go otworzyć, więc każde konto
  na współdzielonym komputerze ma swój własny.
- **Linux:** to samo, w `~/aGolden/aGoldenTimer`.
- **Android:** timery i ustawienia pozostają wewnątrz aplikacji; zapisane pliki trafiają do `Documents/aGoldenApps/aGoldenTimer`.
- **Plik .exe (lub AppImage) może znajdować się w dowolnym folderze** i możesz go przenieść w dowolnym momencie: nic od tego nie zależy. Nigdy
  nie przesuwa się samoczynnie.

### Przejście z wcześniejszej wersji (1.3 lub starszej) na komputerze

Wcześniejsza wersja przechowywała swoje dane w innym miejscu. Przy pierwszym uruchomieniu tej wersji, skopiuje Twoje timery, logi i
ustawienia z tego miejsca, pozostawiając stary folder nietknięty:

- **Windows:** `%APPDATA%\aGoldenTimer.exe` (wpisz to w pasku adresu Eksploratora Plików).
- **Linux:** `~/.local/share/aGoldenTimer`.

Gdy nowa wersja wyświetli Twoje timery i log, stary folder nie będzie już używany i można go usunąć. Pobranie jest
większe niż poprzednio (aplikacja działa teraz w tej samej powłoce co pozostałe aplikacje aGolden).

## Co dotyka w Twoim komputerze PC

### Windows
| | |
|---|---|
| **Odczytuje** | Tylko własne dane oraz pliki dźwiękowe, które wybierzesz dla alarmów. |
| **Informacje z aGoldenHub** | Podczas działania aplikacja sprawdza około dwa razy na sekundę obecność dwóch małych plików notatek w swoim folderze `Settings`: `quit.txt`, pozostawionego przez [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) przed aktualizacją, odinstalowaniem lub zamknięciem aplikacji, lub przez drugą kopię tej aplikacji, gdy wybierzesz **Wymuś zamknięcie** (otwarta kopia zamyka się wtedy normalnie), oraz `raise.txt`, pozostawionego przez aGoldenHub, gdy klikniesz aplikację tam, gdy jest już otwarta (przechodzi na pierwszy plan). Aplikacja usuwa notatkę i nic z niej nie odczytuje; usuwa również pozostałą przy starcie. Nic nie jest wysyłane online. |
| **Zapisuje** | `C:\Users\<you>\aGolden\aGoldenTimer\Settings` (timery, alarmy, log, ustawienia) oraz `Files` obok (co zapisujesz). Podczas aktualizacji, którą wybrałeś: nowy `.exe` obok starego, zamieniany przez wiersz poleceń Windows (zobacz [Okienka i okna poleceń](#pop-ups-and-command-windows)). |
| **Zmiany w Windows** | Tylko jeśli włączysz *Uruchom z Windowsem*: jeden wpis na liście autostartu użytkownika (Menedżer zadań → Aplikacje uruchamiane przy starcie), usuwany po wyłączeniu. |
| **Prawa administratora** | Nigdy nie są wymagane. |

### Linux
| | |
|---|---|
| **Reads** | Tylko własne dane oraz pliki dźwiękowe, które wybierzesz dla alarmów. |
| **Writes** | `~/aGolden/aGoldenTimer/Settings` (timery, alarmy, log, ustawienia) oraz `Files` obok. Podczas wybranej aktualizacji instaluje: nowy `.AppImage` obok starego, zamieniany w miejscu. |
| **Changes to your system** | Tylko jeśli włączysz *Uruchom przy logowaniu*: jeden plik w `~/.config/autostart`, usuwany po wyłączeniu. |
| **Administrator rights** | Nigdy nie wymagane. |

### Android
| | |
|---|---|
| **Odczytuje** | Tylko własne dane oraz pliki dźwiękowe, które wybierzesz. |
| **Zapisuje** | Własne prywatne miejsce przechowywania; pliki zapisywane w `Documents/aGoldenApps/aGoldenTimer`. |
| **Uprawnienia** | Internet; usługa działająca w tle i powiadomienia (działające timery i alarmy); dokładne alarmy; alarm pełnoekranowy; wyświetlanie nad innymi aplikacjami (pływająca bańka, *Wyświetlaj na górze*); wibracje; uruchamianie przy starcie (przywracanie alarmów po ponownym uruchomieniu); instalowanie własnych aktualizacji (pyta Android). |
| **Root (opcjonalnie)** | Tylko jeśli na to pozwolisz: ponownie otwiera aplikację po ponownym uruchomieniu telefonu lub jeśli została zamknięta podczas działania timera (`am start`). |

## Co wysyła przez internet

**Samo w sobie:** nic. Sprawdza dostępność aktualizacji tylko wtedy, gdy naciśniesz *Sprawdź aktualizacje* (Windows i Linux) lub przeciągniesz w dół (Android), albo za każdym razem, gdy się uruchomi, jeśli włączysz *Sprawdź aktualizacje przy uruchomieniu aplikacji*. Aktualizacja pobierana jest tylko wtedy, gdy naciśniesz **Zainstaluj teraz**, lub automatycznie, jeśli włączysz *Zainstaluj aktualizacje automatycznie* (dla sprawdzania przy uruchomieniu) lub *Zainstaluj od razu po naciśnięciu Sprawdź aktualizacje* (dla sprawdzania, które uruchamiasz).

Wszystko inne dzieje się tylko wtedy, gdy korzystasz z funkcji:

- **Sprawdzanie aktualizacji:** `github.com`: gdzie wskazuje adres „najnowszego wydania” tego repozytorium (czyli najnowsza wersja) oraz bezpośredni link do pobrania pliku po naciśnięciu **Zainstaluj teraz**. GitHub nie wlicza żadnego z nich do swojego limitu godzinowego; jeśli kiedykolwiek wyświetli komunikat „za dużo”, aplikacja poinformuje Cię, kiedy spróbować ponownie.
- **Czcionki:** brak. Alfa Slab One, Barlow i JetBrains Mono są wbudowane w aplikację (SIL Open Font License, zobacz [FONTS-LICENSE.md](FONTS-LICENSE.md)).

- **Karta i pasek aGoldenHub** (Ustawienia → aGoldenHub): karta wyświetla jedną z innych publicznych aplikacji aGolden, z linkiem do [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public); **Pokaż pasek aGoldenHub na dole aplikacji** (wyłączony domyślnie) dodaje pasek, który przechodzi przez nie. Obydwa to zwykłe linki: nic nie jest ładowane ani wysyłane, dopóki nie klikniesz jednego.

To kompletna lista adresów w kodzie. Nie ma konta, reklam, analizy ani serwera logów.

## Okna wyskakujące i okna poleceń

Każde pytanie i wiadomość to własne okno wyskakujące aplikacji, o jej własnym wyglądzie. Okno poleceń pojawia się tylko w dwóch przypadkach, a okno wyskakujące w aplikacji informuje o tym wcześniej, co robi: podczas instalacji aktualizacji (**Aktualizuj do v…**, **Wymuś aktualizację** lub **Zainstaluj od razu po naciśnięciu Sprawdź aktualizacje**: własne okno poleceń Windows czeka na zamknięcie aplikacji, umieszcza nową wersję w miejscu starego .exe, otwiera aplikację ponownie i zamyka się), oraz dla **Zresetuj aplikację** / **Odinstaluj** w Strefie Zagrożenia (wykonuje zadanie po zamknięciu aplikacji).

**Wymuś zamknięcie** (oferowane po otwarciu drugiej kopii, gdy jedna już działa): jeśli otwarta kopia działa jako administrator i Windows odmawia jej zamknięcia, pojawia się okno wyskakujące z informacją i prośbą o potwierdzenie. Dopiero po naciśnięciu **Tak** aplikacja uruchamia Windows PowerShell raz, bez okna, aby poprosić Windows o uprawnienia administratora (Windows wyświetla własne pytanie) i zamknąć tę kopię; nic innego nie jest uruchamiane. **Nie** pozostawia wszystko bez zmian.

Pytanie **Czy na pewno zamknąć…?** (wyświetlane, gdy włączona jest opcja **Zapytaj przed zamknięciem**) ma pole wyboru **Nie pytaj ponownie**: zaznaczenie go i naciśnięcie **Zamknij** wyłącza opcję **Zapytaj przed zamknięciem**, a Ustawienia pozwalają ją ponownie włączyć. Żadne inne okno wyskakujące nie ma takiego pola wyboru; Strefa Zagrożenia i wszystko, co przenosi lub usuwa pliki, pytają za każdym razem.

## Sprawdzanie samodzielnie

- **Kod:** wszystko, co uruchamia aplikacja, znajduje się w tym repozytorium (`desktop/` dla Windows i Linux, `app/` dla Androida).
- **Zbudowane przez GitHub:** każda wersja jest tworzona przez GitHub Actions z tego kodu ([`.github/workflows/build.yml`](.github/workflows/build.yml)), na maszynach samego GitHub; nic nie jest przesyłane ręcznie. Każda wersja podaje nazwę commita i linkuje do dokładnego procesu budowania.
- **Podpisane potwierdzenia:** GitHub podpisuje rekord, który plik został zbudowany z którego procesu. Za pomocą [GitHub CLI](https://cli.github.com):

  ```
  gh attestation verify aGoldenTimer.exe -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.apk -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.AppImage -R SirGoldenTaco/agoldentimer-public
  ```

- **SHA-256 i VirusTotal:** każda wersja zawiera sumę SHA-256 każdego pliku i link do skanu VirusTotal (około 70 silników antywirusowych).
- **Brak serwera logów:** aplikacja nie ma adresu do wysyłania logów ani raportów.
- **Klucz podpisu Android** należy tylko do publicznych edycji aGolden; nazwa jego certyfikatu nie zawiera imienia i nazwiska (`CN=aGolden public edition`).
- **Skompiluj samodzielnie:** rozwidl repozytorium i uruchom workflow *Build apps*, lub na swoim komputerze:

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

> ⚠️ **Zresetuj aplikację** i **Odinstaluj** nie da się cofnąć: usuwają one twoje timery, alarmy, ich logi i ustawienia. **Zapisane przez Ciebie pliki pozostają** chyba że zaznaczysz pole poniżej.

**Z poziomu aplikacji:** Ustawienia → **Strefa zagrożenia** (ciemnoczerwona, zwinięta, dopóki jej nie rozwiniesz). Naciśnij przycisk 3 razy, a następnie aplikacja
zapyta jeszcze raz i pokaże dokładnie, co zostanie usunięte, a co pozostanie; nic się nie stanie, dopóki nie powiesz Tak.

- **Zresetuj aplikację** czyści jej folder `Settings` i otwiera go ponownie.
- **Odinstaluj** usuwa jej foldery `Settings` i `bin`, skróty oraz uruchamianie wraz z Windows (Linux: przy logowaniu), a następnie informuje
  o tym, gdzie znajduje się plik .exe (zostanie usunięty tylko wtedy, gdy znajduje się w folderze aplikacji; w przeciwnym razie usuń go samodzielnie).
  **Zapisane przez Ciebie pliki pozostają**, chyba że zaznaczysz **Usuń również moje zapisane pliki (N plików, X MB)** (domyślnie odznaczone). Folder, który
  wybrałeś samodzielnie, zawsze pozostaje. Folder aplikacji zostanie usunięty tylko wtedy, gdy nic w nim nie zostanie.

**Ręcznie:**

**Windows:** Zamknij ją (również z zasobnika systemowego) i usuń `aGoldenTimer.exe` gdziekolwiek go umieściłeś, a następnie `C:\Users\<you>\aGolden\aGoldenTimer`
(jej folder `Files` zawiera zapisane przez Ciebie dane: zachowaj go, jeśli chcesz). Jeśli włączyłeś *Uruchom z Windows*, wyłącz go najpierw. Folder `%APPDATA%\aGoldenTimer.exe` starszej wersji również można usunąć, jeśli nadal tam jest.

**Linux:** Zamknij ją (również z zasobnika systemowego) i usuń `aGoldenTimer.AppImage`, a następnie `~/aGolden/aGoldenTimer` (oraz folder starszej wersji `~/.local/share/aGoldenTimer`, jeśli nadal tam jest). Jeśli włączyłeś *Uruchamiaj przy logowaniu*,
wyłącz go najpierw (lub usuń jego plik w `~/.config/autostart`).

**Android:** Ustawienia → Strefa zagrożenia → **Odinstaluj** (z tym samym polem: po zaznaczeniu zapisane pliki w
`Documents/aGoldenApps/aGoldenTimer` zostaną usunięte natychmiast, nawet jeśli anulujesz odinstalowanie przez Androida), lub odinstaluj ją
jak każdą inną aplikację (długo naciśnij ikonę → Odinstaluj): jej ustawienia i klucze zostaną z nią usunięte; zapisane przez Ciebie pliki w
`Documents/aGoldenApps/aGoldenTimer` pozostaną.

## Uwagi

- Windows 10 / 11 (64-bit), Linux (64-bit) i Android 7 lub nowszy.
- Alarmy dzwonią, gdy aplikacja jest zamknięta na Androidzie; na Windows i Linux aplikacja musi być uruchomiona (w zasobniku systemowym wystarczy).
- Projekt hobbystyczny, dostarczany w obecnej postaci, bez gwarancji.
- Znalazłeś błąd? [Zgłoś problem](../../issues/new/choose) (nie podawaj w nim danych osobowych). Problem z bezpieczeństwem? Zobacz [SECURITY.md](.github/SECURITY.md).

## Co się zmieniło

Zobacz [CHANGELOG.md](CHANGELOG.md). Każda wersja zawiera również listę zmienionych plików od poprzedniej, wraz z linkiem do porównania wiersz po wierszu.

## Licence

[MIT](LICENSE).

## About

Timery, alarmy, timer losowy, rzuty monetą i kostkami, na Windows, Linux i Android. Wszystko pozostaje na Twoim urządzeniu. Bez konta, bez śledzenia. ⏰🛡️
