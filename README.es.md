<!-- source-sha256: 8b0943316bad643dda2b970feefcc512bb8f321c770c57b36afab0e6e2681878 -->
> Esta página se tradujo automáticamente y puede contener errores. La página en inglés es la referencia: [README.md](README.md).

<p align="center"><img src="docs/screenshots/banner.png" alt="aGoldenNoise" width="100%"></p>

# aGoldenNoise

Crea un único archivo de ruido largo (marrón, rosa, blanco y más) que se repite sin huecos ni clics, en Windows, Linux y Android. Ponlo en una memoria USB y deja que tus altavoces lo reproduzcan en bucle.

Gratis y de código abierto. Las descargas se generan a partir del código de este repositorio por GitHub, y puedes verificarlo tú mismo (ver [Verificarlo tú mismo](#checking-it-yourself)).

> [!WARNING]
> **Si se usa de forma incorrecta, esto puede dañar tus altavoces.** Horas de ruido, especialmente el ruido marrón con graves profundos, un volumen alto o un corte de graves configurado por debajo de lo que tus altavoces pueden reproducir, someten al woofer y al amplificador a un gran esfuerzo. Pueden sobrecalentarse, chasquear o dañarse de forma permanente. Para mantener la seguridad: añade tus altavoces en **Mis altavoces** y activa *Mantener Randomize y Nudge dentro de lo seguro para los altavoces en uso* (desactivado al principio), o, sin altavoces añadidos, activa *Mantener los graves seguros cuando no se añaden altavoces* (Ajustes → Altavoces, desactivado al principio), empieza con un volumen bajo y detén la reproducción si escuchas chasquidos, vibraciones o distorsión (déjalos enfriar antes de volver a reproducir). Los altavoces que se dejen sonando durante horas deben estar en un lugar abierto y ventilado. Eres responsable del volumen y de la configuración que elijas.

## Idiomas

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 idiomas: English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 and 繁體中文. Todos excepto el inglés fueron traducidos con un modelo de IA local y luego
revisados: algunas líneas pueden permanecer en inglés o leerse un poco rígidas. Se aceptan correcciones (abre un issue).

La app se abre en el idioma de tu dispositivo si lo tiene, y en inglés en caso contrario. **Ajustes → Language** lo cambia en cualquier momento: un menú que puedes plegar, con un cuadro de búsqueda, cada idioma escrito con su propio nombre. Todo el texto está dentro de la app (`web/lang/`): nada se traduce en línea y nada se descarga.

## Agradecimientos especiales

- **Leyley** ([@ThatGirlLeyley](https://github.com/ThatGirlLeyley)): cerebro humano, pruebas e ideas
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): cerebro humano, pruebas e ideas
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): cerebro humano, pruebas e ideas
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): cerebro humano, pruebas e ideas

## Vista previa

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-make-dark.png"><img src="docs/screenshots/noise-make-dark.png" width="420" alt="Crear un sonido"></a><br><b>Crear un sonido</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-make-light.png"><img src="docs/screenshots/noise-make-light.png" width="420" alt="Tema claro"></a><br><b>Tema claro</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-settings-dark.png"><img src="docs/screenshots/noise-settings-dark.png" width="420" alt="Ajustes"></a><br><b>Ajustes</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-phone-amoled.png"><img src="docs/screenshots/noise-phone-amoled.png" width="220" alt="En Android (AMOLED)"></a><br><b>En Android (AMOLED)</b></td></tr>
</table>

<sub>Las capturas de pantalla son la propia interfaz de la aplicación creada con este código (la pequeña etiqueta *Web* / *Android* junto a su nombre es el modo de vista previa en el que se tomaron).</sub>

## Primer inicio

La primera vez que lo abras (y una vez después de una actualización), una breve **Configuración inicial** recorre cada ajuste, una pantalla a la vez. Nada cambia a menos que lo cambies; **Omitir la configuración inicial** deja todo como está, y Ajustes → Configuración inicial → **Ejecutar la configuración inicial de nuevo** la muestra de nuevo. **Preguntar antes de salir** (Ajustes, desactivado) hace que la X y Salir pregunten primero.

## Qué hace

- **Siete sonidos:** Profundo, Marrón, Rosa, Gris, Blanco, Azul y Violeta, con un control deslizante de *Color* (dB por octava).
- **Textura y forma:** Suave, Plano, Terciopelo o Crepitar con *Densidad*; pendiente y carácter del filtro.
- **🎲 Aleatorio, 〰 Ajustar, Restablecer:** y bloquear cualquier ajuste (clic derecho / pulsación larga) para que Aleatorio no lo modifique; **▶ Escuchar** una previsualización.
- **Códigos de sonido:** cada sonido tiene un código como `AGN1-…`: cópialo para guardarlo o compartirlo, pega uno para recuperar sus ajustes. El archivo de un sonido personalizado lleva el nombre de su código.
- **Historial:** con favoritos ★.
- **▶ Reprodúcelo desde la aplicación:** la pestaña Reproducir reproduce el sonido actual sin archivo y sigue reproduciéndose en la bandeja del sistema: volumen, ⛶ Pantalla completa y un temporizador de suspensión que atenúa el sonido. **Reproducir según un horario, cada día** (apagado): de una hora a otra; la aplicación debe estar en ejecución (la bandeja cuenta), no se instala nada en Windows para despertarla. **Nota de enfriamiento** (apagado): después de 3 a 5 horas sin detenerse, sugiere una pausa de 15 minutos y nunca detiene el sonido por sí solo.
- **Mezcla un segundo sonido** con su nivel, y **🔁 Escucha la costura del bucle** (los últimos 3 segundos directamente en los primeros 3) antes de crear un archivo.
- **💾 Guardar en USB:** elige tu memoria USB una vez; después, el archivo va directamente a ella, sin selector de archivos (la aplicación lo indica cuando no está conectada).
- **Cualquier duración, sin costuras:** 1, 8, 10, 12 o 24 horas o tu propia duración, como MP3, MP3 de alta calidad o WAV.
- **Mis altavoces (opcional):** añade los tuyos manualmente o busca sus especificaciones (✨ Buscar especificaciones: una IA que puede buscar en la web, Claude con tu propia clave); *Hacerlo seguro* mantiene Aleatorio y Ajustar dentro de lo que es seguro para ellos.
- **✨ IA (opcional, apagado: Ajustes → IA/Internet empieza en Apagado).** ✨ Buscar especificaciones necesita una que pueda buscar en la web (Claude). Tú eliges quién responde: **Claude** (tu propia clave, `api.anthropic.com`), **OpenRouter** (tu propia clave, `openrouter.ai`; los modelos gratuitos son ejecutados por proveedores que pueden retener lo que envías, y la tarjeta lo indica), **Otro servicio** (cualquier dirección y clave compatibles con OpenAI que escribas) o **En este PC** (Ollama en `127.0.0.1:11434`: nada sale de tu computadora). Cada tarjeta indica a dónde va y qué se envía.
- **La IA permanece fuera de vista hasta que la quieras.** Ajustes → **Mostrar funciones de IA** empieza apagado: hasta que lo actives, nada sobre IA se muestra en ninguna parte de la aplicación, todos los ajustes de IA están apagados y nunca se envía nada a una IA.
- **Mantén los graves seguros cuando no se añaden altavoces (opcional, apagado):** Ajustes → Altavoces. Mientras está activado y no se usan altavoces, la previsualización y el archivo cortan los graves más profundos por debajo de 40 Hz (una línea bajo **Crear el archivo** lo indica); tu propio ajuste de Corte bajo no se modifica. Por debajo de lo que los altavoces pueden reproducir, los graves más profundos no hacen sonido y solo mueven y calientan el woofer.
- **Copia de seguridad (opcional, apagado):** copias de los ajustes de esta aplicación en los lugares que elijas: una carpeta (las carpetas de OneDrive, Google Drive y Dropbox también funcionan), una memoria USB, o WebDAV / Nextcloud (una dirección que escribas). Tus claves van en una copia solo cuando la bloqueas con una contraseña (AES-256-GCM).
- **Ajustes → Registros:** la aplicación mantiene una lista breve de sus propios errores solo en esta computadora (`Settings\logs\errors.txt`, como máximo 512 KB); no se envía nada. **Exportar mis registros** guarda una copia con tu nombre de usuario, el nombre de esta computadora, tu carpeta de inicio, correo electrónico y direcciones de internet y claves eliminadas, y la muestra antes de que la guardes.
- **Actualizaciones:** *Buscar actualizaciones* (Ajustes → Actualizaciones; Android: desliza hacia abajo). *Buscar actualizaciones al abrir la aplicación* es opcional. *Instalar de inmediato cuando presiono Buscar actualizaciones* (Ajustes → Actualizaciones, apagado) instala una versión que una búsqueda que iniciaste encuentra.
- **Tu apariencia:** temas Claro, Oscuro y AMOLED, tamaño del texto, movimiento, opciones de la bandeja y *Iniciar con Windows* (Linux: *Iniciar cuando inicio sesión*), todo apagado. En Linux, el icono de la bandeja necesita soporte de AppIndicator (en GNOME, una extensión).

**Todo empieza apagado.** Cada interruptor en Ajustes está desactivado la primera vez que lo abres, y la app no se conecta a internet hasta que presiones algo. El tema sigue la configuración de claro / oscuro de tu dispositivo hasta que elijas uno.
Los límites del altavoz (*Mantener Randomize y Nudge dentro de lo seguro para los altavoces en uso*), *Mantener los graves seguros cuando no se añaden altavoces* y cada bloqueo por altavoz también empiezan desactivados.

## Descargar y ejecutar

### Windows 10 / 11 (64-bit)
1. Descarga **`aGoldenNoise.exe`** de la [última versión](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest).
2. Ejecútalo. No hay nada que instalar.
3. El archivo no tiene firma digital (eso cuesta dinero cada año), por lo que Windows puede mostrar *"Windows ha protegido tu PC"*: haz clic en **Más información → Ejecutar de todos modos**. Para asegurarte de que el archivo se ha generado realmente a partir de este código, consulta [Verificarlo tú mismo](#checking-it-yourself).

### Linux (64-bit)
1. Descarga **`aGoldenNoise.AppImage`** desde la [última versión](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest).
2. Hazlo ejecutable: clic derecho → Propiedades → *Permitir ejecutar archivo como programa*, o `chmod +x aGoldenNoise.AppImage`.
3. Ábrelo. No hay nada que instalar, no se necesitan permisos de administrador. Si no se abre, inícialo desde una terminal para ver por qué; algunos sistemas necesitan FUSE 2 para AppImages (Ubuntu 24.04 o más reciente: `sudo apt install libfuse2t64`).

### Android 8 o posterior
1. Descarga **`aGoldenNoise.apk`** desde la [última versión](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest) en tu teléfono.
2. Ábrelo y permite que tu navegador instale aplicaciones cuando Android lo solicite.
3. Instala. Las actualizaciones provienen únicamente de este repositorio.

O instálalo desde [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), que instala y actualiza todas las aplicaciones de aGolden.

El .exe y el AppImage se ejecutan desde cualquier carpeta donde los coloques, y puedes moverlos en cualquier momento: lo que la aplicación conserva está en
su propia carpeta (ver [Dónde guarda las cosas](#where-it-keeps-things)), nunca junto a ella.

## Dónde guarda las cosas

- **Windows:** todo lo que guarda la aplicación está en una carpeta de tu propia cuenta de Windows, `C:\Users\<you>\aGolden\aGoldenNoise`:
  `Settings` (sus ajustes, historial, favoritos, tus altavoces, tus claves de IA si añades alguna, la unidad USB a la que escribe Save to USB (`usb.json`), su lista de errores (`logs`) y copias de seguridad guardadas en este equipo) y, si la aplicación necesita un programa auxiliar, `bin` (verificado contra su
  SHA-256 antes de cada inicio; nada se ejecuta desde una carpeta temporal). Solo tu cuenta puede abrirla, por lo que cada cuenta
  en un PC compartido tiene la suya.
- **Linux:** lo mismo, en `~/aGolden/aGoldenNoise`.
- **Android:** los ajustes y las claves permanecen dentro de la aplicación; un archivo de ruido se guarda donde tú lo guardes.
- **El .exe (o AppImage) puede estar en cualquier carpeta** y puedes moverlo cuando quieras: nada depende de dónde esté. Nunca
  se mueve por sí solo.
- **Si vienes de una versión anterior:** sus ajustes se mueven aquí una vez desde `%APPDATA%\aGoldenNoise` (Linux `~/.config/aGoldenNoise`);
  la carpeta antigua se elimina solo después de que se verifique la copia. Una carpeta de archivos que una versión anterior usaba y que aún contiene
  archivos sigue usándose (nada se mueve por sí solo).
- **Las claves (tus claves de IA) se guardan cifradas:** en Windows con la protección propia de Windows para tu cuenta (DPAPI), en Linux en el
  almacén de claves del sistema (sin almacén de claves: solo mientras la aplicación está en ejecución, por lo que la vuelves a introducir la próxima vez), en Android en el Android Keystore.
  Una que una versión anterior guardaba en texto plano se cifra la primera vez que se lee.
- **Los archivos de ruido** se guardan donde tú los guardes (sugiere tu carpeta Música).

## En qué afecta a tu PC

### Windows
| | |
|---|---|
| **Reads** | Nada fuera de sus propios Ajustes. |
| **Notes from aGoldenHub** | Mientras la aplicación se ejecuta, busca aproximadamente dos veces por segundo dos pequeños archivos de notas en su propia carpeta `Settings`: `quit.txt`, dejado por [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) antes de actualizar, desinstalar o cerrar la aplicación, o por una segunda copia de esta aplicación cuando eliges su **Force close** (la copia abierta entonces se cierra de la forma normal), y `raise.txt`, dejado por aGoldenHub cuando haces clic en la aplicación allí mientras ya está abierta (pasa al frente). La aplicación elimina la nota y no lee nada de ella; también elimina una nota residual al iniciar. Nada se envía a internet. |
| **Writes** | El archivo de ruido donde lo guardes (Windows sugiere tu carpeta Música), y `C:\Users\<you>\aGolden\aGoldenNoise\Settings` (ajustes, historial, favoritos, tus altavoces, tu clave de Claude si añades una, cifrada). |
| **Entrada del menú Inicio** | Windows recibe una para la aplicación la primera vez que muestra un aviso. En cada inicio la aplicación comprueba que esa entrada (y una copia anclada a la barra de tareas) abra el `.exe` que usted conserva, para que su icono y la entrada sigan funcionando después de una actualización. No se toca nada más del menú Inicio. |
| **Changes to Windows** | Solo si activas *Start with Windows*: una entrada en la lista de inicio de tu usuario (Administrador de tareas → Aplicaciones de inicio), eliminada cuando la desactivas. |
| **Administrator rights** | Nunca se solicitan. |

### Linux
| | |
|---|---|
| **Reads** | Nada fuera de sus propios Ajustes. |
| **Writes** | `~/aGolden/aGoldenNoise/Settings` (ajustes, historial, favoritos, tus altavoces, tu clave de Claude si añades una, cifrada), y el archivo de ruido donde lo guardes (sugiere tu carpeta Música). Mientras se instala una actualización que hayas elegido: el nuevo `.AppImage` se descarga junto al que estás ejecutando y se renombra sobre él. |
| **Changes to your system** | Solo si activas *Start when I sign in*: un archivo en `~/.config/autostart`, eliminado cuando lo desactivas. |
| **Administrator rights** | Nunca se solicitan. |

### Android
| | |
|---|---|
| **Lecturas** | Nada fuera de sus propias configuraciones. |
| **Escrituras** | El archivo de ruido donde lo guardes y su almacenamiento privado. Solo con la copia de seguridad activada: copias de su configuración en la carpeta que elijas. |
| **Permisos** | Internet (verificaciones de actualización y búsqueda del altavoz); instalación de sus propias actualizaciones (Android lo solicitará). |

## Lo que envía por internet

**Por sí solo:** nada. Solo comprueba si hay actualizaciones cuando pulsas *Buscar actualizaciones* (Windows y Linux) o tiras hacia abajo (Android), o cada vez que se abre si activas *Buscar actualizaciones al abrir la aplicación*. Nunca se instala por sí solo: pulsas Actualizar, a menos que actives *Instalar de inmediato al pulsar Buscar actualizaciones* (entonces una comprobación que inicies instala lo que encuentre).

- **En Windows,** el corrector ortográfico integrado está desactivado, por lo que no se descarga ningún diccionario de ortografía al abrir la aplicación.

Todo lo demás ocurre solo cuando usas la función:

- **Comprobaciones de actualización:** `github.com`: donde apunta la dirección de la "última versión" de este repositorio (es decir, la versión más reciente) y el enlace de descarga directa del archivo cuando actualizas. GitHub no cuenta ninguno de los dos contra su límite horario; si alguna vez dice "demasiados", la aplicación te indica la hora para reintentar.
- **Buscar especificaciones (opcional):** la marca / modelo del altavoz que escribiste a `api.anthropic.com` (con la búsqueda web de Claude) y tu propia clave de API de Claude.
- **✨ IA, cuando la usas:** lo que el botón ✨ indica que envía va a la IA que elegiste: `api.anthropic.com` (Claude), `openrouter.ai` (OpenRouter), la dirección que escribiste (Otro servicio) o a ninguna fuera de este equipo (En este PC, `127.0.0.1:11434`). **Probar** y **Actualizar** le piden a ese servicio su lista de modelos.
- **Copia de seguridad a WebDAV / Nextcloud (solo si añades ese lugar):** la copia de los ajustes va a la dirección que escribiste, con el nombre de usuario y la contraseña de la aplicación que proporcionaste.

- **La tarjeta y la barra de aGoldenHub** (Ajustes → aGoldenHub): la tarjeta muestra una de las otras aplicaciones públicas de aGolden, con un enlace a
  [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public); **Mostrar la barra de aGoldenHub en la parte inferior de la aplicación** (desactivada al principio) añade una barra que recorre las aplicaciones. Ambas son
  enlaces simples: no se carga ni se envía nada hasta que hagas clic en uno.

Esa es la lista completa de direcciones en el código, junto con las que escribes tú mismo. No hay cuenta, no hay anuncios, no hay analítica y no hay servidor de registros. Una clave de IA, si añades una, permanece en tu dispositivo y solo va al servicio al que pertenece (una respuesta de Claude cuesta unos centavos en tu propia cuenta de Claude Console).

## Pop-ups and command windows

Cada pregunta y mensaje es una ventana emergente propia de la app, con su propio aspecto. Una ventana de comandos aparece solo en dos casos, y antes
una ventana emergente de la app lo avisa y dice qué hace: mientras se instala una actualización (**Update to v…**, **Force update** o
**Install right away when I press Check for updates**: el símbolo del sistema de Windows espera a que la app se cierre, pone la
versión nueva en lugar del .exe anterior, vuelve a abrir la app y se cierra), y para **Restablecer la app** / **Desinstalar**
en la Zona de peligro (termina el trabajo una vez cerrada la app).

**Force close** (se ofrece cuando abres una segunda copia mientras otra ya está abierta): si la copia abierta se ejecuta como administrador y Windows se niega a cerrarla, una ventana emergente lo dice y pregunta primero. Solo después de **Yes** la app inicia Windows PowerShell una vez, sin ventana, para pedir a Windows permisos de administrador (Windows muestra su propia pregunta) y cerrar esa copia; no se ejecuta nada más. **No** deja todo como está.

The **Quit …?** question (shown when **Ask before quitting** is on) has a **Don't ask again** box: ticking it and pressing **Quit** turns **Ask before quitting** off, and Ajustes turns it back on. No other pop-up has such a box; the Danger zone and anything that moves or deletes files ask every time.

## Compruébalo tú mismo

- **El código:** todo lo que ejecuta la aplicación está en este repositorio (`desktop/` y `web/` para Windows y Linux, `android/` para Android).
- **Compilado por GitHub:** cada versión se genera mediante GitHub Actions a partir de este código ([`.github/workflows/build.yml`](.github/workflows/build.yml)), en los propios servidores de GitHub; nada se sube manualmente. Cada versión indica el commit y enlaza a la compilación exacta.
- **Atestaciones firmadas:** GitHub firma un registro de qué compilación generó cada archivo. Con la [GitHub CLI](https://cli.github.com):

  ```
  gh attestation verify aGoldenNoise.exe -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.apk -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.AppImage -R SirGoldenTaco/agoldennoise-public
  ```

- **SHA-256 and VirusTotal:** cada publicación lista el SHA-256 de cada archivo y enlaza su análisis en VirusTotal (aproximadamente 70 motores antivirus).
- **Sin servidor de registros:** la aplicación no tiene ninguna dirección a la que enviar registros o informes.
- **La clave de firma de Android** pertenece únicamente a las ediciones públicas de aGolden; su certificado no nombra a ninguna persona (`CN=aGolden public edition`).
- **Compílalo tú mismo:** haz un fork del repositorio y ejecuta el flujo de trabajo *Build apps*, o en tu PC:

  Windows (Node.js 22):

  ```
  cd desktop
  xcopy /E /I ..\web web
  npm install
  npm run dist
  ```

  Linux (Node.js 22):

  ```
  cd desktop
  cp -r ../web web
  npm install
  npm run dist:linux
  ```

  Android (JDK 17, Android SDK, Gradle 8.9):

  ```
  cd android
  gradle :app:assembleRelease
  ```

## Eliminarlo

> ⚠️ **Restablecer la app** y **Desinstalar** no se pueden deshacer: eliminan tu historial, favoritos, altavoces guardados, tu clave de Claude y sus ajustes. **Los archivos que guardaste permanecen** a menos que marques la casilla de abajo.

**Desde la app:** Ajustes → **Zona de peligro** (rojo oscuro, plegado hasta que lo abras). Pulsa un botón 3 veces, luego la app
pregunta una vez más y muestra exactamente qué se va y qué se queda; no pasa nada a menos que digas Sí.

- **Restablecer la app** vacía su carpeta `Settings` y la abre de nuevo.
- **Desinstalar** elimina sus carpetas `Settings` e `bin`, sus accesos directos y el inicio con Windows (Linux: al iniciar sesión), luego te dice
  dónde está el .exe (se elimina también solo si está dentro de la carpeta de la app; de lo contrario, elimínalo tú mismo).
  **Los archivos de Ruido que creaste permanecen**, a menos que marques **También eliminar mis archivos guardados (N archivos, X MB)** (desmarcado al principio). Una carpeta que
  elegiste tú mismo siempre permanece. La carpeta de la app se elimina solo si no queda nada en ella.

**Manualmente:**

**Windows:** Ciérrala (también desde la bandeja) y elimina `aGoldenNoise.exe` dondequiera que lo hayas puesto, luego `C:\Users\<you>\aGolden\aGoldenNoise`
(su carpeta `Files` contiene lo que guardaste: guárdala si la quieres). Si activaste *Iniciar con Windows*, desactívalo primero.

**Linux:** Ciérrala (también desde la bandeja) y elimina `aGoldenNoise.AppImage`, luego `~/aGolden/aGoldenNoise`. Si activaste *Iniciar al iniciar sesión*,
desactívalo primero (o elimina su archivo en `~/.config/autostart`). Una clave guardada en tu anillo de claves del sistema permanece allí hasta que la elimines
con la app de anillo de claves de tu escritorio.

**Android:** Ajustes → Zona de peligro → **Desinstalar** (con la misma casilla: cuando está marcada, tus archivos guardados en
`Documents/aGoldenApps/aGoldenNoise` se eliminan de inmediato, incluso si luego cancelas la desinstalación propia de Android), o desinstálala
como cualquier app (mantén pulsada su icono → Desinstalar): sus ajustes y claves se van con ella; los archivos que guardaste en
`Documents/aGoldenApps/aGoldenNoise` permanecen.

## Notas

- Windows 10 / 11 (64 bits), Linux (64 bits) y Android 8 o más reciente.
- Los archivos WAV largos son muy grandes (cientos de MB por hora); el MP3 es mucho más pequeño.
- La codificación MP3 utiliza lamejs (LGPL, ver `web/lamejs-LICENSE.txt`).
- Un proyecto de aficionado, proporcionado tal cual, sin garantía.
- ¿Encontraste un error? [Abre un issue](../../issues/new/choose) (no incluyas detalles personales). ¿Un problema de seguridad? Consulta [SECURITY.md](.github/SECURITY.md). En la app: **Ajustes → Proponer una idea o informar de un error** (abre esta página; la app no envía nada).

## Qué cambió

Ver [CHANGELOG.md](CHANGELOG.md). Cada versión también enumera los archivos modificados desde la anterior, con un enlace a la comparación línea por línea.

## Licencia

[MIT](LICENSE).

## Acerca de

Crea un único archivo largo de ruido marrón, rosa o blanco que se repite sin huecos ni clics, en Windows, Linux y Android. Sin cuenta, sin rastreo.
