<!-- source-sha256: b7163be405a053b578472ce8ee429bb509ec3044e7892198678d4519cfcf9766 -->
> Esta página se tradujo automáticamente y puede contener errores. La página en inglés es la referencia: [README.md](README.md).

# aGoldenTimer

Temporizadores, un cronómetro, alarmas, un temporizador aleatorio, lanzamientos de moneda, dados y listas para elegir, en Windows, Linux y Android. Todo se queda en tu dispositivo.

Gratis y de código abierto. Las descargas se generan a partir del código de este repositorio por GitHub, y puedes verificarlo tú mismo (ver [Verificarlo tú mismo](#checking-it-yourself)).

## Idiomas

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 idiomas: English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 y 繁體中文. Todos, excepto el inglés, fueron traducidos con un modelo de IA local y luego
revisados: algunas líneas pueden permanecer en inglés o leerse un poco rígidas. Se aceptan correcciones (abre un issue).

La app se abre en el idioma de tu dispositivo si lo tiene, en inglés en caso contrario. **Ajustes → Idioma** lo cambia en cualquier momento: un menú que puedes plegar, con una caja de búsqueda, cada idioma escrito con su propio nombre. Todo el texto está en la propia app (`app/src/main/assets/lang/`): nada se traduce en línea y nada se descarga.

## Agradecimientos especiales

- **Leyley** ([@ThatGirlLeyley](https://github.com/ThatGirlLeyley)): cerebro humano, pruebas e ideas
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): cerebro humano, pruebas e ideas
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): cerebro humano, pruebas e ideas
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): cerebro humano, pruebas e ideas

## Vista previa

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-coin-dark.png"><img src="docs/screenshots/timer-coin-dark.png" width="420" alt="Moneda, dados y temporizador aleatorio"></a><br><b>Moneda, dados y temporizador aleatorio</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-timers-light.png"><img src="docs/screenshots/timer-timers-light.png" width="420" alt="Temporizadores y registro"></a><br><b>Temporizadores y registro</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-settings-dark.png"><img src="docs/screenshots/timer-settings-dark.png" width="420" alt="Ajustes (cada opción)"></a><br><b>Ajustes (cada opción)</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-phone-amoled.png"><img src="docs/screenshots/timer-phone-amoled.png" width="220" alt="En Android (AMOLED)"></a><br><b>En Android (AMOLED)</b></td></tr>
</table>

<sub>Las capturas de pantalla son la propia interfaz de la aplicación creada a partir de este código (la pequeña etiqueta *Web* / *Android* junto a su nombre es el modo de vista previa en el que se tomaron).</sub>

## Primer inicio

La primera vez que lo abras (y una vez después de una actualización), una breve **Configuración inicial** recorre cada ajuste: un camino de pasos por los que puedes saltar, con los ajustes de cada paso como tarjetas grandes que muestran lo que has cambiado y **Deshacer**, con Atrás y Siguiente siempre a la vista. Nada cambia a menos que tú lo cambies; **Omitir la configuración inicial** deja todo como está, y Ajustes → Configuración inicial → **Ejecutar la configuración inicial de nuevo** la muestra de nuevo. **Preguntar antes de salir** (Ajustes, desactivado) hace que la X y Salir pregunten primero.

En Windows y Linux, cuando otra aplicación de aGolden en este ordenador ha guardado sus elecciones, la configuración inicial ofrece **Traer ajustes de otra aplicación de aGolden** (desactivado): toma el tema, el idioma, la barra de aGoldenHub y los interruptores de ventana de esa aplicación. Solo se leen los pequeños archivos `look.json` de esas aplicaciones, y nada sale del ordenador.

## Qué hace

- **Lanzamiento de moneda, dados y listas:** d3 a d20, varios dados a la vez y un número para sumar o restar; llamar caras o cruces, *Mejor de 3, 5 o 7*, tus propias palabras para los dos lados de la moneda (Ajustes → Moneda), un sonido de moneda integrado o el tuyo. **Lista**: tus propias listas para elegir una, con *No elegir la misma opción dos veces* (hasta que la lista se agote) y *Devolver todas*. Estadísticas (con tus llamadas ganadas y tus elecciones) y los últimos 10 lanzamientos y tiradas.
- **Temporizador aleatorio:** suena en algún punto entre un tiempo mínimo y un tiempo máximo (rangos rápidos: 5–20 s, 30 s–3 min, 1–10 min, 10–30 min). Opcional: mantener el tiempo en secreto, repetición automática, iniciarlo cuando ganes un lanzamiento o una tirada.
- **Temporizadores:** varios a la vez, preestablecidos (descansos, almuerzo, aleatorio, personalizado), categorías y notas; *Guardar como preestablecido* para los tuyos, cada uno con su propio sonido de alarma si lo deseas. Tipos: una duración, una duración aleatoria en un rango, **Hasta una hora** (suena a una hora del día), **Cronómetro** (cuenta hacia arriba; *Vuelta* anota el tiempo transcurrido, y las vueltas van a la nota del registro) y **Secuencia** (pasos uno por línea, minutos y luego un nombre, las veces seguidas que desees). **Cuando termine:** solo sonar, sonar e iniciarlo de nuevo, o sonar y luego iniciar uno de tus preestablecidos.
- **⛶ Pantalla completa:** un temporizador en marcha o el temporizador aleatorio ocupa toda la pantalla (Esc sale).
- **Alarmas:** por hora y día de la semana; suenan incluso cuando la aplicación está cerrada (Android). La próxima alarma se muestra bajo Alarmas.
- **Registro del temporizador:** todo lo que cronometriste, agrupado por día, con búsqueda, categorías, un archivo, *Copiar como CSV*, un gráfico de *tiempo por categoría*, *Tiempo por día* (vista de 7 días, 30 días o un mes) y una **meta diaria** en minutos para cada categoría (vacío: ninguna).
- **Cuando termine el tiempo:** grandes tarjetas de lanzamiento en 00:00 brillando en rojo, con **Posponer 5 min** y **Iniciar de nuevo** (Space o Esc descarta, S pospone). Parpadeo de la pantalla, aparecer encima, solo vibración, tus propios sonidos de alarma (en orden o al azar), volumen de la alarma.
- **Mientras un temporizador está en marcha:** mantener la pantalla despierta. Windows y Linux: opciones de bandeja, **▣ Ventana pequeña** (un temporizador en una ventana pequeña que permanece sobre tus otras ventanas, también un juego en una ventana sin bordes) y *Mostrar el temporizador más cercano en el icono de la barra de tareas, en el título de la ventana y en la bandeja* (apagado). Android: reabrir la aplicación si está cerrada, una burbuja flotante (un toque abre la aplicación, mantener presionado detiene el temporizador que muestra) y un widget en la pantalla de inicio (en una PC esos interruptores no se muestran).
- **Teclado:** **Space** lanza o tira, **Enter** inicia / detiene el temporizador. Windows y Linux: **Atajos de teclado** (Ajustes) que funcionan desde cualquier lugar, incluso mientras un juego está al frente: *Lanzar, tirar o elegir*, *Iniciar mi último preestablecido* y *Pausar o reanudar todo*. Ninguno está configurado hasta que configures uno. Se entregan al servicio de combinación de teclas del propio sistema: la aplicación solo se entera cuando se presiona exactamente esa combinación, y no se vigila ninguna otra tecla.
- **Actualizaciones:** *Buscar actualizaciones* (Windows y Linux) o deslizar hacia abajo (Android); una pantalla muestra cada paso, con lo que está ocurriendo ahora en la parte superior. Cuando se encuentra una: **Instalar ahora** o **Más tarde**; nada se descarga sin un clic. Una actualización espera mientras un temporizador cuenta regresivamente o una alarma suena (instalar reinicia la aplicación), y una descarga que se interrumpe, no es un programa, o no cabe en un disco lleno se rechaza y dice por qué. *Buscar actualizaciones al abrir la aplicación* e *Instalar actualizaciones automáticamente* son opcionales (apagado): con ambos activados, una actualización encontrada al abrir la aplicación se instala sin una pulsación. *Instalar de inmediato cuando presiono Buscar actualizaciones* (Ajustes → Actualizaciones, apagado) instala una versión que una búsqueda que iniciaste encuentre.
- **Iniciar con Windows** (Linux: *Iniciar cuando me conecto*, opcional, apagado): se abre oculto cuando te conectas.
- **Tu apariencia:** la misma que las otras aplicaciones aGolden. Temas Claro, Oscuro y AMOLED, tamaño del texto (el zoom real de la ventana: con texto grande la aplicación se distribuye como una ventana más pequeña, y la fila superior permanece como una sola fila). En una computadora cada pestaña se sitúa en columnas tan altas como la ventana; en un teléfono o tableta las pestañas son una barra a lo largo de la parte inferior con iconos, y cada pestaña se muestra a tamaño completo y se desplaza. Desliza a la izquierda o a la derecha para cambiar de pestaña en una pantalla táctil. En la bandeja o minimizada, el trabajo solo de dibujo descansa (los temporizadores y alarmas mantienen la velocidad completa).
- **Ajustes:** en una ventana ancha cada grupo es una tarjeta, en 2 o 3 columnas, con una búsqueda en la parte superior (también encuentra coincidencias cercanas), y Actualizaciones y la zona de peligro a lo ancho de la parte inferior. **Dónde está la aplicación** (Windows y Linux) muestra el .exe (AppImage) con **Mostrar** y **Mover…** (Iniciar con Windows y tus atajos lo siguen).
- **Ajustes → AI/Internet:** primero en Ajustes. **Internet** comienza apagado: mientras está apagado nada en la aplicación se conecta a internet excepto las comprobaciones de actualización (tienen sus propios interruptores), y las copias de WebDAV de Copia de seguridad esperan. Las opciones de **Quién responde ✨** debajo son las mismas en cada aplicación aGolden y comienzan en **Apagado**; esta aplicación no tiene botón ✨, por lo que nunca le pregunta nada a una IA.
- **Copia de seguridad (Windows y Linux, opcional, apagado):** el icono de guardar junto a Ajustes. Una copia de los ajustes de la aplicación, con tus temporizadores, preestablecidos y registro (tus claves solo en una copia bloqueada con una contraseña), va a los lugares que elijas: **una carpeta** (las carpetas de OneDrive, Google Drive o Dropbox también funcionan), **una llave USB** (copiada cuando se conecta) o **WebDAV / Nextcloud** (solo mientras Internet está encendido), cada cambio, una vez al día o solo cuando presiones. **Bloquear con una contraseña** cifra la copia (AES-256-GCM, clave desde tu contraseña con scrypt); **Comparar** muestra lo que una copia cambiaría y **Restaurar** la recupera (solo los propios ajustes de la aplicación, después de una copia de cómo están las cosas ahora).
- **Registros (Windows y Linux):** la aplicación mantiene una lista corta de sus propios errores solo en esta computadora (`Settings\logs\errors.txt`, como máximo 512 KB, un archivo anterior conservado; Restablecer lo vacía). Nada se envía. **Exportar mis registros** guarda una copia con los detalles personales eliminados primero (tu nombre de usuario, el nombre de esta computadora, tu carpeta de inicio, direcciones de correo electrónico e internet, claves) y la muestra antes de que la guardes.
- **El sonido de la moneda:** "Coin Flip" de EricsSoundschmiede en [Freesound](https://freesound.org/people/EricsSoundschmiede/sounds/709261/), CC0 (dominio público); ver [SOUND-LICENSE.txt](SOUND-LICENSE.txt). Integrado en la aplicación.

**Todo empieza apagado.** Cada interruptor en Ajustes está apagado la primera vez que lo abres, y la app no se conecta a internet hasta que presiones algo. **Internet** (Ajustes → AI/Internet) empieza apagado, **Who answers ✨** empieza en **Apagado**, **Backup** está apagado, no hay atajo de teclado configurado y los registros se guardan solo en este equipo. El tema sigue la configuración de claro / oscuro de tu dispositivo hasta que elijas uno.

## Descargar y ejecutar

### Windows 10 / 11 (64-bit)
1. Descarga **`aGoldenTimer.exe`** de la [última versión](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest).
2. Ejecútalo. No hay nada que instalar.
3. El archivo no tiene firma digital (eso cuesta dinero cada año), por lo que Windows puede mostrar *"Windows ha protegido tu PC"*: haz clic en **Más información → Ejecutar de todos modos**. Para asegurarte de que el archivo se ha creado realmente a partir de este código, consulta [Verificarlo tú mismo](#checking-it-yourself).

### Linux (64-bit)
> **El archivo de Linux no está disponible por ahora.** El de la versión 1.10 se retiró el 22 de diciembre de 2026 porque uno de unos 70 antivirus lo marcó. Parece una falsa alarma, pero seguirá retirado hasta encontrar y corregir la causa. Los pasos de abajo volverán a funcionar cuando regrese. [Detalles](https://github.com/SirGoldenTaco/agoldentimer-public/releases/tag/v1.10).

1. Descarga **`aGoldenTimer.AppImage`** desde la [última versión](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest).
2. Hazlo ejecutable: clic derecho → Propiedades → *Permitir ejecutar el archivo como programa*, o `chmod +x aGoldenTimer.AppImage`.
3. Ábrelo. No hay nada que instalar, no se necesitan permisos de administrador. Si no se abre, inícialo desde una terminal para ver la razón; algunos sistemas necesitan FUSE 2 para AppImages (Ubuntu 24.04 o más nuevo: `sudo apt install libfuse2t64`).

### Android 7 o más nuevo
1. Descarga **`aGoldenTimer.apk`** desde la [última versión](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) en tu teléfono.
2. Ábrelo y permite que tu navegador instale aplicaciones cuando Android lo solicite.
3. Instala. Las actualizaciones provienen únicamente de este repositorio.

O instálalo desde [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), que instala y actualiza cada aplicación de aGolden.

El .exe y el AppImage se ejecutan desde cualquier carpeta donde los coloques, y puedes moverlos en cualquier momento: lo que la aplicación conserva está en
su propia carpeta (ver [Dónde guarda las cosas](#where-it-keeps-things)), nunca junto a ella.

## Dónde guarda las cosas

- **Windows:** todo lo que la app guarda está en una sola carpeta de tu propia cuenta de Windows, `C:\Users\<you>\aGolden\aGoldenTimer`:
  `Settings` (tus temporizadores, alarmas, registro y ajustes, claves y contraseñas si añades alguna, cifradas, y `logs` con sus propios errores), `Files` (lo que guardas), `Backups` (solo si usas Backup) y, si la app necesita un programa auxiliar, `bin` (verificado contra su
  SHA-256 antes de cada inicio; nada se ejecuta desde una carpeta temporal). Solo tu cuenta puede abrirla, por lo que cada cuenta
  en un PC compartido tiene la suya.
- **Linux:** lo mismo, en `~/aGolden/aGoldenTimer`.
- **Android:** los temporizadores y los ajustes se quedan dentro de la app; los archivos que guardas van a `Documents/aGoldenApps/aGoldenTimer`.
- **El .exe (o AppImage) puede estar en cualquier carpeta** y puedes moverlo en cualquier momento: nada depende de dónde esté. Nunca
  se mueve por sí solo. Ajustes → **Where the app is** → **Move…** lo hace por ti: copia el archivo a una carpeta que elijas,
  apunta *Start with Windows* y tus accesos directos (Escritorio, menú Inicio, barra de tareas) al nuevo archivo, inicia desde ahí y
  elimina el archivo antiguo. Tus temporizadores, registro y ajustes se quedan donde están.
- **Las claves y contraseñas (las contraseñas de WebDAV y Backup, y una clave de IA si añades una) se guardan cifradas:** en Windows con la protección propia de Windows para tu cuenta (DPAPI), en Linux en el
  almacén de claves del sistema (sin almacén de claves: solo mientras la app está en ejecución, por lo que la vuelves a introducir la próxima vez).

### Si vienes de una versión anterior (1.3 o más antigua) en un ordenador

La versión anterior guardaba sus datos en otro lugar. La primera vez que se abre esta versión, copia tus temporizadores, registro y
configuraciones desde allí, y deja la carpeta antigua exactamente como está:

- **Windows:** `%APPDATA%\aGoldenTimer.exe` (escribe eso en la barra de direcciones del Explorador de archivos).
- **Linux:** `~/.local/share/aGoldenTimer`.

Una vez que la nueva versión muestre tus temporizadores y registro, esa carpeta antigua ya no se utiliza y puede eliminarse. La descarga es
más grande que antes (la aplicación ahora se ejecuta en la misma interfaz que las otras aplicaciones de aGolden).

## Qué toca en tu PC

### Windows
| | |
|---|---|
| **Reads** | Solo sus propios datos y los archivos de sonido que elijas para las alarmas. Al abrir la configuración inicial: el `Settings\look.json` de las otras aplicaciones de aGolden (su tema, idioma, barra de aGoldenHub y conmutadores de ventana), para ofrecer **Traer ajustes de otra aplicación de aGolden**; nada más de ellas. |
| **Notes from aGoldenHub** | Mientras la aplicación está en ejecución, busca aproximadamente dos veces por segundo dos pequeños archivos de notas en su propia carpeta `Settings`: `quit.txt`, dejado por [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) antes de actualizar, desinstalar o cerrar la aplicación, o por una segunda copia de esta aplicación cuando eliges su **Forzar cierre** (la copia abierta luego se cierra de la forma normal), y `raise.txt`, dejado por aGoldenHub cuando haces clic en la aplicación allí mientras ya está abierta (pasa al frente). La aplicación elimina la nota y no lee nada de ella; también elimina una nota residual al iniciar. Nada se envía a internet. |
| **Writes** | `C:\Users\<you>\aGolden\aGoldenTimer\Settings` (temporizadores, alarmas, registro, ajustes, `look.json` con el tema, idioma y conmutadores de ventana de esta aplicación, `logs` con sus propios errores) y `Files` junto a ella (lo que guardas). Con la copia de seguridad activada: `Backups` junto a ellas, y los lugares que elegiste. Mientras se instala una actualización que elegiste: el nuevo `.exe` junto al antiguo, reemplazado en su lugar por el propio símbolo del sistema de Windows (ver [Pop-ups and command windows](#pop-ups-and-command-windows)). Con **Mover…**: el .exe en la carpeta que elegiste (el antiguo se elimina entonces). |
| **Changes to Windows** | Solo si activas *Iniciar con Windows*: una entrada en la lista de inicio de tu usuario (Administrador de tareas → Aplicaciones de inicio), eliminada cuando la desactivas. **Mover…** apunta esa entrada y tus propios accesos directos a la aplicación (Escritorio, menú Inicio, barra de tareas) al archivo movido. Los atajos de teclado que configures se registran con el propio servicio de teclas de acceso directo de Windows mientras la aplicación está en ejecución, y se liberan cuando se cierra. |
| **Administrator rights** | Nunca se solicitan. |

### Linux
| | |
|---|---|
| **Lecturas** | Solo sus propios datos y los archivos de sonido que elijas para las alarmas. Al abrir la configuración inicial: el `Settings/look.json` de otras aplicaciones de aGolden, para ofrecer **Traer ajustes de otra aplicación de aGolden**; nada más de ellas. |
| **Escrituras** | `~/aGolden/aGoldenTimer/Settings` (temporizadores, alarmas, registro, ajustes, `look.json`, `logs`) y `Files` junto a él. Con la copia de seguridad activada: `Backups` junto a ellos, y los lugares que hayas elegido. Mientras se instala una actualización que hayas elegido: el nuevo `.AppImage` junto al antiguo, sustituido en su lugar. Con **Mover…**: el AppImage en la carpeta que hayas elegido (el antiguo se elimina entonces). |
| **Cambios en tu sistema** | Solo si activas *Iniciar al iniciar sesión*: un archivo en `~/.config/autostart`, eliminado cuando lo desactivas (**Mover…** lo apunta al archivo movido). Los atajos de teclado que configures se registran con el servicio de accesos directos del escritorio mientras la aplicación está en ejecución. |
| **Permisos de administrador** | Nunca se solicitan. |

### Android
| | |
|---|---|
| **Lecturas** | Solo sus propios datos y los archivos de sonido que seleccione. |
| **Escrituras** | Su almacenamiento privado; los archivos que guarde en `Documents/aGoldenApps/aGoldenTimer`. |
| **Permisos** | Internet; un servicio en primer plano y notificaciones (temporizadores y alarmas en ejecución); alarmas exactas; la alarma a pantalla completa; mostrar sobre otras aplicaciones (burbuja flotante, *Pop up on top*); vibrar; ejecutarse al inicio (restaurar sus alarmas después de un reinicio); instalar sus propias actualizaciones (Android lo solicitará). |
| **Root (opcional)** | Solo si lo permite: reabre la aplicación después de que el teléfono se reinicia, o si se cerró mientras un temporizador estaba en ejecución (`am start`). |

## Lo que envía por internet

**Por sí solo:** nada. Solo busca actualizaciones cuando pulsas *Buscar actualizaciones* (Windows y Linux) o haces un gesto de deslizar hacia abajo (Android), o cada vez que se abre si activas *Buscar actualizaciones al abrir la aplicación*. Una actualización se descarga solo cuando pulsas **Instalar ahora**, o por sí sola si activas *Instalar actualizaciones automáticamente* (para la comprobación al abrir) o *Instalar de inmediato cuando pulso Buscar actualizaciones* (para una comprobación que tú inicies).

Todo lo demás ocurre solo cuando usas la función:

- **Comprobaciones de actualización:** Windows y Linux: `github.com`: donde apunta la dirección de "última publicación" de este repositorio (es decir, la versión más reciente), y el enlace de descarga directa del archivo cuando pulsas **Instalar ahora**. GitHub no cuenta ninguno de los dos contra su límite horario; si en algún momento indica "demasiados", la aplicación te dice la hora para reintentar. Android: la última publicación de este repositorio en `api.github.com`, y el enlace de descarga del archivo en `github.com` cuando pulsas **Instalar ahora**.
- **Fuentes:** ninguna. Alfa Slab One, Barlow y JetBrains Mono están integradas en la aplicación (Licencia de fuente abierta SIL, ver [FONTS-LICENSE.md](FONTS-LICENSE.md)).
- **WebDAV / Nextcloud** (Windows y Linux), solo si activaste la copia de seguridad con un lugar WebDAV y hay Internet: la copia de seguridad, a la dirección que escribiste (debe comenzar con `https://`).
- **Un servicio de IA** (Ajustes → IA/Internet, comienza en Apagado). Esta aplicación no tiene botón ✨ y nunca le pregunta nada a una IA. Si de todos modos eliges uno allí, la tarjeta solo le pide su lista de modelos (OpenRouter, Otro servicio, En este PC) y, cuando pulsas *Probar la conexión*, envía una prueba corta con tu clave. **Claude:** `api.anthropic.com`; **OpenRouter:** `openrouter.ai`; **Otro servicio:** la dirección que escribiste; **En este PC (Ollama):** `127.0.0.1:11434`, que nunca sale de tu computadora.

- **La tarjeta y la barra de aGoldenHub** (Ajustes → aGoldenHub): la tarjeta muestra una de las otras aplicaciones públicas de aGolden, con un enlace a
  [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public); **Mostrar la barra de aGoldenHub en la parte inferior de la aplicación** (desactivada al principio) añade una barra que recorre estas aplicaciones. Ambas son
  enlaces simples: no se carga ni se envía nada hasta que hagas clic en uno.

Esa es la lista completa de direcciones en el código. No hay cuenta, no hay anuncios, no hay analítica y no hay servidor de registros. Con **Internet** apagado (Ajustes → IA/Internet, apagado al principio), solo las comprobaciones de actualización pueden conectarse a internet, y solo como se describió arriba.

## Pop-ups y ventanas de comandos

Cada pregunta y mensaje es un pop-up propio de la app, con su propio aspecto. Una ventana de comandos solo aparece en dos casos, y un pop-up dentro de la app lo indica primero, junto con lo que hace: mientras se instala una actualización (**Actualizar a v…**, **Forzar actualización** o **Instalar de inmediato al presionar Buscar actualizaciones**: el propio símbolo del sistema de Windows espera a que la app se cierre, coloca la nueva versión en lugar del antiguo .exe, vuelve a abrir la app y se cierra por sí mismo), y para **Restablecer la app** / **Desinstalar** en la Zona de peligro (finaliza la tarea una vez que la app se ha cerrado).

**Forzar cierre** (se ofrece al abrir una segunda copia cuando ya hay una abierta): si la copia abierta se ejecuta como administrador y Windows se niega a cerrarla, un mensaje emergente lo indica y pregunta primero. Solo tras hacer clic en **Sí**, la app inicia Windows PowerShell una vez, sin ventana, para solicitar a Windows permisos de administrador (Windows muestra su propia pregunta) y cerrar esa copia; no se ejecuta nada más. **No** deja todo tal como está.

La pregunta **¿Salir …?** (que se muestra cuando **Preguntar antes de salir** está activado) tiene una casilla **No volver a preguntar**: si se marca y se pulsa **Salir**, se desactiva **Preguntar antes de salir**, y Ajustes lo vuelve a activar. Ningún otro emergente tiene una casilla así; la Zona de peligro y cualquier acción que mueva o elimine archivos pregunta cada vez.

## Compruébalo tú mismo

- **El código:** todo lo que ejecuta la aplicación está en este repositorio (`desktop/` para Windows y Linux, `app/` para Android).
- **Construido por GitHub:** cada versión se genera mediante GitHub Actions a partir de este código ([`.github/workflows/build.yml`](.github/workflows/build.yml)), en las propias máquinas de GitHub; nada se sube manualmente. Cada versión indica el commit y enlaza a la compilación exacta.
- **Atestaciones firmadas:** GitHub firma un registro de qué compilación generó cada archivo. Con la [GitHub CLI](https://cli.github.com):

  ```
  gh attestation verify aGoldenTimer.exe -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.apk -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.AppImage -R SirGoldenTaco/agoldentimer-public
  ```

- **SHA-256 and VirusTotal:** cada versión lista el SHA-256 de cada archivo y enlaza su análisis en VirusTotal (aproximadamente 70 motores antivirus).
- **Sin servidor de registros:** la aplicación no tiene ninguna dirección a la que enviar registros o informes.
- **La clave de firma de Android** pertenece únicamente a las ediciones públicas de aGolden; su certificado no nombra a ninguna persona (`CN=aGolden public edition`).
- **Compílalo tú mismo:** haz un fork del repositorio y ejecuta el flujo de trabajo *Build apps*, o en tu PC:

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

## Eliminarlo

> ⚠️ **Reset the app** y **Uninstall** no se pueden deshacer: eliminan tus temporizadores, alarmas, su registro y sus ajustes, junto con sus claves y su registro de errores. **Los archivos que guardaste permanecen** a menos que marques la casilla de abajo, y lo mismo ocurre con las copias de Backup (`Backups`, y los lugares que elegiste): elimínalas tú mismo si quieres que desaparezcan.

**Desde la app:** Ajustes → **Danger zone** (rojo oscuro, plegado hasta que lo abras). Presiona un botón 3 veces, luego la app
pregunta una vez más y muestra exactamente qué se elimina y qué permanece; no sucede nada a menos que digas Sí.

- **Reset the app** vacía su carpeta `Settings` y la abre de nuevo.
- **Uninstall** elimina su `Settings` y `bin`, sus accesos directos y el inicio con Windows (Linux: al iniciar sesión), luego te indica
  dónde está el .exe (se elimina también solo cuando está dentro de la carpeta de la app; de lo contrario, elimínalo tú mismo).
  **Los archivos que guardaste permanecen**, a menos que marques **Also delete my saved files (N files, X MB)** (desmarcado al principio). Una carpeta que
  elegiste tú mismo siempre permanece, y lo mismo ocurre con `Backups` cuando contiene copias (el cuadro emergente lo lista bajo *These stay*). La carpeta de la app se elimina solo si no queda nada en ella.

**Manualmente:**

**Windows:** Ciérrala (también desde la bandeja) y elimina `aGoldenTimer.exe` dondequiera que lo hayas puesto, luego `C:\Users\<you>\aGolden\aGoldenTimer`
(su carpeta `Files` contiene lo que guardaste y `Backups` las copias de Backup: consérvalas si las quieres). Si activaste *Start with Windows*, desactívalo primero. La carpeta `%APPDATA%\aGoldenTimer.exe` de la versión anterior también se puede eliminar, si aún está ahí.

**Linux:** Ciérrala (también desde la bandeja) y elimina `aGoldenTimer.AppImage`, luego `~/aGolden/aGoldenTimer` (y la `~/.local/share/aGoldenTimer` de la versión anterior, si aún está ahí). Si activaste *Start when I sign in*,
desactívalo primero (o elimina su archivo en `~/.config/autostart`).

**Android:** Ajustes → Danger zone → **Uninstall** (con la misma casilla: cuando está marcada, tus archivos guardados en
`Documents/aGoldenApps/aGoldenTimer` se eliminan de inmediato, incluso si luego cancelas la desinstalación propia de Android), o desinstálala
como cualquier app (mantén presionado su icono → Uninstall): sus ajustes y claves se eliminan con ella; los archivos que guardaste en
`Documents/aGoldenApps/aGoldenTimer` permanecen.

## Notas

- Windows 10 / 11 (64 bits), Linux (64 bits) y Android 7 o superior.
- Las Alarmas suenan cuando la aplicación está cerrada en Android; en Windows y Linux la aplicación debe estar en ejecución (con estar en la bandeja es suficiente).
- Copia de seguridad, Registros, **Dónde está la aplicación**, la pequeña ventana, el temporizador de la barra de tareas y los atajos de teclado solo están disponibles en Windows y Linux.
- Un proyecto de ocio, proporcionado tal cual, sin garantía.
- ¿Encontraste un error? [Abre un problema](../../issues/new/choose) (no incluyas datos personales en él). ¿Un problema de seguridad? Consulta [SECURITY.md](.github/SECURITY.md).

## Qué ha cambiado

Véase [CHANGELOG.md](CHANGELOG.md). Cada versión también enumera los archivos modificados desde la anterior, con un enlace a la comparación línea por línea.

## Licencia

[MIT](LICENSE).

## Acerca de

Temporizadores, un cronómetro, alarmas, un temporizador aleatorio, lanzamientos de moneda, dados y listas para elegir, en Windows, Linux y Android. Todo se queda en tu dispositivo. Sin cuenta, sin seguimiento.
