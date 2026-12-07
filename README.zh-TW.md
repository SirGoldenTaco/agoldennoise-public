<!-- source-sha256: 8e72b625225a69d7c84dff6c1a2e6ad39999486294487f0c194f7aab0e85243c -->
> 本頁面為機器翻譯，可能有錯誤。以英文頁面為準：[README.md](README.md)

# aGoldenNoise

在 Windows、Linux 和 Android 上製作一個無間隙或喀噠聲的長噪音檔案（棕色、粉紅色、白色等等），將其放在 USB 隨機碟上，讓您的揚聲器反覆播放。

免費且開源。下載內容由 GitHub 根據此儲存庫中的程式碼建立，您可以自行驗證 (請參閱 [自行驗證](#checking-it-yourself))。

> [!WARNING]
> **使用不當可能會損壞您的揚聲器。** 數小時的噪音，尤其是帶有深沉低音的棕色噪音、大音量或低頻切除設定低於您的揚聲器可以播放的頻率，會對低音揚聲器和放大器造成很大的壓力。它們可能會過熱、發出爆裂聲或永久損壞。為了安全起見：在 **我的揚聲器** 下新增您的揚聲器，並開啟 *保持隨機化和調整在揚聲器安全範圍內*（一開始關閉），或者，如果沒有新增揚聲器，請開啟 *在沒有新增揚聲器時保持低音安全*（設定 → 揚聲器，一開始關閉），從低音量開始，如果聽到爆裂聲、震動或失真，請停止（讓它們冷卻後再播放）。長時間播放的揚聲器應放置在開放、通風良好的位置。您對您選擇的音量和設定負責。

## Languages

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 種語言：英語、法語、西班牙語、德語、葡萄牙語 (巴西)、義大利語、荷蘭語、波蘭語、俄語、
烏克蘭語、土耳其語、日語、韓語、簡體中文和繁體中文。除了英語之外，所有語言都是使用本地 AI 模型翻譯，然後
進行檢查：可能會有幾行文字仍然是英文，或讀起來略顯生硬。歡迎提供更正（開啟 issue）。

應用程式會以您裝置的語言開啟（如果有的話），否則則以英文開啟。**Settings → Language** 可以隨時更改語言：這是一個可以摺疊的選單，帶有搜尋框，每種語言都以其自身名稱書寫。所有文字都包含在應用程式本身中 (`web/lang/`)：沒有任何內容是在網路上翻譯或下載的。

## 特別感謝

- **Leyley** ([@blankedblaze-a11y](https://github.com/blankedblaze-a11y)): 人工智慧，測試與想法
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): 人工智慧，測試與想法
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): 人工智慧，測試與想法
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): 人工智慧，測試與想法

## 預覽

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-make-dark.png"><img src="docs/screenshots/noise-make-dark.png" width="420" alt="產生聲音"></a><br><b>產生聲音</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-make-light.png"><img src="docs/screenshots/noise-make-light.png" width="420" alt="淺色主題"></a><br><b>淺色主題</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-settings-dark.png"><img src="docs/screenshots/noise-settings-dark.png" width="420" alt="設定"></a><br><b>設定</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-phone-amoled.png"><img src="docs/screenshots/noise-phone-amoled.png" width="220" alt="在 Android (AMOLED) 上"></a><br><b>在 Android (AMOLED) 上</b></td></tr>
</table>

<sub>這些螢幕截圖是使用此程式碼製作的應用程式介面 (名稱旁邊的小 *Web* / *Android* 標籤是它們截圖時所處的預覽模式)。</sub>

## 首次啟動

第一次開啟 (L1) (以及更新後的一次)，一個簡短的 **Start setup** 會逐一瀏覽每個設定，一次一個畫面。除非您更改設定，否則不會有任何變更；**Skip the start setup** (L2) 會保持所有設定不變，而 Settings → Start setup → **Run the start setup again** (L3) 會再次顯示它。**Ask before quitting** (L4) (Settings, off) 會讓關閉視窗和退出應用程式先詢問確認。

## 功能

- **Seven sounds:** Deep, Brown, Pink, Grey, White, Blue and Violet，具有 *Colour* 滑桿（每八度分貝）。
- **Texture and shape:** Smooth, Flat, Velvet 或 Crackle，具有 *Density*；濾波器陡峭度和特性。
- **🎲 Randomize, 〰 Nudge, Reset:** 以及鎖定任何設定（右鍵點擊 / 長按），以便 Randomize 忽略它；**▶ Listen** 以預覽。
- **Sound codes:** 每種聲音都有一個類似 `AGN1-…` 的代碼：複製它以保存或分享，貼上一個以恢復其設定。自訂聲音的檔案名稱取決於其代碼。
- **History:** 具有 ★ 收藏夾。
- **Any length, seamless:** 1、8、10、12 或 24 小時，或您自訂的長度，格式為 MP3、高品質 MP3 或 WAV。
- **My speakers (optional):** 手動新增您的揚聲器，或查找其規格（使用您自己的 Claude API key）；*Make it safe* 讓 Randomize 和 Nudge 停留在揚聲器安全的範圍內。
- **AI stays out of sight until you want it.** Settings → **Show AI features** 預設關閉：直到您開啟它，應用程式中任何地方都不會顯示 AI 相關內容，每個 AI 設定都關閉，且任何內容都不會發送到 AI。
- **Keep the bass safe when no speakers are added (optional, off):** Settings → Speakers。啟用時且未選取任何揚聲器，預覽和檔案會切除低於 40 Hz 的最深低音（在 **Create the file** 下方有一行說明）；您的 Low cut 設定本身不會更改。低於揚聲器可播放的頻率，最深低音不會發出聲音，而只是移動和加熱低音揚聲器。
- **Updates:** *Check for updates* (Settings → Updates; Android: 向下拖動)。*Check for updates when the app opens* 是可選的。*Install right away when I press Check for updates* (Settings → Updates, off) 會安裝您開始檢查找到的版本。
- **Your look:** Light, Dark 和 AMOLED 主題、文字大小、托盤選項以及 *Start with Windows* (Linux: *Start when I sign in*)，全部預設關閉。在 Linux 上，托盤圖示需要 AppIndicator 支援（在 GNOME 上，需要一個擴展）。

**Everything starts off.** 您第一次開啟 Settings 中的每個開關都處於關閉狀態，應用程式在您按下任何按鈕之前不會上線。主題會遵循您裝置的淺色/深色設定，直到您選擇一個為止。
揚聲器限制（*Keep Randomize and Nudge inside what's safe for the speakers in use*）、*Keep the bass safe when no speakers are added* 以及每個揚聲器的鎖定，也都預設關閉。

## 下載並執行

### Windows 10 / 11 (64 位)
1. 從 [最新版本](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest) 下載 **`aGoldenNoise.exe`**。
2. 執行它。無需安裝。
3. 檔案未經過程式碼簽署（每年都需要花錢），因此 Windows 可能會顯示 *"Windows 保護了您的電腦"*：點擊 **更多資訊 → 仍然執行**。為了確認檔案確實是由此程式碼建構而成，請參閱 [自行驗證](#checking-it-yourself)。

### Linux (64-bit)
1. 從 [最新版本](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest) 下載 **`aGoldenNoise.AppImage`**。
2. 讓它可執行：右鍵點擊 → 屬性 → 勾選 *允許將檔案作為程式執行*，或 `chmod +x aGoldenNoise.AppImage`。
3. 打開它。無需安裝，不需要管理員權限。如果無法打開，請從終端機啟動以查看原因；某些系統需要 FUSE 2 才能運行 AppImages（Ubuntu 24.04 或更新版本：`sudo apt install libfuse2t64`）。

### Android 8 或更新版本
1. 從您的手機上的 [最新版本](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest) 下載 **`aGoldenNoise.apk`**。
2. 打開它，並允許您的瀏覽器在 Android 詢問時安裝應用程式。
3. 安裝。更新僅來自此倉庫。

或者從 [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) 安裝，它會安裝和更新每個 aGolden 應用程式。

.exe 和 AppImage 可以在您放置它們的任何資料夾中執行，您可以隨時移動它們：應用程式保存的內容在其自己的資料夾中 (請參閱 [它儲存位置](#where-it-keeps-things))，永遠不會與其並排。

## 儲存位置

- **Windows:** 應用程式儲存的所有內容都在您 Windows 帳戶中的一個資料夾中，`C:\Users\<you>\aGolden\aGoldenNoise`：
  `Settings`（其設定、歷史記錄、最愛、您的揚聲器、如果您新增一個，您的 Claude 金鑰），以及，如果應用程式需要輔助程式，`bin`（在每次啟動前都會檢查其 SHA-256；沒有任何程式從臨時資料夾執行）。只有您的帳戶可以開啟它，因此共享電腦上的每個帳戶都有自己的資料夾。
- **Linux:** 與 Windows 相同，位於 `~/aGolden/aGoldenNoise`。
- **Android:** 設定和金鑰保留在應用程式內部；噪音檔案會儲存到您儲存的位置。
- **.exe（或 AppImage）可以放在任何資料夾中**，您可以隨時移動它：沒有任何東西依賴於它的位置。它永遠不會
  自行移動。
- **從舊版本升級：** 它的設定會從 `%APPDATA%\aGoldenNoise`（Linux `~/.config/aGoldenNoise`）移至此處一次；
  只有在確認複製後才會移除舊資料夾。舊版本使用的仍然包含檔案的檔案資料夾會繼續使用（沒有任何東西自行移動）。
- **金鑰（您的 Claude API 金鑰）會加密儲存：** 在 Windows 上使用 Windows 對您帳戶的保護（DPAPI），在 Linux 上使用
  系統金鑰環（沒有金鑰環：僅在應用程式執行時，因此您下次需要再次輸入它），在 Android 上使用 Android 金鑰庫。
  舊版本以明文儲存的金鑰會在第一次讀取時加密。
- **噪音檔案** 會儲存到您儲存的位置（它建議您的音樂資料夾）。

## 它在您的電腦上觸及的部分

### Windows
| | |
|---|---|
| **讀取** | 不讀取其自身設定以外的任何內容。 |
| **來自 aGoldenHub 的說明** | 在應用程式執行期間，它大約每兩秒鐘會在其自身的 `Settings` 資料夾中尋找兩個小筆記檔案：`quit.txt`，由 [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) 在更新、解除安裝或關閉應用程式之前留下，或當您選擇其 **強制關閉** 時，由該應用程式的第二個副本留下（開啟的副本然後以正常方式退出），以及 `raise.txt`，由 aGoldenHub 在應用程式已經開啟時，您點擊該應用程式時留下（它會移到前景）。該應用程式會刪除筆記並不從中讀取任何內容；它在啟動時也會刪除剩餘的筆記。沒有任何資料會傳送到線上。 |
| **寫入** | 您儲存噪音的檔案（Windows 建議您的音樂資料夾），以及 `C:\Users\<you>\aGolden\aGoldenNoise\Settings`（設定、歷史記錄、收藏夾、您的揚聲器、如果您新增一個，您的 Claude 金鑰，已加密）。 |
| **對 Windows 的變更** | 僅當您開啟 *開機時啟動* 時：您的使用者啟動清單中的一項（工作管理員 → 開機應用程式），在您關閉它時移除。 |
| **管理員權限** | 從未要求。 |

### Linux
| | |
|---|---|
| **讀取** | 僅讀取其自身設定。 |
| **寫入** | `~/aGolden/aGoldenNoise/Settings` (設定、歷史記錄、最愛、您的揚聲器、如果您新增的話您的 Claude 金鑰，加密)，以及您儲存它的雜訊檔案（建議您的音樂資料夾）。在您選擇的更新期間：新的 `.AppImage` 會下載到您執行的檔案旁邊並覆蓋它。 |
| **對您系統的變更** | 只有當您開啟 *登入時啟動* 時：`~/.config/autostart` 中的一個檔案，關閉時會移除。 |
| **管理員權限** | 從未要求。 |

### Android
| | |
|---|---|
| **讀取** | 僅讀取其自身設定。 |
| **寫入** | 您儲存的噪音檔案，以及其私有儲存空間。 |
| **權限** | 網路 (更新檢查和語者查詢); 安裝其自身更新 (Android 會詢問)。 |

## 它透過網路傳送的內容

**本身而言：** 什麼都不傳送。它僅在您按下 *檢查更新*（Windows 和 Linux）或向下滑動（Android），或在您開啟應用程式時且開啟 *在應用程式開啟時檢查更新* 時才會檢查更新。它永遠不會自行安裝：您按下更新，除非您開啟 *在按下檢查更新時立即安裝*（然後您啟動的檢查會安裝找到的內容）。

- **在 Windows 上，**內建拼字檢查器已關閉，因此應用程式開啟時不會下載任何拼字字典。

所有其他操作僅在您使用該功能時發生：

- **更新檢查：** `github.com`：此倉庫的「最新發布」位址指向的位置（即最新版本），以及您更新時檔案的直接下載連結。GitHub 不會將這兩者計入其每小時限制；如果它曾經顯示「過多」，應用程式會告訴您再次嘗試的時間。
- **查找規格（可選）：** 您輸入的揚聲器品牌/型號到 `api.anthropic.com`（使用 Claude 的網路搜尋）以及您自己的 Claude API 金鑰。

- **aGoldenHub 卡片和欄**（設定 → aGoldenHub）：卡片顯示其他公開的 aGolden 應用程式之一，並連結到 [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public)；**在應用程式底部顯示 aGoldenHub 欄**（預設關閉）會新增一個瀏覽它們的欄。兩者都是純連結：直到您點擊其中一個連結，才不會載入或傳送任何內容。

這是程式碼中所有位址的完整列表。沒有帳戶、沒有廣告、沒有分析，也沒有日誌伺服器。如果您新增一個 Claude API 金鑰，它將保留在您的裝置上，並且僅傳送到 `api.anthropic.com`（每個答案在您自己的 Claude Console 帳戶中花費幾美分）。

## 彈出視窗和命令視窗

每個問題和訊息都是應用程式自己的彈出視窗，具有獨特的外觀。 命令視窗僅在兩種情況下顯示，且應用程式內彈出視窗會先告知其作用：在更新安裝時（**更新至 v…**、**強制更新** 或 **按下「檢查更新」時立即安裝**：Windows 自己的命令提示字元會等待應用程式關閉，將新版本置換舊 .exe，重新開啟應用程式並自行關閉），以及在「危險區域」中執行 **重置應用程式** / **解除安裝**（在應用程式關閉後完成任務）。

**強制關閉**（當您開啟第二個副本時，而第一個副本已開啟時提供）：如果開啟的副本以系統管理員身分執行，且 Windows 拒絕關閉它，則會出現彈出視窗告知您並先詢問。 只有在按下 **是** 後，應用程式才會一次性啟動 Windows PowerShell，且不顯示視窗，以向 Windows 請求系統管理員權限（Windows 會顯示自己的問題）並關閉該副本；不會執行其他任何操作。 **否** 會保持所有設定不變。

**確認退出…?** 提示（當 **退出前詢問** 已開啟時）有一個 **不再詢問** 核取方塊：勾選它並按下 **退出** 會關閉 **退出前詢問**，而「設定」則會將其重新開啟。 沒有其他彈出視窗具有此核取方塊；「危險區域」以及任何移動或刪除檔案的操作都會每次詢問。

## 檢查程式碼

- **程式碼：** 應用程式執行的所有內容都位於此儲存庫中（Windows 和 Linux 的 `desktop/` 和 `web/`，Android 的 `android/`）。
- **由 GitHub 建置：** 每個版本都是由 GitHub Actions 從此程式碼建置而成 ([`.github/workflows/build.yml`](.github/workflows/build.yml))，在 GitHub 自己的機器上；沒有任何手動上傳。每個版本都會命名提交並連結到確切的建置。
- **簽署證明：** GitHub 會簽署記錄，說明哪個建置產生了每個檔案。使用 [GitHub CLI](https://cli.github.com)：

  ```
  gh attestation verify aGoldenNoise.exe -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.apk -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.AppImage -R SirGoldenTaco/agoldennoise-public
  ```

- **SHA-256 和 VirusTotal：** 每次發布都會列出每個文件的 SHA-256 並連結到其 VirusTotal 掃描（約 70 個防毒引擎）。
- **沒有日誌伺服器：** 此應用程式沒有傳送日誌或報告的地址。
- **Android 簽名金鑰** 僅屬於 aGolden 公開版本；其憑證名稱沒有指定任何人 (`CN=aGolden public edition`)。
- **自行構建：** 分支儲存庫並執行 *Build apps* 工作流程，或在您的電腦上：

  Windows (Node.js 22)：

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

Android (JDK 17、Android SDK、Gradle 8.9)：

  ```
  cd android
  gradle :app:assembleRelease
  ```

## Removing it

> ⚠️ **重置應用程式** 和 **解除安裝** 無法撤銷：它們會刪除您的歷史記錄、收藏、已儲存的揚聲器、您的 Claude 金鑰及其設定。**您儲存的檔案會保留**，除非您勾選下方方塊。

**從應用程式內：** 設定 → **危險區域**（深紅色，摺疊直到您展開它）。按下按鈕 3 次，然後應用程式會再次詢問並顯示哪些內容會被刪除以及哪些內容會保留；除非您說“是”，否則不會發生任何情況。

- **重置應用程式** 會清空其 `Settings` 資料夾並重新開啟它。
- **解除安裝** 會移除其 `Settings` 和 `bin`、其捷徑以及與 Windows 一起啟動（Linux：登入時），然後會告訴您
  .exe 檔案的位置（它也只會在位於應用程式資料夾內時才被刪除；否則請自行刪除）。
  **您建立的雜訊檔案會保留**，除非您勾選 **同時刪除我儲存的檔案 (N 個檔案，X MB)**（預設未勾選）。您自行挑選的資料夾永遠會保留。應用程式的資料夾只有在其中沒有任何內容時才會被刪除。

**手動移除：**

**Windows：** 關閉它（包括從系統匣），然後刪除您放置的 `aGoldenNoise.exe`，然後刪除 `C:\Users\<you>\aGolden\aGoldenNoise`
（其 `Files` 資料夾包含您儲存的內容：如果您想要保留，請保留它）。如果您已開啟 *開機時自動啟動*，請先關閉它。

**Linux：** 關閉它（包括從系統匣），然後刪除 `aGoldenNoise.AppImage`，然後刪除 `~/aGolden/aGoldenNoise`。如果您已開啟 *登入時自動啟動*，
請先關閉它（或刪除其在 `~/.config/autostart` 中的檔案）。儲存在您系統金鑰圈中的金鑰會保留在那裡，直到您使用桌面金鑰圈應用程式移除它。

**Android：** 設定 → 危險區域 → **解除安裝**（具有相同的方塊：勾選時，您在
`Documents/aGoldenApps/aGoldenNoise` 中的儲存檔案會立即刪除，即使您之後取消 Android 自己的解除安裝），或像解除安裝任何應用程式一樣解除安裝它（長按其圖示 → 解除安裝）：其設定和金鑰會隨之消失；您儲存在
`Documents/aGoldenApps/aGoldenNoise` 中的檔案會保留。

## 備註

- Windows 10 / 11（64 位元）、Linux（64 位元）和 Android 8 或更新版本。
- 長 WAV 檔案非常大（每小時數百 MB）；MP3 則小得多。
- MP3 編碼使用 lamejs（LGPL，請參閱 `web/lamejs-LICENSE.txt`）。
- 一個愛好專案，按原樣提供，不提供任何保固。
- 發現錯誤？[開啟一個 issue](../../issues/new/choose)（請勿包含個人詳細資訊）。安全問題？請參閱 [SECURITY.md](.github/SECURITY.md)。

## 變更內容

請參閱 [CHANGELOG.md](CHANGELOG.md)。每次發布也會列出自前一次發布以來變更的文件，並提供逐行比較的連結。

## Licence

[MIT](LICENSE)。

## About

在 Windows、Linux 和 Android 上建立一個無間隙或喀噠聲的長迴圈棕色、粉紅色或白色噪音檔案。無需帳戶，無需追蹤。
