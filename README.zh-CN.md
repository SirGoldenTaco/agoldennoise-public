<!-- source-sha256: 8e72b625225a69d7c84dff6c1a2e6ad39999486294487f0c194f7aab0e85243c -->
> 本页面为机器翻译，可能存在错误。以英文页面为准：[README.md](README.md)

# aGoldenNoise

在 Windows、Linux 和 Android 上制作一个无间隙或咔嗒声的长时间噪音文件（棕色、粉色、白色等），将其放在 USB 密钥上，让您的扬声器循环播放。

免费且开源。 下载由 GitHub 从此仓库中的代码构建而成，您可以自行检查 (参见 [自行检查](#checking-it-yourself))。

> [!WARNING]
> **使用不当，可能会损坏您的扬声器。** 长时间播放噪音，尤其是带有深沉低音的棕色噪音，大音量或低于扬声器可播放范围的低切设置，会使低音扬声器和放大器承受巨大压力。 它们可能会过热、发出爆裂声或永久损坏。 为了安全起见：在 **我的扬声器** 下添加您的扬声器，并开启 *保持随机化和调整在扬声器安全范围内* (最初关闭)，或者，如果没有添加扬声器，开启 *在未添加扬声器时保持低音安全* (设置 → 扬声器，最初关闭)，从低音量开始，如果听到爆裂声、咔嗒声或失真，请停止 (在再次播放之前让它们冷却)。 持续播放数小时的扬声器应放置在通风良好的地方。 您负责选择的音量和设置。

## Languages

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 种语言：英语、法语、西班牙语、德语、葡萄牙语（巴西）、意大利语、荷兰语、波兰语、俄语、
乌克兰语、土耳其语、日语、韩语、简体中文和繁體中文。除了英语之外，所有语言都是使用本地 AI 模型翻译的，然后
进行了检查：少数几行可能仍然是英文，或者读起来可能有些生硬。欢迎提交更正（打开 issue）。

该应用会以您设备的语言打开（如果设备有），否则以英文打开。**设置 → 语言** 可以随时更改它：一个可以折叠的菜单，带有搜索框，每种语言都以其自身名称书写。所有文本都包含在应用本身中 (`web/lang/`)：没有任何内容在线翻译，也没有任何内容被下载。

## 特别感谢

- **Leyley** ([@blankedblaze-a11y](https://github.com/blankedblaze-a11y)): 人类大脑，测试与想法
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): 人类大脑，测试与想法
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): 人类大脑，测试与想法
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): 人类大脑，测试与想法

## 预览

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-make-dark.png"><img src="docs/screenshots/noise-make-dark.png" width="420" alt="制作声音"></a><br><b>制作声音</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-make-light.png"><img src="docs/screenshots/noise-make-light.png" width="420" alt="浅色主题"></a><br><b>浅色主题</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-settings-dark.png"><img src="docs/screenshots/noise-settings-dark.png" width="420" alt="设置"></a><br><b>设置</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-phone-amoled.png"><img src="docs/screenshots/noise-phone-amoled.png" width="220" alt="在 Android (AMOLED) 上"></a><br><b>在 Android (AMOLED) 上</b></td></tr>
</table>

<sub>这些截图是使用此代码制作的应用界面（其名称旁边的 *Web* / *Android* 标签是它们所拍摄的预览模式）。</sub>

## 首次启动

第一次启动 (L1) (以及更新后的一次)，一个简短的 **Start setup** (L2) 会逐屏浏览每个设置。除非您更改它，否则没有任何更改；**Skip the start setup** (L3) 会保持所有设置不变，Settings → Start setup → **Run the start setup again** (L4) 会再次显示它。**Ask before quitting** (L5) (Settings, off) 会使关闭窗口和退出时先询问确认。

## 它能做什么

- **七种声音：** 深沉、棕色、粉色、灰色、白色、蓝色和紫色，带有 *色彩* 滑块（每八度分贝）。
- **纹理和形状：** 平滑、扁平、天鹅绒或爆裂，带有 *密度*；滤波器陡峭度和特性。
- **🎲 随机化、〰 轻推、重置：** 并锁定任何设置（右键单击/长按），以便随机化忽略它；**▶ 试听**预览。
- **声音代码：** 每种声音都有一个代码，例如 `AGN1-…`：复制它以保存或共享，粘贴一个以恢复其设置。自定义声音的文件以其代码命名。
- **历史记录：** 带有 ★ 收藏夹。
- **任意长度，无缝：** 1、8、10、12 或 24 小时或您自己的长度，为 MP3、高质量 MP3 或 WAV。
- **我的扬声器（可选）：** 手动添加您的扬声器或查找其规格（使用您自己的 Claude API 密钥）；*使其安全* 将随机化和轻推限制在扬声器的安全范围内。
- **人工智能在您需要时才出现。** 设置 → **显示人工智能功能** 默认关闭：直到您打开它，应用程序中的任何地方都不会显示任何关于人工智能的内容，每个人工智能设置都关闭，并且没有任何内容会发送到人工智能。
- **在未添加扬声器时保护低音（可选，关闭）：** 设置 → 扬声器。 启用后且未使用扬声器时，预览和文件会切断 40 Hz 以下的最深低音（在 **创建文件** 下方有一行说明）；您的低切设置本身不会更改。 在扬声器可以播放的频率以下，最深的低音不会发出声音，只会移动和加热低音炮。
- **更新：** *检查更新* (设置 → 更新；Android：下拉)。 *应用程序打开时检查更新* 是可选的。 *按下检查更新时立即安装* (设置 → 更新，关闭) 安装您启动的检查找到的版本。
- **您的外观：** 浅色、深色和 AMOLED 主题、文本大小、托盘选项和 *开机启动* (Linux：*登录时启动*)，全部关闭。 在 Linux 上，托盘图标需要 AppIndicator 支持（在 GNOME 上，一个扩展）。

**一切都默认关闭。** 您第一次打开设置中的每个开关都处于关闭状态，并且应用程序在您按下任何内容之前不会在线。 主题会遵循您设备的浅色/深色设置，直到您选择一个。
扬声器限制 (*将随机化和轻推限制在使用的扬声器的安全范围内*)、*在未添加扬声器时保护低音* 以及每个扬声器的锁定都默认关闭。

## 下载并运行

### Windows 10 / 11 (64 位)
1. 从 [最新版本](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest) 下载 **`aGoldenNoise.exe`**。
2. 运行它。无需安装。
3. 该文件未进行代码签名（每年都需要为此付费），因此 Windows 可能会显示 *"Windows 保护了您的电脑"*：点击 **更多信息 → 仍然运行**。为了确认该文件确实是由此代码构建的，请参阅 [自行检查](#checking-it-yourself)。

### Linux (64-bit)
1. 从 [最新版本](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest) 下载 **`aGoldenNoise.AppImage`**。
2. 赋予其可执行权限：右键单击 → 属性 → *允许将文件作为程序执行*，或 `chmod +x aGoldenNoise.AppImage`。
3. 打开它。无需安装，不需要管理员权限。如果无法打开，请从终端启动它以查看原因；某些系统需要 FUSE 2 才能运行 AppImages（Ubuntu 24.04 或更新版本：`sudo apt install libfuse2t64`）。

### Android 8 或更高版本
1. 从您的手机上的 [最新版本](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest) 下载 **`aGoldenNoise.apk`**。
2. 打开它，并在 Android 提示时允许您的浏览器安装应用。
3. 安装。更新仅从此仓库获取。

或者从 [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) 安装，它可以安装和更新每个 aGolden 应用。

`.exe` 和 AppImage 可以在您放置它们的任何文件夹中运行，并且您可以随时移动它们：应用保存的内容在其自己的文件夹中 (请参阅 [它保存的位置](#where-it-keeps-things))，绝不在其旁边。

## 数据存储位置

- **Windows:** 应用的所有数据都保存在您 Windows 账户下的一个文件夹中，`C:\Users\<you>\aGolden\aGoldenNoise`：
  `Settings`（其设置、历史记录、收藏夹、您的扬声器、如果您添加了的话您的 Claude 密钥）和，如果应用需要辅助程序，`bin`（在每次启动前都会检查其
  SHA-256；没有任何程序从临时文件夹运行）。只有您的账户可以打开它，因此共享电脑上的每个账户都有自己的数据。
- **Linux:** 同样，在 `~/aGolden/aGoldenNoise`。
- **Android:** 设置和密钥保存在应用内部；噪声文件保存在您保存它的位置。
- **.exe (或 AppImage) 可以放在任何文件夹中**，您可以随时移动它：没有任何东西依赖于它的位置。它永远不会
  自行移动。
- **从早期版本迁移:** 其设置将从 `%APPDATA%\aGoldenNoise` (Linux `~/.config/aGoldenNoise`) 移动到这里一次；
  只有在复制检查通过后才会删除旧文件夹。早期版本使用的仍然包含文件的文件文件夹将继续使用（没有任何东西自行移动）。
- **密钥（您的 Claude API 密钥）以加密方式保存:** 在 Windows 上使用 Windows 账户自身的保护 (DPAPI)，在 Linux 上使用
  系统密钥环（如果没有密钥环：仅在应用运行时，因此下次您需要重新输入它），在 Android 上使用 Android 密钥库。
  早期版本中以明文保存的密钥将在首次读取时进行加密。
- **噪声文件** 保存在您保存它们的位置（它建议您的音乐文件夹）。

## 它在您的电脑上涉及的内容

### Windows
| | |
|---|---|
| **读取** | 不读取任何超出自身设置范围之外的内容。 |
| **来自 aGoldenHub 的说明** | 在应用程序运行时，它会大约每两秒检查其 `Settings` 文件夹中的两个小注释文件：`quit.txt`，由 [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) 在更新、卸载或关闭应用程序之前留下，或者当您选择其 **强制关闭** 时，第二个应用程序副本留下（打开的副本然后正常退出），以及 `raise.txt`，由 aGoldenHub 在应用程序已经打开时单击它时留下（它会显示在最前面）。应用程序会删除注释并不从中读取任何内容；它也会在启动时删除残留的注释。没有任何内容会上传到网络。 |
| **写入** | 您保存噪声的文件（Windows 建议您的音乐文件夹），以及 `C:\Users\<you>\aGolden\aGoldenNoise\Settings`（设置、历史记录、收藏夹、您的扬声器、如果您添加了 Claude 密钥，则为加密的密钥）。 |
| **对 Windows 的更改** | 仅当您启用 *开机启动* 时：用户启动列表中会添加一项（任务管理器 → 启动应用），禁用时会将其删除。 |
| **管理员权限** | 从未要求。 |

### Linux
| | |
|---|---|
| **读取** | 不读取除自身设置之外的任何内容。 |
| **写入** | `~/aGolden/aGoldenNoise/Settings`（设置、历史记录、收藏夹、您的扬声器、如果您添加了的话您的 Claude 密钥，已加密），以及您保存它的噪声文件（它建议您的音乐文件夹）。在您选择安装更新时：新的 `.AppImage` 会下载到您正在运行的 `.AppImage` 旁边并覆盖它。 |
| **对您系统的更改** | 仅当您开启 *开机自启动* 时：`~/.config/autostart` 中的一个文件，关闭时会被移除。 |
| **管理员权限** | 从未要求。 |

### Android
| | |
|---|---|
| **读取** | 不读取除自身设置之外的任何内容。 |
| **写入** | 你保存它的噪声文件，以及它自己的私有存储空间。 |
| **权限** | 网络（更新检查和扬声器查找）；安装其自身更新（Android 会询问）。 |

## 它通过互联网发送的内容

**本身：** 什么都不发送。它仅在您按下 *检查更新* (Windows 和 Linux) 或下拉 (Android)，或者如果您开启 *应用启动时检查更新*，则每次启动时检查更新。它绝不会自行安装：您按下更新，除非您开启 *当我按下检查更新时立即安装*（然后您启动的检查会安装找到的内容）。

- **在 Windows 上，** 内置拼写检查器已关闭，因此应用启动时不会下载任何拼写词典。

其他所有操作仅在使用该功能时发生：

- **更新检查：** `github.com`：指向此仓库的“最新发布”地址（即最新版本），以及您更新时文件的纯下载链接。GitHub 不会将这两者计入其每小时限制；如果它曾经显示“太多”，该应用会告诉您再次尝试的时间。
- **查找规格（可选）：** 您键入的扬声器品牌/型号发送到 `api.anthropic.com`（使用 Claude 的网络搜索）以及您自己的 Claude API 密钥。

- **aGoldenHub 卡片和栏**（设置 → aGoldenHub）：卡片显示其他公共 aGolden 应用之一，并链接到 [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public)；**在应用底部显示 aGoldenHub 栏**（默认关闭）会添加一个遍历它们的栏。两者都是纯链接：在您单击其中一个链接之前，不会加载或发送任何内容。

这是代码中完整的地址列表。没有帐户、没有广告、没有分析也没有日志服务器。如果您添加了 Claude API 密钥，它将保留在您的设备上，并且仅发送到 `api.anthropic.com`（您自己的 Claude Console 帐户中的每个答案花费几美分）。

## 弹出窗口和命令窗口

每一个问题和消息都是应用自己的弹出窗口，具有其独特的外观。命令窗口仅在两种情况下显示，并且应用内的弹出窗口会先说明它会做什么：在更新安装时（**更新至 v…**、**强制更新**或**当我按下检查更新时立即安装**：Windows 自己的命令提示符等待应用关闭，将新版本替换旧 .exe 文件，再次打开应用并关闭自身），以及在危险区域中进行**重置应用** / **卸载**操作（在应用关闭后完成任务）。

**强制关闭**（当您打开第二个副本而一个已经打开时提供）：如果打开的副本以管理员身份运行，并且 Windows 拒绝关闭它，则会显示一个弹出窗口并首先询问。只有在按下 **是** 之后，应用才会启动 Windows PowerShell 一次，不显示窗口，以向 Windows 请求管理员权限（Windows 会显示其自身的问题）并关闭该副本；不会运行其他任何程序。**否** 将保持所有内容不变。

**退出 …？** 提示（当 **退出前询问** 开启时显示）有一个 **不再询问** 复选框：选中它并按下 **退出** 会关闭 **退出前询问**，而设置可以将其重新开启。没有其他弹出窗口具有这样的复选框；危险区域以及任何移动或删除文件的操作都会每次询问。

## 检查它

- **代码：** 应用运行的所有内容都位于此仓库中 (`desktop/` 和 `web/` 用于 Windows 和 Linux，`android/` 用于 Android)。
- **由 GitHub 构建：** 每个版本都是由 GitHub Actions 从此代码构建的 ([`.github/workflows/build.yml`](.github/workflows/build.yml))，在 GitHub 自己的机器上；没有任何东西是手动上传的。每个版本都会命名提交并链接到确切的构建。
- **签名证明：** GitHub 签署了记录，说明哪个构建生成了每个文件。使用 [GitHub CLI](https://cli.github.com)：

  ```
  gh attestation verify aGoldenNoise.exe -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.apk -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.AppImage -R SirGoldenTaco/agoldennoise-public
  ```

- **SHA-256 和 VirusTotal：** 每个发布版本都会列出每个文件的 SHA-256 值，并链接到其 VirusTotal 扫描结果（大约 70 个杀毒引擎）。
- **没有日志服务器：** 该应用没有发送日志或报告的地址。
- **Android 签名密钥** 仅属于 aGolden 公开版本；其证书名称不包含任何个人信息 (`CN=aGolden public edition`)。
- **自行构建：** 分叉仓库并运行 *Build apps* 工作流，或在您的电脑上：

  Windows (Node.js 22):

  ```
  cd desktop
  xcopy /E /I ..\web web
  npm install
  npm run dist
  ```

Linux (Node.js 22)：

  ```
  cd desktop
  cp -r ../web web
  npm install
  npm run dist:linux
  ```

Android（JDK 17、Android SDK、Gradle 8.9）：

  ```
  cd android
  gradle :app:assembleRelease
  ```

## Removing it

> ⚠️ **重置应用** 和 **卸载** 无法撤销：它们会删除您的历史记录、收藏夹、已保存的扬声器、您的 Claude 密钥及其设置。**您保存的文件会保留**，除非您勾选下面的复选框。

**从应用内：** 设置 → **危险区域**（深红色，折叠状态，直到您打开它）。按按钮 3 次，然后应用会再次询问并显示将删除和保留的内容；除非您说“是”，否则不会发生任何情况。

- **重置应用** 会清空其 `Settings` 文件夹并重新打开它。
- **卸载** 会删除其 `Settings` 和 `bin` 文件夹、快捷方式，以及在 Windows 启动时（Linux：在登录时）启动的设置，然后会告诉您
  `.exe` 文件在哪里（它也只有当它位于应用的文件夹内时才会被删除；否则您需要自行删除）。
  **您创建的噪声文件会保留**，除非您勾选 **同时删除我保存的文件 (N 个文件，X MB)**（默认未勾选）。您自己选择的文件夹始终会保留。应用的文件夹只有在其内部没有任何内容时才会删除。

**手动操作：**

**Windows：** 关闭它（包括从托盘），然后删除您放置的 `aGoldenNoise.exe`，再删除 `C:\Users\<you>\aGolden\aGoldenNoise`
（其 `Files` 文件夹包含您保存的内容：如果您想保留它，请保留它）。如果您启用了 *开机启动*，请先将其关闭。

**Linux：** 关闭它（包括从托盘），然后删除 `aGoldenNoise.AppImage`，再删除 `~/aGolden/aGoldenNoise`。如果您启用了 *登录时启动*，
请先将其关闭（或删除其在 `~/.config/autostart` 中的文件）。存储在系统密钥环中的密钥会一直保留在那里，直到您使用桌面密钥环应用将其删除。

**Android：** 设置 → 危险区域 → **卸载**（带有相同的复选框：选中时，您在
`Documents/aGoldenApps/aGoldenNoise` 中保存的文件会立即删除，即使您随后取消 Android 自身的卸载），或者像卸载任何应用一样卸载它（长按其图标 → 卸载）：其设置和密钥会随之删除；您在
`Documents/aGoldenApps/aGoldenNoise` 中保存的文件会保留。

## Notes

- Windows 10 / 11 (64 位)、Linux (64 位) 和 Android 8 或更高版本。
- 长的 WAV 文件非常大（每小时数百 MB）；MP3 格式要小得多。
- MP3 编码使用 lamejs (LGPL，请参阅 `web/lamejs-LICENSE.txt`)。
- 这是一个业余项目，按原样提供，不提供任何保证。
- 发现错误？[创建一个 issue](../../issues/new/choose)（请勿包含个人详细信息）。安全问题？请参阅 [SECURITY.md](.github/SECURITY.md)。

## 更新内容

请参阅 [CHANGELOG.md](CHANGELOG.md)。每次发布还会列出自前一个版本以来更改的文件，并提供逐行比较的链接。

## Licence

[MIT](LICENSE)。

## About

在 Windows、Linux 和 Android 上创建循环播放的无缝隙、无咔嗒声的长时间棕色、粉色或白色噪声文件。无需账户，无跟踪。
