<!-- source-sha256: 8b0943316bad643dda2b970feefcc512bb8f321c770c57b36afab0e6e2681878 -->
> 本頁面為機器翻譯，可能有錯誤。以英文頁面為準：[README.md](README.md)

<p align="center"><img src="docs/screenshots/banner.png" alt="aGoldenNoise" width="100%"></p>

# aGoldenNoise

製作一個長長的噪音檔案（棕色、粉紅、白色等），可在 Windows、Linux 和 Android 上無縫隙、無雜音地循環播放。將其放入 USB 隨身碟，讓您的揚聲器重複播放。

免費且開源。下載版本由 GitHub 從本儲存庫的程式碼建置而成，您可以自行驗證（請參閱 [自行檢查](#checking-it-yourself)）。

> [!WARNING]
> **若使用方式不當，可能會損壞您的揚聲器。** 長時間播放噪音，特別是具有深沉低音的棕色噪音、高音量，或將低頻截止設定調得低於揚聲器可播放的範圍，都會對低音單體和放大器造成極大負擔。這可能導致過熱、發出噼啪聲或永久損壞。為確保安全：請在 **我的喇叭** 中新增您的揚聲器，並開啟 *Keep Randomize and Nudge inside what's safe for the speakers in use*（預設為關閉）；或者，在未新增揚聲器的情况下，開啟 *Keep the bass safe when no speakers are added*（設定 → 揚聲器，預設為關閉），從低音量開始播放，若聽到噼啪聲、震動聲或失真，請立即停止（再次播放前請讓其冷卻）。長時間播放的揚聲器應放置在通風良好的開放空間。您需對所選擇的音量和設定負責。

## 語言

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 種語言：English、Français、Español、Deutsch、Português (Brasil)、Italiano、Nederlands、Polski、Русский、Українська、Türkçe、日本語、한국어、簡體中文 和 繁體中文。除 English 外的所有語言皆由本地 AI 模型翻譯，並經過檢查：少數行可能仍保留為 English，或讀起來略顯生硬。歡迎提出修正（開啟一個 issue）。

應用程式會以裝置的語言開啟（若該語言可用），否則以英文開啟。**設定 → Language** 隨時可變更：這是一個可摺疊的選單，內含搜尋框，每種語言皆以其自身名稱顯示。所有文字皆包含在應用程式本身（`web/lang/`）中：不會進行線上翻譯，也不會下載任何內容。

## 特別感謝

- **Leyley** ([@ThatGirlLeyley](https://github.com/ThatGirlLeyley)): 人腦、測試與點子
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): 人腦、測試與點子
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): 人腦、測試與點子
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): 人腦、測試與點子

## 預覽

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-make-dark.png"><img src="docs/screenshots/noise-make-dark.png" width="420" alt="製作一個聲音"></a><br><b>製作一個聲音</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-make-light.png"><img src="docs/screenshots/noise-make-light.png" width="420" alt="淺色主題"></a><br><b>淺色主題</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-settings-dark.png"><img src="docs/screenshots/noise-settings-dark.png" width="420" alt="設定"></a><br><b>設定</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-phone-amoled.png"><img src="docs/screenshots/noise-phone-amoled.png" width="220" alt="在 Android（AMOLED）上"></a><br><b>在 Android（AMOLED）上</b></td></tr>
</table>

<sub>以下截圖為使用此程式碼所製作的應用程式自身介面（名稱旁邊的小型 *Web* / *Android* 標籤為拍攝時所使用的預覽模式）。</sub>

## 首次啟動

第一次開啟應用程式時（以及更新後一次），簡短的**開始設定**會逐一引導您完成每個設定項目，一次顯示一個畫面。除非您進行變更，否則不會有任何改變；**略過開始設定**會保持所有設定不變，而「設定 → 開始設定 → **再次執行開始設定**」則可重新顯示該流程。**結束前詢問**（位於設定中，預設為關閉）會讓關閉按鈕（X）與「結束」功能在執行前先進行詢問。

## 功能說明

