<!-- source-sha256: 79ae1c043eba983b9857cd87f9ee4b29e338df66091367e6360342478c11bf40 -->
> このページは機械翻訳されており、誤りが含まれている可能性があります。英語のページが基準です: [README.md](README.md)

# aGoldenTimer

Windows、Linux、Androidで利用できるタイマー、アラーム、ランダムタイマー、コインフリップ、サイコロ。すべてのデータはデバイス内に保存されます。

無料でオープンソースです。ダウンロードは、このリポジトリのコードからGitHubによってビルドされており、ご自身で確認できます（[ご自身で確認する](#checking-it-yourself) を参照）。

## Languages

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15言語：英語、フランス語、スペイン語、ドイツ語、ポルトガル語 (ブラジル)、イタリア語、オランダ語、ポーランド語、ロシア語、
ウクライナ語、トルコ語、日本語、韓国語、簡体中文、繁体中文。 英語以外の言語はローカルAIモデルで翻訳され、その後チェックされました。数行は英語のままであったり、少し不自然に読める場合があります。修正は大歓迎です（issueを開いてください）。

アプリは、デバイスに設定されている言語で起動し、設定されていない場合は英語で起動します。**設定 → 言語** でいつでも変更できます。検索ボックス付きの折りたたみ可能なメニューで、各言語はそれぞれの言語名で表示されます。すべてのテキストはアプリ自体に保存されています (`app/src/main/assets/lang/`)。オンラインで翻訳されるものも、ダウンロードされるものもありません。

## スペシャルサンクス

- **Leyley** ([@blankedblaze-a11y](https://github.com/blankedblaze-a11y)): 人間の脳、テストとアイデア
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): 人間の脳、テストとアイデア
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): 人間の脳、テストとアイデア
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): 人間の脳、テストとアイデア

## プレビュー

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-coin-dark.png"><img src="docs/screenshots/timer-coin-dark.png" width="420" alt="コイン、サイコロ、ランダムタイマー"></a><br><b>コイン、サイコロ、ランダムタイマー</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-timers-light.png"><img src="docs/screenshots/timer-timers-light.png" width="420" alt="タイマーとログ"></a><br><b>タイマーとログ</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-settings-dark.png"><img src="docs/screenshots/timer-settings-dark.png" width="420" alt="設定（すべてのオプション）"></a><br><b>設定（すべてのオプション）</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-phone-amoled.png"><img src="docs/screenshots/timer-phone-amoled.png" width="220" alt="Android の場合（AMOLED）"></a><br><b>Android の場合（AMOLED）</b></td></tr>
</table>

<sub>これらのスクリーンショットは、このコードから生成されたアプリ自身のインターフェースです（名前の横にある小さな *Web* / *Android* ラベルは、それらを取得したプレビューモードを示しています）。</sub>

## 初回起動

初めて起動する時 (およびアップデート後に一度)、短い**初期設定**が設定項目を一つずつ画面で案内します。変更しない限り何も変わりません。**初期設定をスキップ**すると、すべてデフォルトのままになり、設定 → 初期設定 → **初期設定を再実行**で再度表示できます。**終了前に確認** (設定、オフ) を有効にすると、Xボタンや終了時に確認ダイアログが表示されます。

## どのような機能がありますか

