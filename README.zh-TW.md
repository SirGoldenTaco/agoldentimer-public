<!-- source-sha256: b7163be405a053b578472ce8ee429bb509ec3044e7892198678d4519cfcf9766 -->
> 本頁面為機器翻譯，可能有錯誤。以英文頁面為準：[README.md](README.md)

# aGoldenTimer

計時器、秒錶、鬧鐘、隨機計時器、擲硬幣、擲骰子以及可選擇的清單，支援 Windows、Linux 和 Android。所有資料都保留在您的裝置上。

免費且開源。下載版本由 GitHub 從本儲存庫的程式碼建置而成，您可以自行驗證（請參閱 [自行驗證](#checking-it-yourself)）。

## 語言

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 種語言：English、Français、Español、Deutsch、Português (Brasil)、Italiano、Nederlands、Polski、Русский、Українська、Türkçe、日本語、한국어、簡體中文 和 繁體中文。除 English 外，其餘語言均由本地 AI 模型翻譯並經過檢查：少數行可能仍為 English 或讀起來略顯生硬。歡迎提出修正（開啟一個 issue）。

應用程式會以裝置的語言開啟（若該語言受支援），否則則以英文開啟。**設定 → 語言** 隨時可變更：這是一個可摺疊的選單，內含搜尋框，每種語言皆以其自身名稱顯示。所有文字皆位於應用程式內部（`app/src/main/assets/lang/`）：不會進行線上翻譯，也不會下載任何內容。

## 特別感謝

- **Leyley** ([@ThatGirlLeyley](https://github.com/ThatGirlLeyley)): 人類大腦，測試與構想
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): 人類大腦，測試與構想
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): 人類大腦，測試與構想
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): 人類大腦，測試與構想

## 預覽

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-coin-dark.png"><img src="docs/screenshots/timer-coin-dark.png" width="420" alt="硬幣、骰子與隨機計時器"></a><br><b>硬幣、骰子與隨機計時器</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-timers-light.png"><img src="docs/screenshots/timer-timers-light.png" width="420" alt="計時器與日誌"></a><br><b>計時器與日誌</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-settings-dark.png"><img src="docs/screenshots/timer-settings-dark.png" width="420" alt="設定 （所有選項）"></a><br><b>設定 （所有選項）</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-phone-amoled.png"><img src="docs/screenshots/timer-phone-amoled.png" width="220" alt="在 Android（AMOLED）上"></a><br><b>在 Android（AMOLED）上</b></td></tr>
</table>

<sub>這些截圖是應用程式自身的介面，由本程式碼生成（名稱旁邊的小 *Web* / *Android* 標籤表示截圖時的預覽模式）。</sub>

## 首次啟動

第一次開啟時（以及更新後一次），簡短的**開始設定**會引導您完成所有設定：一條可跳轉的步驟路徑，每個步驟的設定以大型卡片呈現，顯示您所做的變更，並提供**復原**功能，「返回」和「下一步」始終可見。除非您進行變更，否則不會有任何改變；**略過開始設定**會保持所有設定不變，而「設定」→「開始設定」→**再次執行開始設定**則會再次顯示它。**結束前詢問**（設定，關閉）會讓「X」和「結束」先進行詢問。

在 Windows 和 Linux 上，當此電腦上的另一個 aGolden 應用程式已儲存其選擇時，開始設定會提供**從另一個 aGolden 應用程式導入設定**（關閉）：它會採用該應用程式的主題、語言、aGoldenHub 工具列和視窗開關。僅讀取這些應用程式的小型 `look.json` 檔案，且沒有任何資料離開電腦。

## 功能

