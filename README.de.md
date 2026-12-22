<!-- source-sha256: b7163be405a053b578472ce8ee429bb509ec3044e7892198678d4519cfcf9766 -->
> Diese Seite wurde maschinell übersetzt und kann Fehler enthalten. Maßgeblich ist die englische Seite: [README.md](README.md).

# aGoldenTimer

Timer, eine Stoppuhr, Wecker, ein zufälliger Timer, Münzwürfe, Würfel und Listen zum Auswählen, für Windows, Linux und Android. Alles bleibt auf Ihrem Gerät.

Kostenlos und Open Source. Die Downloads werden von GitHub aus dem Code in diesem Repository erstellt, und Sie können das selbst überprüfen (siehe [Selbst überprüfen](#checking-it-yourself)).

## Sprachen

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 Sprachen: English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 und 繁體中文. Alle außer Englisch wurden mit einem lokalen KI-Modell übersetzt und anschließend
geprüft: Einige Zeilen können auf Englisch bleiben oder etwas steif klingen. Korrekturen sind willkommen (Issue eröffnen).

Die App öffnet sich in der Sprache Ihres Geräts, sofern diese verfügbar ist, andernfalls auf Englisch. **Einstellungen → Sprache** ändert dies jederzeit: ein einklappbares Menü mit einer Suchbox, in der jede Sprache in ihrem eigenen Namen geschrieben steht. Jeder Text befindet sich in der App selbst (`app/src/main/assets/lang/`): nichts wird online übersetzt und nichts wird heruntergeladen.

## Besonderer Dank

- **Leyley** ([@ThatGirlLeyley](https://github.com/ThatGirlLeyley)): menschliches Gehirn, Tests & Ideen
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): menschliches Gehirn, Tests & Ideen
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): menschliches Gehirn, Tests & Ideen
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): menschliches Gehirn, Tests & Ideen

## Vorschau

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-coin-dark.png"><img src="docs/screenshots/timer-coin-dark.png" width="420" alt="Münze, Würfel und zufälliger Timer"></a><br><b>Münze, Würfel und zufälliger Timer</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-timers-light.png"><img src="docs/screenshots/timer-timers-light.png" width="420" alt="Timer und Protokoll"></a><br><b>Timer und Protokoll</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-settings-dark.png"><img src="docs/screenshots/timer-settings-dark.png" width="420" alt="Einstellungen (jede Option)"></a><br><b>Einstellungen (jede Option)</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-phone-amoled.png"><img src="docs/screenshots/timer-phone-amoled.png" width="220" alt="Auf Android (AMOLED)"></a><br><b>Auf Android (AMOLED)</b></td></tr>
</table>

<sub>Die Screenshots zeigen die eigene Benutzeroberfläche der App, erstellt aus diesem Code (das kleine *Web* / *Android*-Label neben dem Namen gibt den Vorschau-Modus an, in dem sie aufgenommen wurden).</sub>

## Erster Start

Beim ersten Öffnen (und einmal nach einem Update) führt ein kurzes **Start setup** durch alle Einstellungen: ein Pfad aus Schritten, zwischen denen du springen kannst, wobei die Einstellungen jedes Schritts als große Karten mit deinen Änderungen sowie **Undo**, Zurück und Weiter immer im Blickfeld sind. Es ändert sich nichts, solange du nichts änderst; **Start setup überspringen** lässt alles so, wie es ist, und Einstellungen → Start setup → **Start setup erneut ausführen** zeigt es erneut an. **Vor Beenden fragen** (Einstellungen, aus) sorgt dafür, dass das X und Beenden zuerst fragen.

Auf Windows und Linux bietet das Start setup an, wenn eine andere aGolden-App auf diesem Computer ihre Einstellungen gespeichert hat, **Einstellungen aus einer anderen aGolden-App übernehmen** (aus): Es übernimmt das Theme, die Sprache, die aGoldenHub-Leiste und die Fensterschalter dieser App. Es werden nur die kleinen `look.json`-Dateien dieser Apps gelesen, und nichts verlässt den Computer.

## Was sie macht

- **Münzwurf, Würfel und Listen:** d3 bis d20, mehrere Würfel gleichzeitig und eine Zahl zum Addieren oder Abziehen; Kopf oder Zahl rufen, *Best of 3, 5 or 7*, eigene Wörter für die beiden Seiten der Münze (Einstellungen → Münze), ein integrierter Münzton oder ein eigener. **Liste**: eigene Listen, um eine auszuwählen, mit *Nicht dieselbe Auswahl zweimal treffen* (bis die Liste aufgebraucht ist) und *Alle zurücklegen*. Statistiken (mit deinen gewonnenen Rufen und Auswahl) und die letzten 10 Würfe und Würfel.
- **Zufälliger Timer:** geht irgendwo zwischen einer kürzesten und einer längsten Zeit ab (schnelle Bereiche: 5–20 s, 30 s–3 min, 1–10 min, 10–30 min). Optional: Zeit geheim halten, automatisch wiederholen, starten, wenn du einen Wurf oder Wurf gewinnst.
- **Timer:** mehrere gleichzeitig, Voreinstellungen (Pausen, Mittagessen, zufällig, benutzerdefiniert), Kategorien und Notizen; *Als Voreinstellung speichern* für deine eigenen, jeweils mit eigenem Alarmton, wenn du möchtest. Arten: eine Länge, eine zufällige Länge in einem Bereich, **Bis zu einer Zeit** (klingelt zu einer Tageszeit), **Stoppuhr** (zählt hoch; *Lap* notiert die bisherige Zeit, und die Laps gehen in die Notiz des Protokolls) und **Sequenz** (Schritte je eine pro Zeile, Minuten dann ein Name, so oft hintereinander, wie du möchtest). **Wenn es endet:** nur klingeln, klingeln und es erneut starten, oder klingeln und dann eine deiner Voreinstellungen starten.
- **⛶ Vollbild:** ein laufender Timer oder der zufällige Timer nimmt den ganzen Bildschirm ein (Esc verlässt).
- **Alarme:** nach Zeit und Wochentag; sie klingeln auch, wenn die App geschlossen ist (Android). Der nächste Alarm wird unter Alarme angezeigt.
- **Timer-Protokoll:** alles, was du gemessen hast, nach Tag gruppiert, mit Suche, Kategorien, einem Archiv, *Als CSV kopieren*, einem *Zeit nach Kategorie*-Diagramm, *Zeit pro Tag* (7 Tage, 30 Tage oder Monatsansicht) und einem **täglichen Ziel** in Minuten für jede Kategorie (leer: keines).
- **Wenn die Zeit abgelaufen ist:** große Flip-Karten bei 00:00, die rot leuchten, mit **5 Min. wiederholen** und **Erneut starten** (Space oder Esc schließt, S wiederholt). Bildschirm blinken, oben anzeigen, nur vibrieren, eigene Alarmtöne (in Reihenfolge oder zufällig), Alarmlautstärke.
- **Während ein Timer läuft:** Bildschirm wach halten. Windows und Linux: Tray-Optionen, **▣ Kleines Fenster** (ein Timer in einem kleinen Fenster, das über deinen anderen Fenstern bleibt, auch ein Spiel in einem randlosen Fenster) und *Nächsten Timer auf dem Taskbar-Symbol, im Fenstertitel und im Tray anzeigen* (aus). Android: App wieder öffnen, wenn sie geschlossen ist, eine schwebende Blase (ein Tippen öffnet die App, gedrückt halten stoppt den angezeigten Timer) und ein Home-Screen-Widget (auf einem PC werden diese Schalter nicht angezeigt).
- **Tastatur:** **Space** wirft oder würfelt, **Enter** startet / stoppt den Timer. Windows und Linux: **Tastenkürzel** (Einstellungen), die überall funktionieren, auch während ein Spiel im Vordergrund ist: *Werfen, würfeln oder auswählen*, *Meine letzte Voreinstellung starten* und *Alles pausieren oder fortsetzen*. Keines ist eingestellt, bis du eines einstellst. Sie werden dem eigenen Hotkey-Dienst des Systems übergeben: Die App wird nur informiert, wenn genau diese Kombination gedrückt wird, und keine andere Taste wird überwacht.
- **Updates:** *Nach Updates suchen* (Windows und Linux) oder nach unten ziehen (Android); ein Bildschirm zeigt jeden Schritt, mit dem, was gerade passiert, oben. Wenn eines gefunden wird: **Jetzt installieren** oder **Später**; nichts wird ohne Klick heruntergeladen. Ein Update wartet, während ein Countdown läuft oder ein Alarm klingelt (Installation startet die App neu), und ein abgebrochener Download, der kein Programm ist oder nicht auf eine volle Festplatte passt, wird abgelehnt und sagt warum. *Beim Öffnen der App nach Updates suchen* und *Updates automatisch installieren* sind optional (aus): mit beiden aktiv, wird ein Update, das beim Öffnen der App gefunden wird, ohne Druck installiert. *Sofort installieren, wenn ich Nach Updates suche drücke* (Einstellungen → Updates, aus) installiert eine Version, die eine von dir gestartete Prüfung findet.
- **Mit Windows starten** (Linux: *Beim Anmelden starten*, optional, aus): öffnet sich versteckt, wenn du dich anmeldest.
- **Dein Look:** wie die anderen aGolden-Apps. Light, Dark und AMOLED-Themen, Textgröße (die echte Zoomstufe des Fensters: mit großem Text legt die App sich wie ein kleineres Fenster aus, und die oberste Zeile bleibt eine Zeile). Auf einem Computer sitzt jeder Tab in Spalten, die so hoch sind wie das Fenster; auf einem Telefon oder Tablet sind die Tabs eine Leiste unten mit Icons, und jeder Tab wird in voller Größe angezeigt und gescrollt. Wische links oder rechts, um auf einem Touchscreen zwischen Tabs zu wechseln. Im Tray oder minimiert ruht die reine Zeichenarbeit (Timer und Alarme laufen mit voller Geschwindigkeit weiter).
- **Einstellungen:** in einem breiten Fenster ist jede Gruppe eine Karte, in 2 oder 3 Spalten, mit einer Suche oben (sie findet auch ähnliche Treffer), und Updates und die Gefahrenzone unten quer. **Wo die App ist** (Windows und Linux) zeigt die .exe (AppImage) mit **Anzeigen** und **Verschieben…** (Mit Windows starten und deine Kürzel folgen ihr).
- **Einstellungen → KI/Internet:** zuerst in Einstellungen. **Internet** ist standardmäßig aus: während es aus ist, geht nichts in der App online, außer Update-Prüfungen (die haben ihre eigenen Schalter), und WebDAV-Kopien der Sicherung warten. Die **Wer antwortet ✨**-Optionen darunter sind in jeder aGolden-App gleich und starten bei **Aus**; diese App hat keinen ✨-Button, fragt also nie eine KI etwas.
- **Sicherung (Windows und Linux, optional, aus):** das Speichern-Symbol neben Einstellungen. Eine Kopie der App-Einstellungen, mit deinen Timern, Voreinstellungen und dem Protokoll (deine Schlüssel nur in einer mit Passwort gesperrten Kopie), geht an die Orte, die du wählst: **ein Ordner** (OneDrive-, Google Drive- oder Dropbox-Ordner funktionieren auch), **ein USB-Stick** (kopiert, wenn er eingesteckt ist) oder **WebDAV / Nextcloud** (nur wenn Internet an ist), jede Änderung, einmal am Tag oder nur, wenn du drückst. **Mit Passwort sperren** verschlüsselt die Kopie (AES-256-GCM, Schlüssel aus deinem Passwort mit scrypt); **Vergleichen** zeigt, was eine Kopie ändern würde, und **Zurückbringen** stellt sie wieder her (nur die eigenen Einstellungen der App, nach einer Kopie des aktuellen Zustands).
- **Protokolle (Windows und Linux):** die App führt eine kurze Liste ihrer eigenen Fehler nur auf diesem Computer (`Settings\logs\errors.txt`, höchstens 512 KB, eine ältere Datei aufbewahrt; Zurücksetzen leert sie). Nichts wird gesendet. **Meine Protokolle exportieren** speichert eine Kopie, aus der zuerst persönliche Details entfernt wurden (dein Benutzername, der Name dieses Computers, dein Home-Ordner, E-Mail- und Internetadressen, Schlüssel) und zeigt sie an, bevor du sie speicherst.
- **Der Münzton:** "Coin Flip" von EricsSoundschmiede auf [Freesound](https://freesound.org/people/EricsSoundschmiede/sounds/709261/), CC0 (Public Domain); siehe [SOUND-LICENSE.txt](SOUND-LICENSE.txt). In die App integriert.

**Alles startet aus.** Jeder Schalter in Einstellungen ist beim ersten Öffnen aus, und die App geht nicht online, bis du etwas drückst. **Internet** (Einstellungen → AI/Internet) startet aus, **Wer antwortet ✨** startet auf **Aus**, **Backup** ist aus, keine Tastenkürzel ist gesetzt, und die Protokolle werden nur auf diesem Computer gespeichert. Das Thema folgt der Hell-/Dunkel-Einstellung deines Geräts, bis du eines wählst.

## Herunterladen und starten

### Windows 10 / 11 (64-bit)
1. Lade **`aGoldenTimer.exe`** von der [neuesten Version](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) herunter.
2. Führe es aus. Es muss nichts installiert werden.
3. Die Datei ist nicht code-signiert (das kostet jedes Jahr Geld), daher kann Windows die Meldung anzeigen: *„Windows hat deinen PC geschützt“*: Klicke auf **Weitere Informationen → Trotzdem ausführen**. Um sicherzustellen, dass die Datei wirklich aus diesem Code erstellt wurde, siehe [Selbst prüfen](#checking-it-yourself).

### Linux (64-Bit)
> **Die Linux-Datei ist vorerst entfernt.** Die Datei der Version 1.10 wurde am 22. Dezember 2026 entfernt, weil einer von etwa 70 Virenscannern sie gemeldet hat. Es sieht nach einem Fehlalarm aus, aber sie bleibt entfernt, bis die Ursache gefunden und behoben ist. Die Schritte unten funktionieren wieder, sobald sie zurück ist. [Details](https://github.com/SirGoldenTaco/agoldentimer-public/releases/tag/v1.10).

1. Laden Sie **`aGoldenTimer.AppImage`** von der [neuesten Version](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) herunter.
2. Machen Sie es ausführbar: Rechtsklick → Eigenschaften → *Datei als Programm ausführen erlauben*, oder `chmod +x aGoldenTimer.AppImage`.
3. Öffnen Sie es. Keine Installation erforderlich, keine Administratorrechte. Wenn es sich nicht öffnet, starten Sie es aus einem Terminal, um den Grund zu sehen; einige Systeme benötigen FUSE 2 für AppImages (Ubuntu 24.04 oder neuer: `sudo apt install libfuse2t64`).

### Android 7 or newer
1. Lade **`aGoldenTimer.apk`** von der [latest release](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) auf dein Telefon herunter.
2. Öffne es und erlaube deinem Browser, Apps zu installieren, wenn Android danach fragt.
3. Installiere. Updates kommen nur aus diesem Repo.

Oder installiere es von [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), das jede aGolden-App installiert und aktualisiert.

Die .exe und die AppImage laufen aus jedem Ordner, in den du sie legst, und du kannst sie beliebig verschieben: Was die App speichert, befindet sich in
ihrem eigenen Ordner (siehe [Where it keeps things](#where-it-keeps-things)), nie daneben.

## Wo sie ihre Daten ablegt

- **Windows:** Alles, was die App speichert, befindet sich in einem Ordner Ihres eigenen Windows-Kontos: `C:\Users\<you>\aGolden\aGoldenTimer`:
  `Settings` (Ihre Timer, Alarme, Protokoll und Einstellungen, Schlüssel und Passwörter, falls Sie welche hinzufügen, verschlüsselt, sowie `logs` mit seinen eigenen Fehlern), `Files` (was Sie speichern), `Backups` (nur, wenn Sie Backup verwenden) und, falls die App ein Hilfsprogramm benötigt, `bin` (wird vor jedem Start anhand seines
  SHA-256-Werts geprüft; nichts wird aus einem temporären Ordner ausgeführt). Nur Ihr Konto kann ihn öffnen, daher hat jedes Konto
  auf einem geteilten PC sein eigenes.
- **Linux:** dasselbe, unter `~/aGolden/aGoldenTimer`.
- **Android:** Timer und Einstellungen bleiben innerhalb der App; Dateien, die Sie speichern, werden nach `Documents/aGoldenApps/aGoldenTimer` abgelegt.
- **Die .exe (oder AppImage) kann in jedem beliebigen Ordner liegen** und Sie können sie beliebig verschieben: nichts hängt davon ab, wo sie sich befindet. Sie verschiebt sich nie von selbst. Einstellungen → **Where the app is** → **Move…** erledigt das für Sie: Es kopiert die Datei in einen von Ihnen gewählten Ordner,
  zeigt *Start with Windows* und Ihre Verknüpfungen (Desktop, Startmenü, Taskleiste) auf die neue Datei, startet von dort und
  löscht die alte Datei. Ihre Timer, Ihr Protokoll und Ihre Einstellungen bleiben, wo sie sind.
- **Schlüssel und Passwörter (die WebDAV- und Backup-Passwörter sowie ein KI-Schlüssel, falls Sie einen hinzufügen) werden verschlüsselt gespeichert:** auf Windows mit dem eigenen Schutz von Windows für Ihr Konto (DPAPI), auf Linux im
  System-Schlüsselbund (ohne Schlüsselbund: nur, während die App läuft, sodass Sie ihn beim nächsten Mal erneut eingeben).

### Umstieg von einer früheren Version (1.3 oder älter) auf einem Computer

Die frühere Version speicherte ihre Daten an einem anderen Ort. Beim ersten Öffnen dieser Version kopiert sie Ihre Timer, das Protokoll und die Einstellungen von dort und lässt den alten Ordner unverändert:

- **Windows:** `%APPDATA%\aGoldenTimer.exe` (diesen Pfad in die Adressleiste des Datei-Explorers eingeben).
- **Linux:** `~/.local/share/aGoldenTimer`.

Sobald die neue Version Ihre Timer und das Protokoll anzeigt, wird der alte Ordner nicht mehr verwendet und kann gelöscht werden. Der Download ist größer als zuvor (die App läuft nun in derselben Shell wie die anderen aGolden-Apps).

## Was sie auf deinem PC anfasst

### Windows
| | |
|---|---|
| **Reads** | Nur eigene Daten und die Sounddateien, die Sie für Alarme auswählen. Beim Öffnen der Starteinstellung: die `Settings\look.json` der anderen aGolden-Apps (deren Theme, Sprache, aGoldenHub-Leiste und Fensterschalter), um **Einstellungen aus einer anderen aGolden-App übernehmen** anzubieten; nichts anderes von ihnen. |
| **Notes from aGoldenHub** | Während die App läuft, sucht sie etwa zweimal pro Sekunde nach zwei kleinen Notizdateien in ihrem eigenen `Settings`-Ordner: `quit.txt`, hinterlassen von [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), bevor es die App aktualisiert, deinstalliert oder schließt, oder von einer zweiten Kopie dieser App, wenn Sie deren **Force close** wählen (die offene Kopie beendet sich dann auf normalem Weg), und `raise.txt`, hinterlassen von aGoldenHub, wenn Sie die App dort anklicken, während sie bereits offen ist (sie kommt in den Vordergrund). Die App löscht die Notiz und liest nichts daraus; sie löscht auch eine verbliebene Notiz beim Start. Nichts wird online gesendet. |
| **Writes** | `C:\Users\<you>\aGolden\aGoldenTimer\Settings` (Timer, Alarme, Log, Einstellungen, `look.json` mit dem Theme, der Sprache und den Fensterschaltern dieser App, `logs` mit ihren eigenen Fehlern) und `Files` daneben (was Sie speichern). Bei aktiviertem Backup: `Backups` daneben und die von Ihnen gewählten Orte. Während eine von Ihnen gewählte Aktualisierung installiert wird: die neue `.exe` neben der alten, ausgetauscht durch die eigene Eingabeaufforderung von Windows (siehe [Pop-ups and command windows](#pop-ups-and-command-windows)). Bei **Move…**: die .exe im von Ihnen gewählten Ordner (die alte wird dann gelöscht). |
| **Changes to Windows** | Nur wenn Sie *Start with Windows* aktivieren: ein Eintrag in der Autostartliste Ihres Benutzers (Taskleiste → Startprogramme), entfernt, wenn Sie es deaktivieren. **Move…** zeigt diesen Eintrag und Ihre eigenen Verknüpfungen zur App (Desktop, Startmenü, Taskleiste) auf die verschobene Datei. Von Ihnen festgelegte Tastenkürzel werden während des App-Laufs über den eigenen Hotkey-Dienst von Windows registriert und beim Beenden freigegeben. |
| **Administrator rights** | Nie angefordert. |

### Linux
| | |
|---|---|
| **Liest** | Nur eigene Daten und die Sounddateien, die Sie für Alarme auswählen. Beim Öffnen der Starteinstellung: die `Settings/look.json` der anderen aGolden-Apps, um **Einstellungen aus einer anderen aGolden-App übernehmen** anzubieten; nichts anderes von ihnen. |
| **Schreibt** | `~/aGolden/aGoldenTimer/Settings` (Timer, Alarme, Protokoll, Einstellungen, `look.json`, `logs`) und `Files` daneben. Bei aktivierter Sicherung: `Backups` daneben und die von Ihnen gewählten Orte. Während die von Ihnen gewählte Aktualisierung installiert wird: das neue `.AppImage` neben dem alten, an Ort und Stelle ausgetauscht. Mit **Verschieben…**: das AppImage im von Ihnen gewählten Ordner (das alte wird dann gelöscht). |
| **Änderungen an Ihrem System** | Nur, wenn Sie *Beim Anmelden starten* aktivieren: eine Datei in `~/.config/autostart`, die entfernt wird, wenn Sie es deaktivieren (**Verschieben…** verweist auf die verschobene Datei). Von Ihnen festgelegte Tastenkürzel werden während der App-Ausführung über den eigenen Hotkey-Dienst des Desktops registriert. |
| **Administratorrechte** | Nie angefordert. |

### Android
| | |
|---|---|
| **Liest** | Nur eigene Daten und die von Ihnen gewählten Sounddateien. |
| **Schreibt** | In den eigenen privaten Speicher; Dateien, die Sie in `Documents/aGoldenApps/aGoldenTimer` speichern. |
| **Berechtigungen** | Internet; ein Vordergrunddienst und Benachrichtigungen (laufende Timer und Wecker); exakte Wecker; der Vollbild-Wecker; Anzeige über anderen Apps (schwebende Blase, *Im Vordergrund anzeigen*); Vibration; Start bei Systemstart (bringt Ihre Wecker nach einem Neustart zurück); Installation eigener Updates (Android fragt ab). |
| **Root (optional)** | Nur wenn Sie es erlauben: öffnet die App nach einem Neustart des Telefons erneut oder wenn sie geschlossen wurde, während ein Timer läuft (`am start`). |

## Was über das Internet gesendet wird

**Von selbst:** nichts. Es prüft nur nach Updates, wenn du auf *Nach Updates suchen* drückst (Windows und Linux) oder nach unten ziehst (Android), oder jedes Mal beim Öffnen, wenn du *Beim Öffnen der App nach Updates suchen* aktivierst. Ein Update wird nur heruntergeladen, wenn du auf **Jetzt installieren** drückst, oder von selbst, wenn du *Updates automatisch installieren* (für die Prüfung beim Öffnen) oder *Sofort installieren, wenn ich auf Nach Updates suche drücke* (für eine von dir gestartete Prüfung) aktivierst.

Alles andere passiert nur, wenn du die Funktion nutzt:

- **Update-Prüfungen:** Windows und Linux: `github.com`: die Adresse, auf die die „Neueste Version“ dieses Repositories zeigt (das ist die neueste Version), und der direkte Downloadlink der Datei, wenn du auf **Jetzt installieren** drückst. GitHub zählt weder das eine noch das andere gegen sein stündliches Limit; falls es jemals „zu viele“ meldet, teilt dir die App die Zeit mit, zu der du es erneut versuchen kannst. Android: die neueste Version dieses Repositories auf `api.github.com` und der Downloadlink der Datei auf `github.com`, wenn du auf **Jetzt installieren** drückst.
- **Schriftarten:** keine. Alfa Slab One, Barlow und JetBrains Mono sind in die App eingebaut (SIL Open Font License, siehe [FONTS-LICENSE.md](FONTS-LICENSE.md)).
- **WebDAV / Nextcloud** (Windows und Linux), nur wenn du Backup mit einem WebDAV-Ort aktiviert und Internet eingeschaltet ist: die Sicherungskopie, an die Adresse, die du eingegeben hast (sie muss mit `https://` beginnen).
- **Ein KI-Dienst** (Einstellungen → KI/Internet, startet auf Aus). Diese App hat keinen ✨-Button und fragt nie eine KI etwas ab. Wenn du dort trotzdem einen auswählst, fragt die Karte sie nur nach ihrer Liste von Modellen (OpenRouter, Anderer Dienst, Auf diesem PC) und sendet, wenn du auf *Verbindung testen* drückst, einen kurzen Test mit deinem Schlüssel. **Claude:** `api.anthropic.com`; **OpenRouter:** `openrouter.ai`; **Anderer Dienst:** die Adresse, die du eingegeben hast; **Auf diesem PC (Ollama):** `127.0.0.1:11434`, was deinen Computer nie verlässt.

- **Die aGoldenHub-Karte und -Leiste** (Einstellungen → aGoldenHub): Die Karte zeigt eine der anderen öffentlichen aGolden-Apps, mit einem Link zu
  [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public); **aGoldenHub-Leiste am unteren Rand der App anzeigen** (anfangs aus) fügt eine Leiste hinzu, die durch sie hindurchgeht. Beide sind
  normale Links: Es wird nichts geladen oder gesendet, bis du auf einen klickst.

Das ist die vollständige Liste der Adressen im Code. Es gibt kein Konto, keine Werbung, keine Analysen und keinen Log-Server. Wenn **Internet** aus ist (Einstellungen → KI/Internet, anfangs aus), können nur die Update-Prüfungen online gehen, und nur wie oben beschrieben.

## Pop-ups und Befehlsfenster

Jede Frage und jede Meldung ist ein eigenes Pop-up der App mit eigenem Erscheinungsbild. Ein Befehlsfenster wird nur in zwei Fällen angezeigt, und ein Pop-up in der App kündigt dies vorher an und erklärt, was es tut: Während eine Installation läuft (**Auf v… aktualisieren**, **Aktualisierung erzwingen** oder **Sofort installieren, wenn ich auf „Nach Updates suchen“ drücke**: Die eigene Eingabeaufforderung von Windows wartet darauf, dass die App geschlossen wird, ersetzt die alte .exe durch die neue Version, öffnet die App erneut und schließt sich selbst) und für **App zurücksetzen** / **Deinstallieren** im Gefahrenbereich (es führt den Vorgang zu Ende, sobald die App geschlossen wurde).

**Erzwungenes Beenden** (wird angeboten, wenn eine zweite Kopie geöffnet wird, während bereits eine geöffnet ist): Wenn die geöffnete Kopie als Administrator ausgeführt wird und Windows das Beenden verweigert, erscheint ein Popup, das dies mitteilt und zunächst fragt. Erst nach **Ja** startet die App Windows PowerShell einmalig, ohne Fenster, um Windows um Administratorrechte zu bitten (Windows zeigt seine eigene Abfrage) und diese Kopie zu beenden; es wird nichts anderes ausgeführt. **Nein** lässt alles so, wie es ist.

Die **Beenden …?**-Frage (wird angezeigt, wenn **Vor dem Beenden fragen** aktiviert ist) enthält ein **Nicht mehr fragen**-Kästchen: Wenn dieses angekreuzt und **Beenden** gedrückt wird, wird **Vor dem Beenden fragen** deaktiviert, und Einstellungen aktiviert es wieder. Kein anderes Pop-up enthält ein solches Kästchen; die Gefahrenzone und alles, was Dateien verschiebt oder löscht, fragt jedes Mal.

## Selbst nachprüfen

- **Der Code:** Alles, was die App ausführt, befindet sich in diesem Repository (`desktop/` für Windows und Linux, `app/` für Android).
- **Erstellt von GitHub:** Jede Version wird von GitHub Actions aus diesem Code erstellt ([`.github/workflows/build.yml`](.github/workflows/build.yml)), auf den eigenen Maschinen von GitHub; nichts wird manuell hochgeladen. Jede Version benennt den Commit und verlinkt den exakten Build.
- **Signierte Attestationen:** GitHub signiert einen Nachweis darüber, welcher Build jede Datei erstellt hat. Mit der [GitHub CLI](https://cli.github.com):

  ```
  gh attestation verify aGoldenTimer.exe -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.apk -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.AppImage -R SirGoldenTaco/agoldentimer-public
  ```

- **SHA-256 und VirusTotal:** Jede Version listet die SHA-256-Prüfsumme jeder Datei und verlinkt deren VirusTotal-Scan (ca. 70 Antivirus-Engines).
- **Kein Log-Server:** Die App hat keine Adresse, an die Logs oder Berichte gesendet werden.
- **Der Android-Signierungsschlüssel** gehört ausschließlich zu den öffentlichen Editionen von aGolden; sein Zertifikat nennt keine Person (`CN=aGolden public edition`).
- **Selbst bauen:** Fork das Repository und führe den *Build apps*-Workflow aus, oder auf deinem PC:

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

## Entfernen

> ⚠️ **App zurücksetzen** und **Deinstallieren** sind nicht rückgängig zu machen: Sie löschen Ihre Timer, Alarme, deren Protokoll und deren Einstellungen, einschließlich der Schlüssel und des Fehlerprotokolls. **Von Ihnen gespeicherte Dateien bleiben erhalten**, es sei denn, Sie aktivieren das Kästchen unten. Auch die Kopien von Backup (`Backups` und die von Ihnen gewählten Speicherorte) bleiben erhalten: Löschen Sie diese selbst, wenn Sie sie entfernen möchten.

**Über die App:** Einstellungen → **Gefahrenzone** (dunkelrot, eingeklappt, bis Sie sie öffnen). Drücken Sie eine Schaltfläche 3-mal, dann fragt die App ein letztes Mal nach und zeigt genau an, was gelöscht und was behalten wird; es passiert nichts, es sei denn, Sie bestätigen mit Ja.

- **App zurücksetzen** leert den `Settings`-Ordner und öffnet ihn erneut.
- **Deinstallieren** entfernt `Settings` und `bin`, die Verknüpfungen und den Autostart mit Windows (Linux: bei der Anmeldung). Anschließend teilt die App Ihnen mit, wo sich die .exe befindet (sie wird nur gelöscht, wenn sie sich im App-Ordner befindet; andernfalls löschen Sie sie selbst). **Von Ihnen gespeicherte Dateien bleiben erhalten**, es sei denn, Sie aktivieren **Auch meine gespeicherten Dateien löschen (N Dateien, X MB)** (standardmäßig deaktiviert). Ein von Ihnen selbst gewählter Ordner bleibt immer erhalten, ebenso wie `Backups`, wenn er Kopien enthält (das Pop-up listet dies unter *Diese bleiben erhalten* auf). Der App-Ordner wird nur gelöscht, wenn nichts mehr darin enthalten ist.

**Manuell:**

**Windows:** Schließen Sie die App (auch aus dem Systembereich) und löschen Sie `aGoldenTimer.exe` an dem Ort, an dem Sie sie abgelegt haben, dann `C:\Users\<you>\aGolden\aGoldenTimer` (der `Files`-Ordner enthält Ihre gespeicherten Dateien und `Backups` die Kopien von Backup: Bewahren Sie diese auf, wenn Sie sie behalten möchten). Wenn Sie *Mit Windows starten* aktiviert haben, deaktivieren Sie dies zuerst. Der Ordner `%APPDATA%\aGoldenTimer.exe` der früheren Version kann ebenfalls gelöscht werden, falls er noch vorhanden ist.

**Linux:** Schließen Sie die App (auch aus dem Systembereich) und löschen Sie `aGoldenTimer.AppImage`, dann `~/aGolden/aGoldenTimer` (und den Ordner `~/.local/share/aGoldenTimer` der früheren Version, falls er noch vorhanden ist). Wenn Sie *Beim Anmelden starten* aktiviert haben, deaktivieren Sie dies zuerst (oder löschen Sie die entsprechende Datei in `~/.config/autostart`).

**Android:** Einstellungen → Gefahrenzone → **Deinstallieren** (mit demselben Kästchen: Wenn aktiviert, werden Ihre gespeicherten Dateien in `Documents/aGoldenApps/aGoldenTimer` sofort gelöscht, auch wenn Sie die eigene Deinstallation von Android anschließend abbrechen), oder deinstallieren Sie die App wie jede andere (lange auf das Symbol drücken → Deinstallieren): Ihre Einstellungen und Schlüssel werden damit entfernt; Dateien, die Sie in `Documents/aGoldenApps/aGoldenTimer` gespeichert haben, bleiben erhalten.

## Hinweise

- Windows 10 / 11 (64-Bit), Linux (64-Bit) und Android 7 oder neuer.
- Alarme klingeln auf Android, wenn die App geschlossen ist; auf Windows und Linux muss die App laufen (im Tray reicht es aus).
- Backup, Logs, **Wo die App ist**, das kleine Fenster, der Taskleisten-Timer und die Tastenkürzel sind nur auf Windows und Linux verfügbar.
- Ein Hobbyprojekt, bereitgestellt wie es ist, ohne Gewähr.
- Einen Fehler gefunden? [Ein Issue eröffnen](../../issues/new/choose) (persönliche Daten bitte weglassen). Ein Sicherheitsproblem? Siehe [SECURITY.md](.github/SECURITY.md).

## Was sich geändert hat

Siehe [CHANGELOG.md](CHANGELOG.md). Jede Version führt außerdem die seit der vorherigen Version geänderten Dateien auf, mit einem Link zum zeilenweisen Vergleich.

## Lizenz

[MIT](LICENSE).

## Über die App

Timer, eine Stoppuhr, Wecker, ein Zufallstimer, Münzwürfe, Würfel und Listen zum Auswählen, für Windows, Linux und Android. Alles bleibt auf Ihrem Gerät. Kein Konto, keine Verfolgung.