- **七種聲音：** 深沉、棕色、粉紅色、灰色、白色、藍色和紫色，並配有 *顏色* 滑桿（每倍頻分貝數）。
- **紋理與形狀：** 平滑、平坦、天鵝絨或爆裂聲，並配有 *密度*；濾波器陡峭度與特性。
- **🎲 隨機化、〰 微調、重置：** 並鎖定任何設定（右鍵 / 長按），讓隨機化不影響它；**▶ 聆聽** 預覽。
- **聲音代碼：** 每種聲音都有一個代碼，例如 `AGN1-…`：複製它以保留或分享，貼上以恢復其設定。自訂聲音的檔案以其代碼命名。
- **歷史紀錄：** 帶有 ★ 收藏。
- **▶ 從應用程式播放：** 播放分頁播放當前聲音，無需檔案，並在系統托盤中持續播放：音量、⛶ 全螢幕和淡出的睡眠計時器。**按排程播放，每天**（關閉）：從一個時間到另一個時間；應用程式必須正在運行（托盤計數），Windows 中未安裝任何內容來喚醒它。**冷卻提示**（關閉）：在 3 到 5 小時未停止後，建議暫停 15 分鐘，且從不自動停止聲音。
- **混合第二種聲音** 及其音量，並在製作檔案前 **🔁 聆聽循環接縫**（最後 3 秒直接進入前 3 秒）。
- **💾 儲存到 USB：** 選擇您的 USB 隨身碟一次；之後檔案會直接寫入其中，無需檔案選擇器（當未插入時，應用程式會提示）。
- **任意長度，無縫：** 1、8、10、12 或 24 小時或您自訂的長度，格式為 MP3、高品質 MP3 或 WAV。
- **我的喇叭（選填）：** 手動添加您的喇叭或查詢其規格（✨ 查詢規格：一個可以搜尋網路的 AI，使用您自己的金鑰的 Claude）；*確保安全* 讓隨機化和微調保持在對它們安全的範圍內。
- **✨ AI（選填，關閉：設定 → AI/網路 預設為關閉）。** ✨ 查詢規格需要一個可以搜尋網路的（Claude）。誰來回答由您選擇：**Claude**（您自己的金鑰，`api.anthropic.com`）、**OpenRouter**（您自己的金鑰，`openrouter.ai`；免費模型由可能保留您發送內容的提供者運行，卡片上會說明）、**其他服務**（您輸入的任何 OpenAI 相容位址和金鑰）或 **在本機**（Ollama 位於 `127.0.0.1:11434`：沒有任何內容離開您的電腦）。每張卡片都說明資料去向和發送內容。
- **AI 在您想要之前保持隱藏。** 設定 → **顯示 AI 功能** 預設為關閉：在您開啟之前，應用程式中任何地方都不顯示關於 AI 的內容，所有 AI 設定均為關閉，且從不向 AI 發送任何內容。
- **在未添加喇叭時保持低音安全（選填，關閉）：** 設定 → 揚聲器。當開啟且未使用喇叭時，預覽和檔案會切除 40 Hz 以下的最低低音（**建立檔案** 下方有一行說明）；您本身的低頻切除設定不會改變。在喇叭能播放的頻率以下，最低低音不會發出聲音，只會使低音單元移動和發熱。
- **備份（選填，關閉）：** 將此應用程式的設定複製到您選擇的位置：資料夾（OneDrive、Google Drive 和 Dropbox 資料夾也可用）、USB 隨身碟，或 WebDAV / Nextcloud（您輸入的位址）。您的金鑰僅在您使用密碼鎖定時才會包含在備份中（AES-256-GCM）。
- **設定 → 日誌：** 應用程式僅在此電腦上保留其自身錯誤的簡短列表（`Settings\logs\errors.txt`，最多 512 KB）；不發送任何內容。**匯出我的日誌** 會儲存一份副本，包含您的使用者名稱、此電腦的名稱、您的主資料夾，並移除電子郵件和網路位址及金鑰，並在儲存前顯示。
- **更新：** *檢查更新*（設定 → 更新；Android：下拉）。*應用程式開啟時檢查更新* 是選填的。*當我按下檢查更新時立即安裝*（設定 → 更新，關閉）會安裝由您啟動的檢查所找到的版本。
- **您的外觀：** 淺色、深色和 AMOLED 主題、文字大小、動態效果、托盤選項和 *隨 Windows 啟動*（Linux：*登入時啟動*），全部預設為關閉。在 Linux 上，托盤圖示需要 AppIndicator 支援（在 GNOME 上，需要擴充功能）。

