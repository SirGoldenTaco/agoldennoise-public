<!-- source-sha256: 8b0943316bad643dda2b970feefcc512bb8f321c770c57b36afab0e6e2681878 -->
> 本页面为机器翻译，可能存在错误。以英文页面为准：[README.md](README.md)

<p align="center"><img src="docs/screenshots/banner.png" alt="aGoldenNoise" width="100%"></p>

# aGoldenNoise

生成一个长噪声文件（棕色、粉色、白色等），可在 Windows、Linux 和 Android 上无缝循环播放，无间隙或爆音。将其存入 U 盘，让扬声器循环播放。

免费且开源。下载文件由 GitHub 基于本仓库的代码构建，您可以自行验证（参见 [自行检查](#checking-it-yourself)）。

> [!WARNING]
> **使用不当可能会损坏您的扬声器。** 长时间播放噪声，尤其是具有深沉低音的棕色噪声、高音量，或低音截止频率设置低于扬声器可播放范围时，会对低音单元和放大器造成巨大压力。这可能导致过热、发出噼啪声或永久性损坏。为确保安全：请在 **我的扬声器** 中添加您的扬声器，并开启 *将随机化和微调保持在当前使用扬声器的安全范围内*（初始为关闭状态）；或者，在未添加扬声器的情况下，开启 *未添加扬声器时保持低音安全*（设置 → 扬声器，初始为关闭状态），从低音量开始播放，如果听到噼啪声、震动声或失真，请立即停止（再次播放前请让扬声器冷却）。长时间播放的扬声器应放置在通风良好的地方。您对所选择的音量和设置负责。

## 语言

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 种语言：English、Français、Español、Deutsch、Português (Brasil)、Italiano、Nederlands、Polski、Русский、Українська、Türkçe、日本語、한국어、简体中文 和 繁體中文。除 English 外的所有语言均由本地 AI 模型翻译，随后经过人工校对：少数行可能仍保留为 English，或读起来略显生硬。欢迎提交更正（请 open an issue）。

应用启动时会使用设备语言（如果支持），否则使用英语。**设置 → 语言**可随时更改：这是一个可折叠的菜单，带有搜索框，每种语言都用其自身名称书写。所有文本都包含在应用本身中（`web/lang/`）：没有在线翻译，也没有下载任何内容。

## 特别鸣谢

- **Leyley** ([@ThatGirlLeyley](https://github.com/ThatGirlLeyley)): 人类大脑，测试与创意
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): 人类大脑，测试与创意
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): 人类大脑，测试与创意
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): 人类大脑，测试与创意

## 预览

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-make-dark.png"><img src="docs/screenshots/noise-make-dark.png" width="420" alt="制作一个声音"></a><br><b>制作一个声音</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-make-light.png"><img src="docs/screenshots/noise-make-light.png" width="420" alt="浅色主题"></a><br><b>浅色主题</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-settings-dark.png"><img src="docs/screenshots/noise-settings-dark.png" width="420" alt="设置"></a><br><b>设置</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-phone-amoled.png"><img src="docs/screenshots/noise-phone-amoled.png" width="220" alt="在 Android 上（AMOLED）"></a><br><b>在 Android 上（AMOLED）</b></td></tr>
</table>

<sub>这些截图是该应用使用此代码生成的自身界面（其名称旁的小 *Web* / *Android* 标签表示截图时所使用的预览模式）。</sub>

## 首次启动

首次打开应用时（以及每次更新后），简短的**开始设置**流程会逐屏引导你完成所有设置。除非你主动更改，否则不会修改任何内容；**跳过开始设置**将保持所有设置不变，而通过 设置 → 开始设置 → **再次运行开始设置** 可以重新显示该流程。**退出前询问**（位于设置中，默认关闭）会在点击 X 或退出时先进行确认。

## 功能说明

