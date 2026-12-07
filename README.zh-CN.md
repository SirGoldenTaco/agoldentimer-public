<!-- source-sha256: 79ae1c043eba983b9857cd87f9ee4b29e338df66091367e6360342478c11bf40 -->
> 本页面为机器翻译，可能存在错误。以英文页面为准：[README.md](README.md)

# aGoldenTimer

定时器、闹钟、随机定时器、硬币翻转和骰子，适用于 Windows、Linux 和 Android。所有内容均保存在您的设备上。

免费且开源。下载内容由 GitHub 根据此仓库中的代码构建，您可以自行验证（请参阅[自行验证](#checking-it-yourself)）。

## Languages

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 种语言：英语、法语、西班牙语、德语、葡萄牙语（巴西）、意大利语、荷兰语、波兰语、俄语、
乌克兰语、土耳其语、日语、韩语、简体中文和繁體中文。除了英语之外，所有语言都是使用本地 AI 模型翻译的，然后
进行了检查：少数行可能仍然是英文，或者读起来可能有些生硬。欢迎提交更正（打开 issue）。

该应用会以您的设备的语言打开（如果设备有），否则以英文打开。**设置 → 语言** 可以随时更改它：一个可以折叠的菜单，带有搜索框，每种语言都以其自身名称书写。所有文本都在应用本身中 (`app/src/main/assets/lang/`)：没有任何内容在线翻译，也没有任何内容被下载。

## 特别感谢

- **Leyley** ([@blankedblaze-a11y](https://github.com/blankedblaze-a11y)): 人类大脑，测试与想法
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): 人类大脑，测试与想法
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): 人类大脑，测试与想法
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): 人类大脑，测试与想法

## 预览

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-coin-dark.png"><img src="docs/screenshots/timer-coin-dark.png" width="420" alt="Coin, dice and random timer"></a><br><b>Coin, dice and random timer</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-timers-light.png"><img src="docs/screenshots/timer-timers-light.png" width="420" alt="Timers and log"></a><br><b>计时器和日志</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-settings-dark.png"><img src="docs/screenshots/timer-settings-dark.png" width="420" alt="Settings (every option)"></a><br><b>设置（所有选项）</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-phone-amoled.png"><img src="docs/screenshots/timer-phone-amoled.png" width="220" alt="On Android (AMOLED)"></a><br><b>在 Android (AMOLED) 上</b></td></tr>
</table>

<sub>这些截图是使用此代码制作的应用界面（其名称旁边的 *Web* / *Android* 标签是它们所拍摄的预览模式）。</sub>

## 首次启动

首次启动 (L1) (以及更新后的一次)，一个简短的 **Start setup** (L2) 会逐屏浏览每个设置。除非您更改它，否则没有任何更改；**Skip the start setup** (L3) 会保持所有设置不变，Settings → Start setup → **Run the start setup again** (L4) 会再次显示它。**Ask before quitting** (L5) (Settings, off) 会使关闭窗口和退出应用首先询问您。

## 它能做什么

