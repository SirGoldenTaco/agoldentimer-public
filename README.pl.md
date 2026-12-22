<!-- source-sha256: b7163be405a053b578472ce8ee429bb509ec3044e7892198678d4519cfcf9766 -->
> Ta strona została przetłumaczona maszynowo i może zawierać błędy. Wersją odniesienia jest strona po angielsku: [README.md](README.md).

# aGoldenTimer

Timery, stoper, alarmy, losowy timer, rzuty monetą, kostki do gry i listy do wyboru, na Windows, Linux i Android. Wszystko pozostaje na Twoim urządzeniu.

Darmowe i open source. Pliki do pobrania są budowane z kodu w tym repozytorium przez GitHub, a możesz to sam sprawdzić (zobacz [Sprawdzenie samodzielnie](#checking-it-yourself)).

## Języki

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 języków: English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 and 繁體中文. Wszystkie oprócz angielskiego zostały przetłumaczone za pomocą lokalnego modelu AI, a następnie
sprawdzone: kilka linii może pozostać po angielsku lub brzmieć nieco sztywno. Poprawki są mile widziane (otwórz problem).

Aplikacja otwiera się w języku urządzenia, jeśli go obsługuje, w przeciwnym razie w języku angielskim. **Ustawienia → Język** pozwala go zmienić w dowolnym momencie: to zwijane menu z polem wyszukiwania, w którym każdy język jest zapisany pod własną nazwą. Wszystkie teksty znajdują się bezpośrednio w aplikacji (`app/src/main/assets/lang/`): nic nie jest tłumaczone online i nic nie jest pobierane.

## Specjalne podziękowania

- **Leyley** ([@ThatGirlLeyley](https://github.com/ThatGirlLeyley)): ludzki mózg, testy i pomysły
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): ludzki mózg, testy i pomysły
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): ludzki mózg, testy i pomysły
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): ludzki mózg, testy i pomysły

## Podgląd

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-coin-dark.png"><img src="docs/screenshots/timer-coin-dark.png" width="420" alt="Moneta, kości i losowy timer"></a><br><b>Moneta, kości i losowy timer</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-timers-light.png"><img src="docs/screenshots/timer-timers-light.png" width="420" alt="Timery i dziennik"></a><br><b>Timery i dziennik</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-settings-dark.png"><img src="docs/screenshots/timer-settings-dark.png" width="420" alt="Ustawienia (każda opcja)"></a><br><b>Ustawienia (każda opcja)</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-phone-amoled.png"><img src="docs/screenshots/timer-phone-amoled.png" width="220" alt="Na Androidzie (AMOLED)"></a><br><b>Na Androidzie (AMOLED)</b></td></tr>
</table>

<sub>Zrzuty ekranu przedstawiają interfejs aplikacji stworzony na podstawie tego kodu (mała etykieta *Web* / *Android* obok nazwy wskazuje tryb podglądu, w którym zostały wykonane).</sub>

## Pierwsze uruchomienie

Przy pierwszym otwarciu (oraz po aktualizacji) krótki **Start setup** przeprowadza przez wszystkie ustawienia: to ścieżka kroków, po której można się poruszać, z ustawieniami każdego kroku przedstawionymi jako duże karty pokazujące wprowadzone zmiany oraz przyciskiem **Undo**, a przyciski Back i Next są zawsze widoczne. Nic się nie zmienia, dopóki tego nie zmienisz; **Skip the start setup** pozostawia wszystko bez zmian, a Ustawienia → Start setup → **Run the start setup again** wyświetla go ponownie. **Ask before quitting** (Ustawienia, wyłączony) sprawia, że przycisk X i opcja Quit najpierw pytają o potwierdzenie.

Na systemach Windows i Linux, gdy inna aplikacja aGolden na tym komputerze zapisała swoje wybory, start setup oferuje opcję **Bring settings from another aGolden app** (wyłączona): przejmuje motyw, język, pasek aGoldenHub oraz przełączniki okien z tej aplikacji. Odczytywane są wyłącznie małe pliki `look.json` tych aplikacji, a nic nie opuszcza komputera.

## Co robi

- **Rzut monetą, kostki i listy:** od d3 do d20, kilka kostek naraz oraz liczba do dodania lub odjęcia; wywołaj orła lub reszkę, *Najlepszy z 3, 5 lub 7*, własne słowa dla dwóch stron monety (Ustawienia → Moneta), wbudowany dźwięk monety lub własny. **Lista**: własne listy do wybrania jednej pozycji, z opcją *Nie wybieraj tego samego wyboru dwukrotnie* (aż do wyczerpania listy) i *Wróć wszystko*. Statystyki (z wygranymi wywołaniami i wyborami) oraz ostatnie 10 rzutów monetą i kostkami.
- **Losowy timer:** wybrzmiewa gdzieś między najkrótszym a najdłuższym czasem (szybkie zakresy: 5–20 s, 30 s–3 min, 1–10 min, 10–30 min). Opcjonalnie: utrzymaj czas w tajemnicy, powtarzaj automatycznie, uruchom go, gdy wygrasz rzut monetą lub kostką.
- **Timery:** kilka naraz, ustawienia (przerwy, obiad, losowy, własny), kategorie i notatki; *Zapisz jako ustawienie* dla własnych, każde z własnym dźwiękiem alarmu, jeśli chcesz. Rodzaje: długość, losowa długość w zakresie, **Do godziny** (wybrzmiewa o określonej porze dnia), **Stopwatch** (liczy w górę; *Lap* zapisuje czas dotychczasowy, a okrążenia trafiają do notatki w dzienniku) oraz **Sekwencja** (kroki po jednym w linii, minuty, a następnie nazwa, dowolną liczbę razy z rzędu). **Gdy się skończy:** tylko wybrzmij, wybrzmij i uruchom ponownie, lub wybrzmij, a następnie uruchom jedno z Twoich ustawień.
- **⛶ Pełny ekran:** działający timer lub losowy timer zajmuje cały ekran (Esc wychodzi).
- **Alarmy:** według godziny i dnia tygodnia; wybrzmiewają nawet, gdy aplikacja jest zamknięta (Android). Następny alarm wyświetla się pod Alarmy.
- **Dziennik timera:** wszystko, co mierzyłeś, pogrupowane według dnia, z wyszukiwaniem, kategoriami, archiwum, *Kopiuj jako CSV*, wykresem *czas według kategorii*, *Czas dzienny* (widok 7 dni, 30 dni lub miesiąca) oraz **codziennym celem** w minutach dla każdej kategorii (puste: brak).
- **Po upływie czasu:** duże karty rzutu monetą o 00:00 świecące na czerwono, z opcjami **Drzemka 5 min** i **Uruchom ponownie** (Space lub Esc zamyka, S włącza drzemkę). Miganie ekranem, wysuwanie na wierzch, tylko wibracja, własne dźwięki alarmu (w kolejności lub losowo), głośność alarmu.
- **Podczas działania timera:** utrzymuj ekran w stanie aktywnym. Windows i Linux: opcje zasobnika, **▣ Małe okno** (jeden timer w małym oknie, które pozostaje nad innymi oknami, również gra w oknie bez ramki) oraz *Pokaż najbliższy timer na ikonie paska zadań, w tytule okna i w zasobniku* (wyłączone). Android: ponowne otwarcie aplikacji, jeśli jest zamknięta, pływająca bańka (dotknięcie otwiera aplikację, przytrzymanie zatrzymuje wyświetlany timer) oraz widget na ekranie głównym (na PC te przełączniki się nie wyświetlają).
- **Klawiatura:** **Space** rzuca monetą lub kostką, **Enter** uruchamia / zatrzymuje timer. Windows i Linux: **Skróty klawiaturowe** (Ustawienia), które działają z dowolnego miejsca, nawet gdy gra jest na wierzchu: *Rzuć monetą, kostką lub wybierz*, *Uruchom moje ostatnie ustawienie* oraz *Wstrzymaj lub wznów wszystko*. Żaden nie jest ustawiony, dopóki nie ustawisz go sam. Są przekazywane do własnej usługi skrótów klawiaturowych systemu: aplikacja jest informowana tylko wtedy, gdy dokładnie ta kombinacja jest naciśnięta, i nie śledzi żadnego innego klawisza.
- **Aktualizacje:** *Sprawdzaj aktualizacje* (Windows i Linux) lub pociągnij w dół (Android); ekran wyświetla każdy krok, z tym, co dzieje się teraz, na górze. Gdy zostanie znaleziona: **Zainstaluj teraz** lub **Później**; nic nie jest pobierane bez kliknięcia. Aktualizacja czeka, gdy działa odliczanie lub wybrzmiewa alarm (instalacja ponownie uruchamia aplikację), a pobieranie, które zostało przerwane, nie jest programem lub nie mieści się na pełnym dysku, jest odrzucone i podaje powód. *Sprawdzaj aktualizacje przy uruchomieniu aplikacji* i *Instaluj aktualizacje automatycznie* są opcjonalne (wyłączone): gdy oba są włączone, aktualizacja znaleziona przy uruchomieniu aplikacji jest instalowana bez naciśnięcia. *Instaluj od razu, gdy naciśniesz Sprawdź aktualizacje* (Ustawienia → Aktualizacje, wyłączone) instaluje wersję, którą znajdzie sprawdzenie, które rozpocząłeś.
- **Uruchamiaj z Windows** (Linux: *Uruchamiaj przy logowaniu*, opcjonalnie, wyłączone): otwiera się ukrycie przy logowaniu.
- **Twój wygląd:** taki sam jak w innych aplikacjach aGolden. Motywy Jasny, Ciemny i AMOLED, rozmiar tekstu (prawdziwy zoom okna: z dużym tekstem aplikacja układa się jak mniejsze okno, a górny wiersz pozostaje jednym wierszem). Na komputerze każda karta znajduje się w kolumnach o wysokości okna; na telefonie lub tablecie karty to pasek na dole z ikonami, a każda karta jest wyświetlana w pełnym rozmiarze i przewijana. Przesuń w lewo lub w prawo, aby zmienić karty na ekranie dotykowym. W zasobniku lub w trybie minimalizacji praca tylko rysująca odpoczywa (timery i alarmy działają z pełną prędkością).
- **Ustawienia:** w szerokim oknie każda grupa to karta, w 2 lub 3 kolumnach, z jednym wyszukiwarką na górze (znajduje też podobne dopasowania), a Aktualizacje i Strefa niebezpieczna na dole. **Gdzie jest aplikacja** (Windows i Linux) pokazuje .exe (AppImage) z opcjami **Pokaż** i **Przenieś…** (Uruchamiaj z Windows i Twoje skróty podążają za nim).
- **Ustawienia → AI/Internet:** pierwsze w Ustawieniach. **Internet** jest wyłączone na starcie: gdy jest wyłączone, nic w aplikacji nie łączy się z internetem, z wyjątkiem sprawdzania aktualizacji (mają one własne przełączniki), a kopie WebDAV w Kopia zapasowa czekają. Opcje **Kto odpowiada ✨** pod nim są takie same we wszystkich aplikacjach aGolden i zaczynają się od **Wyłączone**; ta aplikacja nie ma przycisku ✨, więc nigdy nie pyta AI o nic.
- **Kopia zapasowa (Windows i Linux, opcjonalnie, wyłączone):** ikona zapisu obok Ustawień. Kopia ustawień aplikacji, z Twoimi timerami, ustawieniami i dziennikiem (Twoje klucze tylko w kopii zablokowanej hasłem), trafia do miejsc, które wybierzesz: **folder** (działają też foldery OneDrive, Google Drive lub Dropbox), **klucz USB** (kopiowany, gdy jest podłączony) lub **WebDAV / Nextcloud** (tylko gdy Internet jest włączony), przy każdej zmianie, raz dziennie lub tylko, gdy naciśniesz. **Zablokuj hasłem** szyfruje kopię (AES-256-GCM, klucz z Twojego hasła za pomocą scrypt); **Porównaj** pokazuje, co zmieni kopia, a **Przywróć** ją przywraca (tylko własne ustawienia aplikacji, po kopii obecnego stanu).
- **Dzienniki (Windows i Linux):** aplikacja przechowuje krótką listę własnych błędów tylko na tym komputerze (`Settings\logs\errors.txt`, maksymalnie 512 KB, zachowywany jeden starszy plik; Reset czyści go). Nic nie jest wysyłane. **Eksportuj moje dzienniki** zapisuje kopię z wcześniej usuniętymi danymi osobowymi (Twoja nazwa użytkownika, nazwa tego komputera, Twój folder domowy, adresy e-mail i internetowe, klucze) i pokazuje ją przed zapisaniem.
- **Dźwięk monety:** "Coin Flip" autorstwa EricsSoundschmiede na [Freesound](https://freesound.org/people/EricsSoundschmiede/sounds/709261/), CC0 (domena publiczna); zobacz [SOUND-LICENSE.txt](SOUND-LICENSE.txt). Wbudowany w aplikację.

**Wszystko zaczyna się od stanu wyłączonego.** Każdy przełącznik w Ustawieniach jest wyłączony przy pierwszym otwarciu, a aplikacja nie łączy się z internetem, dopóki nie naciśniesz czegoś. **Internet** (Ustawienia → AI/Internet) jest początkowo wyłączony, **Who answers ✨** ma wartość **Wyłączone**, **Backup** jest wyłączony, nie ustawiono żadnej skrótu klawiszowego, a logi są przechowywane tylko na tym komputerze. Motyw podąża za ustawieniem jasnego / ciemnego trybu Twojego urządzenia, dopóki nie wybierzesz własnego.

## Pobierz i uruchom

### Windows 10 / 11 (64-bit)
1. Pobierz **`aGoldenTimer.exe`** z [najnowszej wersji](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest).
2. Uruchom go. Nie ma nic do instalacji.
3. Plik nie jest podpisany cyfrowo (to kosztuje co roku), więc Windows może wyświetlić komunikat *"Windows chroni Twój komputer"*: kliknij **Więcej informacji → Uruchom mimo to**. Aby mieć pewność, że plik został naprawdę skompilowany z tego kodu, zobacz [Sprawdzenie samodzielnie](#checking-it-yourself).

### Linux (64-bit)
> **Plik dla systemu Linux jest na razie wycofany.** Plik wersji 1.10 wycofano 22 grudnia 2026 r., ponieważ oznaczył go jeden z około 70 skanerów antywirusowych. Wygląda to na fałszywy alarm, ale plik pozostanie wycofany, dopóki przyczyna nie zostanie znaleziona i usunięta. Poniższe kroki znów zadziałają, gdy plik wróci. [Szczegóły](https://github.com/SirGoldenTaco/agoldentimer-public/releases/tag/v1.10).

1. Pobierz **`aGoldenTimer.AppImage`** z [najnowszej wersji](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest).
2. Uprawnij do uruchamiania: kliknij prawym przyciskiem myszy → Właściwości → *Zezwól na wykonywanie pliku jako programu*, lub `chmod +x aGoldenTimer.AppImage`.
3. Otwórz go. Nie wymaga instalacji ani uprawnień administratora. Jeśli się nie otworzy, uruchom go z terminala, aby sprawdzić przyczynę; niektóre systemy wymagają FUSE 2 dla AppImages (Ubuntu 24.04 lub nowsze: `sudo apt install libfuse2t64`).

### Android 7 or newer
1. Pobierz **`aGoldenTimer.apk`** z [najnowszej wersji](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) na swój telefon.
2. Otwórz go i zezwól przeglądarce na instalowanie aplikacji, gdy Android o to poprosi.
3. Zainstaluj. Aktualizacje pochodzą wyłącznie z tego repozytorium.

Albo zainstaluj go z [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), który instaluje i aktualizuje każdą aplikację aGolden.

Plik .exe i AppImage działają z dowolnego folderu, w którym je umieścisz, i możesz je przenosić o dowolnej porze: to, co aplikacja przechowuje, znajduje się
w jej własnym folderze (zobacz [Where it keeps things](#where-it-keeps-things)), nigdy obok niego.

## Gdzie przechowuje dane

- **Windows:** wszystko, co aplikacja przechowuje, znajduje się w jednym folderze Twojego konta Windows, `C:\Users\<you>\aGolden\aGoldenTimer`:
  `Settings` (Twoje timery, alarmy, dziennik i ustawienia, klucze i hasła, jeśli je dodasz, zaszyfrowane, oraz `logs` z własnymi błędami), `Files` (to, co zapisujesz), `Backups` (tylko jeśli używasz Backup) oraz, jeśli aplikacja potrzebuje programu pomocniczego, `bin` (weryfikowany pod kątem jego
  SHA-256 przed każdym uruchomieniem; nic nie jest uruchamiane z folderu tymczasowego). Tylko Twoje konto może go otworzyć, więc każde konto
  na wspólnym komputerze ma własne.
- **Linux:** to samo, w `~/aGolden/aGoldenTimer`.
- **Android:** timery i ustawienia pozostają wewnątrz aplikacji; pliki, które zapisujesz, trafiają do `Documents/aGoldenApps/aGoldenTimer`.
- **Plik .exe (lub AppImage) może znajdować się w dowolnym folderze** i możesz go przenosić o dowolnej porze: nic nie zależy od tego, gdzie się znajduje. Nigdy
  nie przesuwa się sam. Ustawienia → **Where the app is** → **Move…** robi to za Ciebie: kopiuje plik do wybranego przez Ciebie folderu,
  wskazuje *Start with Windows* i Twoje skróty (Pulpit, menu Start, pasek zadań) na nowy plik, uruchamia z niego i
  usuwa stary plik. Twoje timery, dziennik i ustawienia pozostają w tym samym miejscu.
- **Klucze i hasła (hasła WebDAV i Backup oraz klucz AI, jeśli go dodasz) są przechowywane w formie zaszyfrowanej:** na Windows z własną ochroną Windows dla Twojego konta (DPAPI), na Linux w
  systemowym schowku kluczy (bez schowka kluczy: tylko podczas działania aplikacji, więc ponownie wpiszesz je następnym razem).

### Przejście z wcześniejszej wersji (1.3 lub starszej) na komputerze

Poprzednia wersja przechowywała dane w innym miejscu. Przy pierwszym uruchomieniu tej wersji aplikacja kopiuje Twoje timery, dziennik i ustawienia z tamtego miejsca, pozostawiając stary katalog bez zmian:

- **Windows:** `%APPDATA%\aGoldenTimer.exe` (wpisz to w pasku adresu Eksploratora plików).
- **Linux:** `~/.local/share/aGoldenTimer`.

Gdy nowa wersja wyświetli Twoje timery i dziennik, stary katalog nie będzie już używany i można go usunąć. Plik do pobrania jest większy niż wcześniej (aplikacja działa teraz w tej samej powłoce co inne aplikacje aGolden).

## Czego dotyka na Twoim komputerze

### Windows
| | |
|---|---|
| **Reads** | Tylko własne dane oraz pliki dźwiękowe wybrane przez Ciebie dla alarmów. Przy otwieraniu konfiguracji startowej: `Settings\look.json` innych aplikacji aGolden (ich motyw, język, pasek aGoldenHub i przełączniki okien), aby zaoferować **Przenieś ustawienia z innej aplikacji aGolden**; nic więcej z ich zasobów. |
| **Notes from aGoldenHub** | Podczas działania aplikacji co około pół sekundy sprawdza dwa małe pliki notatek we własnym folderze `Settings`: `quit.txt`, pozostawione przez [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) przed aktualizacją, odinstalowaniem lub zamknięciem aplikacji, albo przez drugi egzemplarz tej aplikacji, gdy wybierzesz jej **Wymuś zamknięcie** (otwarty egzemplarz zamyka się wtedy normalnie), oraz `raise.txt`, pozostawione przez aGoldenHub, gdy klikniesz aplikację tam, gdy jest już otwarta (przechodzi na pierwszy plan). Aplikacja usuwa notatkę i nic z niej nie odczytuje; usuwa również pozostałą notatkę przy starcie. Nic nie jest wysyłane online. |
| **Writes** | `C:\Users\<you>\aGolden\aGoldenTimer\Settings` (timery, alarmy, dziennik, ustawienia, `look.json` z motywem, językiem i przełącznikami okien tej aplikacji, `logs` z jej własnymi błędami) oraz `Files` obok (to, co zapisujesz). Przy włączonym Backup: `Backups` obok nich oraz wybrane przez Ciebie lokalizacje. Podczas instalowania wybranej aktualizacji: nowy `.exe` obok starego, podmieniony na miejscu przez własny wiersz poleceń systemu Windows (zobacz [Okna dialogowe i okna poleceń](#pop-ups-and-command-windows)). Przy **Przenieś…**: .exe w wybranym przez Ciebie folderze (stary jest wtedy usuwany). |
| **Changes to Windows** | Tylko jeśli włączysz *Uruchamiaj z systemem Windows*: jeden wpis na liście uruchamiania użytkownika (Menedżer zadań → Aplikacje uruchamiane), usuwany przy wyłączeniu. **Przenieś…** kieruje ten wpis oraz własne skróty do aplikacji (Pulpit, Menu Start, pasek zadań) na przeniesiony plik. Skróty klawiszowe ustawione przez Ciebie są rejestrowane we własnej usłudze skrótów klawiszowych systemu Windows podczas działania aplikacji i zwalniane przy jej zamknięciu. |
| **Administrator rights** | Nigdy nie są wymagane. |

### Linux
| | |
|---|---|
| **Reads** | Only its own data, and the sound files you pick for alarms. When the start setup opens: the other aGolden apps' `Settings/look.json`, to offer **Bring settings from another aGolden app**; nothing else of theirs. |
| **Writes** | `~/aGolden/aGoldenTimer/Settings` (timers, alarms, log, settings, `look.json`, `logs`) and `Files` beside it. With Backup on: `Backups` beside them, and the places you picked. While an update you chose installs: the new `.AppImage` next to the old one, swapped in place. With **Move…**: the AppImage in the folder you picked (the old one is then deleted). |
| **Changes to your system** | Only if you turn on *Start when I sign in*: one file in `~/.config/autostart`, removed when you turn it off (**Move…** points it at the moved file). Keyboard shortcuts you set are registered with the desktop's own hot-key service while the app runs. |
| **Administrator rights** | Never asked for. |

### Android
| | |
|---|---|
| **Odczyty** | Tylko własne dane oraz pliki dźwiękowe, które wybierzesz. |
| **Zapisy** | Własna prywatna pamięć; pliki zapisywane w `Documents/aGoldenApps/aGoldenTimer`. |
| **Uprawnienia** | Internet; usługa w pierwszym planie i powiadomienia (działające timery i alarmy); dokładne alarmy; alarm na pełnym ekranie; wyświetlanie nad innymi aplikacjami (pływająca bańka, *Pop up on top*); wibracje; uruchamianie przy starcie (przywracanie alarmów po restarcie); instalowanie własnych aktualizacji (Android o to pyta). |
| **Root (opcjonalnie)** | Tylko jeśli to zezwolisz: ponowne otwarcie aplikacji po restarcie telefonu lub jeśli została zamknięta podczas działania timera (`am start`). |

## Co wysyła przez internet

**Samo z siebie:** nic. Sprawdza aktualizacje tylko, gdy naciśniesz *Sprawdzaj aktualizacje* (Windows i Linux) lub pociągniesz w dół (Android), albo za każdym razem przy uruchamianiu, jeśli włączysz *Sprawdzaj aktualizacje przy uruchomieniu aplikacji*. Aktualizacja pobiera się tylko, gdy naciśniesz **Instaluj teraz**, albo sama z siebie, jeśli włączysz *Instaluj aktualizacje automatycznie* (dla sprawdzania przy uruchamianiu) lub *Instaluj od razu, gdy naciśniesz Sprawdzaj aktualizacje* (dla sprawdzania, które inicjujesz).

Wszystko inne dzieje się tylko, gdy używasz funkcji:

- **Sprawdzanie aktualizacji:** Windows i Linux: `github.com`: adres „najnowszej wersji” tego repozytorium (czyli najnowsza wersja) oraz zwykły link do pobrania pliku, gdy naciśniesz **Instaluj teraz**. GitHub nie zalicza żadnego z nich do swojego limitu godzinowego; jeśli kiedykolwiek powie „za dużo”, aplikacja poda czas, po którym można spróbować ponownie. Android: najnowsza wersja tego repozytorium na `api.github.com` oraz link do pobrania pliku na `github.com`, gdy naciśniesz **Instaluj teraz**.
- **Czcionki:** brak. Alfa Slab One, Barlow i JetBrains Mono są wbudowane w aplikację (licencja SIL Open Font License, zobacz [FONTS-LICENSE.md](FONTS-LICENSE.md)).
- **WebDAV / Nextcloud** (Windows i Linux), tylko jeśli włączysz Kopię zapasową z miejscem WebDAV i Internet jest włączony: kopia zapasowa, na adres, który wpisałeś (musi zaczynać się od `https://`).
- **Usługa AI** (Ustawienia → AI/Internet, domyślnie Wyłączone). Ta aplikacja nie ma przycisku ✨ i nigdy nie pyta AI o nic. Jeśli mimo to wybierzesz tam jedną z opcji, karta poprosi ją tylko o listę modeli (OpenRouter, Inna usługa, Na tym PC) i, gdy naciśniesz *Testuj połączenie*, wyśle krótki test z twoim kluczem. **Claude:** `api.anthropic.com`; **OpenRouter:** `openrouter.ai`; **Inna usługa:** adres, który wpisałeś; **Na tym PC (Ollama):** `127.0.0.1:11434`, co nigdy nie opuszcza twojego komputera.

- **Karta i pasek aGoldenHub** (Ustawienia → aGoldenHub): karta pokazuje jedną z innych publicznych aplikacji aGolden, z linkiem do
  [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public); **Pokaż pasek aGoldenHub na dole aplikacji** (domyślnie wyłączony) dodaje pasek, który przechodzi przez nie. Oba to
  zwykłe linki: nic nie jest ładowane ani wysyłane, dopóki nie klikniesz jednego z nich.

To jest kompletna lista adresów w kodzie. Nie ma konta, reklam, analityki ani serwera logów. Przy **Internet** wyłączonym (Ustawienia → AI/Internet, domyślnie Wyłączone), tylko sprawdzanie aktualizacji może iść online, i tylko tak, jak opisano powyżej.

## Okna wyskakujące i okna poleceń

Każde pytanie i komunikat to własne okno aplikacji, w jej własnym stylu. Okno poleceń pojawia się tylko w dwóch przypadkach, a wcześniej okno w aplikacji informuje o tym, co się stanie: podczas instalowania aktualizacji (**Aktualizuj do v…**, **Wymuś aktualizację** lub **Zainstaluj natychmiast, gdy naciśnięsz Sprawdź aktualizacje**: własny wiersz poleceń systemu Windows czeka na zamknięcie aplikacji, zastępuje starą wersję .exe nową, ponownie otwiera aplikację i zamyka się) oraz dla **Resetuj aplikację** / **Odinstaluj** w strefie zagrożenia (zadanie kończy się po zamknięciu aplikacji).

**Wymuszone zamknięcie** (oferowane przy otwieraniu drugiej kopii, gdy jedna jest już otwarta): jeśli otwarta kopia działa jako administrator, a Windows odmawia jej zamknięcia, pojawi się okno powiadomienia informujące o tym i najpierw poprosi o potwierdzenie. Dopiero po wybraniu **Tak** aplikacja uruchomi Windows PowerShell jednokrotnie, bez okna, aby poprosić Windows o uprawnienia administratora (Windows wyświetli własne pytanie) i zamknąć tę kopię; nic innego nie zostanie uruchomione. Wybór **Nie** pozostawia wszystko bez zmian.

Pytanie **Wyjść …?** (wyświetlane, gdy **Pytaj przed wyjściem** jest włączone) zawiera pole **Nie pytaj ponownie**: zaznaczenie go i naciśnięcie **Wyjdź** wyłącza **Pytaj przed wyjściem**, a Ustawienia włączają je ponownie. Żadne inne okno nie ma takiego pola; Strefa niebezpieczna oraz wszystko, co przesuwa lub usuwa pliki, pyta za każdym razem.

## Sprawdź to samodzielnie

- **Kod:** wszystko, co uruchamia aplikacja, znajduje się w tym repozytorium (`desktop/` dla Windows i Linux, `app/` dla Androida).
- **Tworzone przez GitHub:** każda wersja jest generowana przez GitHub Actions z tego kodu ([`.github/workflows/build.yml`](.github/workflows/build.yml)), na własnych maszynach GitHuba; nic nie jest przesyłane ręcznie. Każda wersja zawiera nazwę commita i link do dokładnego buildu.
- **Podpisane poświadczenia:** GitHub podpisuje rekord, który build utworzył każdy plik. Z użyciem [GitHub CLI](https://cli.github.com):

  ```
  gh attestation verify aGoldenTimer.exe -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.apk -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.AppImage -R SirGoldenTaco/agoldentimer-public
  ```

- **SHA-256 and VirusTotal:** każda wersja zawiera listę plików z ich sumami kontrolnymi SHA-256 oraz linkami do skanów w VirusTotal (około 70 silników antywirusowych).
- **Brak serwera logów:** aplikacja nie posiada adresu, na który wysyłałaby logi lub raporty.
- **Klucz podpisu Android** należy wyłącznie do publicznych edycji aGolden; jego certyfikat nie wskazuje żadnej osoby (`CN=aGolden public edition`).
- **Zbuduj samodzielnie:** sklonuj repozytorium i uruchom workflow *Build apps*, lub na swoim komputerze:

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

## Usuwanie

> ⚠️ **Reset the app** and **Uninstall** nie można cofnąć: usuwają one Twoje timery, alarmy, ich dziennik oraz jego ustawienia, wraz z kluczami i dziennikiem błędów. **Pliki, które zapisałeś, pozostają**, chyba że zaznaczysz pole poniżej, tak jak kopie Backupu (`Backups` oraz miejsca, które wybrałeś): usuń je samodzielnie, jeśli chcesz, aby zniknęły.

**Z aplikacji:** Ustawienia → **Danger zone** (ciemnoczerwona, zwinięta, dopóki jej nie otworzysz). Naciśnij przycisk 3 razy, a następnie aplikacja
zapyta ponownie i pokaże dokładnie, co zostanie usunięte, a co pozostanie; nic się nie stanie, dopóki nie powiesz Tak.

- **Reset the app** opróżnia folder `Settings` i otwiera go ponownie.
- **Uninstall** usuwa foldery `Settings` i `bin`, skróty oraz uruchamianie przy starcie systemu Windows (Linux: przy logowaniu), a następnie informuje,
  gdzie znajduje się plik .exe (jest on usuwany tylko wtedy, gdy znajduje się w folderze aplikacji; w przeciwnym razie usuń go samodzielnie).
  **Pliki, które zapisałeś, pozostają**, chyba że zaznaczysz **Also delete my saved files (N files, X MB)** (domyślnie niezaznaczone). Folder, który
  wybrałeś samodzielnie, zawsze pozostaje, tak jak i `Backups`, jeśli zawiera kopie (okno wyskakujące wymienia go w sekcji *These stay*). Folder aplikacji zostanie usunięty tylko wtedy, gdy nie będzie w nim niczego.

**Ręcznie:**

**Windows:** Zamknij aplikację (także z zasobnika systemowego) i usuń `aGoldenTimer.exe` z miejsca, w którym go umieściłeś, a następnie `C:\Users\<you>\aGolden\aGoldenTimer`
(folder `Files` zawiera zapisane pliki, a `Backups` kopie Backupu: zachowaj je, jeśli chcesz). Jeśli włączyłeś *Start with Windows*, najpierw go wyłącz. Folder `%APPDATA%\aGoldenTimer.exe` z wcześniejszej wersji również można usunąć, jeśli nadal istnieje.

**Linux:** Zamknij aplikację (także z zasobnika systemowego) i usuń `aGoldenTimer.AppImage`, a następnie `~/aGolden/aGoldenTimer` (oraz `~/.local/share/aGoldenTimer` z wcześniejszej wersji, jeśli nadal istnieje). Jeśli włączyłeś *Start when I sign in*,
najpierw go wyłącz (lub usuń jego plik w `~/.config/autostart`).

**Android:** Ustawienia → Danger zone → **Uninstall** (z tym samym polem: gdy jest zaznaczone, Twoje zapisane pliki w
`Documents/aGoldenApps/aGoldenTimer` zostaną usunięte natychmiast, nawet jeśli następnie anulujesz własne odinstalowanie Androida), lub odinstaluj ją
jak każdą inną aplikację (przytrzymaj dłużej ikonę → Uninstall): jej ustawienia i klucze zostaną usunięte razem z nią; pliki, które zapisałeś w
`Documents/aGoldenApps/aGoldenTimer`, pozostaną.

## Uwagi

- Windows 10 / 11 (64-bit), Linux (64-bit) i Android 7 lub nowszy.
- Alarmy dzwonią, gdy aplikacja jest zamknięta na Androidzie; na Windowsie i Linuksie aplikacja musi być uruchomiona (wystarczy, że działa w zasobniku systemowym).
- Kopia zapasowa, Dzienniki, **Gdzie jest aplikacja**, małe okno, licznik na pasku zadań i skróty klawiaturowe są dostępne tylko na Windowsie i Linuksie.
- Projekt hobbystyczny, dostarczany w stanie „jaki jest”, bez gwarancji.
- Znalazłeś błąd? [Otwórz zgłoszenie](../../issues/new/choose) (nie umieszczaj w nim danych osobowych). Problem bezpieczeństwa? Zobacz [SECURITY.md](.github/SECURITY.md).

## Co się zmieniło

Zobacz [CHANGELOG.md](CHANGELOG.md). Każde wydanie zawiera również listę plików zmienionych od poprzedniego, z linkiem do porównania wiersz po wierszu.

## Licencja

[MIT](LICENSE).

## O aplikacji

Timery, stoper, alarmy, losowy timer, rzuty monetą, kostki do gry oraz listy do wyboru, na systemach Windows, Linux i Android. Wszystko pozostaje na Twoim urządzeniu. Bez konta, bez śledzenia.