- **七种声音：** 深沉、棕色、粉色、灰色、白色、蓝色和紫色，配有 *颜色* 滑块（每八度分贝数）。
- **纹理与形状：** 平滑、平坦、天鹅绒或爆裂声，配有 *密度*；滤波器陡峭度和特性。
- **🎲 随机化、〰 微调、重置：** 并锁定任何设置（右键单击 / 长按），以便随机化不会更改它；**▶ 试听** 预览。
- **声音代码：** 每种声音都有一个类似 `AGN1-…` 的代码：复制它以保存或分享，粘贴一个以恢复其设置。自定义声音的文件以其代码命名。
- **历史记录：** 带有 ★ 收藏夹。
- **▶ 从应用程序播放：** 播放标签页播放当前声音，无需文件，并在系统托盘中保持播放：音量、⛶ 全屏和淡出睡眠定时器。**按计划播放，每天**（关闭）：从一个时间到另一个时间；应用程序必须正在运行（托盘计数），Windows 中未安装任何内容来唤醒它。**冷却提示**（关闭）：在 3 到 5 小时不停止后，建议暂停 15 分钟，并且永远不会自行停止声音。
- **混合第二种声音** 及其电平，并在制作文件之前 **🔁 聆听循环接缝**（最后 3 秒直接接前 3 秒）。
- **💾 保存到 USB：** 选择一次您的 USB 驱动器；之后文件直接写入其中，无需文件选择器（当未插入时，应用程序会提示）。
- **任意长度，无缝：** 1、8、10、12 或 24 小时或您自定义的长度，格式为 MP3、高质量 MP3 或 WAV。
- **我的扬声器（可选）：** 手动添加您的扬声器或查找其规格（✨ 查找规格：一个可以搜索网络的 AI，使用您自己的密钥的 Claude）；*使其安全* 确保随机化和微调保持在它们的安全范围内。
- **✨ AI（可选，关闭：设置 → AI/互联网 默认为关闭）。** ✨ 查找规格需要一个可以搜索网络的 AI（Claude）。谁回答由您选择：**Claude**（您自己的密钥，`api.anthropic.com`）、**OpenRouter**（您自己的密钥，`openrouter.ai`；免费模型由可能保留您发送内容的提供商运行，卡片上会说明）、**其他服务**（您输入的任何 OpenAI 兼容地址和密钥）或 **本机**（位于 `127.0.0.1:11434` 的 Ollama：没有任何内容离开您的计算机）。每张卡片都说明数据去向和发送内容。
- **AI 在您想要之前保持隐藏。** 设置 → **显示 AI 功能** 默认为关闭：直到您打开它，应用程序中任何地方都不显示有关 AI 的内容，所有 AI 设置均为关闭，并且永远不会向 AI 发送任何内容。
- **在未添加扬声器时保持低音安全（可选，关闭）：** 设置 → 扬声器。当它开启且未使用扬声器时，预览和文件会切断 40 Hz 以下的最深低音（**创建文件** 下方有一行说明）；您自己的低频截止设置不会改变。在扬声器能播放的范围以下，最深低音不产生声音，只会移动并加热低音单元。
- **备份（可选，关闭）：** 将此应用程序的设置副本保存到您选择的位置：文件夹（OneDrive、Google Drive 和 Dropbox 文件夹也可用）、USB 驱动器，或 WebDAV / Nextcloud（您输入的地址）。您的密钥仅在您使用密码锁定副本时才会包含在内（AES-256-GCM）。
- **设置 → 日志：** 应用程序仅在此计算机上保留其自身错误的简短列表（`Settings\logs\errors.txt`，最多 512 KB）；不发送任何内容。**导出我的日志** 保存一份副本，其中包含您的用户名、此计算机的名称、您的主文件夹，并移除电子邮件和互联网地址以及密钥，并在保存前显示它。
- **更新：** *检查更新*（设置 → 更新；Android：下拉）。*应用程序启动时检查更新* 是可选的。*当我按下检查更新时立即安装*（设置 → 更新，关闭）安装由您发起的检查找到的版本。
- **您的外观：** 浅色、深色和 AMOLED 主题、文本大小、动效、托盘选项和 *随 Windows 启动*（Linux：*登录时启动*），全部默认关闭。在 Linux 上，托盘图标需要 AppIndicator 支持（在 GNOME 上，需要扩展）。

**所有功能默认关闭。** 首次打开时，设置中的每个开关都处于关闭状态，且在你按下任何操作之前，应用不会联网。主题会跟随设备的浅色 / 深色设置，直到你手动选择一个。
扬声器限制（*将随机化和微调保持在正在使用的扬声器安全范围内*）、*在未添加扬声器时保持低音安全* 以及每个扬声器的锁定功能也均默认关闭。

## 下载并运行