- **擲硬幣、骰子與清單：** d3 到 d20，可同時擲多顆骰子，並可加上或減去一個數字；可呼叫正面或反面，*Best of 3, 5 or 7*，自訂硬幣兩面的文字（設定 → 硬幣），內建硬幣音效或自訂音效。**清單**：自訂清單以隨機選取一項，可設定 *Don't pick the same choice twice*（直到清單用完為止）與 *Put all back*。統計數據（包含你呼叫的勝負與選取結果）以及最近 10 次擲硬幣與擲骰子紀錄。
- **隨機計時器：** 在最短與最長時間之間隨機結束（快速範圍：5–20 秒、30 秒–3 分鐘、1–10 分鐘、10–30 分鐘）。可選：隱藏時間、自動重複、在擲硬幣或擲骰子獲勝時啟動。
- **計時器：** 可同時執行多個，預設值（休息、午餐、隨機、自訂）、分類與備註；可 *儲存為預設值* 建立自訂項目，每個項目可自訂鬧鐘音效。類型：固定長度、在範圍內隨機長度、**Until a time**（在特定時間響鈴）、**Stopwatch**（向上計時；*Lap* 記錄目前時間，且分段時間會記入紀錄的備註中）與 **Sequence**（每行一個步驟，先分鐘後名稱，可依喜好連續執行多次）。**結束時：** 僅響鈴、響鈴並重新開始，或響鈴後啟動其中一個預設值。
- **⛶ Fullscreen：** 執行中的計時器或隨機計時器會佔滿整個螢幕（按 Esc 離開）。
- **鬧鐘：** 依時間與星期幾設定；即使應用程式關閉也會響鈴（Android）。下一個鬧鐘顯示在鬧鐘下方。
- **計時器紀錄：** 所有計時內容，依日期分組，包含搜尋、分類、封存、*複製為 CSV*、*time by category* 圖表、*每日時間*（7 天、30 天或月檢視）以及每個類別的**daily goal**（以分鐘為單位，空白表示無）。
- **時間到時：** 在 00:00 顯示發紅光的大型翻轉卡片，並提供 **Snooze 5 min** 與 **Start it again**（按 Space 或 Esc 關閉，按 S 延後）。螢幕閃爍、置頂彈出、僅震動、自訂鬧鐘音效（依順序或隨機）、鬧鐘音量。
- **計時器執行期間：** 保持螢幕喚醒。Windows 和 Linux：系統匣選項、**▣ Small window**（在一個置於其他視窗上方的小型視窗中顯示一個計時器，無邊框視窗中的遊戲也可顯示）以及 *Show the nearest timer on the taskbar icon, in the window title and in the tray*（關閉）。Android：若應用程式已關閉則重新開啟、浮動氣泡（輕點開啟應用程式，長按停止其顯示的計時器）與主畫面小工具（在 PC 上這些開關不會顯示）。
- **鍵盤：** **Space** 擲硬幣或擲骰子，**Enter** 啟動 / 停止計時器。Windows 和 Linux：**Keyboard shortcuts**（設定）可在任何地方使用，即使在遊戲前景時也有效：*Flip, roll or pick*、*Start my last preset* 與 *Pause or resume everything*。在設定之前皆未啟用。它們會交給系統自有的熱鍵服務：應用程式僅在按下該特定組合鍵時收到通知，且不監控其他任何按鍵。
- **更新：** *Check for updates*（Windows 和 Linux）或下拉更新（Android）；螢幕會顯示每個步驟，目前進行中的事項顯示在頂部。找到更新時：**Install now** 或 **Later**；未經點擊不會下載任何內容。更新會在倒數計時執行或鬧鐘響鈴時等待（安裝會重新啟動應用程式），且被中斷的下載、非程式檔案或磁碟空間不足的檔案會被拒絕並說明原因。*應用程式開啟時檢查更新* 與 *自動安裝更新* 為可選（關閉）：兩者皆開啟時，應用程式開啟時找到的更新會自動安裝無需按鍵。*Install right away when I press Check for updates*（設定 → 更新，關閉）會安裝你啟動檢查後找到的版本。
- **Start with Windows**（Linux：*Start when I sign in*，可選，關閉）：登入時在背景開啟。
- **Your look：** 與其他 aGolden 應用程式相同。Light、Dark 與 AMOLED 主題，文字大小（視窗的實際縮放：文字較大時應用程式會像較小視窗一樣佈局，且頂部列保持為一行）。在電腦上每個分頁位於與視窗等高欄位中；在手機或平板上分頁為底部帶有圖示的列，且每個分頁以全尺寸顯示並可捲動。在觸控螢幕上左右滑動以切換分頁。在系統匣或最小化時，僅繪圖工作暫停（計時器與鬧鐘保持全速）。
- **設定：** 在寬視窗中每個群組為一張卡片，排列為 2 或 3 欄，頂部有一個搜尋框（也可找到近似匹配），底部橫跨 Updates 與 Danger zone。**Where the app is**（Windows 和 Linux）顯示 .exe（AppImage），並提供 **Show** 與 **Move…**（Start with Windows 與你的快捷鍵會隨之移動）。
- **設定 → AI/Internet：** 位於設定最上方。**Internet** 預設關閉：關閉時應用程式內除更新檢查（有獨立開關）外不會連線，且備份的 WebDAV 複製會等待。下方的 **Who answers ✨** 選項在所有 aGolden 應用程式中相同，預設為 **Off**；此應用程式沒有 ✨ 按鈕，因此不會向 AI 詢問任何內容。
- **Backup (Windows and Linux, optional, off)：** 設定旁的儲存圖示。應用程式設定的副本（包含你的計時器、預設值與紀錄，你的金鑰僅存在於密碼鎖定的副本中）會複製到你選擇的位置：**a folder**（OneDrive、Google Drive 或 Dropbox 資料夾也可用）、**a USB key**（插入時複製）或 **WebDAV / Nextcloud**（僅在 Internet 開啟時），每次變更、每天一次或僅在你按鍵時。**Lock with a password** 會加密副本（AES-256-GCM，金鑰由你的密碼透過 scrypt 產生）；**Compare** 顯示副本會變更的內容，**Bring back** 還原它（僅應用程式自有的設定，在複製目前狀態之後）。
- **Logs (Windows and Linux)：** 應用程式僅在本機電腦上保留一份簡短的自身錯誤清單（`Settings\logs\errors.txt`，最多 512 KB，保留一個較舊檔案；Reset 會清空）。不會傳送任何內容。**Export my logs** 會先移除個人詳細資訊（你的使用者名稱、此電腦的名稱、你的主資料夾、電子郵件與網路位址、金鑰）後儲存副本，並在儲存前顯示。
- **The coin sound：** "Coin Flip" by EricsSoundschmiede on [Freesound](https://freesound.org/people/EricsSoundschmiede/sounds/709261/), CC0 (public domain); see [SOUND-LICENSE.txt](SOUND-LICENSE.txt). 內建於應用程式中。

**一切預設為關閉。** 設定中的每個開關在您首次開啟時皆為關閉狀態，且應用程式不會連線至網路，直到您按下某個項目為止。**網際網路**（設定 → AI/網際網路）預設為關閉，**誰來回答 ✨** 預設為**關閉**，**備份**為關閉，未設定任何鍵盤快捷鍵，且日誌僅儲存在此電腦上。主題會遵循您裝置的淺色／深色設定，直到您自行選擇為止。

## 下載並執行

### Windows 10 / 11 (64-bit)
1. 從 [最新發布版本](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) 下載 **`aGoldenTimer.exe`**。
2. 執行它。無需安裝。
3. 該檔案未進行程式碼簽章（這每年都需要費用），因此 Windows 可能會顯示 *"Windows 已保護你的電腦"*：請點擊 **更多資訊 → 仍要執行**。若要確認該檔案確實是從此程式碼建置而來，請參閱 [自行檢查](#checking-it-yourself)。

### Linux (64-bit)
> **Linux 檔案暫時下架。** 版本 1.10 的檔案已於 2026 年 12 月 22 日下架，因為約 70 個病毒掃描程式中有 1 個將其標記。這看起來是誤報，但在找到並修正原因之前不會重新上架。檔案恢復後，以下步驟即可再次使用。[詳細資訊](https://github.com/SirGoldenTaco/agoldentimer-public/releases/tag/v1.10)。

1. 從[最新發布版本](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest)下載 **`aGoldenTimer.AppImage`**。
2. 使其可執行：右鍵 → 屬性 → *允許將檔案執行為程式*，或執行 `chmod +x aGoldenTimer.AppImage`。
3. 開啟它。無需安裝，也無需管理員權限。如果無法開啟，請從終端機啟動以查看原因；某些系統需要 FUSE 2 才能運行 AppImages（Ubuntu 24.04 或更新版本：`sudo apt install libfuse2t64`）。

### Android 7 或更新版本
1. 在您的手機上，從 [最新發布版本](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) 下載 **`aGoldenTimer.apk`**。
2. 開啟它，並在 Android 詢問時允許您的瀏覽器安裝應用程式。
3. 安裝。更新僅來自此儲存庫。

或者，您可以從 [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) 安裝，該工具會安裝並更新所有 aGolden 應用程式。

.exe 和 AppImage 可從您放置它們的任何資料夾執行，並且您可以隨時移動它們：應用程式保留的內容位於
其自己的資料夾中（請參閱 [它存放內容的位置](#where-it-keeps-things)），絕不會放在旁邊。

## 資料存放位置

- **Windows:** 應用程式儲存的所有內容都位於您 Windows 帳戶中的單一資料夾：`C:\Users\<you>\aGolden\aGoldenTimer`：
  `Settings`（您的計時器、鬧鐘、日誌與設定、若您新增任何金鑰與密碼則為加密儲存，以及包含其自身錯誤的 `logs`）、`Files`（您儲存的內容）、`Backups`（僅當您使用備份功能時），以及若應用程式需要輔助程式，則為 `bin`（每次啟動前都會比對其
  SHA-256；不會從暫存資料夾執行任何內容）。只有您的帳戶可以開啟它，因此共用電腦上的每個帳戶都有各自的資料夾。
- **Linux:** 相同，位於 `~/aGolden/aGoldenTimer`。
- **Android:** 計時器與設定保留在應用程式內部；您儲存的檔案會放入 `Documents/aGoldenApps/aGoldenTimer`。
- **.exe（或 AppImage）可以放在任何資料夾**，並且您可以隨時移動它：沒有任何內容依賴其位置。它永遠不會自行移動。設定 → **應用程式位置** → **移動…** 會為您執行此操作：它會將檔案複製到您選擇的資料夾，
  將 *隨 Windows 啟動* 和您的捷徑（桌面、開始選單、工作列）指向新檔案，從那裡啟動並刪除舊檔案。您的計時器、日誌與設定會保留在原處。
- **金鑰與密碼（WebDAV 和備份密碼，以及若您新增的 AI 金鑰）會加密儲存：** 在 Windows 上使用 Windows 為您的帳戶提供的保護（DPAPI），在 Linux 上則使用系統金鑰環（若無金鑰環：僅在應用程式執行期間，因此您下次需要重新輸入）。

### 在電腦上從早期版本（1.3 或更早）升級

較早版本將資料儲存在其他位置。此版本首次開啟時，會從該處複製您的計時器、記錄與設定，並保持舊資料夾原封不動：

- **Windows：** `%APPDATA%\aGoldenTimer.exe`（請在檔案總管位址列中輸入該路徑）。
- **Linux：** `~/.local/share/aGoldenTimer`。

當新版本顯示您的計時器與記錄後，該舊資料夾便不再使用，可以刪除。下載檔案比之前更大（此應用程式現在與其他 aGolden 應用程式運行在相同的 shell 中）。

## 它在你的電腦上會動什麼

### Windows
| | |
|---|---|
| **Reads** | 僅讀取自身資料，以及您為警報選擇的音效檔案。當啟動設定開啟時：其他 aGolden 應用程式的 `Settings\look.json`（其主題、語言、aGoldenHub 列與視窗開關），以提供 **從另一個 aGolden 應用程式匯入設定**；不讀取它們的其他任何內容。 |
| **Notes from aGoldenHub** | 在應用程式執行期間，它大約每秒檢查兩次自身 `Settings` 資料夾中的兩個小型備註檔案：`quit.txt`，由 [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) 在更新、解除安裝或關閉應用程式前留下，或由您選擇其 **強制關閉** 時的第二份此應用程式副本留下（已開啟的副本則以正常方式結束），以及 `raise.txt`，由 aGoldenHub 在您點擊已開啟的應用程式時留下（該應用程式會置前）。應用程式會刪除備註且不從中讀取任何內容；啟動時也會刪除殘留的備註。沒有任何資料上傳至網路。 |
| **Writes** | `C:\Users\<you>\aGolden\aGoldenTimer\Settings`（計時器、警報、日誌、設定、包含此應用程式主題、語言與視窗開關的 `look.json`、包含其自身錯誤的 `logs`）以及旁邊的 `Files`（您儲存的內容）。開啟備份時：旁邊的 `Backups`，以及您選擇的位置。在您選擇的更新安裝期間：新的 `.exe` 位於舊版旁邊，由 Windows 自身的命令提示字元原地替換（見 [彈出視窗與命令視窗](#pop-ups-and-command-windows)）。使用 **移動…** 時：您選擇資料夾中的 .exe（舊版隨後被刪除）。 |
| **Changes to Windows** | 僅當您開啟 *隨 Windows 啟動* 時：使用者啟動清單中的一個項目（工作管理員 → 啟動應用程式），關閉時移除。 **移動…** 將該項目及您自己的捷徑（桌面、開始選單、工作列）指向移動後的檔案。您設定的鍵盤快捷鍵在應用程式執行期間註冊至 Windows 自身的熱鍵服務，並在應用程式結束時釋放。 |
| **Administrator rights** | 永不要求。 |

### Linux
| | |
|---|---|
| **Reads** | 僅讀取自身資料，以及您為警報選擇的音效檔案。當啟動設定開啟時：會讀取其他 aGolden 應用程式的 `Settings/look.json`，以提供 **從其他 aGolden 應用程式導入設定** 選項；不會讀取它們的其他任何內容。 |
| **Writes** | `~/aGolden/aGoldenTimer/Settings`（計時器、警報、日誌、設定、`look.json`、`logs`）及其旁邊的 `Files`。若開啟備份：它們旁邊的 `Backups`，以及您選擇的位置。在您選擇的更新安裝期間：新的 `.AppImage` 會放在舊版旁邊，並就地替換。使用 **Move…** 時：AppImage 會放在您選擇的資料夾中（舊版隨後會被刪除）。 |
| **Changes to your system** | 僅當您開啟 *登入時啟動* 時：會在 `~/.config/autostart` 中建立一個檔案，關閉時會移除該檔案（**Move…** 會將其指向已移動的檔案）。您設定的鍵盤快捷鍵會在應用程式運行期間註冊到桌面環境自有的熱鍵服務中。 |
| **Administrator rights** | 從不要求。 |

### Android
| | |
|---|---|
| **Reads** | 僅讀取自身資料，以及您選擇的音效檔案。 |
| **Writes** | 自身的私有儲存空間；您儲存在 `Documents/aGoldenApps/aGoldenTimer` 中的檔案。 |
| **Permissions** | 網路；前景服務與通知（運行的計時器與鬧鐘）；精確鬧鐘；全螢幕鬧鐘；顯示在其他應用程式上方（浮動氣泡、*Pop up on top*）；震動；開機時執行（重啟後恢復您的鬧鐘）；安裝自身更新（Android 會詢問）。 |
| **Root (optional)** | 僅在您允許時：手機重啟後重新開啟應用程式，或在計時器運行期間應用程式被關閉時重新開啟（`am start`）。 |

## 它透過網路傳送什麼

**本身：** 什麼都不傳送。它只在你按下 *Check for updates*（Windows 和 Linux）或下拉（Android）時檢查更新，或者如果你開啟 *應用程式開啟時檢查更新*，則每次開啟時檢查。更新只在你按下 **Install now** 時下載，或者如果你開啟 *自動安裝更新*（針對開啟時的檢查）或 *Install right away when I press Check for updates*（針對你手動啟動的檢查），則自動下載。

其他一切僅在你使用該功能時發生：

- **更新檢查：** Windows 和 Linux：`github.com`：指向此儲存庫「最新發布」位址的地方（即最新版本），以及當你按下 **Install now** 時的檔案直接下載連結。GitHub 不會將這兩者計入其每小時限制；如果它顯示「過多」，應用程式會告訴你何時可以重試。Android：此儲存庫在 `api.github.com` 上的最新發布，以及當你按下 **Install now** 時在 `github.com` 上的檔案下載連結。
- **字型：** 無。Alfa Slab One、Barlow 和 JetBrains Mono 已內建於應用程式中（SIL 開放字型授權，請參見 [FONTS-LICENSE.md](FONTS-LICENSE.md)）。
- **WebDAV / Nextcloud**（Windows 和 Linux），僅當你開啟了使用 WebDAV 位置的備份且網路已開啟時：備份副本，傳送至你輸入的位址（必須以 `https://` 開頭）。
- **AI 服務**（設定 → AI/Internet，預設為 關閉）。此應用程式沒有 ✨ 按鈕，也從不向 AI 詢問任何問題。如果你仍在那裡選擇了一個，卡片只會向它請求其模型列表（OpenRouter、Other service、On this PC），並在你按下 *Test the connection* 時，使用你的金鑰發送一個短測試。**Claude:** `api.anthropic.com`；**OpenRouter:** `openrouter.ai`；**Other service:** 你輸入的位址；**On this PC (Ollama):** `127.0.0.1:11434`，這永遠不會離開你的電腦。

- **aGoldenHub 卡片和列**（設定 → aGoldenHub）：卡片顯示另一個公開的 aGolden 應用程式，並附有一個連結到
  [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public)；**Show the aGoldenHub bar at the bottom of the app**（預設為關閉）會新增一個列，讓你可以瀏覽這些應用程式。兩者都是
  純連結：在你點擊其中一個之前，不會載入或傳送任何內容。

這就是程式碼中所有位址的完整列表。沒有帳戶、沒有廣告、沒有分析功能，也沒有日誌伺服器。當 **Internet** 關閉時（設定 → AI/Internet，預設為關閉），只有更新檢查可以連線到網路，且僅如上述描述。

## 彈出視窗與指令視窗

每個問題與訊息都是應用程式自身的彈出視窗，擁有獨立的外觀。指令視窗僅在兩種情況下顯示，且應用程式內的彈出視窗會先說明其用途：當更新正在安裝時（**Update to v…**、**Force update**，或 **Install right away when I press Check for updates**：Windows 自身的指令提示字元會等待應用程式關閉，將新版本置換舊的 .exe，重新開啟應用程式並自行關閉），以及在危險區域執行 **Reset the app** / **Uninstall** 時（在應用程式關閉後完成作業）。

**Force close**（當已開啟一份副本時再開啟第二份副本會提供此選項）：若已開啟的副本以管理員身份執行且 Windows 拒絕關閉它，彈出視窗會說明此情況並先行詢問。只有在按下 **Yes** 後，應用程式才會啟動一次 Windows PowerShell（無視窗），向 Windows 請求管理員權限（Windows 會顯示其自身的詢問）並關閉該副本；不會執行任何其他操作。按下 **No** 則維持現狀。

**Quit …?** 詢問（在 **Ask before quitting** 開啟時顯示）有一個 **Don't ask again** 方框：勾選該方框並按下 **Quit** 會關閉 **Ask before quitting**，而設定會將其重新開啟。其他彈出視窗沒有此方框；危險區域以及任何移動或刪除檔案的操作都會每次詢問。

## 自行驗證

- **程式碼：** 應用程式執行的所有内容都在此儲存庫中（Windows 和 Linux 使用 `desktop/`，Android 使用 `app/`）。
- **由 GitHub 建置：** 每個版本都由 GitHub Actions 根據此程式碼（[`.github/workflows/build.yml`](.github/workflows/build.yml)）在 GitHub 自己的機器上建立；沒有手動上傳任何內容。每個版本都會標註提交並連結到確切的建置。
- **簽署證明：** GitHub 會簽署記錄，說明哪個建置產生了每個檔案。使用 [GitHub CLI](https://cli.github.com)：

  ```
  gh attestation verify aGoldenTimer.exe -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.apk -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.AppImage -R SirGoldenTaco/agoldentimer-public
  ```

- **SHA-256 與 VirusTotal：** 每個版本都會列出每個檔案的 SHA-256，並連結其 VirusTotal 掃描結果（約 70 個防毒引擎）。
- **無日誌伺服器：** 此應用程式沒有用於傳送日誌或報告的地址。
- **Android 簽章金鑰** 僅屬於 aGolden 公開版本；其憑證未包含任何個人姓名（`CN=aGolden public edition`）。
- **自行建置：** fork 此儲存庫並執行 *Build apps* 工作流程，或在您的電腦上：

  Windows (Node.js 22)：

  ```
  cd desktop
  xcopy /E /I ..\app\src\main\assets web
  npm install
  npm run dist
  ```

  Linux（Node.js 22）：

  ```
  cd desktop
  cp -r ../app/src/main/assets web
  npm install
  npm run dist:linux
  ```

  Android（JDK 17、Android SDK、Gradle 8.9）：

  ```
  gradle :app:assembleRelease
  ```

## 移除它

> ⚠️ **重置應用程式** 和 **解除安裝** 無法復原：它們會刪除您的計時器、鬧鐘、其日誌及其設定，包括其金鑰及其錯誤日誌。**您儲存的檔案會保留**，除非您勾選下方的方框，備份的副本（`Backups`，以及您選擇的位置）也會保留：如果您希望它們消失，請自行刪除。

**從應用程式：** 設定 → **危險區域**（深紅色，預設摺疊，需展開）。按下一個按鈕 3 次，然後應用程式
會再次詢問並顯示精確說明哪些會被移除、哪些會保留；除非您點選「是」，否則不會發生任何動作。

- **重置應用程式** 會清空其 `Settings` 資料夾並重新開啟它。
- **解除安裝** 會移除其 `Settings` 和 `bin`、其捷徑以及隨 Windows 啟動（Linux：登入時啟動），然後告訴您
  .exe 的位置（僅當它位於應用程式資料夾內時才會被刪除；否則請自行刪除）。
  **您儲存的檔案會保留**，除非您勾選 **同時刪除我儲存的檔案（N 個檔案，X MB）**（預設未勾選）。您自行選擇的資料夾
  永遠會保留，當 `Backups` 包含副本時也會保留（彈出視窗會在 *這些會保留* 下列出它）。只有當應用程式資料夾內沒有剩餘內容時，該資料夾才會被移除。

**手動操作：**

**Windows：** 關閉它（包括從系統匣關閉），然後刪除您放置 `aGoldenTimer.exe` 的任何位置，接著刪除 `C:\Users\<you>\aGolden\aGoldenTimer`
（其 `Files` 資料夾包含您儲存的內容，`Backups` 包含備份的副本：如果您希望保留它們，請保留）。如果您開啟了 *隨 Windows 啟動*，請先關閉它。如果早期版本的 `%APPDATA%\aGoldenTimer.exe` 資料夾仍然存在，也可以將其刪除。

**Linux：** 關閉它（包括從系統匣關閉），然後刪除 `aGoldenTimer.AppImage`，接著刪除 `~/aGolden/aGoldenTimer`（如果早期版本的 `~/.local/share/aGoldenTimer` 仍然存在，也請刪除）。如果您開啟了 *登入時啟動*，
請先關閉它（或刪除 `~/.config/autostart` 中的相關檔案）。

**Android：** 設定 → 危險區域 → **解除安裝**（使用相同的方框：當勾選時，您在
`Documents/aGoldenApps/aGoldenTimer` 中儲存的檔案會立即被刪除，即使您隨後取消 Android 自身的解除安裝），或像任何應用程式一樣解除安裝它
（長按圖示 → 解除安裝）：其設定和金鑰會隨之移除；您在
`Documents/aGoldenApps/aGoldenTimer` 中儲存的檔案會保留。

## 備註

- Windows 10 / 11 (64-bit)、Linux (64-bit) 以及 Android 7 或更新版本。
- 在 Android 上，即使應用程式關閉，鬧鐘仍會響起；在 Windows 和 Linux 上，應用程式必須正在執行（在系統匣中即可）。
- 備份、日誌、**應用程式所在位置**、小視窗、工作列計時器以及鍵盤快捷鍵僅適用於 Windows 和 Linux。
- 這是一個業餘專案，按原樣提供，不附帶任何保證。
- 發現了錯誤？[開啟一個 issue](../../issues/new/choose)（請不要在其中包含個人資訊）。有安全問題？請參閱 [SECURITY.md](.github/SECURITY.md)。

## 更新內容

請參閱 [CHANGELOG.md](CHANGELOG.md)。每個版本也會列出自上一個版本以來變更的檔案，並附上逐行比較的連結。

## 授權條款

[MIT](LICENSE).

## 關於

計時器、秒錶、鬧鐘、隨機計時器、擲硬幣、擲骰子以及可供選擇的清單，支援 Windows、Linux 和 Android。所有資料皆保留在您的裝置上。無需帳號，無追蹤。
