<!-- source-sha256: 8e72b625225a69d7c84dff6c1a2e6ad39999486294487f0c194f7aab0e85243c -->
> Esta página se tradujo automáticamente y puede contener errores. La página en inglés es la referencia: [README.md](README.md).

# aGoldenNoise

Crea un único archivo de ruido largo (marrón, rosa, blanco y más) que se repite sin interrupciones ni clics, en Windows, Linux y Android. Ponlo en una memoria USB y deja que tus altavoces lo reproduzcan en bucle.

Gratuito y de código abierto. Las descargas se crean a partir del código de este repositorio por GitHub, y puedes comprobarlo tú mismo (ver [Checking it yourself](#checking-it-yourself)).

> [!WARNING]
> **Si se usa incorrectamente, esto puede dañar tus altavoces.** Horas de ruido, especialmente ruido marrón con graves profundos, volumen alto o un corte bajo configurado por debajo de lo que pueden reproducir tus altavoces, fuerzan el woofer y el amplificador. Pueden sobrecalentarse, crepitar o dañarse permanentemente. Para mantener la seguridad: añade tus altavoces en **Mis altavoces** y activa *Mantener aleatorización y ajuste dentro de lo seguro para los altavoces en uso* (desactivado al principio), o, sin altavoces añadidos, activa *Mantener los graves seguros cuando no se añaden altavoces* (Configuración → Altavoces, desactivado al principio), empieza con un volumen bajo y detente si escuchas crepitaciones, traqueteos o distorsión (déjalos enfriar antes de volver a reproducir). Los altavoces que se dejen reproduciendo durante horas deben estar en un lugar abierto y ventilado. Tú eres responsable del volumen y la configuración que elijas.

## Languages

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 idiomas: English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 y 繁體中文. Todos excepto el inglés fueron traducidos con un modelo de IA local y luego
revisados: algunas líneas pueden permanecer en inglés o sonar un poco rígidas. Se agradecen las correcciones (abre un issue).

La app se abre en el idioma de tu dispositivo si lo tiene, en inglés en caso contrario. **Settings → Language** lo cambia en
cualquier momento: un menú que puedes plegar, con una caja de búsqueda, cada idioma escrito en su propio nombre. Todo el texto está en la propia app (`web/lang/`): nada se traduce en línea y nada se descarga.

## Agradecimientos especiales

- **Leyley** ([@blankedblaze-a11y](https://github.com/blankedblaze-a11y)): cerebro humano, pruebas e ideas
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): cerebro humano, pruebas e ideas
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): cerebro humano, pruebas e ideas
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): cerebro humano, pruebas e ideas

## Vista previa

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-make-dark.png"><img src="docs/screenshots/noise-make-dark.png" width="420" alt="Make a sound"></a><br><b>Crear un sonido</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-make-light.png"><img src="docs/screenshots/noise-make-light.png" width="420" alt="Light theme"></a><br><b>Tema claro</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-settings-dark.png"><img src="docs/screenshots/noise-settings-dark.png" width="420" alt="Settings"></a><br><b>Ajustes</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-phone-amoled.png"><img src="docs/screenshots/noise-phone-amoled.png" width="220" alt="On Android (AMOLED)"></a><br><b>En Android (AMOLED)</b></td></tr>
</table>

<sub>Las capturas de pantalla son la propia interfaz de la app creada a partir de este código (la pequeña etiqueta *Web* / *Android* junto a su nombre es el modo de vista previa en el que se tomaron).</sub>

## Primera ejecución

La primera vez que lo abras (y una vez después de una actualización), un breve **Asistente de configuración inicial** te guiará a través de cada configuración, una pantalla a la vez. Nada cambia a menos que lo modifiques; **Omitir el asistente de configuración inicial** deja todo como está, y Configuración → Asistente de configuración inicial → **Ejecutar el asistente de configuración inicial de nuevo** lo muestra de nuevo. **Preguntar antes de salir** (Configuración, desactivado) hace que el botón de cerrar y salir pregunte primero.

## Lo que hace

- **Siete sonidos:** Profundo, Marrón, Rosa, Gris, Blanco, Azul y Violeta, con un control deslizante de *Color* (dB por octava).
- **Textura y forma:** Suave, Plano, Terciopelo o Crujido con *Densidad*; inclinación y carácter del filtro.
- **🎲 Aleatorizar, 〰 Ajustar, Restablecer:** y bloquear cualquier ajuste (clic derecho / pulsación larga) para que Aleatorizar lo deje en paz; **▶ Escuchar** una vista previa.
- **Códigos de sonido:** cada sonido tiene un código como `AGN1-…`: cópialo para guardarlo o compartirlo, pégalo para recuperar su configuración. El archivo de un sonido personalizado se nombra según su código.
- **Historial:** con ★ favoritos.
- **Cualquier duración, sin interrupciones:** 1, 8, 10, 12 o 24 horas o tu propia duración, como MP3, MP3 de alta calidad o WAV.
- **Mis altavoces (opcional):** añádelos manualmente o busca sus especificaciones (con tu propia clave API de Claude); *Hazlo seguro* mantiene Aleatorizar y Ajustar dentro de lo que es seguro para ellos.
- **La IA permanece fuera de la vista hasta que la quieras.** Configuración → **Mostrar funciones de IA** comienza desactivado: hasta que lo actives, nada sobre la IA aparece en ninguna parte de la aplicación, cada configuración de IA está desactivada y nunca se envía nada a una IA.
- **Mantén los graves seguros cuando no se añadan altavoces (opcional, desactivado):** Configuración → Altavoces. Mientras esté activado y no se utilicen altavoces, la vista previa y el archivo cortan los graves más profundos por debajo de 40 Hz (una línea debajo de **Crear el archivo** lo indica); tu configuración de Corte de graves en sí no se cambia. Por debajo de lo que los altavoces pueden reproducir, los graves más profundos no emiten sonido y solo mueven y calientan el woofer.
- **Actualizaciones:** *Buscar actualizaciones* (Configuración → Actualizaciones; Android: deslizar hacia abajo). *Buscar actualizaciones cuando se abra la aplicación* es opcional. *Instalar inmediatamente cuando pulse Buscar actualizaciones* (Configuración → Actualizaciones, desactivado) instala una versión que una comprobación que iniciaste encuentra.
- **Tu aspecto:** Temas Claro, Oscuro y AMOLED, tamaño del texto, opciones de bandeja del sistema y *Iniciar con Windows* (Linux: *Iniciar al iniciar sesión*), todo desactivado. En Linux, el icono de la bandeja del sistema necesita soporte para AppIndicator (en GNOME, una extensión).

**Todo comienza desactivado.** Cada interruptor en Configuración está desactivado la primera vez que lo abres, y la aplicación no se conecta hasta que pulsas algo. El tema sigue la configuración de claro/oscuro de tu dispositivo hasta que eliges uno.
Los límites del altavoz (*Mantén Aleatorizar y Ajustar dentro de lo que es seguro para los altavoces en uso*), *Mantén los graves seguros cuando no se añadan altavoces* y cada bloqueo por altavoz también comienzan desactivados.

## Descargar y ejecutar

### Windows 10 / 11 (64-bit)
1. Descarga **`aGoldenNoise.exe`** desde la [última versión](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest).
2. Ejecútalo. No requiere instalación.
3. El archivo no está firmado digitalmente (eso cuesta dinero cada año), por lo que Windows podría mostrar *"Windows protegió tu PC"*: haz clic en **Más información → Ejecutar de todos modos**. Para asegurarte de que el archivo realmente se compiló a partir de este código, consulta [Verificarlo por ti mismo](#checking-it-yourself).

### Linux (64-bit)
1. Descarga **`aGoldenNoise.AppImage`** desde la [última versión](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest).
2. Hazlo ejecutable: clic derecho → Propiedades → *Permitir ejecutar el archivo como programa*, o `chmod +x aGoldenNoise.AppImage`.
3. Ábrelo. No hay nada que instalar, no se requieren derechos de administrador. Si no se abre, inícialo desde una terminal para ver por qué; algunos sistemas necesitan FUSE 2 para AppImages (Ubuntu 24.04 o posterior: `sudo apt install libfuse2t64`).

### Android 8 o superior
1. Descarga **`aGoldenNoise.apk`** desde la [última versión](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest) en tu teléfono.
2. Ábrelo y permite que tu navegador instale aplicaciones cuando Android te lo pregunte.
3. Instala. Las actualizaciones provienen únicamente de este repositorio.

O instálalo desde [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), que instala y actualiza todas las aplicaciones de aGolden.

El .exe y el AppImage se ejecutan desde cualquier carpeta donde los pongas, y puedes moverlos en cualquier momento: lo que la aplicación guarda está en su propia carpeta (ver [Dónde guarda las cosas](#where-it-keeps-things)), nunca junto a ella.

## Dónde guarda las cosas

- **Windows:** todo lo que guarda la app está en una carpeta de tu propia cuenta de Windows, `C:\Users\<you>\aGolden\aGoldenNoise`:
  `Settings` (sus ajustes, historial, favoritos, tus altavoces, tu clave de Claude si añades una) y, si la app necesita un programa auxiliar, `bin` (verificada con su
  SHA-256 antes de cada inicio; nada se ejecuta desde una carpeta temporal). Solo tu cuenta puede abrirla, así que cada cuenta
  en un PC compartido tiene la suya propia.
- **Linux:** lo mismo, en `~/aGolden/aGoldenNoise`.
- **Android:** los ajustes y las claves se guardan dentro de la app; un archivo de ruido se guarda donde lo guardes.
- **El .exe (o AppImage) puede estar en cualquier carpeta** y puedes moverlo en cualquier momento: nada depende de dónde esté. Nunca
  se mueve por sí solo.
- **Migrando desde una versión anterior:** sus ajustes se mueven aquí una vez desde `%APPDATA%\aGoldenNoise` (Linux `~/.config/aGoldenNoise`);
  la carpeta antigua se elimina solo después de verificar la copia. Una carpeta de archivos que usaba una versión anterior y que aún contiene
  archivos sigue siendo utilizada (nada se mueve por sí solo).
- **Las claves (tu clave API de Claude) se guardan encriptadas:** en Windows con la propia protección de Windows para tu cuenta (DPAPI), en Linux en el
  anillo de claves del sistema (sin anillo de claves: solo mientras la app se ejecuta, por lo que tendrás que volver a introducirla la próxima vez), en Android en el Android Keystore.
  Una clave de una versión anterior que se guardaba en texto plano se encripta la primera vez que se lee.
- **Los archivos de ruido** se guardan donde los guardes (sugiere tu carpeta de Música).

## Lo que afecta en tu PC

### Windows
| | |
|---|---|
| **Lee** | Nada fuera de su propia configuración. |
| **Notas de aGoldenHub** | Mientras la aplicación se ejecuta, busca aproximadamente dos veces por segundo dos archivos de notas pequeños en su propia carpeta `Settings`: `quit.txt`, dejado por [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) antes de actualizar, desinstalar o cerrar la aplicación, o por una segunda copia de esta aplicación cuando eliges su **Cerrar forzadamente** (la copia abierta se cierra de forma normal), y `raise.txt`, dejado por aGoldenHub cuando haces clic en la aplicación allí mientras ya está abierta (aparece en primer plano). La aplicación elimina la nota y no lee nada de ella; también elimina una sobrante al iniciarse. Nada se envía en línea. |
| **Escribe** | El archivo de ruido donde lo guardas (Windows sugiere tu carpeta de Música), y `C:\Users\<you>\aGolden\aGoldenNoise\Settings` (configuración, historial, favoritos, tus altavoces, tu clave de Claude si añades una, encriptado). |
| **Cambios en Windows** | Solo si activas *Iniciar con Windows*: una entrada en la lista de inicio de tu usuario (Administrador de tareas → Aplicaciones de inicio), eliminada cuando lo desactivas. |
| **Derechos de administrador** | Nunca se solicita. |

### Linux
| | |
|---|---|
| **Lee** | Nada fuera de su propia configuración. |
| **Escribe** | `~/aGolden/aGoldenNoise/Settings` (configuración, historial, favoritos, tus altavoces, tu clave de Claude si la añades, encriptado), y el archivo de ruido donde lo guardes (sugiere tu carpeta de Música). Durante una actualización que elijas: el nuevo `.AppImage` se descarga junto al que estás ejecutando y lo reemplaza. |
| **Cambios en tu sistema** | Solo si activas *Iniciar al iniciar sesión*: un archivo en `~/.config/autostart`, que se elimina al desactivarlo. |
| **Derechos de administrador** | Nunca se solicita. |

### Android
| | |
|---|---|
| **Lee** | Nada fuera de su propia configuración. |
| **Escribe** | El archivo de ruido donde lo guardas, y su propio almacenamiento privado. |
| **Permisos** | Internet (para comprobar actualizaciones y buscar el altavoz); instalar sus propias actualizaciones (Android pregunta). |

## Lo que envía a través de internet

**Por sí sola:** nada. Solo comprueba si hay actualizaciones cuando presionas *Buscar actualizaciones* (Windows y Linux) o al tirar hacia abajo (Android), o cada vez que se abre si activas *Buscar actualizaciones al abrir la aplicación*. Nunca se instala por sí sola: presionas Actualizar, a menos que actives *Instalar inmediatamente cuando presione Buscar actualizaciones* (entonces una comprobación que inicias instala lo que encuentra).

- **En Windows,** el corrector ortográfico integrado está desactivado, por lo que no se descarga ningún diccionario de ortografía cuando se abre la aplicación.

Todo lo demás ocurre solo cuando usas la función:

- **Comprobaciones de actualización:** `github.com`: donde apunta la dirección de la "versión más reciente" de este repositorio (es decir, la versión más reciente) y el enlace de descarga directa del archivo cuando actualizas. GitHub no cuenta ninguno de los dos dentro de su límite por hora; si alguna vez dice "demasiadas", la aplicación te indica cuándo volver a intentarlo.
- **Buscar especificaciones (opcional):** la marca / modelo del altavoz que escribiste a `api.anthropic.com` (con la búsqueda web de Claude) y tu propia clave API de Claude.

- **La tarjeta y la barra de aGoldenHub** (Configuración → aGoldenHub): la tarjeta muestra una de las otras aplicaciones públicas de aGolden, con un enlace a
  [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public); **Mostrar la barra de aGoldenHub en la parte inferior de la aplicación** (desactivada por defecto) agrega una barra que los recorre. Ambos son
  enlaces simples: nada se carga ni se envía hasta que hagas clic en uno.

Esa es la lista completa de direcciones en el código. No hay cuenta, ni anuncios, ni análisis y no hay servidor de registro. Una clave API de Claude, si la agregas, permanece en tu dispositivo y solo va a `api.anthropic.com` (cada respuesta cuesta unos centavos en tu propia cuenta de Consola de Claude).

## Ventanas emergentes y ventanas de comando

Cada pregunta y mensaje es una ventana emergente propia de la app, con su propia apariencia. Una ventana de comando solo aparece en dos casos, y una ventana emergente dentro de la app lo indica primero, junto con lo que hace: durante la instalación de una actualización (**Actualizar a v…**, **Forzar actualización** o **Instalar inmediatamente al pulsar Comprobar actualizaciones**: el símbolo del sistema propio de Windows espera a que la app se cierre, coloca la nueva versión en lugar del .exe antiguo, abre la app de nuevo y se cierra a sí mismo), y para **Restablecer la app** / **Desinstalar** en la Zona de peligro (termina el trabajo una vez que la app se ha cerrado).

**Cerrar forzadamente** (ofrecido al abrir una segunda copia mientras una ya está abierta): si la copia abierta se ejecuta como administrador y Windows se niega a cerrarla, aparece una ventana emergente que lo indica y pregunta primero. Solo después de **Sí** la app inicia Windows PowerShell una vez, sin ventana, para pedir a Windows derechos de administrador (Windows muestra su propia pregunta) y cerrar esa copia; no se ejecuta nada más. **No** deja todo como está.

La pregunta **¿Salir…?** (mostrada cuando **Preguntar antes de salir** está activada) tiene una casilla **No volver a preguntar**: marcarla y pulsar **Salir** desactiva **Preguntar antes de salir**, y Configuración la vuelve a activar. Ninguna otra ventana emergente tiene dicha casilla; la Zona de peligro y cualquier cosa que mueva o elimine archivos pregunta cada vez.

## Comprobando por ti mismo

- **El código:** todo lo que ejecuta la app está en este repositorio (`desktop/` y `web/` para Windows y Linux, `android/` para Android).
- **Construido por GitHub:** cada lanzamiento se crea con GitHub Actions a partir de este código ([`.github/workflows/build.yml`](.github/workflows/build.yml)), en las propias máquinas de GitHub; nada se sube manualmente. Cada lanzamiento nombra el commit y enlaza al build exacto.
- **Atestaciones firmadas:** GitHub firma un registro de qué build creó cada archivo. Con el [GitHub CLI](https://cli.github.com):

  ```
  gh attestation verify aGoldenNoise.exe -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.apk -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.AppImage -R SirGoldenTaco/agoldennoise-public
  ```

- **SHA-256 y VirusTotal:** cada lanzamiento lista el SHA-256 de cada archivo y enlaza a su escaneo en VirusTotal (aproximadamente 70 motores antivirus).
- **Sin servidor de registro:** la aplicación no tiene ninguna dirección a la que enviar registros o informes.
- **La clave de firma de Android** pertenece únicamente a las ediciones públicas de aGolden; el nombre de su certificado no corresponde a ninguna persona (`CN=aGolden public edition`).
- **Compílalo tú mismo:** bifurca el repositorio y ejecuta el flujo de trabajo *Build apps*, o en tu PC:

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

## Removing it

> ⚠️ **Reset the app** y **Uninstall** no se pueden deshacer: borran tu historial, favoritos, altavoces guardados, tu clave de Claude y su configuración. **Los archivos que guardaste permanecen** a menos que marques la casilla de abajo.

**Desde la app:** Settings → **Danger zone** (rojo oscuro, plegado hasta que lo abras). Pulsa un botón 3 veces, luego la app
te pregunta una vez más y muestra exactamente qué se va y qué permanece; nada ocurre a menos que digas Sí.

- **Reset the app** vacía su carpeta `Settings` y la abre de nuevo.
- **Uninstall** elimina sus carpetas `Settings` y `bin`, sus accesos directos y al iniciar con Windows (Linux: al iniciar sesión), luego te
  indica dónde está el .exe (también se elimina solo si está dentro de la carpeta de la app; de lo contrario, elimínalo tú mismo).
  **Los archivos de ruido que creaste permanecen**, a menos que marques **También eliminar mis archivos guardados (N archivos, X MB)** (desmarcada por defecto). Una carpeta que
  hayas elegido tú siempre permanece. La carpeta de la app solo se elimina si no queda nada en ella.

**Manualmente:**

**Windows:** Cierra la app (también desde la bandeja del sistema) y elimina `aGoldenNoise.exe` donde lo hayas puesto, luego `C:\Users\<you>\aGolden\aGoldenNoise`
(su carpeta `Files` contiene lo que guardaste: consérvala si la quieres). Si activaste *Start with Windows*, desactívala primero.

**Linux:** Cierra la app (también desde la bandeja del sistema) y elimina `aGoldenNoise.AppImage`, luego `~/aGolden/aGoldenNoise`. Si activaste *Start when I sign in*,
desactívala primero (o elimina su archivo en `~/.config/autostart`). Una clave guardada en tu sistema keyring permanece allí hasta que la elimines
con la app de keyring de tu escritorio.

**Android:** Settings → Danger zone → **Uninstall** (con la misma casilla: si está marcada, tus archivos guardados en
`Documents/aGoldenApps/aGoldenNoise` se eliminan inmediatamente, incluso si luego cancelas la desinstalación propia de Android), o desinstálala
como cualquier app (mantén pulsado su icono → Uninstall): su configuración y claves se eliminan con ella; los archivos que guardaste en
`Documents/aGoldenApps/aGoldenNoise` permanecen.

## Notes

- Windows 10 / 11 (64-bit), Linux (64-bit) y Android 8 o posterior.
- Los archivos WAV largos son muy grandes (cientos de MB por hora); MP3 es mucho más pequeño.
- La codificación MP3 utiliza lamejs (LGPL, ver `web/lamejs-LICENSE.txt`).
- Un proyecto personal, proporcionado tal cual, sin garantía.
- ¿Encontraste un error? [Abre un issue](../../issues/new/choose) (evita incluir detalles personales). ¿Un problema de seguridad? Consulta [SECURITY.md](.github/SECURITY.md).

## Qué ha cambiado

See [CHANGELOG.md](CHANGELOG.md). Cada lanzamiento también lista los archivos modificados desde el anterior, con un enlace a la comparación línea por línea.

## Licence

[MIT](LICENSE).

## About

Crea un archivo largo de ruido marrón, rosa o blanco que se repite sin interrupciones ni clics, en Windows, Linux y Android. Sin cuenta, sin seguimiento.
