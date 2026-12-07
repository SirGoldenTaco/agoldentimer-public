<!-- source-sha256: 79ae1c043eba983b9857cd87f9ee4b29e338df66091367e6360342478c11bf40 -->
> Diese Seite wurde maschinell übersetzt und kann Fehler enthalten. Maßgeblich ist die englische Seite: [README.md](README.md).

# aGoldenTimer

Timer, Alarme, ein Zufallstimer, Münzwürfe und Würfel – für Windows, Linux und Android. Alles bleibt auf Ihrem Gerät.

Kostenlos und Open Source. Die Downloads werden aus dem Code in diesem Repository von GitHub erstellt, und Sie können das selbst überprüfen (siehe [Selbst überprüfen](#checking-it-yourself)).

## Languages

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 Sprachen: Englisch, Französisch, Spanisch, Deutsch, Portugiesisch (Brasilien), Italienisch, Niederländisch, Polnisch, Russisch,
Ukrainisch, Türkisch, Japanisch, Koreanisch, Vereinfachtes Chinesisch und Traditionelles Chinesisch. Alle außer Englisch wurden mit einem lokalen KI-Modell übersetzt und dann
überprüft: Einige Zeilen können auf Englisch bleiben oder etwas steif klingen. Korrekturen sind willkommen (öffnen Sie ein Issue).

Die App öffnet sich in der Sprache Ihres Geräts, falls vorhanden, andernfalls auf Englisch. **Einstellungen → Sprache** ändert diese jederzeit: ein einklappbares Menü mit einem Suchfeld, in dem jede Sprache in ihrem eigenen Namen angezeigt wird. Jeder Text befindet sich direkt in der App (`app/src/main/assets/lang/`): Nichts wird online übersetzt und nichts heruntergeladen.

## Besonderer Dank

- **Leyley** ([@blankedblaze-a11y](https://github.com/blankedblaze-a11y)): menschliches Gehirn, Tests & Ideen
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): menschliches Gehirn, Tests & Ideen
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): menschliches Gehirn, Tests & Ideen
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): menschliches Gehirn, Tests & Ideen

## Vorschau

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-coin-dark.png"><img src="docs/screenshots/timer-coin-dark.png" width="420" alt="Coin, dice and random timer"></a><br><b>Coin, dice and random timer</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-timers-light.png"><img src="docs/screenshots/timer-timers-light.png" width="420" alt="Timers and log"></a><br><b>Timer und Protokoll</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-settings-dark.png"><img src="docs/screenshots/timer-settings-dark.png" width="420" alt="Settings (every option)"></a><br><b>Einstellungen (jede Option)</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-phone-amoled.png"><img src="docs/screenshots/timer-phone-amoled.png" width="220" alt="On Android (AMOLED)"></a><br><b>Auf Android (AMOLED)</b></td></tr>
</table>

<sub>Die Screenshots zeigen die eigene Benutzeroberfläche der App, die mit diesem Code erstellt wurde (die kleine *Web* / *Android*-Beschriftung neben dem Namen zeigt den Vorschaumodus an, in dem sie aufgenommen wurden).</sub>

## Erster Start

Wenn Sie die App zum ersten Mal öffnen (und einmal nach einem Update), führt eine kurze **Ersteinrichtung** Sie Schritt für Schritt durch jede Einstellung. Nichts ändert sich, es sei denn, Sie ändern es selbst; **Ersteinrichtung überspringen** lässt alles unverändert, und Einstellungen → Ersteinrichtung → **Ersteinrichtung erneut ausführen** zeigt sie erneut an. **Vor dem Beenden fragen** (Einstellungen, deaktiviert) bewirkt, dass das X und Beenden zuerst nachfragen.

## Was es kann

- **Münzwurf und Würfel:** d3 bis d20: Kopf oder Zahl bestimmen, *Beste von 3*, ein integrierter Münzklang oder ein eigener, Statistiken sowie die letzten 10 Würfe und Münzwürfe.
- **Zufälliger Timer:** löst in einem Zeitraum zwischen einer kürzesten und einer längsten Zeit aus (schnelle Bereiche: 5–20 s, 30 s–3 min, 1–10 min, 10–30 min). Optional: Zeit geheim halten, automatisch wiederholen, starten, wenn Sie einen Münzwurf oder Wurf gewinnen.
- **Timer:** mehrere gleichzeitig, Voreinstellungen (Pausen, Mittagessen, zufällig, benutzerdefiniert), Kategorien und Notizen; *Als Voreinstellung speichern* für Ihre eigenen.
- **Alarme:** nach Zeit und Wochentag; sie klingeln auch, wenn die App geschlossen ist.
- **Timer-Protokoll:** alles, was Sie zeitgemessen haben, gruppiert nach Tag, mit Suche, Kategorien, einem Archiv, *Als CSV kopieren* und einem Diagramm *Zeit nach Kategorie*.
- **Wenn die Zeit abgelaufen ist:** Bildschirm aufblitzen, oben einblenden, nur vibrieren, eigene Alarmtöne (in Reihenfolge oder zufällig), Alarm-Lautstärke.
- **Während ein Timer läuft:** Bildschirm aktiv halten, Tray-Optionen (Windows und Linux); App neu öffnen, wenn sie geschlossen ist, eine schwebende Blase und ein Startbildschirm-Widget (Android-only: auf einem PC werden diese Schalter nicht angezeigt).
- **Tastatur:** **Leertaste** für Münzwurf oder Wurf, **Eingabetaste** zum Starten / Stoppen des Timers.
- **Updates:** *Nach Updates suchen* (Windows) oder herunterziehen (Android). Wenn eines gefunden wird: **Jetzt installieren** oder **Später**; nichts wird ohne einen Klick heruntergeladen. *Beim Öffnen der App nach Updates suchen* und *Updates automatisch installieren* sind optional (deaktiviert): bei beiden aktiviert wird ein beim Öffnen der App gefundenes Update ohne Bestätigung installiert. *Sofort installieren, wenn ich nach Updates suche* (Einstellungen → Updates, deaktiviert) installiert eine Version, die von einem von Ihnen gestarteten Check gefunden wurde.
- **Mit Windows starten** (Linux: *Beim Anmelden starten*, optional, deaktiviert): wird beim Anmelden ausgeblendet geöffnet.
- **Ihr Aussehen:** Helle, dunkle und AMOLED-Themes, Textgröße.
- **Der Münzklang:** "Coin Flip" von EricsSoundschmiede auf [Freesound](https://freesound.org/people/EricsSoundschmiede/sounds/709261/), CC0 (Public Domain); siehe [SOUND-LICENSE.txt](SOUND-LICENSE.txt). In die App integriert.

**Alles beginnt ausgeschaltet.** Jeder Schalter in den Einstellungen ist beim ersten Öffnen deaktiviert, und die App geht erst dann online, wenn Sie auf etwas klicken. Das Theme folgt der Licht-/Dunkel-Einstellung Ihres Geräts, bis Sie eines auswählen.

## Herunterladen und ausführen

### Windows 10 / 11 (64-bit)
1. Laden Sie **`aGoldenTimer.exe`** von der [neuesten Version](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) herunter.
2. Führen Sie sie aus. Es muss nichts installiert werden.
3. Die Datei ist nicht code-signiert (das kostet jedes Jahr Geld), daher kann Windows möglicherweise *"Windows hat Ihren PC geschützt"* anzeigen: Klicken Sie auf **Weitere Informationen → Trotzdem ausführen**. Um sicherzustellen, dass die Datei tatsächlich aus diesem Code erstellt wurde, sehen Sie [die Überprüfung selbst](#checking-it-yourself).

### Linux (64-bit)
1. Lade **`aGoldenTimer.AppImage`** von der [neuesten Version](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) herunter.
2. Mache es ausführbar: Rechtsklick → Eigenschaften → *Datei als Programm ausführbar erlauben*, oder `chmod +x aGoldenTimer.AppImage`.
3. Öffne es. Es muss nichts installiert werden, keine Administratorrechte erforderlich. Wenn es sich nicht öffnet, starte es über ein Terminal, um die Ursache zu sehen; einige Systeme benötigen FUSE 2 für AppImages (Ubuntu 24.04 oder neuer: `sudo apt install libfuse2t64`).

### Android 7 oder neuer
1. Lade **`aGoldenTimer.apk`** von der [neuesten Version](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) auf dein Handy herunter.
2. Öffne sie und erlaube deinem Browser, Apps zu installieren, wenn Android dich dazu auffordert.
3. Installiere. Updates erfolgen nur von diesem Repository.

Oder installiere es über [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), das alle aGolden Apps installiert und aktualisiert.

Die .exe und die AppImage laufen von jedem Ordner aus, in den du sie legst, und du kannst sie jederzeit verschieben: Die App speichert ihre Daten in
einem eigenen Ordner (siehe [Wo es die Daten speichert](#where-it-keeps-things)), niemals neben der ausführbaren Datei.

## Wo es Dinge speichert

- **Windows:** alles, was die App speichert, befindet sich in einem Ordner Ihres Windows-Kontos, `C:\Users\<you>\aGolden\aGoldenTimer`:
  `Settings` (Ihre Timer, Alarme, Protokoll und Einstellungen), `Files` (was Sie speichern) und, falls die App ein Hilfsprogramm benötigt, `bin` (vor jedem Start anhand seines
  SHA-256-Werts überprüft; nichts wird aus einem temporären Ordner ausgeführt). Nur Ihr Konto kann darauf zugreifen, sodass jedes Konto
  auf einem gemeinsam genutzten PC seine eigenen Daten hat.
- **Linux:** das Gleiche, in `~/aGolden/aGoldenTimer`.
- **Android:** Timer und Einstellungen bleiben innerhalb der App; gespeicherte Dateien werden nach `Documents/aGoldenApps/aGoldenTimer` verschoben.
- **Die .exe (oder AppImage) kann in jedem Ordner liegen** und Sie können sie jederzeit verschieben: nichts hängt davon ab, wo sie sich befindet. Sie bewegt sich niemals
  von selbst.

### Umstieg von einer früheren Version (1.3 oder älter) auf einem Computer

Die ältere Version speicherte ihre Daten an einem anderen Ort. Beim ersten Öffnen dieser Version werden Ihre Timer, das Protokoll und die
Einstellungen von dort kopiert, und der alte Ordner bleibt genau wie er:

- **Windows:** `%APPDATA%\aGoldenTimer.exe` (tippen Sie dies in die Adressleiste des Datei-Explorers ein).
- **Linux:** `~/.local/share/aGoldenTimer`.

Sobald die neue Version Ihre Timer und das Protokoll anzeigt, wird dieser alte Ordner nicht mehr verwendet und kann gelöscht werden. Der Download ist
größer als zuvor (die App läuft jetzt im selben Shell wie die anderen aGolden Apps).

## Was es auf Ihrem PC berührt

### Windows
| | |
|---|---|
| **Liest** | Nur seine eigenen Daten und die Sounddateien, die Sie für Alarme auswählen. |
| **Hinweise von aGoldenHub** | Während die App ausgeführt wird, sucht sie etwa zweimal pro Sekunde nach zwei kleinen Notizdateien in ihrem eigenen `Settings`-Ordner: `quit.txt`, die von [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) vor der Aktualisierung, Deinstallation oder Schließung der App hinterlegt wird, oder von einer zweiten Kopie dieser App, wenn Sie dort **Erzwingen Sie das Schließen** wählen (die geöffnete Kopie schließt sich dann auf normalem Weg), und `raise.txt`, die von aGoldenHub hinterlegt wird, wenn Sie die App dort anklicken, während sie bereits geöffnet ist (sie wird dann in den Vordergrund gebracht). Die App löscht die Notiz und liest nichts daraus; sie löscht auch eine verbleibende Notiz beim Start. Nichts geht online. |
| **Schreibt** | `C:\Users\<you>\aGolden\aGoldenTimer\Settings` (Timer, Alarme, Protokoll, Einstellungen) und `Files` daneben (was Sie speichern). Während eine von Ihnen gewählte Aktualisierung installiert: die neue `.exe` neben der alten, die von der Windows-eigenen Eingabeaufforderung an ihrer Stelle ausgetauscht wird (siehe [Pop-ups und Befehlsfenster](#pop-ups-and-command-windows)). |
| **Änderungen an Windows** | Nur wenn Sie *Mit Windows starten* aktivieren: ein Eintrag in der Startliste Ihres Benutzers (Task-Manager → Autostart-Apps), der entfernt wird, wenn Sie ihn deaktivieren. |
| **Administratorrechte** | Werden niemals angefordert. |

### Linux
| | |
|---|---|
| **Liest** | Nur seine eigenen Daten und die von Ihnen für Alarme ausgewählten Sounddateien. |
| **Schreibt** | `~/aGolden/aGoldenTimer/Settings` (Timer, Alarme, Protokoll, Einstellungen) und `Dateien` daneben. Während eines von Ihnen gewählten Updates: die neue `.AppImage` neben der alten, die dann ausgetauscht wird. |
| **Änderungen an Ihrem System** | Nur wenn Sie *Beim Anmelden starten* aktivieren: eine Datei in `~/.config/autostart`, die beim Deaktivieren entfernt wird. |
| **Administratorrechte** | Werden niemals angefordert. |

### Android
| | |
|---|---|
| **Liest** | Nur seine eigenen Daten und die von Ihnen ausgewählten Audiodateien. |
| **Schreibt** | In seinen eigenen privaten Speicher; Dateien, die Sie in `Documents/aGoldenApps/aGoldenTimer` speichern. |
| **Berechtigungen** | Internet; ein Vordergrunddienst und Benachrichtigungen (laufende Timer und Alarme); genaue Alarme; das Vollbild-Alarmfenster; Anzeige über anderen Apps (schwebende Blase, *Über anderen Apps anzeigen*); Vibration; beim Start ausführen (Ihre Alarme nach einem Neustart wiederherstellen); eigene Updates installieren (Android fragt). |
| **Root (optional)** | Nur, wenn Sie es zulassen: öffnet die App nach einem Neustart des Telefons oder wenn sie während eines laufenden Timers geschlossen wurde (`am start`). |

## Was es über das Internet sendet

**Von selbst:** nichts. Es prüft nur auf Aktualisierungen, wenn Sie *Nach Aktualisierungen suchen* (Windows und Linux) oder herunterziehen (Android) drücken, oder jedes Mal, wenn es geöffnet wird, wenn Sie *Beim Öffnen der App nach Aktualisierungen suchen* aktivieren. Eine Aktualisierung wird nur heruntergeladen, wenn Sie **Jetzt installieren** drücken, oder von selbst, wenn Sie *Aktualisierungen automatisch installieren* (für die Prüfung beim Öffnen) oder *Sofort installieren, wenn ich Nach Aktualisierungen suchen drücke* (für eine von Ihnen gestartete Prüfung) aktivieren.

Alles andere geschieht nur, wenn Sie die Funktion verwenden:

- **Aktualisierungsprüfungen:** `github.com`: wohin die Adresse „neueste Version“ dieses Repositories zeigt (also die neueste Version) und der direkte Download-Link der Datei, wenn Sie **Jetzt installieren** drücken. GitHub zählt keines von beidem gegen sein stündliches Limit; wenn es jemals „zu viele“ anzeigt, teilt die App Ihnen die Zeit mit, zu der Sie es erneut versuchen können.
- **Schriften:** keine. Alfa Slab One, Barlow und JetBrains Mono sind in die App integriert (SIL Open Font License, siehe [FONTS-LICENSE.md](FONTS-LICENSE.md)).

- **Die aGoldenHub-Karte und -Leiste** (Einstellungen → aGoldenHub): Die Karte zeigt eine der anderen öffentlichen aGolden-Apps mit einem Link zu [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public); **Zeige die aGoldenHub-Leiste am unteren Rand der App** (standardmäßig deaktiviert) fügt eine Leiste hinzu, die durch sie verläuft. Beides sind einfache Links: nichts wird geladen oder gesendet, bis Sie auf einen klicken.

Dies ist die vollständige Liste der Adressen im Code. Es gibt kein Konto, keine Werbung, keine Analyse und keinen Log-Server.

## Pop-ups und Befehlsfenster

Jede Frage und Nachricht erscheint in einem eigenen Pop-up-Fenster im Look der App. Ein Befehlsfenster wird nur in zwei Fällen angezeigt, und ein Pop-up innerhalb der App informiert Sie vorher darüber, was passiert: während einer Aktualisierung (**Update auf v…**, **Erzwinge Update** oder **Jetzt aktualisieren, wenn ich auf „Nach Updates suchen“ drücke“**: die eigene Eingabeaufforderung von Windows wartet, bis die App geschlossen ist, ersetzt die alte .exe-Datei durch die neue, öffnet die App erneut und schließt sich selbst) und für **App zurücksetzen** / **Deinstallieren** im Gefahrenbereich (es führt den Vorgang aus, sobald die App geschlossen wurde).

**Erzwungenes Schließen** (angeboten, wenn Sie eine zweite Kopie öffnen, während bereits eine geöffnet ist): Wenn die geöffnete Kopie als Administrator ausgeführt wird und Windows das Schließen verweigert, wird dies in einem Pop-up-Fenster angezeigt und Sie werden zuerst gefragt. Nur nach Bestätigung mit **Ja** startet die App einmalig Windows PowerShell ohne Fenster, um Windows nach Administratorrechten zu fragen (Windows zeigt eine eigene Abfrage an) und schließt diese Kopie; nichts anderes wird ausgeführt. **Nein** lässt alles unverändert.

Die Frage **Beenden…?** (angezeigt, wenn **Vor dem Beenden fragen** aktiviert ist) enthält ein Kontrollkästchen **Nicht erneut fragen**: Wenn Sie dieses aktivieren und auf **Beenden** drücken, wird **Vor dem Beenden fragen** deaktiviert, und die Einstellungen können es wieder aktivieren. Kein anderes Pop-up-Fenster verfügt über ein solches Kontrollkästchen; der Gefahrenbereich und alles, was Dateien verschiebt oder löscht, fragt jedes Mal.

## Selbst nachprüfen

- **The code:** alles, was die App ausführt, befindet sich in diesem Repository (`desktop/` für Windows und Linux, `app/` für Android).
- **Built by GitHub:** jede Version wird von GitHub Actions aus diesem Code ([`.github/workflows/build.yml`](.github/workflows/build.yml)) auf den eigenen Maschinen von GitHub erstellt; nichts wird manuell hochgeladen. Jede Version nennt den Commit und verlinkt zum genauen Build.
- **Signed attestations:** GitHub signiert einen Nachweis, welche Build-Datei erstellt wurde. Mit der [GitHub CLI](https://cli.github.com):

  ```
  gh attestation verify aGoldenTimer.exe -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.apk -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.AppImage -R SirGoldenTaco/agoldentimer-public
  ```

- **SHA-256 und VirusTotal:** Jede Version listet den SHA-256-Hash jeder Datei auf und verlinkt zum VirusTotal-Scan (ca. 70 Antiviren-Engines).
- **Kein Log-Server:** Die App hat keine Adresse, an die Logs oder Berichte gesendet werden.
- **Der Android-Signierungsschlüssel** gehört ausschließlich den öffentlichen aGolden Editionen; sein Zertifikat nennt keine Person (`CN=aGolden public edition`).
- **Selbst erstellen:** Forken Sie das Repository und führen Sie den *Build apps*-Workflow aus, oder auf Ihrem PC:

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

> ⚠️ **Setze die App zurück** und **Deinstallieren** lassen sich nicht rückgängig machen: Sie löschen Ihre Timer, Alarme, deren Protokoll und deren Einstellungen. **Von Ihnen gespeicherte Dateien bleiben** erhalten, es sei denn, Sie aktivieren das Kontrollkästchen unten.

**In der App:** Einstellungen → **Gefahrenzone** (dunkelrot, zusammengeklappt, bis Sie sie öffnen). Drücken Sie dreimal auf eine Schaltfläche, dann fragt die App noch einmal nach und zeigt genau, was gelöscht und was erhalten bleibt; nichts passiert, bis Sie Ja sagen.

- **Setze die App zurück** leert ihren `Settings`-Ordner und öffnet ihn erneut.
- **Deinstallieren** entfernt ihre `Settings`- und `bin`-Ordner, ihre Verknüpfungen und beim Start mit Windows (Linux: bei der Anmeldung), dann wird Ihnen
  angezeigt, wo sich die .exe befindet (sie wird ebenfalls gelöscht, wenn sie sich im Ordner der App befindet; andernfalls löschen Sie sie selbst).
  **Von Ihnen gespeicherte Dateien bleiben** erhalten, es sei denn, Sie aktivieren **Auch meine gespeicherten Dateien löschen (N Dateien, X MB)** (standardmäßig deaktiviert). Ein Ordner, den Sie selbst ausgewählt haben, bleibt immer erhalten. Der Ordner der App wird nur gelöscht, wenn sich nichts mehr darin befindet.

**Manuell:**

**Windows:** Schließen Sie sie (auch aus dem Infobereich) und löschen Sie `aGoldenTimer.exe` dort, wo Sie sie abgelegt haben, dann `C:\Users\<you>\aGolden\aGoldenTimer`
(ihr `Files`-Ordner enthält, was Sie gespeichert haben: behalten Sie ihn, wenn Sie ihn möchten). Wenn Sie *Start mit Windows* aktiviert haben, deaktivieren Sie es zuerst. Der Ordner der früheren Version `%APPDATA%\aGoldenTimer.exe` kann ebenfalls gelöscht werden, falls er noch vorhanden ist.

**Linux:** Schließen Sie sie (auch aus dem Infobereich) und löschen Sie `aGoldenTimer.AppImage`, dann `~/aGolden/aGoldenTimer` (und der Ordner der früheren Version `~/.local/share/aGoldenTimer`, falls er noch vorhanden ist). Wenn Sie *Start bei der Anmeldung* aktiviert haben,
deaktivieren Sie es zuerst (oder löschen Sie seine Datei in `~/.config/autostart`).

**Android:** Einstellungen → Gefahrenzone → **Deinstallieren** (mit demselben Kontrollkästchen: wenn aktiviert, werden Ihre gespeicherten Dateien in
`Documents/aGoldenApps/aGoldenTimer` sofort gelöscht, auch wenn Sie dann die Deinstallation durch Android abbrechen), oder deinstallieren Sie sie
wie jede andere App (langes Drücken auf das Symbol → Deinstallieren): ihre Einstellungen und Schlüssel gehen dabei verloren; Dateien, die Sie in
`Documents/aGoldenApps/aGoldenTimer` gespeichert haben, bleiben erhalten.

## Notes

- Windows 10 / 11 (64-Bit), Linux (64-Bit) und Android 7 oder neuer.
- Alarme klingeln, wenn die App auf Android geschlossen ist; unter Windows und Linux muss die App ausgeführt werden (im Infobereich genügt).
- Ein Hobbyprojekt, wie es ist, ohne Garantie.
- Einen Fehler gefunden? [Open an issue](../../issues/new/choose) (halten Sie persönliche Daten davon fern). Ein Sicherheitsproblem? Siehe [SECURITY.md](.github/SECURITY.md).

## Was sich geändert hat

Sieh dir [CHANGELOG.md](CHANGELOG.md) an. Jede Version listet auch die geänderten Dateien seit der vorherigen Version auf, mit einem Link zum zeilenweisen Vergleich.

## Licence

[MIT](LICENSE).

## About

Timer, Alarme, ein zufälliger Timer, Münzwürfe und Würfel, für Windows, Linux und Android. Alles bleibt auf deinem Gerät. Kein Konto, keine Nachverfolgung. ⏰🛡️