- **コイン投げとサイコロ:** d3～d20: 表か裏かを選択、*3回勝負*、内蔵のコイン音または独自の音、統計と過去10回の投げ/転がし結果。
- **ランダムタイマー:** 最短時間と最長時間の間のどこかで発動 (クイック範囲: 5～20秒、30秒～3分、1～10分、10～30分)。 オプション: 時間を非表示、自動繰り返し、コイン投げまたはサイコロで勝ったときに開始。
- **タイマー:** 複数同時実行、プリセット (休憩、昼食、ランダム、カスタム)、カテゴリとメモ。 独自のプリセット用に *プリセットとして保存*。
- **アラーム:** 時間と曜日で設定。 アプリが閉じている場合でも鳴ります。
- **タイマーログ:** タイマー実行履歴を日付別にグループ化、検索、カテゴリ、アーカイブ、*CSVとしてコピー*、および *カテゴリ別の時間* グラフ。
- **時間切れ時:** 画面を点滅、最前面にポップアップ、バイブレーションのみ、独自のアラーム音 (順番またはランダム)、アラーム音量。
- **タイマー実行中:** 画面を点灯状態に保つ、トレイオプション (WindowsとLinux)。 アプリが閉じている場合に再起動、フローティングバブル、ホーム画面ウィジェット (Androidのみ: PCではこれらのスイッチは表示されません)。
- **キーボード:** **Space** でコイン投げ/サイコロ、**Enter** でタイマーの開始/停止。
- **アップデート:** *アップデートを確認* (Windows) またはプルダウン (Android)。 見つかった場合: **今すぐインストール** または **後で**。 クリックなしでダウンロードは行われません。 *アプリ起動時にアップデートを確認* および *アップデートを自動的にインストール* はオプション (オフ)。 両方をオンにすると、アプリ起動時にアップデートが見つかった場合に、ボタンを押さずにインストールされます。 *アップデートを確認を押したときにすぐにインストール* (設定 → アップデート、オフ) は、あなたが開始したチェックで見つかったバージョンをインストールします。
- **Windowsと同時に起動** (Linux: *ログイン時に起動*、オプション、オフ): ログイン時に非表示で開きます。
- **外観:** ライト、ダーク、AMOLEDテーマ、テキストサイズ。
- **コイン音:** EricsSoundschmiedeによる「Coin Flip」を[Freesound](https://freesound.org/people/EricsSoundschmiede/sounds/709261/)で公開、CC0 (パブリックドメイン)。 アプリに組み込まれています。 [SOUND-LICENSE.txt](SOUND-LICENSE.txt)を参照してください。

**すべてオフで開始されます。** 設定のすべてのスイッチは、初めてアプリを開いたときにオフになっており、何かを押すまでアプリはオンラインになりません。 テーマは、プリセットを選択するまで、デバイスのライト/ダーク設定に従います。

## ダウンロードと実行

### Windows 10 / 11 (64-bit)
1. [最新リリース](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest)から **`aGoldenTimer.exe`** をダウンロードします。
2. 実行します。インストールは不要です。
3. ファイルにコード署名がないため（毎年費用がかかります）、Windows が *"Windows があなたの PC を保護しました"* と表示する場合があります。**詳細情報 → それでも実行する** をクリックしてください。ファイルが本当にこのコードからビルドされたものであることを確認するには、[自分で確認する](#checking-it-yourself) を参照してください。

### Linux (64-bit)
1. [最新リリース](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest)から **`aGoldenTimer.AppImage`** をダウンロードします。
2. 実行可能にします: 右クリック → プロパティ → *ファイルを実行可能として許可*, または `chmod +x aGoldenTimer.AppImage`。
3. 開きます。インストールは不要で、管理者権限も必要ありません。開かない場合は、ターミナルから起動して理由を確認してください。一部のシステムでは、AppImage用にFUSE 2が必要になる場合があります (Ubuntu 24.04以降: `sudo apt install libfuse2t64`)。

### Android 7 以降
1. **`aGoldenTimer.apk`** を [最新リリース](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) からスマートフォンにダウンロードします。
2. アプリのインストールを許可するために、Android が尋ねたときにブラウザで許可してください。
3. インストールします。アップデートは、このリポジトリからのみ提供されます。

または、すべての aGolden アプリをインストールおよびアップデートする [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) からインストールすることもできます。

.exe と AppImage は、配置したどのフォルダーからでも実行でき、いつでも移動できます。アプリが保持するデータは、
独自のフォルダー ( [データの保存場所](#where-it-keeps-things) を参照) に保存され、アプリの隣には保存されません。

## どこに保存するか

- **Windows:** アプリケーションが保存するものはすべて、あなたの Windows アカウントにある 1 つのフォルダ `C:\Users\<you>\aGolden\aGoldenTimer` に保存されます:
  `Settings` (タイマー、アラーム、ログ、設定)、`Files` (保存したもの)、そしてアプリケーションがヘルパープログラムを必要とする場合、`bin` (起動するたびに SHA-256 でチェックされます。一時フォルダから実行されることはありません)。あなたのユーザーアカウントのみが開くことができ、共有 PC の各アカウントはそれぞれ固有のフォルダを持ちます。
- **Linux:** 同様に、`~/aGolden/aGoldenTimer` に保存されます。
- **Android:** タイマーと設定はアプリケーション内に保存され、保存したファイルは `Documents/aGoldenApps/aGoldenTimer` に保存されます。
- **.exe (または AppImage) は任意のフォルダに配置でき**、いつでも移動できます: どこに配置されても依存関係はありません。アプリケーション自身は決して移動しません。

### パソコンで以前のバージョン（1.3 以前）から移行する場合

以前のバージョンは、データを別の場所に保存していました。このバージョンを初めて開くと、タイマー、ログ、設定をそこからコピーし、古いフォルダーはそのまま残します。

- **Windows:** `%APPDATA%\aGoldenTimer.exe` (ファイルエクスプローラーのアドレスバーにこれを入力してください)。
- **Linux:** `~/.local/share/aGoldenTimer`.

新しいバージョンでタイマーとログが表示されたら、古いフォルダーはもう使用されず、削除できます。ダウンロードサイズは以前よりも大きくなっています (このアプリは他の aGolden アプリと同じシェルで実行されます)。

## PCで変更される箇所

### Windows
| | |
|---|---|
| **読み込むデータ** | 自身のデータのみ、およびアラーム用に選択したサウンドファイル。 |
| **aGoldenHubからのメモ** | アプリが実行中は、約2秒ごとに自身の `Settings` フォルダ内に2つの小さなメモファイル (`quit.txt` と `raise.txt`) がないか確認します。`quit.txt` は、[aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) がアプリを更新、アンインストール、または閉じる前に、またはこのアプリの別のコピーが **強制終了** を選択した場合に残されます (開いているコピーは通常の方法で終了します)。`raise.txt` は、aGoldenHubでアプリが既に開いている状態でクリックされた場合に残されます (アプリが前面に表示されます)。アプリはメモを削除し、その内容を読み取りません。また、起動時に残っているメモも削除します。オンラインに接続することはありません。 |
| **書き込むデータ** | `C:\Users\<you>\aGolden\aGoldenTimer\Settings` (タイマー、アラーム、ログ、設定) およびその隣の `Files` (保存したもの)。更新を選択した場合: 新しい `.exe` が古い `.exe` の隣にインストールされ、Windows自身のコマンドプロンプトによって置き換えられます ( [ポップアップとコマンドウィンドウ](#pop-ups-and-command-windows) を参照)。 |
| **Windowsへの変更** | *Windows起動時に開始* をオンにした場合のみ: ユーザーのスタートアップリストに1つのエントリが追加されます (タスクマネージャー → スタートアップアプリ)。オフにすると削除されます。 |
| **管理者権限** | 求められることはありません。 |

### Linux
| | |
|---|---|
| **読み取り** | 自身のデータと、アラーム用に選択したサウンドファイルのみ。 |
| **書き込み** | `~/aGolden/aGoldenTimer/Settings` (タイマー、アラーム、ログ、設定) と、その隣の `Files`。アップデートを選択した場合: 新しい `.AppImage` が古いものの隣にインストールされ、置き換えられます。 |
| **システムへの変更** | *ログイン時に起動* をオンにした場合のみ: `~/.config/autostart` 内の 1 つのファイル。オフにすると削除されます。 |
| **管理者権限** | 決して要求しません。 |

### Android
| | |
|---|---|
| **読み取り** | 自身のデータと、選択したサウンドファイルのみ。 |
| **書き込み** | 自身のプライベートストレージ、および `Documents/aGoldenApps/aGoldenTimer` に保存したファイル。 |
| **権限** | インターネット; フォアグラウンドサービスと通知 (タイマーとアラームの実行); 正確なアラーム; フルスクリーンアラーム; 他のアプリの上に表示 (フローティングバブル、*最前面に表示*); 振動; 起動時に実行 (再起動後にアラームを復元); 自身のアップデートをインストール (Android が要求します)。 |
| **Root (オプション)** | 許可した場合のみ: 電話が再起動した場合、またはタイマーが実行中にアプリが閉じられた場合にアプリを再起動します (`am start`)。 |

## 何をインターネットに送信するか

**単体では:** 何も送信しません。*アップデートを確認* (Windows と Linux) またはプルダウン (Android) を押した場合、または *アプリ起動時にアップデートを確認* を有効にしている場合にのみ、アップデートの確認を行います。アップデートは、**今すぐインストール** を押した場合、または *アプリ起動時のアップデートを自動的にインストール* (起動時の確認用) または *アップデートを確認したときにすぐにインストール* (手動で開始した確認用) を有効にしている場合にのみダウンロードされます。

それ以外は、機能を使用した場合にのみ発生します。

- **アップデート確認:** `github.com`: このリポジトリの「最新リリース」アドレスが指す場所 (つまり最新バージョン) と、**今すぐインストール** を押したときのファイルのプレーンなダウンロードリンクです。GitHub はこれらどちらも時間制限にカウントしません。もし「多すぎます」と表示された場合は、アプリが再試行する時間を通知します。
- **フォント:** ありません。Alfa Slab One、Barlow、JetBrains Mono はアプリに組み込まれています (SIL Open Font License、[FONTS-LICENSE.md](FONTS-LICENSE.md) を参照)。

- **aGoldenHub カードとバー** (設定 → aGoldenHub): カードは他の公開されている aGolden アプリのいずれかを表示し、[aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) へのリンクがあります。**アプリの下部に aGoldenHub バーを表示** (最初はオフ) を有効にすると、それらを通過するバーが追加されます。どちらもプレーンなリンクです。クリックするまで何もロードまたは送信されません。

これがコード内のアドレスの完全なリストです。アカウント、広告、分析、ログサーバーはありません。

## ポップアップとコマンドウィンドウ

すべての質問とメッセージは、アプリ独自のポップアップで、独自の表示形式になります。コマンドウィンドウが表示されるのは2つの場合のみで、その前にアプリ内のポップアップで、何が行われるかが通知されます。アップデートのインストール時（**バージョン…へのアップデート**、**強制アップデート**、または **アップデート確認時にすぐにインストール**：Windowsのコマンドプロンプトはアプリが閉じるのを待ち、古い.exeを新しいバージョンに置き換え、アプリを再度開き、自身を閉じます）、および危険地帯の**アプリをリセット** / **アンインストール**時（アプリが閉じたら作業を完了します）。

**強制終了**（すでに1つ開いている状態で2つ目のコピーを開いた場合に表示）：開いているコピーが管理者として実行されており、Windowsが閉じない場合、ポップアップでその旨を通知し、最初に確認します。**はい**と答えた後でのみ、アプリは一度だけウィンドウなしでWindows PowerShellを起動し、Windowsに管理者権限を要求します（Windowsが独自の質問を表示します）そして、そのコピーを閉じます。それ以上の処理は行われません。**いいえ**を選択すると、すべて元の状態のままになります。

**終了しますか？**という質問（**終了前に確認**がオンになっている場合に表示）には、**今後尋問しない**というチェックボックスがあります。これにチェックを入れて**終了**ボタンを押すと、**終了前に確認**がオフになり、設定で再度オンにすることができます。他のポップアップにはこのようなチェックボックスはなく、危険地帯やファイル移動/削除を行うものは、毎回確認を求めます。

## 自分で確認する

- **The code:** アプリが動作するすべてのコードはこのリポジトリにあります (`desktop/` は Windows および Linux 用、`app/` は Android 用です)。
- **Built by GitHub:** すべてのリリースは、このコードから GitHub Actions によって作成されます ([`.github/workflows/build.yml`](.github/workflows/build.yml))。GitHub 自身のマシン上でビルドが行われ、手動でアップロードされることはありません。各リリースには、コミット名と正確なビルドへのリンクが含まれています。
- **Signed attestations:** GitHub は、どのビルドが各ファイルを作成したかの記録に署名します。 [GitHub CLI](https://cli.github.com) を使用すると:

  ```
  gh attestation verify aGoldenTimer.exe -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.apk -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.AppImage -R SirGoldenTaco/agoldentimer-public
  ```

- **SHA-256 と VirusTotal:** 各リリースでは、各ファイルの SHA-256 ハッシュ値と、VirusTotal スキャンへのリンク（約 70 のウイルス対策エンジン）が記載されています。
- **ログサーバーはありません:** このアプリはログやレポートを送信する宛先を持っていません。
- **Android 署名キー** は、aGolden パブリックエディション専用のものであり、証明書に個人名 (`CN=aGolden public edition`) は含まれません。
- **自分でビルドする:** リポジトリをフォークして *Build apps* ワークフローを実行するか、PC 上で以下を実行します。

  Windows (Node.js 22):

  ```
  cd desktop
  xcopy /E /I ..\app\src\main\assets web
  npm install
  npm run dist
  ```

Linux (Node.js 22):

  ```
  cd desktop
  cp -r ../app/src/main/assets web
  npm install
  npm run dist:linux
  ```

Android (JDK 17、Android SDK、Gradle 8.9):

  ```
  gradle :app:assembleRelease
  ```

## Removing it

> ⚠️ **Reset the app** と **Uninstall** は元に戻せません: タイマー、アラーム、ログ、設定が削除されます。**保存したファイルは残ります**が、以下のチェックボックスにチェックを入れると削除されます。

**アプリ内:** Settings → **Danger zone** (濃い赤色で、開くまで折りたたまれています)。ボタンを3回押すと、アプリがもう一度確認し、削除されるものと残るものを正確に表示します。Yes と言わない限り、何も起こりません。

- **Reset the app** は `Settings` フォルダを空にして、再度開きます。
- **Uninstall** は `Settings` と `bin`、ショートカット、そして Windows の起動時 (Linux: ログイン時) に登録されているものを削除し、.exe ファイルの場所を教えてくれます (これもアプリのフォルダ内にある場合にのみ削除されます。それ以外の場合は自分で削除してください)。**保存したファイルは残ります**が、**Also delete my saved files (N files, X MB)** (デフォルトではチェックされていません) にチェックを入れると削除されます。自分で選択したフォルダは常に残ります。アプリのフォルダは、中に何も残っていない場合にのみ削除されます。

**手動で:**

**Windows:** 閉じます (トレイからも) そして `aGoldenTimer.exe` をどこに置いたか削除し、次に `C:\Users\<you>\aGolden\aGoldenTimer` (その `Files` フォルダには保存したファイルがあります: 必要であれば保持してください)。*Start with Windows* をオンにしている場合は、最初にオフにしてください。以前のバージョンの `%APPDATA%\aGoldenTimer.exe` フォルダも、まだ存在する場合は削除できます。

**Linux:** 閉じます (トレイからも) そして `aGoldenTimer.AppImage` を削除し、次に `~/aGolden/aGoldenTimer` (および以前のバージョンの `~/.local/share/aGoldenTimer`、まだ存在する場合)。*Start when I sign in* をオンにしている場合は、最初にオフにしてください (または `~/.config/autostart` 内のファイルを削除してください)。

**Android:** Settings → Danger zone → **Uninstall** (同じチェックボックスがあります: チェックを入れると、`Documents/aGoldenApps/aGoldenTimer` 内の保存したファイルがすぐに削除されます。Android 自身のアンインストールをキャンセルしても削除されます)、または、他のアプリと同様にアンインストールします (アイコンを長押し → Uninstall): 設定とキーは削除されます。保存したファイルは `Documents/aGoldenApps/aGoldenTimer` に残ります。

## 注意事項

- Windows 10 / 11 (64ビット)、Linux (64ビット)、Android 7 以降。
- Android ではアプリを閉じているときにアラームが鳴ります。Windows と Linux では、アプリが実行されている必要があります (トレイ内でも可)。
- 趣味のプロジェクトであり、現状有姿で、保証はありません。
- バグを見つけましたか？ [Issue を開いてください](../../issues/new/choose) (個人情報は含めないでください)。セキュリティ上の問題ですか？ [SECURITY.md](.github/SECURITY.md) を参照してください。

## 変更点

[CHANGELOG.md](CHANGELOG.md) を参照してください。各リリースには、前のリリースから変更されたファイルの一覧と、行ごとの比較へのリンクも含まれています。

## Licence

[MIT](LICENSE).

## About

Windows、Linux、Android で動作するタイマー、アラーム、ランダムタイマー、コインフリップ、サイコロ。すべてデバイス上に保存されます。アカウントやトラッキングはありません。 ⏰✨