### Windows 10 / 11 (64 位)
1. 从[最新发行版](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest)下载 **`aGoldenNoise.exe`**。
2. 运行它。无需安装。
3. 该文件未进行代码签名（这每年都需要付费），因此 Windows 可能会提示 *"Windows 已保护你的电脑"*：点击 **更多信息 → 仍要运行**。若要确认该文件确实由本代码构建，请参阅[自行检查](#checking-it-yourself)。

### Linux (64-bit)
1. 从[最新发行版](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest)下载 **`aGoldenNoise.AppImage`**。
2. 使其可执行：右键点击 → 属性 → *允许将文件作为程序执行*，或运行 `chmod +x aGoldenNoise.AppImage`。
3. 打开它。无需安装，无需管理员权限。如果无法打开，请从终端启动以查看原因；某些系统需要 FUSE 2 才能运行 AppImage（Ubuntu 24.04 或更高版本：`sudo apt install libfuse2t64`）。

### Android 8 或更高版本
1. 在您的手机上从[最新发行版](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest)下载 **`aGoldenNoise.apk`**。
2. 打开它，并在 Android 提示时允许您的浏览器安装应用。
3. 安装。更新仅来自此仓库。

或者，您可以从 [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) 安装，它会安装并更新每个 aGolden 应用。

.exe 和 AppImage 可以从您放置它们的任何文件夹中运行，并且您可以随时移动它们：应用保留的内容位于其自己的文件夹中（参见[它在哪里保存内容](#where-it-keeps-things)），而不是在其旁边。

## 数据存储位置

- **Windows：** 应用保存的所有内容都位于您 Windows 账户下的一个文件夹中：`C:\Users\<you>\aGolden\aGoldenNoise`：
  `Settings`（包含其设置、历史记录、收藏、您的扬声器、如果您添加的任何 AI 密钥、Save to USB 写入的 USB 密钥（`usb.json`）、其错误列表（`logs`）以及保存在此计算机上的备份副本），以及如果应用需要辅助程序，则包含 `bin`（每次启动前都会与其 SHA-256 进行校验；不会从临时文件夹运行任何内容）。只有您的账户可以打开它，因此共享 PC 上的每个账户都有自己独立的文件夹。
- **Linux：** 相同，位于 `~/aGolden/aGoldenNoise`。
- **Android：** 设置和密钥保留在应用内部；噪音文件保存在您选择保存的位置。
- **.exe（或 AppImage）可以放在任何文件夹中**，并且您可以随时移动它：没有任何内容依赖于它的位置。它永远不会自行移动。
- **来自早期版本：** 其设置会从 `%APPDATA%\aGoldenNoise`（Linux 为 `~/.config/aGoldenNoise`）一次性迁移到这里；只有在副本经过检查后，旧文件夹才会被删除。早期版本使用的仍包含文件的文件夹会继续被使用（没有任何内容自行移动）。
- **密钥（您的 AI 密钥）以加密方式保存：** 在 Windows 上使用 Windows 针对您账户自身的保护（DPAPI），在 Linux 上使用系统密钥环（如果没有密钥环：仅在应用运行时保存，因此下次您需要重新输入），在 Android 上使用 Android Keystore。早期版本以纯文本保存的密钥会在首次读取时进行加密。
- **噪音文件** 保存在您选择的位置（建议为您的音乐文件夹）。

## 它在您的电脑上会访问哪些内容

### Windows
| | |
|---|---|
| **读取** | 除其自身设置外，不读取任何内容。 |
| **来自 aGoldenHub 的说明** | 在应用运行期间，它大约每秒两次检查其自身 `Settings` 文件夹中的两个小型说明文件：`quit.txt`，由 [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) 在更新、卸载或关闭应用前留下，或者当你在该应用的 **强制关闭** 选项中操作时，由本应用的第二个副本留下（此时已打开的副本将以正常方式退出）；以及 `raise.txt`，由 aGoldenHub 在你点击该应用且其已处于打开状态时留下（应用会置于前台）。应用会删除该说明文件且不从中读取任何内容；启动时也会删除遗留的说明文件。没有任何内容会上传至网络。 |
| **写入** | 你保存噪音文件的文件夹（Windows 建议你的音乐文件夹），以及 `C:\Users\<you>\aGolden\aGoldenNoise\Settings`（设置、历史记录、收藏夹、你的扬声器、如果你添加的 Claude 密钥，均已加密）。 |
| **开始菜单项** | 应用第一次显示通知时，Windows 会为它建立一个开始菜单项。应用每次启动时都会检查该项（以及固定到任务栏的副本）是否打开您保留的 `.exe`，这样更新后图标和该项仍然有效。开始菜单中的其他内容不会被改动。 |
| **对 Windows 的更改** | 仅当你开启 *随 Windows 启动* 时：在你的用户启动列表中增加一个条目（任务管理器 → 启动应用），关闭该选项时会被移除。 |
| **管理员权限** | 从不请求。 |

### Linux
| | |
|---|---|
| **读取** | 不读取自身设置之外的任何内容。 |
| **写入** | `~/aGolden/aGoldenNoise/Settings`（设置、历史记录、收藏、你的扬声器、如果你添加的话还有你的 Claude 密钥，均已加密），以及你保存噪音文件的位置（它会建议你的 Music 文件夹）。在你选择的更新安装期间：新的 `.AppImage` 会下载到你正在运行的文件旁边，并重命名覆盖它。 |
| **对你系统的更改** | 仅当你开启 *Start when I sign in* 时：会在 `~/.config/autostart` 中创建一个文件，关闭时会被移除。 |
| **管理员权限** | 从不请求。 |

### Android
| | |
|---|---|
| **读取** | 不读取自身设置以外的任何内容。 |
| **写入** | 您保存噪声文件的目录，以及其自身的私有存储。仅在开启备份时：其设置的副本保存在您选择的文件夹中。 |
| **权限** | 互联网（用于更新检查和扬声器查询）；安装其自身的更新（Android 会提示）。 |

## 它通过互联网发送的内容

**本身：** 无。它只在你按下 *Check for updates*（Windows 和 Linux）或下拉（Android）时检查更新，或者如果你开启了 *应用程序启动时检查更新*，则每次打开时检查。它绝不会自行安装：你需要按下 Update，除非你开启了 *Install right away when I press Check for updates*（此时你发起的检查会安装其发现的内容）。

- **在 Windows 上，** 内置拼写检查器是关闭的，因此应用程序打开时不会下载拼写字典。

其他所有内容仅在你使用该功能时发生：

- **更新检查：** `github.com`：指向此仓库“最新发行版”地址的地方（即最新版本），以及更新时文件的直接下载链接。GitHub 不会将这两者计入其每小时限制；如果它显示“太多”，应用程序会告诉你重试的时间。
- **查找规格（可选）：** 你输入的扬声器品牌/型号发送到 `api.anthropic.com`（使用 Claude 的网页搜索）以及你自己的 Claude API 密钥。
- **✨ AI，当你使用时：** ✨ 按钮说明发送的内容会发给你选择的 AI：`api.anthropic.com`（Claude）、`openrouter.ai`（OpenRouter）、你输入的地址（其他服务），或者不离开此计算机（本机，`127.0.0.1:11434`）。**Test** 和 **Refresh** 会请求该服务提供其模型列表。
- **备份到 WebDAV / Nextcloud（仅当你添加该位置时）：** 设置副本会发送到你输入的地址，附带你提供的用户名和应用密码。

- **aGoldenHub 卡片和栏**（设置 → aGoldenHub）：卡片显示其他公开的 aGolden 应用之一，并带有指向
  [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) 的链接；**Show the aGoldenHub bar at the bottom of the app**（初始为关闭）会添加一个遍历它们的栏。两者都是
  纯链接：在你点击其中一个之前，不会加载或发送任何内容。

这是代码中地址的完整列表，包括你自己输入的那些。没有账户、没有广告、没有分析且没有日志服务器。如果你添加了一个 AI 密钥，它将保留在你的设备上，并且只发送到其所属的服务（一个 Claude 回答在你自己的 Claude Console 账户上花费几分钱）。

## 弹窗与命令窗口

每个问题和消息都是应用自身的弹窗，具有独特的外观。命令窗口仅在两种情况下显示，并且应用内弹窗会首先说明这一点及其功能：在安装更新时（**Update to v…**、**Force update**，或**Install right away when I press Check for updates**：Windows 自身的命令提示符会等待应用关闭，将新版本替换旧的 .exe，重新打开应用并自行关闭），以及在危险区域中的 **Reset the app** / **Uninstall**（在应用关闭后完成操作）。

**Force close**（当已有一个实例正在运行时，尝试打开第二个副本时会提供此选项）：如果正在运行的副本以管理员身份运行且 Windows 拒绝关闭它，弹窗会说明这一点并先询问。只有在点击 **Yes** 后，应用才会启动一次 Windows PowerShell（无窗口），向 Windows 请求管理员权限（Windows 会显示其自身的询问）并关闭该副本；不会运行任何其他内容。**No** 则保持一切不变。

**Quit …?** 询问（在 **Ask before quitting** 开启时显示）包含一个 **Don't ask again** 复选框：勾选它并点击 **Quit** 会关闭 **Ask before quitting**，而 设置 会将其重新开启。没有其他弹窗包含此类复选框；危险区域以及任何移动或删除文件的操作都会每次都询问。

## 自行验证

- **代码：** 应用运行的所有内容都在本仓库中（Windows 和 Linux 使用 `desktop/` 和 `web/`，Android 使用 `android/`）。
- **由 GitHub 构建：** 每个版本均由 GitHub Actions 基于此代码（[`.github/workflows/build.yml`](.github/workflows/build.yml)）在 GitHub 自己的机器上生成；没有任何内容是通过手动上传的。每个版本都会注明提交信息并链接到确切的构建。
- **签名证明：** GitHub 会对生成每个文件的构建记录进行签名。使用 [GitHub CLI](https://cli.github.com)：

  ```
  gh attestation verify aGoldenNoise.exe -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.apk -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.AppImage -R SirGoldenTaco/agoldennoise-public
  ```

- **SHA-256 和 VirusTotal：** 每个版本都会列出每个文件的 SHA-256，并链接其 VirusTotal 扫描结果（约 70 个杀毒引擎）。
- **无日志服务器：** 该应用没有用于发送日志或报告的地址。
- **Android 签名密钥** 仅属于 aGolden 公共版本；其证书不指向任何个人（`CN=aGolden public edition`）。
- **自行构建：** fork 该仓库并运行 *Build apps* 工作流，或在您的电脑上：

  Windows (Node.js 22)：

  ```
  cd desktop
  xcopy /E /I ..\web web
  npm install
  npm run dist
  ```

  Linux（Node.js 22）：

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

## 移除它

> ⚠️ **重置** 和 **卸载** 无法撤销：它们会删除你的历史记录、收藏夹、已保存的说话人、你的 Claude 密钥及其设置。**你保存的文件会保留**，除非你勾选下方的复选框。

**从应用内：** 设置 → **危险区域**（深红色，默认折叠，需展开）。连续按按钮 3 次，然后应用
会再次询问并准确显示哪些内容会被删除、哪些会保留；除非你点击“是”，否则不会发生任何操作。

- **重置** 会清空其 `Settings` 文件夹并重新打开它。
- **卸载** 会移除其 `Settings` 和 `bin` 文件夹、其快捷方式以及开机自启设置（Linux：登录时自启），然后告诉你
  .exe 文件的位置（仅当该文件位于应用文件夹内时才会被一并删除；否则请自行删除）。
  **你创建的噪音文件会保留**，除非你勾选 **同时删除我保存的文件（N 个文件，X MB）**（初始状态未勾选）。你
  自行选择的文件夹始终会保留。仅当应用文件夹内没有其他内容时，该文件夹才会被删除。

**手动操作：**

**Windows：** 关闭应用（包括从系统托盘关闭），然后删除你放置 `aGoldenNoise.exe` 的位置，接着删除 `C:\Users\<you>\aGolden\aGoldenNoise`
（其 `Files` 文件夹包含你保存的内容：如果想保留请保留）。如果你开启了 *随 Windows 启动*，请先将其关闭。

**Linux：** 关闭应用（包括从系统托盘关闭），然后删除 `aGoldenNoise.AppImage`，接着删除 `~/aGolden/aGoldenNoise`。如果你开启了 *登录时启动*，
请先将其关闭（或删除 `~/.config/autostart` 中的相应文件）。保存在系统密钥环中的密钥会一直保留，直到你使用桌面的密钥环应用将其移除。

**Android：** 设置 → 危险区域 → **卸载**（带有相同的复选框：如果勾选，你保存在
`Documents/aGoldenApps/aGoldenNoise` 中的文件会立即被删除，即使你随后取消了 Android 自身的卸载流程），或者像卸载任何应用一样卸载它（长按其图标 → 卸载）：其设置和密钥会随之删除；你保存在
`Documents/aGoldenApps/aGoldenNoise` 中的文件会保留。

## 备注

- Windows 10 / 11（64 位）、Linux（64 位）以及 Android 8 或更高版本。
- 长 WAV 文件体积非常大（每小时数百 MB）；MP3 文件则小得多。
- MP3 编码使用 lamejs（LGPL，参见 `web/lamejs-LICENSE.txt`）。
- 这是一个业余项目，按原样提供，不提供任何保修。
- 发现 bug？[提交 issue](../../issues/new/choose)（请勿在其中包含个人详细信息）。存在安全问题？请参见 [SECURITY.md](.github/SECURITY.md)。在应用中：**设置 → 提出建议或报告错误**（会打开此页面；应用本身不发送任何内容）。

## 变更内容

请参阅 [CHANGELOG.md](CHANGELOG.md)。每个版本还会列出自上一版本以来更改的文件，并提供逐行对比的链接。

## 许可证

[MIT](LICENSE).

## 关于

生成一个无缝循环、无间隙且无爆音的长时长棕色、粉色或白色噪音文件，支持 Windows、Linux 和 Android。无需账户，无数据追踪。