**一切皆為關閉狀態。** 首次開啟時，「設定」中的所有開關均為關閉，且除非您按下某個項目，否則應用程式不會連線至網路。在您自行選擇之前，主題會遵循裝置的淺色／深色設定。
揚聲器限制（*將「隨機化」與「微調」保持在正在使用的揚聲器安全範圍內*）、*未新增揚聲器時保持低音安全*，以及每個揚聲器的鎖定功能，初始狀態也均為關閉。

## 下載並執行

### Windows 10 / 11 (64-bit)
1. 從 [最新發布版本](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest) 下載 **`aGoldenNoise.exe`**。
2. 執行它。無需安裝。
3. 該檔案未進行程式碼簽章（這每年都需要費用），因此 Windows 可能會顯示 *"Windows 已保護你的電腦"*：請點擊 **更多資訊 → 仍要執行**。若要確認該檔案確實是由此程式碼建置而成，請參閱 [自行檢查](#checking-it-yourself)。

### Linux (64-bit)
1. 從[最新發布版本](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest)下載 **`aGoldenNoise.AppImage`**。
2. 使其可執行：右鍵 → 屬性 → *允許將檔案執行為程式*，或執行 `chmod +x aGoldenNoise.AppImage`。
3. 開啟它。無需安裝，也無需管理員權限。如果無法開啟，請從終端機啟動以查看原因；某些系統需要 FUSE 2 才能使用 AppImages（Ubuntu 24.04 或更新版本：`sudo apt install libfuse2t64`）。

### Android 8 或更新版本
1. 在您的手機上，從[最新發布版本](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest)下載 **`aGoldenNoise.apk`**。
2. 開啟該檔案，並在 Android 詢問時允許您的瀏覽器安裝應用程式。
3. 進行安裝。更新僅來自此儲存庫。

或者，您可以從 [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) 安裝，該工具會安裝並更新所有 aGolden 應用程式。

.exe 和 AppImage 可從您放置它們的任何資料夾執行，且您可以隨時移動它們：應用程式所保留的內容位於其自身的資料夾中（請參閱[它存放資料的位置](#where-it-keeps-things)），絕不會與其並列存放。

## 資料存放位置

- **Windows:** 應用程式儲存的所有內容都位於您 Windows 帳戶中的一個資料夾內：`C:\Users\<you>\aGolden\aGoldenNoise`：
  `Settings`（包含其設定、歷史記錄、最愛、您的喇叭、若您新增的任何 AI 金鑰、Save to USB 寫入的 USB 金鑰（`usb.json`）、其錯誤清單（`logs`）以及儲存在此電腦上的備份副本），以及若應用程式需要輔助程式，則為 `bin`（每次啟動前都會比對其
  SHA-256；不會從暫存資料夾執行任何內容）。只有您的帳戶可以開啟它，因此在共用電腦上，每個帳戶都有自己獨立的資料夾。
- **Linux:** 相同，位於 `~/aGolden/aGoldenNoise`。
- **Android:** 設定和金鑰保留在應用程式內部；噪音檔案會儲存到您選擇的位置。
- **.exe（或 AppImage）可以放在任何資料夾**，您可以隨時移動它：沒有任何內容依賴其位置。它不會自行移動。
- **來自較早版本：** 其設定會從 `%APPDATA%\aGoldenNoise`（Linux 為 `~/.config/aGoldenNoise`）一次性移動至此；
  只有在副本檢查通過後，才會移除舊資料夾。較早版本使用且仍包含檔案的檔案資料夾會繼續使用（沒有任何內容會自行移動）。
- **金鑰（您的 AI 金鑰）以加密方式儲存：** 在 Windows 上使用 Windows 針對您帳戶的保護機制（DPAPI），在 Linux 上儲存在
  系統金鑰環中（若無金鑰環：僅在應用程式運行期間有效，因此下次需重新輸入），在 Android 上儲存在 Android Keystore 中。
  較早版本以純文字儲存的金鑰，會在首次讀取時被加密。
- **噪音檔案** 會儲存到您選擇的位置（建議使用您的 Music 資料夾）。

## 它會存取您電腦上的哪些項目

### Windows
| | |
|---|---|
| **Reads** | 不會讀取自身設定以外的任何內容。 |
| **Notes from aGoldenHub** | 在應用程式運行期間，它大約每秒檢查兩次自身 `Settings` 資料夾中的兩個小型備註檔案：`quit.txt`，由 [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) 在更新、解除安裝或關閉應用程式之前留下，或當您選擇此應用程式的 **Force close** 時，由第二份此應用程式副本留下（已開啟的副本將以正常方式結束），以及 `raise.txt`，由 aGoldenHub 在您於該處點擊已開啟的應用程式時留下（應用程式將置前）。應用程式會刪除該備註且不從中讀取任何內容；啟動時也會刪除殘留的備註。不會有任何資料上傳至網路。 |
| **寫入** | 您儲存噪音檔案的位置（Windows 建議使用您的音樂資料夾），以及 `C:\Users\<you>\aGolden\aGoldenNoise\Settings`（設定、歷史記錄、最愛、您的喇叭、如果您添加的 Claude 金鑰，已加密）。 |
| **開始功能表項目** | 應用程式第一次顯示通知時，Windows 會為它建立一個開始功能表項目。應用程式每次啟動時都會檢查該項目（以及釘選到工作列的副本）是否開啟您保留的 `.exe`，這樣更新後圖示和該項目仍然有效。開始功能表中的其他內容不會被更動。 |
| **Changes to Windows** | 僅當您開啟 *Start with Windows* 時：使用者啟動清單中的一個項目（工作管理員 → 啟動應用程式），關閉時會移除。 |
| **Administrator rights** | 永遠不會要求管理員權限。 |

### Linux
| | |
|---|---|
| **Reads** | 不會讀取自身設定以外的任何內容。 |
| **Writes** | `~/aGolden/aGoldenNoise/Settings`（設定、歷史記錄、收藏、您的揚聲器、若您添加的 Claude 金鑰，均為加密狀態），以及您儲存噪音檔案的位置（建議使用您的 Music 資料夾）。在您選擇的更新安裝期間：新的 `.AppImage` 會下載至目前執行檔案的旁邊，並覆蓋重命名。 |
| **Changes to your system** | 僅當您開啟 *Start when I sign in* 時：會在 `~/.config/autostart` 中建立一個檔案，關閉時會移除。 |
| **Administrator rights** | 絕不要求管理員權限。 |

### Android
| | |
|---|---|
| **Reads** | 不讀取自身設定以外的任何內容。 |
| **寫入** | 您儲存噪聲檔案的位置，以及其自身的私有儲存空間。僅在開啟備份時：其設定的副本保存在您選擇的資料夾中。 |
| **Permissions** | 網路（用於更新檢查和揚聲器查詢）；安裝其自身的更新（Android 會詢問）。 |

## 它透過網路傳送什麼

**本身：** 什麼都不傳送。它只在你按下 *Check for updates*（Windows 和 Linux）或下拉（Android）時檢查更新，或者如果你開啟了 *應用程式開啟時檢查更新*，則每次開啟時都會檢查。它絕不自動安裝：你需要按下 Update，除非你開啟了 *Install right away when I press Check for updates*（這樣你啟動的檢查就會安裝它找到的內容）。

- **在 Windows 上，** 內建拼字檢查器是關閉的，因此應用程式開啟時不會下載任何拼字字典。

其他一切僅在你使用該功能時發生：

- **更新檢查：** `github.com`：此儲存庫的「最新發布」地址指向的位置（即最新版本），以及你更新時檔案的純下載連結。GitHub 不會將這兩者計入其每小時限制；如果它 ever 顯示「太多」，應用程式會告訴你何時可以重試。
- **查詢規格（可選）：** 你輸入的喇叭品牌 / 型號會傳送至 `api.anthropic.com`（使用 Claude 的網路搜尋）以及你自己的 Claude API 金鑰。
- **✨ AI，當你使用它時：** ✨ 按鈕所說會傳送的内容會傳送至你選擇的 AI：`api.anthropic.com`（Claude）、`openrouter.ai`（OpenRouter）、你輸入的地址（其他服務），或不出離此電腦（在本機 PC 上，`127.0.0.1:11434`）。**Test** 和 **Refresh** 會向該服務請求其模型清單。
- **備份到 WebDAV / Nextcloud（僅在你添加該位置時）：** 設定副本會傳送至你輸入的地址，並附上你提供的使用者名稱和應用程式密碼。

- **aGoldenHub 卡片和列**（設定 → aGoldenHub）：卡片顯示其他公開的 aGolden 應用程式之一，並帶有連結至
  [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public)；**Show the aGoldenHub bar at the bottom of the app**（初始為關閉）會添加一個可瀏覽它們的列。兩者都是
  純連結：在你點擊其中一個之前，不會載入或傳送任何內容。

這是程式碼中所有地址的完整清單，包括你自己輸入的那些。沒有帳戶、沒有廣告、沒有分析功能，也沒有記錄伺服器。如果你添加了一個 AI 金鑰，它會保留在你的裝置上，並只傳送至其所属的服務（Claude 的回答在你自己的 Claude Console 帳戶上花費幾分錢）。

## 彈出視窗與命令視窗

每個問題與訊息都是應用程式自身的彈出視窗，並擁有其獨特的外觀。命令視窗僅在兩種情況下顯示，且應用程式內的彈出視窗會先說明此事及其功能：當更新正在安裝時（**Update to v…**、**Force update**，或 **Install right away when I press Check for updates**：Windows 自身的命令提示字元會等待應用程式關閉，將新版本置換舊的 .exe，重新開啟應用程式並自行關閉），以及在危險區域中的 **Reset the app** / **Uninstall**（在應用程式關閉後完成任務）。

**Force close**（當已開啟一份副本時再開啟第二份副本時提供）：如果已開啟的副本以管理員身份運行且 Windows 拒絕關閉它，彈出視窗會說明此情況並先行詢問。只有在按下 **Yes** 後，應用程式才會啟動一次 Windows PowerShell（無視窗），向 Windows 請求管理員權限（Windows 會顯示其自身的詢問）並關閉該副本；不會執行任何其他操作。**No** 則保持一切現狀。

**Quit …?** 問題（在 **Ask before quitting** 開啟時顯示）有一個 **Don't ask again** 方框：勾選它並按下 **Quit** 會關閉 **Ask before quitting**，而 設定 會將其重新開啟。其他彈出視窗沒有此類方框；危險區域以及任何移動或刪除檔案的操作都會每次詢問。

## 自行驗證

- **程式碼：** 應用程式執行的所有內容皆位於此儲存庫中（Windows 和 Linux 使用 `desktop/` 和 `web/`，Android 使用 `android/`）。
- **由 GitHub 建置：** 每個版本皆由 GitHub Actions 根據此程式碼（[`​.github/workflows/build.yml`](.github/workflows/build.yml)）在 GitHub 自己的機器上建置；沒有任何檔案是手動上傳的。每個版本都會標註 commit 並連結到確切的建置。
- **簽署的證明：** GitHub 會簽署一份記錄，說明哪個建置產生了每個檔案。使用 [GitHub CLI](https://cli.github.com)：

  ```
  gh attestation verify aGoldenNoise.exe -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.apk -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.AppImage -R SirGoldenTaco/agoldennoise-public
  ```

- **SHA-256 與 VirusTotal：** 每個版本都會列出每個檔案的 SHA-256，並連結其 VirusTotal 掃描結果（約 70 個防毒引擎）。
- **無日誌伺服器：** 此應用程式沒有用於傳送日誌或報告的地址。
- **Android 簽章金鑰** 僅屬於 aGolden 公開版本；其憑證未命名任何個人（`CN=aGolden public edition`）。
- **自行建置：** fork 此儲存庫並執行 *Build apps* 工作流程，或在您的電腦上執行：

  Windows（Node.js 22）：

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

> ⚠️ **重置** 應用程式和 **Uninstall** 無法復原：它們會刪除您的歷史記錄、最愛、已儲存的講者、您的 Claude 金鑰及其設定。**您儲存的檔案會保留**，除非您勾選下方的方框。

**從應用程式：** 設定 → **Danger zone**（深紅色，摺疊狀態直到您開啟它）。按下一個按鈕 3 次，然後應用程式
會再次詢問並顯示精確地說明哪些會被移除以及哪些會保留；除非您說「是」，否則不會發生任何事情。

- **重置** 應用程式會清空其 `Settings` 資料夾並再次開啟它。
- **Uninstall** 會移除其 `Settings` 和 `bin`、其捷徑以及隨 Windows 啟動（Linux：登入時），然後告訴您
  .exe 的位置（只有當它位於應用程式資料夾內時才會被刪除；否則請自行刪除）。
  **您建立的噪音檔案會保留**，除非您勾選 **Also delete my saved files (N files, X MB)**（初始未勾選）。您
  自行選擇的資料夾永遠會保留。應用程式的資料夾只有在其中沒有剩餘內容時才會被移除。

**手動操作：**

**Windows：** 關閉它（也從系統匣關閉）並刪除您放置的 `aGoldenNoise.exe`，然後刪除 `C:\Users\<you>\aGolden\aGoldenNoise`
（其 `Files` 資料夾包含您儲存的內容：如果您想保留它，請保留）。如果您啟用了 *Start with Windows*，請先將其關閉。

**Linux：** 關閉它（也從系統匣關閉）並刪除 `aGoldenNoise.AppImage`，然後刪除 `~/aGolden/aGoldenNoise`。如果您啟用了 *Start when I sign in*，
請先將其關閉（或刪除 `~/.config/autostart` 中的其檔案）。儲存在您的系統金鑰環中的金鑰會一直保留在那裡，直到您使用
您的桌面環境的金鑰環應用程式將其移除。

**Android：** 設定 → Danger zone → **Uninstall**（帶有相同的方框：當勾選時，您在
`Documents/aGoldenApps/aGoldenNoise` 中儲存的檔案會立即被刪除，即使您隨後取消 Android 自己的解除安裝），或像任何應用程式一樣解除安裝它
（長按其圖示 → Uninstall）：其設定和金鑰會隨之移除；您在
`Documents/aGoldenApps/aGoldenNoise` 中儲存的檔案會保留。

## 備註

- Windows 10 / 11 (64-bit)、Linux (64-bit) 以及 Android 8 或更新版本。
- 長 WAV 檔案體積非常大（每小時數百 MB）；MP3 則小得多。
- MP3 編碼使用 lamejs (LGPL，請參閱 `web/lamejs-LICENSE.txt`)。
- 這是一個業餘專案，按原樣提供，不附帶任何保證。
- 發現錯誤？[開啟一個 issue](../../issues/new/choose)（請勿在內包含個人資訊）。遇到安全問題？請參閱 [SECURITY.md](.github/SECURITY.md)。在應用程式中：**設定 → 提出建議或回報錯誤**（會開啟此頁面；應用程式本身不傳送任何內容）。

## 變更內容

請參閱 [CHANGELOG.md](CHANGELOG.md)。每個版本也會列出自上一個版本以來變更的檔案，並附上逐行比較的連結。

## 授權

[MIT](LICENSE).

## 關於

製作一個長長的棕色、粉紅或白色噪音檔案，可在 Windows、Linux 和 Android 上無縫隙、無雜音地循環播放。無需帳號，無追蹤。
