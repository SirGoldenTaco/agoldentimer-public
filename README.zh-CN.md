<!-- source-sha256: b7163be405a053b578472ce8ee429bb509ec3044e7892198678d4519cfcf9766 -->
> 本页面为机器翻译，可能存在错误。以英文页面为准：[README.md](README.md)

# aGoldenTimer

计时器、秒表、闹钟、随机计时器、抛硬币、掷骰子以及可从中选择的列表，适用于 Windows、Linux 和 Android。所有内容均保留在您的设备上。

免费且开源。下载版本由 GitHub 基于本仓库中的代码构建，您可以自行验证（参见 [自行验证](#checking-it-yourself)）。

## 语言

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 种语言：English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 和 繁體中文。除 English 外，其余语言均由本地 AI 模型翻译并经过检查：
部分行可能仍保留为 English 或读起来略显生硬。欢迎提出更正（请提交 issue）。

应用启动时会使用设备语言（如果支持），否则使用英语。**设置 → 语言**可随时更改：这是一个可折叠的菜单，带有搜索框，每种语言都用其自身名称显示。所有文本都位于应用内部（`app/src/main/assets/lang/`）：没有在线翻译，也没有下载内容。

## 特别感谢

- **Leyley** ([@ThatGirlLeyley](https://github.com/ThatGirlLeyley)): 人类大脑，测试与创意
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): 人类大脑，测试与创意
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): 人类大脑，测试与创意
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): 人类大脑，测试与创意

## 预览

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-coin-dark.png"><img src="docs/screenshots/timer-coin-dark.png" width="420" alt="硬币、骰子和随机计时器"></a><br><b>硬币、骰子和随机计时器</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-timers-light.png"><img src="docs/screenshots/timer-timers-light.png" width="420" alt="计时器与日志"></a><br><b>计时器与日志</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-settings-dark.png"><img src="docs/screenshots/timer-settings-dark.png" width="420" alt="设置 （所有选项）"></a><br><b>设置 （所有选项）</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-phone-amoled.png"><img src="docs/screenshots/timer-phone-amoled.png" width="220" alt="在 Android（AMOLED）上"></a><br><b>在 Android（AMOLED）上</b></td></tr>
</table>

<sub>这些截图是该应用使用此代码生成的自身界面（其名称旁边的小 *Web* / *Android* 标签表示截图时所使用的预览模式）。</sub>

## 首次启动

首次打开时（以及更新后一次），简短的**开始设置**会引导您完成所有设置：这是一条可跳转的步骤路径，每一步的设置都以大卡片形式呈现，显示您所做的更改，并配有**撤销**、始终可见的“返回”和“下一步”。除非您主动更改，否则不会有任何变化；**跳过开始设置**将保持所有设置不变，而“设置”→“开始设置”→**再次运行开始设置**可重新显示该流程。**退出前询问**（位于“设置”中，默认关闭）会在点击 X 或“退出”时先进行确认。

在 Windows 和 Linux 上，如果本计算机上的另一个 aGolden 应用已保存其选择，开始设置将提供**从另一个 aGolden 应用导入设置**（默认关闭）：它会获取该应用的主题、语言、aGoldenHub 栏和窗口开关。仅读取这些应用的小型 `look.json` 文件，且不会有任何数据离开计算机。

## 功能

