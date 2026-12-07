<!-- source-sha256: 79ae1c043eba983b9857cd87f9ee4b29e338df66091367e6360342478c11bf40 -->
> Esta página se tradujo automáticamente y puede contener errores. La página en inglés es la referencia: [README.md](README.md).

# aGoldenTimer

Temporizadores, alarmas, un temporizador aleatorio, lanzamiento de monedas y dados, para Windows, Linux y Android. Todo permanece en tu dispositivo.

Gratuito y de código abierto. Las descargas se crean a partir del código de este repositorio por GitHub, y puedes verificarlo tú mismo (ver [Comprobarlo por ti mismo](#checking-it-yourself)).

## Languages

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 idiomas: English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 y 繁體中文. Todos excepto el inglés fueron traducidos con un modelo de IA local y luego
revisados: algunas líneas pueden permanecer en inglés o sonar un poco rígidas. Las correcciones son bienvenidas (abre un issue).

La app se abre en el idioma de tu dispositivo si lo tiene, en inglés en caso contrario. **Settings → Language** lo cambia en cualquier
momento: un menú que puedes plegar, con una caja de búsqueda, cada idioma escrito en su propio nombre. Todo el texto está en la propia app
(`app/src/main/assets/lang/`): nada se traduce en línea y nada se descarga.

## Agradecimientos especiales

- **Leyley** ([@blankedblaze-a11y](https://github.com/blankedblaze-a11y)): cerebro humano, pruebas e ideas
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): cerebro humano, pruebas e ideas
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): cerebro humano, pruebas e ideas
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): cerebro humano, pruebas e ideas

## Vista previa

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-coin-dark.png"><img src="docs/screenshots/timer-coin-dark.png" width="420" alt="Moneda, dados y temporizador aleatorio"></a><br><b>Moneda, dados y temporizador aleatorio</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-timers-light.png"><img src="docs/screenshots/timer-timers-light.png" width="420" alt="Temporizadores y registro"></a><br><b>Temporizadores y registro</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-settings-dark.png"><img src="docs/screenshots/timer-settings-dark.png" width="420" alt="Ajustes (todas las opciones)"></a><br><b>Ajustes (todas las opciones)</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-phone-amoled.png"><img src="docs/screenshots/timer-phone-amoled.png" width="220" alt="En Android (AMOLED)"></a><br><b>En Android (AMOLED)</b></td></tr>
</table>

<sub>Las capturas de pantalla son la propia interfaz de la app creada a partir de este código (la pequeña etiqueta *Web* / *Android* junto a su nombre indica el modo de vista previa en el que se tomaron).</sub>

## Primer inicio

La primera vez que lo abras (y una vez después de una actualización), un breve **Start setup** te guiará a través de cada configuración, una pantalla a la vez. Nada cambia a menos que lo modifiques; **Skip the start setup** (Omitir la configuración inicial) deja todo como está, y Settings → Start setup → **Run the start setup again** (Ejecutar la configuración inicial de nuevo) lo muestra de nuevo. **Ask before quitting** (Preguntar antes de salir) (Settings, off) hace que la X y Salir pregunten primero.

## Lo que hace

- **Lanzamiento de moneda y dados:** de d3 a d20: elige cara o cruz, *Mejor de 3*, un sonido de moneda incorporado o el tuyo propio, estadísticas y los últimos 10 lanzamientos y tiradas.
- **Temporizador aleatorio:** se activa en algún momento entre un tiempo mínimo y máximo (rangos rápidos: 5–20 s, 30 s–3 min, 1–10 min, 10–30 min). Opcional: mantener el tiempo en secreto, repetir automáticamente, iniciarlo cuando ganes un lanzamiento o tirada.
- **Temporizadores:** varios a la vez, preajustes (descansos, almuerzo, aleatorio, personalizado), categorías y notas; *Guardar como preajuste* para los tuyos propios.
- **Alarmas:** por hora y día de la semana; suenan incluso cuando la app está cerrada.
- **Registro de temporizadores:** todo lo que hayas cronometrado, agrupado por día, con búsqueda, categorías, un archivo, *Copiar como CSV* y un gráfico de *tiempo por categoría*.
- **Cuando el tiempo se agota:** parpadea la pantalla, aparece en primer plano, vibración solamente, tus propios sonidos de alarma (en orden o al azar), volumen de la alarma.
- **Mientras un temporizador se ejecuta:** mantener la pantalla activa, opciones de bandeja (Windows y Linux); volver a abrir la app si está cerrada, una burbuja flotante y un widget de pantalla de inicio (Android solamente: en un PC esos interruptores no se muestran).
- **Teclado:** **Space** lanza o tira, **Enter** inicia / detiene el temporizador.
- **Actualizaciones:** *Buscar actualizaciones* (Windows) o tirar hacia abajo (Android). Cuando se encuentra una: **Instalar ahora** o **Más tarde**; nada se descarga sin un clic. *Buscar actualizaciones al abrir la app* e *Instalar actualizaciones automáticamente* son opcionales (desactivadas): con ambas activadas, una actualización encontrada al abrir la app se instala sin pulsar. *Instalar inmediatamente cuando pulse Buscar actualizaciones* (Ajustes → Actualizaciones, desactivado) instala una versión que una comprobación que hayas iniciado encuentra.
- **Iniciar con Windows** (Linux: *Iniciar al iniciar sesión*, opcional, desactivado): se abre oculto al iniciar sesión.
- **Tu aspecto:** Temas claro, oscuro y AMOLED, tamaño del texto.
- **El sonido de la moneda:** "Coin Flip" de EricsSoundschmiede en [Freesound](https://freesound.org/people/EricsSoundschmiede/sounds/709261/), CC0 (dominio público); ver [SOUND-LICENSE.txt](SOUND-LICENSE.txt). Integrado en la app.

**Todo empieza desactivado.** Cada interruptor en Ajustes está desactivado la primera vez que abres la app, y la app no se conecta hasta que pulsas algo. El tema sigue la configuración de luz/oscuridad de tu dispositivo hasta que eliges uno.

## Descargar y ejecutar

### Windows 10 / 11 (64-bit)
1. Descarga **`aGoldenTimer.exe`** desde la [última versión](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest).
2. Ejecútalo. No hay nada que instalar.
3. El archivo no está firmado digitalmente (eso cuesta dinero cada año), por lo que Windows podría mostrar *"Windows protegió tu PC"*: haz clic en **Más información → Ejecutar de todos modos**. Para asegurarte de que el archivo realmente se compiló a partir de este código, consulta [Verificarlo tú mismo](#checking-it-yourself).

### Linux (64-bit)
1. Descarga **`aGoldenTimer.AppImage`** desde la [última versión](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest).
2. Hazlo ejecutable: clic derecho → Propiedades → *Permitir ejecutar el archivo como programa*, o `chmod +x aGoldenTimer.AppImage`.
3. Ábrelo. No hay nada que instalar, no se requieren derechos de administrador. Si no se abre, inícialo desde una terminal para ver por qué; algunos sistemas necesitan FUSE 2 para AppImages (Ubuntu 24.04 o posterior: `sudo apt install libfuse2t64`).

### Android 7 o superior
1. Descarga **`aGoldenTimer.apk`** desde la [última versión](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) en tu teléfono.
2. Ábrelo y permite que tu navegador instale aplicaciones cuando Android lo solicite.
3. Instala. Las actualizaciones provienen únicamente de este repositorio.

O instálalo desde [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), que instala y actualiza todas las aplicaciones de aGolden.

El .exe y el AppImage se ejecutan desde cualquier carpeta en la que los coloques, y puedes moverlos en cualquier momento: lo que la aplicación guarda está en su propia carpeta (ver [Dónde guarda las cosas](#where-it-keeps-things)), nunca junto a ella.

## Donde guarda las cosas

- **Windows:** todo lo que guarda la app está en una carpeta de tu propia cuenta de Windows, `C:\Users\<you>\aGolden\aGoldenTimer`:
  `Settings` (tus temporizadores, alarmas, registro y ajustes), `Files` (lo que guardas) y, si la app necesita un programa auxiliar, `bin` (verificado con su
  SHA-256 antes de cada inicio; nada se ejecuta desde una carpeta temporal). Solo tu cuenta puede abrirla, así que cada cuenta
  en un PC compartido tiene la suya propia.
- **Linux:** lo mismo, en `~/aGolden/aGoldenTimer`.
- **Android:** los temporizadores y ajustes se quedan dentro de la app; los archivos que guardas van a `Documents/aGoldenApps/aGoldenTimer`.
- **El .exe (o AppImage) puede estar en cualquier carpeta** y puedes moverlo en cualquier momento: nada depende de dónde esté. Nunca
  se mueve por sí solo.

### Proveniente de una versión anterior (1.3 o anterior) en un ordenador

La versión anterior guardaba sus datos en otro lugar. La primera vez que se abra esta versión, copiará sus temporizadores, registro y
configuración desde allí, y dejará la carpeta antigua exactamente como está:

- **Windows:** `%APPDATA%\aGoldenTimer.exe` (escríbelo en la barra de direcciones del Explorador de archivos).
- **Linux:** `~/.local/share/aGoldenTimer`.

Una vez que la nueva versión muestre sus temporizadores y registro, esa carpeta antigua ya no se utilizará y se podrá eliminar. La descarga es
más grande que antes (la aplicación ahora se ejecuta en el mismo entorno que las otras aplicaciones aGolden).

## Lo que afecta en tu PC

### Windows
| | |
|---|---|
| **Lee** | Solo sus propios datos y los archivos de sonido que elijas para las alarmas. |
| **Notas de aGoldenHub** | Mientras la app se ejecuta, busca aproximadamente dos veces por segundo dos pequeños archivos de nota en su propia carpeta `Settings`: `quit.txt`, dejado por [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) antes de actualizar, desinstalar o cerrar la app, o por una segunda copia de esta app cuando eliges su **Cerrar forzadamente** (la copia abierta entonces se cierra de la manera normal), y `raise.txt`, dejado por aGoldenHub cuando haces clic en la app allí mientras ya está abierta (aparece en primer plano). La app borra la nota y no lee nada de ella; también borra una sobrante al iniciarse. Nada se envía en línea. |
| **Escribe** | `C:\Users\<you>\aGolden\aGoldenTimer\Settings` (temporizadores, alarmas, registro, configuración) y `Files` junto a ella (lo que guardas). Mientras una actualización que elijas se instala: el nuevo `.exe` junto al antiguo, intercambiado en su lugar por el propio símbolo del sistema de Windows (ver [Ventanas emergentes y de comandos](#pop-ups-and-command-windows)). |
| **Cambios en Windows** | Solo si activas *Iniciar con Windows*: una entrada en la lista de inicio de tu usuario (Administrador de tareas → Aplicaciones de inicio), eliminada cuando lo desactivas. |
| **Derechos de administrador** | Nunca se solicita. |

### Linux
| | |
|---|---|
| **Lee** | Solo sus propios datos y los archivos de sonido que elijas para las alarmas. |
| **Escribe** | `~/aGolden/aGoldenTimer/Settings` (temporizadores, alarmas, registro, configuración) y `Archivos` junto a él. Durante una actualización que elijas, instala el nuevo `.AppImage` junto al antiguo, intercambiándolos. |
| **Cambios en tu sistema** | Solo si activas *Iniciar al iniciar sesión*: un archivo en `~/.config/autostart`, que se elimina al desactivarlo. |
| **Derechos de administrador** | Nunca se solicita. |

### Android
| | |
|---|---|
| **Lee** | Solo sus propios datos y los archivos de sonido que selecciones. |
| **Escribe** | Su propio almacenamiento privado; archivos que guardas en `Documents/aGoldenApps/aGoldenTimer`. |
| **Permisos** | Internet; un servicio en primer plano y notificaciones (ejecutando temporizadores y alarmas); alarmas exactas; la alarma de pantalla completa; mostrarse sobre otras aplicaciones (burbuja flotante, *Aparecer arriba*); vibrar; ejecutarse al inicio (recuperar tus alarmas después de un reinicio); instalar sus propias actualizaciones (Android pregunta). |
| **Root (opcional)** | Solo si lo permites: vuelve a abrir la aplicación después de que el teléfono se reinicie, o si se cerró mientras se ejecutaba un temporizador (`am start`). |

## Lo que envía a través de internet

**Por sí sola:** nada. Solo comprueba si hay actualizaciones cuando presionas *Buscar actualizaciones* (Windows y Linux) o bajas la pantalla (Android), o cada vez que se abre si activas *Buscar actualizaciones al abrir la aplicación*. Una actualización solo se descarga cuando presionas **Instalar ahora**, o por sí sola si activas *Instalar actualizaciones automáticamente* (para la comprobación al abrir) o *Instalar inmediatamente cuando presione Buscar actualizaciones* (para una comprobación que inicias tú).

Todo lo demás ocurre solo cuando usas la función:

- **Comprobaciones de actualización:** `github.com`: donde apunta la dirección de la "versión más reciente" de este repositorio (es decir, la versión más nueva), y el enlace de descarga directa del archivo cuando presionas **Instalar ahora**. GitHub no cuenta ninguno de los dos para su límite por hora; si alguna vez dice "demasiadas", la aplicación te indica cuándo volver a intentarlo.
- **Fuentes:** ninguna. Alfa Slab One, Barlow y JetBrains Mono están integradas en la aplicación (SIL Open Font License, ver [FONTS-LICENSE.md](FONTS-LICENSE.md)).

- **La tarjeta y la barra de aGoldenHub** (Configuración → aGoldenHub): la tarjeta muestra una de las otras aplicaciones públicas de aGolden, con un enlace a [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public); **Mostrar la barra de aGoldenHub en la parte inferior de la aplicación** (desactivada por defecto) agrega una barra que recorre todas ellas. Ambos son enlaces simples: nada se carga ni se envía hasta que haces clic en uno.

Esa es la lista completa de direcciones en el código. No hay cuenta, ni anuncios, ni análisis y no hay servidor de registro.

## Ventanas emergentes y ventanas de comando

Cada pregunta y mensaje es una ventana emergente propia de la app, con su propia apariencia. Una ventana de comando solo aparece en dos casos, y una ventana emergente dentro de la app lo indica primero, junto con lo que hace: durante la instalación de una actualización (**Actualizar a v…**, **Forzar actualización** o **Instalar inmediatamente al pulsar Comprobar actualizaciones**: el propio símbolo del sistema de Windows espera a que la app se cierre, coloca la nueva versión en lugar del .exe antiguo, abre la app de nuevo y se cierra), y para **Restablecer la app** / **Desinstalar** en la Zona de peligro (finaliza la tarea una vez que la app se ha cerrado).

**Cerrar forzadamente** (se ofrece al abrir una segunda copia mientras ya hay una abierta): si la copia abierta se ejecuta como administrador y Windows se niega a cerrarla, aparece una ventana emergente que lo indica y pregunta primero. Solo después de **Sí** la app inicia Windows PowerShell una vez, sin ventana, para pedir a Windows derechos de administrador (Windows muestra su propia pregunta) y cerrar esa copia; no se ejecuta nada más. **No** deja todo como está.

La pregunta **¿Salir…?** (que se muestra cuando **Preguntar antes de salir** está activada) tiene una casilla **No volver a preguntar**: marcarla y pulsar **Salir** desactiva **Preguntar antes de salir**, y Configuración la vuelve a activar. Ninguna otra ventana emergente tiene dicha casilla; la Zona de peligro y cualquier cosa que mueva o elimine archivos pregunta cada vez.

## Compruébalo tú mismo

- **The code:** todo el código que ejecuta la app está en este repositorio (`desktop/` para Windows y Linux, `app/` para Android).
- **Built by GitHub:** cada lanzamiento se crea con GitHub Actions a partir de este código ([`.github/workflows/build.yml`](.github/workflows/build.yml)), en las propias máquinas de GitHub; nada se sube manualmente. Cada lanzamiento nombra el commit y enlaza al build exacto.
- **Signed attestations:** GitHub firma un registro de qué build creó cada archivo. Con el [GitHub CLI](https://cli.github.com):

  ```
  gh attestation verify aGoldenTimer.exe -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.apk -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.AppImage -R SirGoldenTaco/agoldentimer-public
  ```

- **SHA-256 y VirusTotal:** cada lanzamiento lista el SHA-256 de cada archivo y enlaza a su escaneo en VirusTotal (aproximadamente 70 motores antivirus).
- **Sin servidor de registro:** la aplicación no tiene ninguna dirección a la que enviar registros o informes.
- **La clave de firma de Android** pertenece únicamente a las ediciones públicas de aGolden; el nombre de su certificado no corresponde a ninguna persona (`CN=aGolden public edition`).
- **Compílalo tú mismo:** bifurca el repositorio y ejecuta el flujo de trabajo *Build apps*, o en tu PC:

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

> ⚠️ **Reset the app** y **Uninstall** no se pueden deshacer: borran tus temporizadores, alarmas, su registro y su configuración. **Los archivos que guardaste permanecen** a menos que marques la casilla de abajo.

**Desde la app:** Configuración → **Zona de peligro** (rojo oscuro, plegada hasta que la abras). Pulsa un botón 3 veces, luego la app
te pregunta una vez más y muestra exactamente qué se va y qué permanece; nada ocurre a menos que digas Sí.

- **Reset the app** vacía su carpeta `Settings` y la abre de nuevo.
- **Uninstall** elimina sus carpetas `Settings` y `bin`, sus accesos directos y al inicio con Windows (Linux: al iniciar sesión), luego te
  indica dónde está el .exe (también se elimina solo si está dentro de la carpeta de la app; de lo contrario, elimínalo tú mismo).
  **Los archivos que guardaste permanecen**, a menos que marques **También eliminar mis archivos guardados (N archivos, X MB)** (desmarcada al principio). Una carpeta que
  elegiste tú siempre permanece. La carpeta de la app solo se elimina si no queda nada en ella.

**Manualmente:**

**Windows:** Cierra la app (también desde la bandeja del sistema) y elimina `aGoldenTimer.exe` donde lo hayas puesto, luego `C:\Users\<you>\aGolden\aGoldenTimer`
(su carpeta `Files` contiene lo que guardaste: consérvala si la quieres). Si activaste *Iniciar con Windows*, desactívala primero. La carpeta `%APPDATA%\aGoldenTimer.exe` de la versión anterior también se puede eliminar, si todavía está ahí.

**Linux:** Cierra la app (también desde la bandeja del sistema) y elimina `aGoldenTimer.AppImage`, luego `~/aGolden/aGoldenTimer` (y la carpeta `~/.local/share/aGoldenTimer` de la versión anterior, si todavía está ahí). Si activaste *Iniciar al iniciar sesión*,
desactívala primero (o elimina su archivo en `~/.config/autostart`).

**Android:** Configuración → Zona de peligro → **Uninstall** (con la misma casilla: cuando está marcada, tus archivos guardados en
`Documents/aGoldenApps/aGoldenTimer` se eliminan inmediatamente, incluso si luego cancelas la desinstalación propia de Android), o desinstálala
como cualquier app (mantén pulsado su icono → Desinstalar): su configuración y claves se eliminan con ella; los archivos que guardaste en
`Documents/aGoldenApps/aGoldenTimer` permanecen.

## Notes

- Windows 10 / 11 (64-bit), Linux (64-bit) y Android 7 o posterior.
- Las alarmas suenan cuando la app está cerrada en Android; en Windows y Linux la app tiene que estar en ejecución (en la bandeja del sistema es suficiente).
- Un proyecto personal, proporcionado tal cual, sin garantía.
- ¿Encontraste un error? [Abre un issue](../../issues/new/choose) (evita incluir datos personales). ¿Un problema de seguridad? Consulta [SECURITY.md](.github/SECURITY.md).

## Qué ha cambiado

See [CHANGELOG.md](CHANGELOG.md). Cada lanzamiento también lista los archivos modificados desde el anterior, con un enlace a la comparación línea por línea.

## Licence

[MIT](LICENSE).

## About

Temporizadores, alarmas, un temporizador aleatorio, lanzamiento de monedas y dados, para Windows, Linux y Android. Todo permanece en tu dispositivo. Sin cuenta, sin seguimiento. ⏰🛡️
