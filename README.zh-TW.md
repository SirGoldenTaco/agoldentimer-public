<!-- source-sha256: 79ae1c043eba983b9857cd87f9ee4b29e338df66091367e6360342478c11bf40 -->
> 本頁面為機器翻譯，可能有錯誤。以英文頁面為準：[README.md](README.md)

# aGoldenTimer

計時器、鬧鐘、隨機計時器、擲硬幣和骰子，適用於 Windows、Linux 和 Android。所有資料都保留在您的裝置上。

免費且開源。下載內容由 GitHub 根據此儲存庫中的程式碼建立，您可以自行驗證 (請參閱 [自行驗證](#checking-it-yourself))。

## Languages

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 種語言：English、Français、Español、Deutsch、Português (Brasil)、Italiano、Nederlands、Polski、Русский、
Українська、Türkçe、日本語、한국어、简体中文 和 繁體中文。除英文外，其餘語言皆以本機 AI 模型翻譯後再經
檢查：少數幾行可能仍是英文，或讀起來略顯生硬。歡迎提出修正（開一個 issue）。

應用程式會以您的裝置語言開啟（如果有的話），否則則以英文開啟。**Settings → Language** 可以隨時更改語言：這是一個可摺疊的選單，帶有搜尋框，每種語言都以其名稱書寫。所有文字都位於應用程式本身 (`app/src/main/assets/lang/`)：沒有任何內容是在網路上翻譯或下載的。

## 特別感謝

- **Leyley** ([@blankedblaze-a11y](https://github.com/blankedblaze-a11y)): 人工智慧，測試與構想
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): 人工智慧，測試與構想
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): 人工智慧，測試與構想
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): 人工智慧，測試與構想

## 預覽

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-coin-dark.png"><img src="docs/screenshots/timer-coin-dark.png" width="420" alt="Coin, dice and random timer"></a><br><b>Coin, dice and random timer</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-timers-light.png"><img src="docs/screenshots/timer-timers-light.png" width="420" alt="Timers and log"></a><br><b>計時器與紀錄</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-settings-dark.png"><img src="docs/screenshots/timer-settings-dark.png" width="420" alt="Settings (every option)"></a><br><b>設定 (所有選項)</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-phone-amoled.png"><img src="docs/screenshots/timer-phone-amoled.png" width="220" alt="On Android (AMOLED)"></a><br><b>在 Android (AMOLED) 上</b></td></tr>
</table>

<sub>這些螢幕截圖是使用此程式碼製作的應用程式介面 (名稱旁邊的小 *Web* / *Android* 標籤是截圖時所處的預覽模式)。</sub>

## 首次啟動

第一次開啟 (L1) (以及更新後的一次)，一個簡短的 **Start setup** 會逐一瀏覽每個設定，一次一個畫面。除非您更改設定，否則不會有任何變更；**Skip the start setup** (L2) 會保持所有設定不變，而 Settings → Start setup → **Run the start setup again** (L3) 會再次顯示它。**Ask before quitting** (L4) (Settings，關閉) 會讓關閉視窗和退出應用程式先詢問確認。

## 功能

- **Coin flip and dice:** d3 to d20：猜正面或反面，*三戰兩勝*，內建投幣音效或自訂，統計資料以及最近 10 次投擲和滾動結果。
- **Random timer:** 在最短和最長時間之間隨機觸發 (快速範圍：5–20 秒，30 秒–3 分鐘，1–10 分鐘，10–30 分鐘)。可選：隱藏時間，自動重複，在擲硬幣或骰子獲勝時啟動。
- **Timers:** 可以同時使用多個計時器，預設值（休息、午餐、隨機、自訂），分類和備註；*儲存為預設值* 以供您使用。
- **Alarms:** 依時間和星期幾設定；即使應用程式關閉，也會響鈴。
- **Timer log:** 您計時的所有內容，按天分組，具有搜尋、分類、封存功能，*複製為 CSV* 以及 *按分類顯示時間* 圖表。
- **When time's up:** 閃爍螢幕，置頂彈出視窗，僅震動，自訂鬧鐘音效（依序或隨機播放），鬧鐘音量。
- **While a timer runs:** 保持螢幕開啟，托盤選項（Windows 和 Linux）；在應用程式關閉時重新開啟，浮動泡泡和主畫面小工具（僅限 Android：在 PC 上這些開關不會顯示）。
- **Keyboard:** **Space** 翻轉或滾動，**Enter** 啟動 / 停止計時器。
- **Updates:** *檢查更新* (Windows) 或下拉 (Android)。找到更新時：**立即安裝** 或 **稍後**；未點擊不會下載任何內容。*應用程式開啟時檢查更新* 和 *自動安裝更新* 是可選的（關閉）：兩者都開啟時，應用程式開啟時找到的更新會在未按下任何按鈕的情況下安裝。*按下檢查更新時立即安裝*（設定 → 更新，關閉）會安裝您啟動檢查找到的版本。
- **Start with Windows** (Linux: *Start when I sign in*, optional, off)：登入時隱藏開啟。
- **Your look:** 淺色、深色和 AMOLED 主題，文字大小。
- **The coin sound:** EricsSoundschmiede 在 [Freesound](https://freesound.org/people/EricsSoundschmiede/sounds/709261/) 上的 "Coin Flip"，CC0（公共領域）；請參閱 [SOUND-LICENSE.txt](SOUND-LICENSE.txt)。內建於應用程式中。

**Everything starts off.** 首次開啟應用程式時，設定中的每個開關都處於關閉狀態，並且在您按下任何按鈕之前，應用程式不會連線到網路。主題會遵循您的裝置的淺色/深色設定，直到您選擇一個為止。

## 下載並執行

### Windows 10 / 11 (64 位)
1. 從 [最新版本](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) 下載 **`aGoldenTimer.exe`**。
2. 執行它。無需安裝。
3. 檔案未經過程式碼簽署（每年都需要花錢），因此 Windows 可能會顯示 *"Windows 保護了您的電腦"*：點擊 **更多資訊 → 仍然執行**。若要確認檔案確實是由此程式碼建置而成，請參閱 [自行驗證](#checking-it-yourself)。

### Linux (64-bit)
1. 從 [最新版本](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) 下載 **`aGoldenTimer.AppImage`**。
2. 讓它可執行：右鍵點擊 → 屬性 → 勾選 *允許將檔案作為程式執行*，或 `chmod +x aGoldenTimer.AppImage`。
3. 打開它。無需安裝，不需要管理員權限。如果無法打開，請從終端機啟動以查看原因；某些系統需要 FUSE 2 才能執行 AppImages (Ubuntu 24.04 或更新版本：`sudo apt install libfuse2t64`)。

### Android 7 或更新版本
1. 從您的手機上的 [最新版本](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) 下載 **`aGoldenTimer.apk`**。
2. 打開它，並允許您的瀏覽器在 Android 詢問時安裝應用程式。
3. 安裝。更新僅來自此倉庫。

或者從 [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) 安裝，它會安裝和更新每個 aGolden 應用程式。

.exe 和 AppImage 可以在您放置它們的任何資料夾中執行，您可以隨時移動它們：應用程式保留的內容在其自己的資料夾中 (請參閱 [儲存位置](#where-it-keeps-things))，永遠不會在其旁邊。

## 檔案儲存位置

- **Windows:** 應用程式的所有資料都儲存在您 Windows 帳戶中的一個資料夾內，`C:\Users\<you>\aGolden\aGoldenTimer`：
  `Settings`（您的計時器、警報、日誌和設定）、`Files`（您儲存的檔案），以及（如果應用程式需要輔助程式），`bin`（每次啟動前都會檢查其 SHA-256；不會從臨時資料夾執行任何程式）。只有您的帳戶才能開啟它，因此共享電腦上的每個帳戶都有自己的資料夾。
- **Linux:** 與 Windows 相同，位於 `~/aGolden/aGoldenTimer`。
- **Android:** 計時器和設定會保留在應用程式內；您儲存的檔案會儲存在 `Documents/aGoldenApps/aGoldenTimer`。
- **.exe (或 AppImage) 可以放在任何資料夾中**，您可以隨時移動它：不取決於它的位置。它永遠不會
  自行移動。

### 從舊版本（1.3 或更早版本）的電腦過來

舊版本將其資料儲存在其他位置。首次開啟此版本時，它會從那裡複製您的計時器、日誌和
設定，並完全保留舊資料夾：

- **Windows:** `%APPDATA%\aGoldenTimer.exe`（在檔案總管的地址欄中輸入此內容）。
- **Linux:** `~/.local/share/aGoldenTimer`。

一旦新版本顯示您的計時器和日誌，舊資料夾就不再使用，可以刪除了。下載檔案
比以前大（應用程式現在與其他 aGolden 應用程式在同一個 shell 中執行）。

## 它在您的電腦上觸及的部分

### Windows
| | |
|---|---|
| **讀取** | 僅讀取其自身資料，以及您為鬧鐘選擇的音訊檔案。 |
| **來自 aGoldenHub 的注意事項** | 在應用程式執行期間，它大約每兩秒鐘會在其 `Settings` 資料夾中尋找兩個小筆記檔案：`quit.txt`，由 [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) 在更新、解除安裝或關閉應用程式之前留下，或當您選擇其 **強制關閉** 時，由該應用程式的第二個副本留下（開啟的副本然後以正常方式退出），以及 `raise.txt`，由 aGoldenHub 在應用程式已經開啟時點擊該應用程式時留下（它會移到前景）。該應用程式會刪除筆記並不從中讀取任何內容；它也會在啟動時刪除剩餘的筆記。任何內容都不會上傳到線上。 |
| **寫入** | `C:\Users\<you>\aGolden\aGoldenTimer\Settings`（計時器、鬧鐘、日誌、設定）和其旁邊的 `Files`（您儲存的內容）。在您選擇的更新安裝時：新的 `.exe` 位於舊 `.exe` 旁邊，由 Windows 自身的命令提示字元替換到位（請參閱 [彈出視窗和命令視窗](#pop-ups-and-command-windows)）。 |
| **對 Windows 的變更** | 僅當您開啟 *開機時啟動* 時：在您使用者帳戶的啟動列表中新增一個項目（工作管理員 → 開機應用程式），在您關閉它時移除。 |
| **管理員權限** | 從未要求。 |

### Linux
| | |
|---|---|
| **讀取** | 僅讀取其自身資料，以及您為鬧鐘選擇的音訊檔案。 |
| **寫入** | `~/aGolden/aGoldenTimer/Settings`（計時器、鬧鐘、日誌、設定）和其旁邊的 `Files` 資料夾。在您選擇的更新安裝時：新的 `.AppImage` 會安裝在舊檔案旁邊，並替換之。 |
| **對您系統的變更** | 只有在您開啟 *登入時自動啟動* 時：在 `~/.config/autostart` 中建立一個檔案，關閉時會移除。 |
| **管理員權限** | 從未要求。 |

### Android
| | |
|---|---|
| **讀取** | 僅讀取其自身資料，以及您選擇的音訊檔案。 |
| **寫入** | 其自身的私有儲存空間；您儲存在 `Documents/aGoldenApps/aGoldenTimer` 中的檔案。 |
| **權限** | 網路連線；前景服務和通知（執行計時器和警報）；精確警報；全螢幕警報；在其他應用程式上方顯示（浮動泡泡，*置頂顯示*）；震動；開機時執行（在重新啟動後恢復您的警報）；安裝其自身更新（Android 會詢問）。 |
| **Root (選用)** | 僅在您允許的情況下：在手機重新啟動後重新開啟應用程式，或在計時器執行時應用程式被關閉 (`am start`)。 |

## 它透過網路傳送的內容

**本身而言：** 什麼都不傳送。它僅在您按下 *檢查更新*（Windows 和 Linux）或向下滑動（Android），或如果您開啟 *應用程式開啟時檢查更新*，則會檢查更新。更新僅在您按下 **立即安裝**，或如果您開啟 *自動安裝更新*（針對應用程式開啟時的檢查）或 *按下檢查更新時立即安裝*（針對您啟動的檢查）時自動下載。

所有其他操作僅在您使用該功能時發生：

- **更新檢查：** `github.com`：此處是指向此倉庫的「最新發布」地址（即最新版本），以及您按下 **立即安裝** 時的檔案純下載連結。GitHub 不會將這兩者計入每小時限制；如果它曾經顯示「過多」，應用程式會告訴您再次嘗試的時間。
- **字體：** 無。Alfa Slab One、Barlow 和 JetBrains Mono 內建於應用程式中（SIL Open Font License，請參閱 [FONTS-LICENSE.md](FONTS-LICENSE.md)）。

- **aGoldenHub 卡片和欄位**（設定 → aGoldenHub）：卡片顯示其他公開的 aGolden 應用程式之一，並連結至 [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public)；**在應用程式底部顯示 aGoldenHub 欄位**（預設關閉）會新增一個貫穿它們的欄位。兩者都是純連結：在您點擊其中一個連結之前，不會載入或傳送任何內容。

這是程式碼中地址的完整列表。沒有帳戶、沒有廣告、沒有分析，也沒有日誌伺服器。

## 彈出視窗和命令視窗

每一個問題和訊息都是應用程式自己的彈出視窗，具有獨特的外觀。 命令視窗僅在兩種情況下顯示，且應用程式內部的彈出視窗會先告知其作用：在更新安裝時（**更新至 v…**、**強制更新** 或 **按下「檢查更新」時立即安裝**：Windows 自身的命令提示字元會等待應用程式關閉，將新版本置換舊的 .exe 檔案，重新開啟應用程式並自行關閉），以及在「危險區域」中進行 **重置應用程式** / **解除安裝** 操作（在應用程式關閉後完成任務）。

**強制關閉**（當您開啟第二個副本時，而第一個副本已開啟時提供）：如果開啟的副本以系統管理員身分執行，且 Windows 拒絕關閉它，則會出現彈出視窗告知您並先詢問。 只有在按下 **是** 之後，應用程式才會一次性啟動 Windows PowerShell，且不顯示視窗，以向 Windows 請求系統管理員權限（Windows 會顯示其自身的詢問），然後關閉該副本；不會執行任何其他操作。 **否** 將保持所有內容不變。

**確認退出 …？** 詢問（當 **退出前詢問** 已開啟時）有一個 **不再詢問** 核取方塊：勾選它並按下 **退出** 會關閉 **退出前詢問**，而「設定」則可以將其重新開啟。 沒有其他彈出視窗具有此核取方塊；「危險區域」以及任何移動或刪除檔案的操作都會每次詢問。

## 檢查程式碼

- **程式碼：** 應用程式執行的所有程式碼都在這個倉庫中 (`desktop/` 適用於 Windows 和 Linux，`app/` 適用於 Android)。
- **由 GitHub 建置：** 每個版本都是由 GitHub Actions 從此程式碼建置而成 ([`.github/workflows/build.yml`](.github/workflows/build.yml))，在 GitHub 自己的機器上；沒有任何手動上傳。每個版本都會命名提交記錄並連結到確切的建置。
- **簽署證明：** GitHub 會簽署記錄，顯示哪個建置產生了每個檔案。使用 [GitHub CLI](https://cli.github.com)：

  ```
  gh attestation verify aGoldenTimer.exe -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.apk -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.AppImage -R SirGoldenTaco/agoldentimer-public
  ```

- **SHA-256 和 VirusTotal：** 每次發布都會列出每個文件的 SHA-256 並鏈接到其 VirusTotal 掃描（約 70 個防毒引擎）。
- **沒有日誌伺服器：** 此應用程式沒有任何地址可以發送日誌或報告。
- **Android 簽名金鑰** 僅屬於 aGolden 公開版本；其證書名稱沒有指定任何人 (`CN=aGolden public edition`)。
- **自行構建：** 分支儲存庫並運行 *Build apps* 工作流程，或在您的電腦上：

  Windows (Node.js 22)：

  ```
  cd desktop
  xcopy /E /I ..\app\src\main\assets web
  npm install
  npm run dist
  ```

Linux (Node.js 22)：

  ```
  cd desktop
  cp -r ../app/src/main/assets web
  npm install
  npm run dist:linux
  ```

Android (JDK 17、Android SDK、Gradle 8.9)：

  ```
  gradle :app:assembleRelease
  ```

## Removing it

> ⚠️ **Reset the app** 和 **Uninstall** 無法撤銷：它們會刪除您的計時器、鬧鐘、其日誌和設定。**您保存的文件會保留**，除非您勾選下方方塊。

**從應用程式中：** 設定 → **危險區域**（深紅色，摺疊直到您展開它）。按下按鈕 3 次，然後應用程式會再次詢問並顯示哪些內容會被刪除以及哪些內容會保留；除非您說“是”，否則不會發生任何情況。

- **Reset the app** 會清空其 `Settings` 資料夾並重新開啟它。
- **Uninstall** 會移除其 `Settings` 和 `bin`、其捷徑以及與 Windows 一起啟動（Linux：登入時），然後告訴您
  `.exe` 檔案的位置（它也只會在位於應用程式資料夾內時被刪除；否則請自行刪除）。
  **您保存的文件會保留**，除非您勾選 **同時刪除我的保存文件（N 個文件，X MB）**（預設未勾選）。您自己選擇的資料夾始終會保留。應用程式的資料夾只有在其中沒有任何內容時才會被刪除。

**手動移除：**

**Windows：** 關閉它（包括從系統匣），然後刪除您放置的 `aGoldenTimer.exe`，然後刪除 `C:\Users\<you>\aGolden\aGoldenTimer`
（其 `Files` 資料夾包含您保存的內容：如果您想要保留，請保留它）。如果您開啟了 *Start with Windows*，請先關閉它。舊版本的 `%APPDATA%\aGoldenTimer.exe` 資料夾也可以刪除（如果它仍然存在）。

**Linux：** 關閉它（包括從系統匣），然後刪除 `aGoldenTimer.AppImage`，然後刪除 `~/aGolden/aGoldenTimer`（以及舊版本的 `~/.local/share/aGoldenTimer`，如果它仍然存在）。如果您開啟了 *Start when I sign in*，
請先關閉它（或刪除其在 `~/.config/autostart` 中的檔案）。

**Android：** 設定 → 危險區域 → **Uninstall**（與相同的方塊：勾選時，您在
`Documents/aGoldenApps/aGoldenTimer` 中的保存文件會立即刪除，即使您之後取消 Android 自身的卸載），或者像卸載任何應用程式一樣卸載它（長按其圖示 → 卸載）：其設定和金鑰會隨之消失；您在
`Documents/aGoldenApps/aGoldenTimer` 中保存的文件會保留。

## 備註

- Windows 10 / 11 (64 位元)，Linux (64 位元) 和 Android 7 或更新版本。
- 警報在 Android 上關閉應用程式時會響鈴；在 Windows 和 Linux 上，應用程式必須正在執行（在系統匣中即可）。
- 一個愛好專案，按原樣提供，不提供任何保證。
- 發現錯誤？[開啟一個 issue](../../issues/new/choose)（請勿包含個人詳細資訊）。安全問題？請參閱 [SECURITY.md](.github/SECURITY.md)。

## 變更內容

請參閱 [CHANGELOG.md](CHANGELOG.md)。每次發布也會列出自前一次發布以來變更的文件，並提供逐行比較的連結。

## Licence

[MIT](LICENSE)。

## About

計時器、鬧鐘、隨機計時器、擲硬幣和骰子，適用於 Windows、Linux 和 Android。所有資料都保留在您的裝置上。無需帳戶，無需追蹤。 ⏰✨