- **抛硬币和骰子：** d3 到 d20：选择正面或反面，*三局两胜*，内置硬币音效或自定义，统计数据以及最近 10 次抛掷和滚动结果。
- **随机计时器：** 在最短时间和最长时间之间触发（快速范围：5–20 秒，30 秒–3 分钟，1–10 分钟，10–30 分钟）。可选：隐藏时间，自动重复，在您掷硬币或骰子获胜时启动。
- **计时器：** 同时使用多个，预设（休息、午餐、随机、自定义），类别和备注；*保存为预设* 以供您使用。
- **闹钟：** 按时间和星期几设置；即使应用程序关闭，也会响起。
- **计时器日志：** 您记录的所有计时，按天分组，具有搜索、类别、存档功能，*复制为 CSV* 和 *按类别显示的时间* 图表。
- **时间到期时：** 闪烁屏幕，置顶弹出，仅振动，自定义闹钟声音（按顺序或随机），闹钟音量。
- **计时器运行时：** 保持屏幕唤醒，托盘选项（Windows 和 Linux）；如果应用程序关闭则重新打开，浮动气泡和主屏幕小部件（仅限 Android：在 PC 上，这些开关不会显示）。
- **键盘：** **空格键** 抛硬币或掷骰子，**回车键** 启动/停止计时器。
- **更新：** *检查更新* (Windows) 或下拉 (Android)。找到更新时：**立即安装** 或 **稍后**；在点击之前不会下载任何内容。*应用程序打开时检查更新* 和 *自动安装更新* 是可选的（关闭）：同时启用两者时，应用程序打开时找到的更新将在未按压的情况下安装。*当我点击检查更新时立即安装*（设置 → 更新，关闭）会安装您启动的检查找到的版本。
- **开机启动** (Linux: *登录时启动*，可选，关闭)：在您登录时隐藏打开。
- **您的外观：** 浅色、深色和 AMOLED 主题，文本大小。
- **硬币音效：** EricsSoundschmiede 在 [Freesound](https://freesound.org/people/EricsSoundschmiede/sounds/709261/) 上的“Coin Flip”，CC0（公共领域）；请参阅 [SOUND-LICENSE.txt](SOUND-LICENSE.txt)。内置于应用程序中。

**一切从关闭状态开始。** 您第一次打开设置中的每个开关都处于关闭状态，并且应用程序在您按下任何内容之前不会联网。主题会跟随您的设备的浅色/深色设置，直到您选择一个。

## 下载并运行

### Windows 10 / 11 (64 位)
1. 从 [最新版本](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) 下载 **`aGoldenTimer.exe`**。
2. 运行它。无需安装。
3. 该文件未进行代码签名（每年都需要为此付费），因此 Windows 可能会显示 *"Windows 保护了您的电脑"*：点击 **更多信息 → 仍然运行**。为了确保该文件确实是从此代码构建的，请参阅 [自行检查](#checking-it-yourself)。

### Linux (64-bit)
1. 从 [最新版本](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) 下载 **`aGoldenTimer.AppImage`**。
2. 赋予其可执行权限：右键单击 → 属性 → 允许将文件作为程序执行，或 `chmod +x aGoldenTimer.AppImage`。
3. 打开它。无需安装，不需要管理员权限。如果无法打开，请从终端启动以查看原因；某些系统需要 FUSE 2 才能运行 AppImages（Ubuntu 24.04 或更新版本：`sudo apt install libfuse2t64`）。

### Android 7 或更高版本
1. 从您的手机上的 [最新版本](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) 下载 **`aGoldenTimer.apk`**。
2. 打开它，并在 Android 提示时允许您的浏览器安装应用。
3. 安装。更新仅从此仓库获取。

或者从 [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) 安装，它会安装和更新每个 aGolden 应用。

`.exe` 和 AppImage 可以在您放置它们的任何文件夹中运行，并且您可以随时移动它们：应用保存的内容在其
自己的文件夹中 (请参阅 [它保存的位置](#where-it-keeps-things))，绝不在其旁边。

## 数据存储位置

- **Windows:** 应用的所有数据都保存在您 Windows 账户下的一个文件夹中，`C:\Users\<you>\aGolden\aGoldenTimer`：
  `Settings`（您的计时器、闹钟、日志和设置）、`Files`（您保存的内容）以及，如果应用需要辅助程序，`bin`（每次启动前都会检查其
  SHA-256 校验和；没有任何程序从临时文件夹运行）。只有您的账户可以访问它，因此共享电脑上的每个账户都有自己的独立数据。
- **Linux:** 同样，在 `~/aGolden/aGoldenTimer`。
- **Android:** 计时器和设置保存在应用内部；您保存的文件会存储到 `Documents/aGoldenApps/aGoldenTimer`。
- **.exe (或 AppImage) 可以放在任何文件夹**中，并且您可以随时移动它：它不依赖于其位置。它绝不会
  自行移动。

### 从早期版本（1.3 或更早版本）迁移（在计算机上）

早期版本将数据保存在其他位置。首次打开此版本时，它会从那里复制你的计时器、日志和
设置，并保持旧文件夹不变：

- **Windows:** `%APPDATA%\aGoldenTimer.exe`（在文件资源管理器的地址栏中输入此路径）。
- **Linux:** `~/.local/share/aGoldenTimer`。

一旦新版本显示你的计时器和日志，旧文件夹就不再被使用，可以删除。下载文件
比以前大（该应用现在与其他 aGolden 应用在同一个 shell 中运行）。

## 它在您的电脑上涉及的内容

### Windows
| | |
|---|---|
| **读取** | 仅读取其自身的数据，以及您为闹钟选择的声音文件。 |
| **来自 aGoldenHub 的说明** | 在应用程序运行时，它大约每两秒钟在其 `Settings` 文件夹中查找两个小注释文件：`quit.txt`，由 [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) 在更新、卸载或关闭应用程序之前留下，或者当您选择其 **强制关闭** 时（打开的副本然后以正常方式退出），以及 `raise.txt`，由 aGoldenHub 在应用程序已打开时单击它时留下（它会显示在最前面）。应用程序会删除注释并从中不读取任何内容；它也会在启动时删除残留的注释。没有任何内容会在线上。 |
| **写入** | `C:\Users\<you>\aGolden\aGoldenTimer\Settings`（计时器、闹钟、日志、设置）及其旁边的 `Files`（您保存的内容）。在您选择的更新安装时：新的 `.exe` 位于旧 `.exe` 旁边，由 Windows 自身的命令提示符交换到位（请参阅 [弹出窗口和命令窗口](#pop-ups-and-command-windows)）。 |
| **对 Windows 的更改** | 仅当您打开 *开机启动* 时：在您用户启动列表中添加一项（任务管理器 → 启动应用），在您关闭它时删除。 |
| **管理员权限** | 从未要求。 |

### Linux
| | |
|---|---|
| **读取** | 仅读取其自身的数据，以及您为闹钟选择的声音文件。 |
| **写入** | `~/aGolden/aGoldenTimer/Settings`（计时器、闹钟、日志、设置）以及其旁边的 `Files` 文件夹。在您选择的更新安装时：新的 `.AppImage` 文件会安装在旧文件旁边，并替换旧文件。 |
| **对您系统的更改** | 仅当您开启 *开机自启动* 时：在 `~/.config/autostart` 中创建一个文件，关闭时移除。 |
| **管理员权限** | 从未要求。 |

### Android
| | |
|---|---|
| **读取** | 仅读取其自身的数据以及您选择的声音文件。 |
| **写入** | 其自身的私有存储空间；您保存到 `Documents/aGoldenApps/aGoldenTimer` 的文件。 |
| **权限** | 网络；前台服务和通知（运行计时器和闹钟）；精确闹钟；全屏闹钟；在其他应用之上显示（浮动气泡，*置顶显示*）；振动；开机自启动（在重启后恢复您的闹钟）；安装其自身更新（Android 会询问）。 |
| **Root（可选）** | 仅当您允许时：在手机重启后或计时器运行时被关闭后重新打开应用程序 (`am start`)。 |

## 它通过互联网发送的内容

**本身：** 什么都不发送。它仅在您按下 *检查更新*（Windows 和 Linux）或下拉（Android），或者如果您开启 *应用启动时检查更新*，则每次打开时检查更新。更新仅在您按下 **立即安装**，或者如果您开启 *自动安装更新*（针对启动时检查）或 *按下检查更新时立即安装*（针对您发起的检查）时下载。

其他所有操作仅在使用该功能时发生：

- **更新检查：** `github.com`：指向此仓库的“最新发布”地址（即最新版本），以及您按下 **立即安装** 时的文件纯下载链接。GitHub 不会将这两者计入其每小时限制；如果它曾经显示“次数过多”，该应用会告诉您再次尝试的时间。
- **字体：** 无。Alfa Slab One、Barlow 和 JetBrains Mono 内置于应用中（SIL Open Font License，请参阅 [FONTS-LICENSE.md](FONTS-LICENSE.md)）。

- **aGoldenHub 卡片和栏**（设置 → aGoldenHub）：卡片显示其他公共 aGolden 应用之一，并链接到 [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public)；**在应用底部显示 aGoldenHub 栏**（默认关闭）会添加一个遍历它们的栏。两者都是纯链接：在您点击其中一个链接之前，不会加载或发送任何内容。

这是代码中地址的完整列表。没有帐户、没有广告、没有分析也没有日志服务器。

## 弹出窗口和命令窗口

每一个问题和消息都是应用自己的弹出窗口，具有其独特的外观。 命令窗口仅在两种情况下显示，并且应用内的弹出窗口会先说明它将执行的操作：在更新安装时（**更新至 v…**、**强制更新**或**当我按下检查更新时立即安装**：Windows 自己的命令提示符等待应用关闭，将新版本替换旧 .exe 文件，再次打开应用并关闭自身），以及在危险区域中执行 **重置应用** / **卸载** 操作（在应用关闭后完成任务）。

**强制关闭**（当您打开第二个副本而一个副本已打开时提供）：如果打开的副本以管理员身份运行，并且 Windows 拒绝关闭它，则会显示一个弹出窗口并首先询问。 只有在按下 **是** 之后，应用才会启动 Windows PowerShell 一次，不显示窗口，以向 Windows 请求管理员权限（Windows 会显示自己的问题）并关闭该副本；不会运行其他任何程序。 **否** 会保持所有内容不变。

**退出 …？** 提示（当 **退出前询问** 开启时显示）有一个 **不再询问** 复选框：选中它并按下 **退出** 会关闭 **退出前询问**，而设置可以将其重新开启。 没有其他弹出窗口具有此复选框；危险区域以及任何移动或删除文件的操作都会每次询问。

## 自行验证

- **The code:** 应用程序运行的所有代码都在这个仓库中 (`desktop/` 用于 Windows 和 Linux，`app/` 用于 Android)。
- **Built by GitHub:** 每次发布都是由 GitHub Actions 从此代码构建的 ([`.github/workflows/build.yml`](.github/workflows/build.yml))，在 GitHub 自己的机器上进行；没有任何文件是手动上传的。每个发布版本都会命名提交并链接到确切的构建。
- **Signed attestations:** GitHub 签署了记录，表明哪个构建生成了每个文件。使用 [GitHub CLI](https://cli.github.com):

  ```
  gh attestation verify aGoldenTimer.exe -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.apk -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.AppImage -R SirGoldenTaco/agoldentimer-public
  ```

- **SHA-256 和 VirusTotal：** 每个版本都会列出每个文件的 SHA-256 并链接到其 VirusTotal 扫描结果（约 70 个杀毒引擎）。
- **没有日志服务器：** 该应用没有发送日志或报告的地址。
- **Android 签名密钥** 仅属于 aGolden 公开版本；其证书名称不包含任何个人信息 (`CN=aGolden public edition`)。
- **自行构建：** 分叉仓库并运行 *Build apps* 工作流程，或在您的电脑上：

  Windows (Node.js 22):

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

Android（JDK 17、Android SDK、Gradle 8.9）：

  ```
  gradle :app:assembleRelease
  ```

## Removing it

> ⚠️ **Reset the app** 和 **Uninstall** 无法撤销：它们会删除你的计时器、闹钟、它们的日志以及其设置。**你保存的文件会保留**，除非你勾选下面的复选框。

**从应用内：** 设置 → **危险区域**（深红色，折叠状态，直到你打开它）。点击按钮 3 次，然后应用会再次询问并显示哪些会被删除，哪些会被保留；除非你确认“是”，否则不会发生任何情况。

- **Reset the app** 会清空其 `Settings` 文件夹并重新打开。
- **Uninstall** 会删除其 `Settings` 和 `bin`，其快捷方式以及与 Windows 启动项（Linux：登录时）相关的内容，然后会告诉你
  `.exe` 文件在哪里（它也只会在位于应用文件夹内时被删除；否则你需要手动删除）。
  **你保存的文件会保留**，除非你勾选 **同时删除我的保存文件（N 个文件，X MB）**（默认未勾选）。你选择的文件夹始终会保留。应用文件夹只有在其中没有任何内容时才会消失。

**手动删除：**

**Windows:** 关闭它（包括托盘中的图标），然后删除你放置的 `aGoldenTimer.exe`，然后删除 `C:\Users\<you>\aGolden\aGoldenTimer`
（其 `Files` 文件夹包含你保存的内容：如果你想保留它，请保留它）。 如果你开启了 *Start with Windows*，请先关闭它。 早期版本的 `%APPDATA%\aGoldenTimer.exe` 文件夹如果仍然存在，也可以删除。

**Linux:** 关闭它（包括托盘中的图标），然后删除 `aGoldenTimer.AppImage`，然后删除 `~/aGolden/aGoldenTimer`（以及早期版本的 `~/.local/share/aGoldenTimer`，如果仍然存在）。 如果你开启了 *Start when I sign in*，
请先关闭它（或删除其在 `~/.config/autostart` 中的文件）。

**Android:** 设置 → 危险区域 → **Uninstall**（带有相同的复选框：勾选后，你保存在
`Documents/aGoldenApps/aGoldenTimer` 中的文件会被立即删除，即使你随后取消 Android 自身的卸载），或者像卸载任何应用一样卸载它（长按其图标 → 卸载）：它的设置和密钥会随之消失；你保存在
`Documents/aGoldenApps/aGoldenTimer` 中的文件会保留。

## 注意事项

- Windows 10 / 11 (64 位)，Linux (64 位) 和 Android 7 或更高版本。
- 在 Android 上，闹钟会在应用关闭时响起；在 Windows 和 Linux 上，应用必须正在运行（在托盘中即可）。
- 这是一个业余项目，按原样提供，不提供任何保证。
- 发现错误？[创建一个 issue](../../issues/new/choose)（请勿包含个人详细信息）。安全问题？请参阅 [SECURITY.md](.github/SECURITY.md)。

## 更改内容

请参阅 [CHANGELOG.md](CHANGELOG.md)。每次发布还会列出自上次发布以来更改的文件，并提供逐行比较的链接。

## Licence

[MIT](LICENSE)。

## About

适用于 Windows、Linux 和 Android 的计时器、闹钟、随机计时器、硬币翻转和骰子。所有内容均保留在您的设备上。无需帐户，无需跟踪。 ⏰✨