- **抛硬币、骰子和列表：** d3 到 d20，一次掷多个骰子，以及一个用于加减的数字；叫出正面或反面，*三局两胜、五局三胜或七局四胜*，硬币两面的自定义词语（设置 → 硬币），内置硬币声音或您自己的声音。**列表**：您自己的列表供选择，带有*不要连续选择同一项*（直到列表用完）和*全部放回*。统计（包括您叫出的胜负和您的选择）以及最近 10 次翻转和掷骰。
- **随机计时器：** 在最短时间和最长时间之间的某个时刻响起（快速范围：5–20 秒，30 秒–3 分钟，1–10 分钟，10–30 分钟）。可选：保持时间秘密，自动重复，在您赢得翻转或掷骰时启动。
- **计时器：** 同时运行多个，预设（休息、午餐、随机、自定义），类别和备注；为您的自定义计时器*保存为预设*，每个都可以有您喜欢的独立闹钟声音。类型：一个时长，一个在一定范围内的随机时长，**直到某个时间**（在一天中的特定时间响起），**秒表**（向上计数；*Lap* 记录到目前为止的时间，且圈数会进入日志的备注）和**序列**（每行一个步骤，分钟数后跟名称，可以连续运行任意次数）。**结束时：** 仅响铃，响铃并再次启动，或响铃后启动您的一个预设。
- **⛶ 全屏：** 正在运行的计时器或随机计时器占据整个屏幕（按 Esc 退出）。
- **闹钟：** 按时间和星期几设置；即使应用关闭也会响铃（Android）。下一个闹钟显示在闹钟下方。
- **计时器日志：** 您计时过的所有内容，按天分组，带有搜索、类别、归档、*复制为 CSV*、*按类别的时间*图表、*每天的时间*（7 天、30 天或月视图）以及每个类别的**每日目标**（以分钟计，空：无）。
- **时间到后：** 在 00:00 时显示巨大的翻转卡片，发出红光，带有**贪睡 5 分钟**和**再次启动**（Space 或 Esc 关闭，S 贪睡）。屏幕闪烁，置顶弹出，仅振动，您自己的闹钟声音（按顺序或随机），闹钟音量。
- **计时器运行时：** 保持屏幕唤醒。Windows 和 Linux：托盘选项，**▣ 小窗口**（在一个小窗口中显示一个计时器，该窗口保持在其他窗口之上，无边框窗口中的游戏也可以）和*在任务栏图标、窗口标题和托盘中显示最近的计时器*（关闭）。Android：如果应用已关闭则重新打开，一个浮动气泡（点击打开应用，长按停止其显示的计时器）和一个主屏幕小部件（在 PC 上这些开关不显示）。
- **键盘：** **Space** 翻转或掷骰，**Enter** 启动/停止计时器。Windows 和 Linux：**键盘快捷键**（设置）在任何地方都有效，即使游戏在前面：*翻转、掷骰或选择*、*启动我上次的预设*和*暂停或恢复所有*。在您设置之前没有设置任何快捷键。它们被交给系统自己的热键服务：只有当恰好按下该组合键时才会通知应用，且不监视其他按键。
- **更新：** *检查更新*（Windows 和 Linux）或下拉刷新（Android）；一个屏幕显示每个步骤，顶部显示当前正在发生的事情。当找到更新时：**立即安装**或**稍后**；没有点击不会下载任何内容。当倒计时运行或闹钟响铃时，更新会等待（安装会重启应用），并且被中断的下载、不是程序的下载或磁盘已满无法容纳的下载会被拒绝并说明原因。*应用启动时检查更新*和*自动安装更新*是可选的（关闭）：两者都开启时，应用启动时找到的更新会在无需按压的情况下安装。*当我按下检查更新时立即安装*（设置 → 更新，关闭）会安装您启动的检查所找到的版本。
- **随 Windows 启动**（Linux：*当我登录时启动*，可选，关闭）：登录时隐藏打开。
- **您的外观：** 与其他 aGolden 应用相同。浅色、深色和 AMOLED 主题，文本大小（窗口的实际缩放：大文本时应用像较小的窗口一样布局，且顶行保持一行）。在计算机上，每个标签页位于与窗口一样高的列中；在手机或平板电脑上，标签页是底部带有图标的栏，每个标签页以全尺寸显示并滚动。在触摸屏上左右滑动以更改标签页。在托盘或最小化时，仅绘图的工作暂停（计时器和闹钟保持全速）。
- **设置：** 在宽窗口中，每个组都是一个卡片，分为 2 或 3 列，顶部有一个搜索框（它也能找到近似匹配），底部横跨更新和危险区域。**应用位置**（Windows 和 Linux）显示 .exe（AppImage），带有**显示**和**移动…**（随 Windows 启动和您的快捷键会跟随它）。
- **设置 → AI/互联网：** 在设置中排在第一位。**互联网**默认关闭：关闭时，除了更新检查（它们有自己的开关）外，应用中的任何内容都不会联网，且备份的 WebDAV 副本会等待。其下的**谁回答 ✨**选项在所有 aGolden 应用中相同，并默认为**关闭**；此应用没有 ✨ 按钮，因此永远不会向 AI 询问任何内容。
- **备份（Windows 和 Linux，可选，关闭）：** 设置旁边的保存图标。应用设置的一份副本，包含您的计时器、预设和日志（您的密钥仅在用密码锁定的副本中），发送到您选择的位置：**一个文件夹**（OneDrive、Google Drive 或 Dropbox 文件夹也可以），**一个 USB 驱动器**（插入时复制）或**WebDAV / Nextcloud**（仅在互联网开启时），每次更改、每天一次或仅当您按下时。**用密码锁定**加密副本（AES-256-GCM，密钥来自您的密码，使用 scrypt）；**比较**显示副本会更改什么，**恢复**还原它（仅应用自己的设置，在复制当前状态之后）。
- **日志（Windows 和 Linux）：** 应用仅在此计算机上保留其自身错误的简短列表（`Settings\logs\errors.txt`，最多 512 KB，保留一个较旧的文件；重置会清空它）。不发送任何内容。**导出我的日志**先去除个人详细信息（您的用户名、此计算机的名称、您的主文件夹、电子邮件和互联网地址、密钥）后保存副本，并在您保存前显示它。
- **硬币声音：** EricsSoundschmiede 在 [Freesound](https://freesound.org/people/EricsSoundschmiede/sounds/709261/) 上的 "Coin Flip"，CC0（公有领域）；参见 [SOUND-LICENSE.txt](SOUND-LICENSE.txt)。内置于应用中。

**所有功能默认均为关闭状态。** 首次打开设置时，所有开关均处于关闭状态，且在你点击任何操作之前，应用不会连接网络。**互联网**（设置 → AI/互联网）默认关闭，**谁回答 ✨** 默认为 **关闭**，**备份** 处于关闭状态，未设置任何键盘快捷键，且日志仅保存在此计算机上。主题将跟随设备的光色/深色设置，直到你手动选择为止。

## 下载并运行

### Windows 10 / 11 (64位)
1. 从[最新发行版](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest)下载 **`aGoldenTimer.exe`**。
2. 运行它。无需安装。
3. 该文件未进行代码签名（每年需付费），因此 Windows 可能会提示 *"Windows 已保护你的电脑"*：请点击 **更多信息 → 仍要运行**。若要确认该文件确实由本代码构建，请参阅[自行检查](#checking-it-yourself)。

### Linux（64 位）
> **Linux 文件暂时下架。** 版本 1.10 的文件已于 2026 年 12 月 22 日下架，因为约 70 个病毒扫描程序中有 1 个将其标记。这看起来是误报，但在找到并修复原因之前不会重新上架。文件恢复后，以下步骤即可再次使用。[详情](https://github.com/SirGoldenTaco/agoldentimer-public/releases/tag/v1.10)。

1. 从[最新发行版](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest)下载 **`aGoldenTimer.AppImage`**。
2. 使其可执行：右键 → 属性 → *允许作为程序执行*，或运行 `chmod +x aGoldenTimer.AppImage`。
3. 打开它。无需安装，无需管理员权限。如果无法打开，请从终端启动以查看原因；某些系统需要 FUSE 2 才能运行 AppImage（Ubuntu 24.04 或更高版本：`sudo apt install libfuse2t64`）。

### Android 7 或更新版本
1. 在手机上从 [最新发行版](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) 下载 **`aGoldenTimer.apk`**。
2. 打开它，并在 Android 提示时允许浏览器安装应用。
3. 安装。更新仅来自此仓库。

或者从 [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) 安装，它会安装并更新所有 aGolden 应用。

.exe 和 AppImage 可以从你放置它们的任何文件夹运行，并且你可以随时移动它们：应用保留的内容位于其自己的文件夹中（参见 [它在哪里保存内容](#where-it-keeps-things)），绝不在旁边。

## 数据存放位置

- **Windows:** 应用保留的所有内容都位于您 Windows 账户下的一个文件夹中：`C:\Users\<you>\aGolden\aGoldenTimer`：
  `Settings`（您的计时器、闹钟、日志和设置，如果您添加了密钥和密码，它们会被加密存储，以及包含其自身错误的 `logs`）、`Files`（您保存的内容）、`Backups`（仅当您使用备份时）以及，如果应用需要辅助程序，`bin`（每次启动前都会与其
  SHA-256 进行校验；不会从临时文件夹运行任何内容）。只有您的账户可以打开它，因此共享 PC 上的每个账户都有自己独立的文件夹。
- **Linux:** 相同，位于 `~/aGolden/aGoldenTimer`。
- **Android:** 计时器和设置保留在应用内部；您保存的文件位于 `Documents/aGoldenApps/aGoldenTimer`。
- **.exe（或 AppImage）可以放在任何文件夹中**，并且您可以随时移动它：没有任何内容依赖于它的位置。它永远不会自行移动。设置 → **应用位置** → **移动…** 可以为您完成此操作：它将文件复制到您选择的文件夹，
  将 *随 Windows 启动* 和您的快捷方式（桌面、开始菜单、任务栏）指向新文件，从新位置启动并删除旧文件。您的计时器、日志和设置将保留在原处。
- **密钥和密码（WebDAV 和备份密码，以及如果您添加的 AI 密钥）以加密方式保存：** 在 Windows 上使用 Windows 为账户提供的保护（DPAPI），在 Linux 上使用系统密钥环（如果没有密钥环：仅在应用运行期间保存，因此下次您需要重新输入）。

### 在电脑上从早期版本（1.3 或更早）升级

早期版本将数据保存在其他位置。首次打开此版本时，它会从该位置复制您的计时器、日志和设置，并保持旧文件夹原封不动：

- **Windows：** `%APPDATA%\aGoldenTimer.exe`（在文件资源管理器地址栏中输入该路径）。
- **Linux：** `~/.local/share/aGoldenTimer`。

一旦新版本显示了您的计时器和日志，该旧文件夹将不再使用，可以删除。下载包比之前更大（该应用现在与其他 aGolden 应用运行在相同的 shell 中）。

## 它在你的电脑上会动什么

### Windows
| | |
|---|---|
| **读取** | 仅读取自身数据，以及您为闹钟选择的音频文件。当启动设置打开时：会读取其他 aGolden 应用的 `Settings\look.json`（它们的主题、语言、aGoldenHub 栏和窗口开关），以提供**从另一个 aGolden 应用导入设置**；不读取它们的其他任何内容。 |
| **来自 aGoldenHub 的笔记** | 在应用运行期间，它大约每秒两次检查自身 `Settings` 文件夹中的两个小型笔记文件：`quit.txt`，由 [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) 在更新、卸载或关闭应用前留下，或者当您选择其**强制关闭**时由本应用的第二个副本留下（此时已打开的副本将以正常方式退出）；以及 `raise.txt`，由 aGoldenHub 在您点击已打开的应用时留下（应用会置于前台）。应用会删除该笔记且不从中读取任何内容；启动时也会删除遗留的笔记。没有任何内容会上传到网络。 |
| **写入** | `C:\Users\<you>\aGolden\aGoldenTimer\Settings`（计时器、闹钟、日志、设置、包含本应用主题、语言和窗口开关的 `look.json`、包含其自身错误的 `logs`）以及旁边的 `Files`（您保存的内容）。当备份开启时：旁边的 `Backups`，以及您选择的位置。当您选择的更新安装时：新的 `.exe` 位于旧文件旁边，由 Windows 自身的命令提示符就地替换（参见[弹窗和命令窗口](#pop-ups-and-command-windows)）。使用**移动…**时：`.exe` 位于您选择的文件夹中（旧文件随后会被删除）。 |
| **对 Windows 的更改** | 仅当您开启*随 Windows 启动*时：在您的用户启动列表中增加一个条目（任务管理器 → 启动应用），关闭时会移除。**移动…**会将该条目以及您自己的快捷方式（桌面、开始菜单、任务栏）指向移动后的文件。您设置的键盘快捷键在应用运行期间通过 Windows 自身的快捷键服务注册，并在应用退出时释放。 |
| **管理员权限** | 从不请求。 |

### Linux
| | |
|---|---|
| **读取** | 仅读取自身数据，以及您为闹钟选择的音频文件。启动设置打开时：会读取其他 aGolden 应用的 `Settings/look.json`，以提供**从另一个 aGolden 应用导入设置**选项；不读取它们的其他任何内容。 |
| **写入** | `~/aGolden/aGoldenTimer/Settings`（计时器、闹钟、日志、设置、`look.json`、`logs`）及其旁边的 `Files`。开启备份时：它们旁边的 `Backups`，以及您选择的位置。在您选择的更新安装期间：新的 `.AppImage` 会放在旧的旁边，并就地替换。使用**移动…**时：AppImage 会放在您选择的文件夹中（旧的随后会被删除）。 |
| **对系统的更改** | 仅当您开启*登录时启动*时：在 `~/.config/autostart` 中创建一个文件，关闭时删除（**移动…**会将其指向移动后的文件）。您设置的键盘快捷键会在应用运行期间注册到桌面自身的快捷键服务中。 |
| **管理员权限** | 从不请求。 |

### Android
| | |
|---|---|
| **读取** | 仅读取其自身数据以及您选择的声音文件。 |
| **写入** | 其自身的私有存储；您保存在 `Documents/aGoldenApps/aGoldenTimer` 中的文件。 |
| **权限** | 互联网；前台服务和通知（运行中的计时器和闹钟）；精确闹钟；全屏闹钟；显示在其他应用上方（浮动气泡，*Pop up on top*）；振动；开机自启（重启后恢复您的闹钟）；安装其自身更新（Android 会询问）。 |
| **Root（可选）** | 仅在您允许时：在手机重启后重新打开应用，或在计时器运行期间应用被关闭时重新打开（`am start`）。 |

## 它通过互联网发送的内容

**本身：** 无。它只在你按下 *Check for updates*（Windows 和 Linux）或下拉刷新（Android）时检查更新，或者如果你开启了 *应用启动时检查更新*，则每次打开时检查。更新仅在你按下 **Install now** 时下载，或者如果你开启了 *自动安装更新*（针对启动时的检查）或 *Install right away when I press Check for updates*（针对你手动发起的检查），则自动下载。

其他所有内容仅在你使用相应功能时发生：

- **更新检查：** Windows 和 Linux：`github.com`：指向此仓库“最新发行版”地址（即最新版本）的位置，以及当你按下 **Install now** 时文件的直接下载链接。GitHub 不会将这两者计入其每小时限制；如果它显示“太多”，应用会告诉你重试的时间。Android：`api.github.com` 上此仓库的最新发行版，以及当你按下 **Install now** 时 `github.com` 上文件的下载链接。
- **字体：** 无。Alfa Slab One、Barlow 和 JetBrains Mono 已内置于应用中（SIL 开放字体许可证，参见 [FONTS-LICENSE.md](FONTS-LICENSE.md)）。
- **WebDAV / Nextcloud**（Windows 和 Linux），仅当你开启了使用 WebDAV 位置的备份且互联网已开启时：备份副本，发送到你输入的地址（必须以 `https://` 开头）。
- **AI 服务**（设置 → AI/Internet，初始为 关闭）。此应用没有 ✨ 按钮，也从不向 AI 提问。如果你在那里选择了一个服务，卡片只会请求其模型列表（OpenRouter、Other service、On this PC），并且当你按下 *Test the connection* 时，发送一个带有你密钥的简短测试。**Claude:** `api.anthropic.com`；**OpenRouter:** `openrouter.ai`；**Other service:** 你输入的地址；**On this PC (Ollama):** `127.0.0.1:11434`，这永远不会离开你的计算机。

- **aGoldenHub 卡片和栏**（设置 → aGoldenHub）：卡片显示其他公共 aGolden 应用之一，并带有指向
  [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) 的链接；**Show the aGoldenHub bar at the bottom of the app**（初始为关闭）会添加一个用于浏览它们的栏。两者都是
  纯链接：在你点击其中一个之前，不会加载或发送任何内容。

这是代码中地址的完整列表。没有账户、没有广告、没有分析功能，也没有日志服务器。当 **Internet** 为 关闭 时（设置 → AI/Internet，初始为关闭），只有更新检查可以联网，且仅如上所述。

## 弹窗与命令窗口

每个问题和消息都是应用自身的弹窗，拥有独立的外观。命令窗口仅在两种情况下显示，并且应用内的弹窗会先说明这一点及其作用：当更新正在安装时（**Update to v…**、**Force update**，或**Install right away when I press Check for updates**：Windows 自身的命令提示符会等待应用关闭，将新版本替换旧的 .exe，重新打开应用并自行关闭），以及在危险区域执行 **Reset the app** / **Uninstall** 时（在应用关闭后完成操作）。

**Force close**（当已有一个实例正在运行时，再次打开第二个实例会提供此选项）：如果正在运行的实例以管理员身份运行且 Windows 拒绝关闭它，弹窗会说明这一点并先询问。只有在点击 **Yes** 后，应用才会启动一次 Windows PowerShell（无窗口），向 Windows 请求管理员权限（Windows 会显示其自身的询问）并关闭该实例；不会执行其他任何操作。**No** 则保持现状。

**Quit …?** 询问（在 **Ask before quitting** 开启时显示）包含一个 **Don't ask again** 复选框：勾选它并点击 **Quit** 会关闭 **Ask before quitting**，而 设置 会将其重新开启。其他弹窗没有此类复选框；危险区域以及任何移动或删除文件的操作每次都会询问。

## 自行验证

- **代码：** 应用运行的所有内容都在此仓库中（Windows 和 Linux 使用 `desktop/`，Android 使用 `app/`）。
- **由 GitHub 构建：** 每个版本都由 GitHub Actions 基于此代码（[`.github/workflows/build.yml`](.github/workflows/build.yml)）在 GitHub 自己的机器上生成；没有任何内容是通过手动上传的。每个版本都会注明提交并链接到确切的构建。
- **签名证明：** GitHub 会对生成每个文件的构建进行签名记录。使用 [GitHub CLI](https://cli.github.com)：

  ```
  gh attestation verify aGoldenTimer.exe -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.apk -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.AppImage -R SirGoldenTaco/agoldentimer-public
  ```

- **SHA-256 和 VirusTotal：** 每个版本都会列出每个文件的 SHA-256，并链接其 VirusTotal 扫描结果（约 70 个杀毒引擎）。
- **无日志服务器：** 该应用没有用于发送日志或报告的地址。
- **Android 签名密钥** 仅属于 aGolden 公共版本；其证书未命名任何个人（`CN=aGolden public edition`）。
- **自行构建：** fork 该仓库并运行 *Build apps* 工作流，或在您的电脑上：

  Windows (Node.js 22):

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

> ⚠️ **重置应用** 和 **卸载** 无法撤销：它们会删除您的计时器、闹钟、其日志及其设置，包括其密钥和错误日志。除非您勾选下方的复选框，否则**您保存的文件会保留**，备份的副本（`Backups`，以及您选择的位置）也会保留：如果您希望它们消失，请自行删除。

**从应用内：** 设置 → **危险区域**（深红色，默认折叠，需展开）。按按钮 3 次，然后应用
会再次询问并准确显示哪些内容会被删除、哪些会保留；除非您点击“是”，否则不会发生任何操作。

- **重置应用** 会清空其 `Settings` 文件夹并重新打开它。
- **卸载** 会移除其 `Settings` 和 `bin`、其快捷方式以及开机自启（Linux：登录时启动），然后告诉您
  .exe 的位置（仅当它位于应用文件夹内时才会被删除；否则请自行删除）。
  **您保存的文件会保留**，除非您勾选 **同时删除我保存的文件（N 个文件，X MB）**（初始状态未勾选）。您自行选择的文件夹始终会保留，如果 `Backups` 包含副本，它也会保留（弹窗会在 *这些会保留* 下列出它）。仅当应用文件夹内没有其他内容时，该文件夹才会被删除。

**手动操作：**

**Windows：** 关闭它（包括从托盘关闭），然后删除您放置的 `aGoldenTimer.exe`，接着删除 `C:\Users\<you>\aGolden\aGoldenTimer`
（其 `Files` 文件夹包含您保存的内容，`Backups` 包含备份的副本：如果您想保留它们，请保留）。如果您开启了 *随 Windows 启动*，请先将其关闭。如果早期版本的 `%APPDATA%\aGoldenTimer.exe` 文件夹仍然存在，也可以将其删除。

**Linux：** 关闭它（包括从托盘关闭），然后删除 `aGoldenTimer.AppImage`，接着删除 `~/aGolden/aGoldenTimer`（如果早期版本的 `~/.local/share/aGoldenTimer` 仍然存在，也请删除）。如果您开启了 *登录时启动*，
请先将其关闭（或删除 `~/.config/autostart` 中的相应文件）。

**Android：** 设置 → 危险区域 → **卸载**（带有相同的复选框：勾选后，您在
`Documents/aGoldenApps/aGoldenTimer` 中保存的文件会立即被删除，即使您随后取消 Android 自身的卸载），或者像任何应用一样卸载它（长按其图标 → 卸载）：其设置和密钥会随之删除；您在
`Documents/aGoldenApps/aGoldenTimer` 中保存的文件会保留。

## 注意事项

- Windows 10 / 11 (64位)、Linux (64位) 以及 Android 7 或更高版本。
- 在 Android 上，即使应用已关闭，闹钟也会响起；在 Windows 和 Linux 上，应用必须处于运行状态（在托盘区运行即可）。
- 备份、日志、**应用所在位置**、小窗口、任务栏计时器和键盘快捷键仅在 Windows 和 Linux 上可用。
- 这是一个业余项目，按原样提供，不提供任何保修。
- 发现 bug？[提交 issue](../../issues/new/choose)（请勿包含个人详细信息）。遇到安全问题？请参阅 [SECURITY.md](.github/SECURITY.md)。

## 更新内容

参见 [CHANGELOG.md](CHANGELOG.md)。每次发布还会列出自上次发布以来更改的文件，并附有逐行比较的链接。

## 许可证

[MIT](LICENSE).

## 关于

计时器、秒表、闹钟、随机计时器、抛硬币、掷骰子以及可供选择的列表，支持 Windows、Linux 和 Android。所有数据均保留在您的设备上。无需账户，无追踪。
