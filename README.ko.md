<!-- source-sha256: 79ae1c043eba983b9857cd87f9ee4b29e338df66091367e6360342478c11bf40 -->
> 이 페이지는 기계 번역되었으며 오류가 있을 수 있습니다. 영어 페이지가 기준입니다: [README.md](README.md)

# aGoldenTimer

Windows, Linux, Android에서 타이머, 알람, 무작위 타이머, 동전 던지기, 주사위를 사용할 수 있습니다. 모든 데이터는 기기 내에 저장됩니다.

무료 및 오픈 소스입니다. 다운로드는 이 저장소의 코드로 GitHub에서 빌드되며, 직접 확인할 수 있습니다 ([직접 확인하기](#checking-it-yourself)).

## Languages

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15개 언어: English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 및 繁體中文. English를 제외한 모든 언어는 로컬 AI 모델로 번역된 후 확인되었습니다. 몇몇 문장은 영어로 남아 있거나 약간 어색하게 읽힐 수 있습니다. 수정 사항은 언제든지 환영합니다 (이슈를 열어주세요).

앱은 장치에 해당 언어가 설정되어 있는 경우 해당 언어로 열리고, 그렇지 않은 경우 영어로 열립니다. **설정 → 언어**에서 언제든지 변경할 수 있습니다. 접을 수 있는 메뉴에 검색 상자가 있으며, 각 언어는 해당 언어 이름으로 표시됩니다. 모든 텍스트는 앱 자체에 포함되어 있습니다 (`app/src/main/assets/lang/`): 온라인으로 번역되는 내용도 없고 다운로드되는 내용도 없습니다.

## 특별 감사

- **Leyley** ([@blankedblaze-a11y](https://github.com/blankedblaze-a11y)): 인간 두뇌, 테스트 및 아이디어 제공
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): 인간 두뇌, 테스트 및 아이디어 제공
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): 인간 두뇌, 테스트 및 아이디어 제공
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): 인간 두뇌, 테스트 및 아이디어 제공

## 미리 보기

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-coin-dark.png"><img src="docs/screenshots/timer-coin-dark.png" width="420" alt="Coin, dice and random timer"></a><br><b>동전, 주사위 및 임의 타이머</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-timers-light.png"><img src="docs/screenshots/timer-timers-light.png" width="420" alt="Timers and log"></a><br><b>타이머 및 기록</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-settings-dark.png"><img src="docs/screenshots/timer-settings-dark.png" width="420" alt="Settings (every option)"></a><br><b>설정 (모든 옵션)</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-phone-amoled.png"><img src="docs/screenshots/timer-phone-amoled.png" width="220" alt="On Android (AMOLED)"></a><br><b>Android (AMOLED)에서</b></td></tr>
</table>

<sub>이 스크린샷은 이 코드에서 생성된 앱 자체 인터페이스입니다 (이름 옆의 작은 *Web* / *Android* 레이블은 스크린샷을 찍은 미리보기 모드입니다).</sub>

## 첫 실행

처음 실행할 때(그리고 업데이트 후 한 번), 짧은 **시작 설정**이 설정을 하나씩 화면으로 안내합니다. 변경하지 않으면 아무것도 바뀌지 않습니다. **시작 설정 건너뛰기**는 모든 설정을 현재 상태로 유지하며, 설정 → 시작 설정 → **시작 설정 다시 실행**을 통해 다시 표시할 수 있습니다. **종료 전 확인** (설정, 꺼짐)은 X 버튼 및 종료 시 먼저 확인 메시지를 표시합니다.

## 기능

- **Coin flip and dice:** d3 to d20: 앞면 또는 뒷면을 부르세요, *최고 3판 2선승*, 내장된 동전 소리 또는 직접 지정, 통계 및 지난 10번의 뒤집기 및 굴림 기록.
- **Random timer:** 가장 짧은 시간과 가장 긴 시간 사이에서 실행됩니다 (빠른 범위: 5–20초, 30초–3분, 1–10분, 10–30분). 선택 사항: 시간을 비밀로 유지, 자동 반복, 뒤집기 또는 굴림에서 승리할 때 시작.
- **Timers:** 여러 개 동시에, 프리셋 (휴식, 점심, 임의, 사용자 지정), 카테고리 및 메모; 사용자 지정 프리셋으로 *저장*.
- **Alarms:** 시간 및 요일에 따라, 앱이 닫혀 있어도 울립니다.
- **Timer log:** 시간 측정한 모든 항목, 일별 그룹화, 검색, 카테고리, 보관, *CSV로 복사* 및 *카테고리별 시간* 차트.
- **When time's up:** 화면 깜박임, 상단에 팝업, 진동만, 사용자 지정 알람 소리 (순서대로 또는 임의로), 알람 볼륨.
- **While a timer runs:** 화면 켜짐 유지, 트레이 옵션 (Windows 및 Linux); 앱이 닫혀 있는 경우 다시 열기, 플로팅 버블 및 홈 화면 위젯 (Android 전용: PC에서는 해당 스위치가 표시되지 않음).
- **Keyboard:** **Space** 키로 뒤집기 또는 굴림, **Enter** 키로 타이머 시작 / 중지.
- **Updates:** *업데이트 확인* (Windows) 또는 아래로 당기기 (Android). 업데이트가 발견되면: **지금 설치** 또는 **나중에**; 클릭 없이는 다운로드되지 않습니다. *앱을 열 때 업데이트 확인* 및 *업데이트 자동 설치*는 선택 사항 (꺼짐)입니다. 둘 다 켜져 있으면 앱을 열 때 업데이트가 발견되면 누르지 않고 설치됩니다. *업데이트 확인을 누르면 즉시 설치* (설정 → 업데이트, 꺼짐)는 사용자가 시작한 확인에서 찾은 버전을 설치합니다.
- **Start with Windows** (Linux: *Start when I sign in*, 선택 사항, 꺼짐): 로그인 시 숨겨진 상태로 열립니다.
- **Your look:** Light, Dark 및 AMOLED 테마, 텍스트 크기.
- **The coin sound:** EricsSoundschmiede의 "Coin Flip" on [Freesound](https://freesound.org/people/EricsSoundschmiede/sounds/709261/), CC0 (공용 도메인); [SOUND-LICENSE.txt](SOUND-LICENSE.txt) 참조. 앱에 내장되어 있습니다.

**모든 것이 꺼진 상태에서 시작합니다.** 설정을 처음 열 때 모든 스위치가 꺼져 있으며, 무언가를 누를 때까지 앱이 온라인에 연결되지 않습니다. 테마는 테마를 선택할 때까지 장치의 밝기/어두움 설정에 따릅니다.

## 다운로드 및 실행

### Windows 10 / 11 (64-bit)
1. [최신 릴리스](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest)에서 **`aGoldenTimer.exe`**를 다운로드합니다.
2. 실행합니다. 설치할 필요는 없습니다.
3. 파일이 코드 서명되지 않았기 때문에 (매년 비용이 발생함), Windows에서 *"Windows에서 PC를 보호했습니다"*라는 메시지가 표시될 수 있습니다. **자세히 → 그래도 실행**을 클릭하세요. 파일이 실제로 이 코드로 빌드되었는지 확인하려면 [직접 확인하기](#checking-it-yourself)를 참조하세요.

### Linux (64-bit)
1. [최신 릴리스](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest)에서 **`aGoldenTimer.AppImage`**를 다운로드합니다.
2. 실행 가능하게 만듭니다: 오른쪽 클릭 → 속성 → *파일을 프로그램으로 실행하도록 허용* 또는 `chmod +x aGoldenTimer.AppImage`.
3. 엽니다. 설치할 필요가 없으며 관리자 권한이 필요하지 않습니다. 열리지 않으면 터미널에서 시작하여 이유를 확인합니다. 일부 시스템에서는 AppImage에 FUSE 2가 필요합니다(Ubuntu 24.04 이상: `sudo apt install libfuse2t64`).

### Android 7 이상
1. 휴대폰에서 [최신 릴리스](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest)에서 **`aGoldenTimer.apk`**를 다운로드합니다.
2. 앱을 열고 Android에서 요청할 때 브라우저가 앱을 설치하도록 허용합니다.
3. 설치합니다. 업데이트는 이 저장소에서만 제공됩니다.

또는 모든 aGolden 앱을 설치하고 업데이트하는 [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public)에서 설치할 수 있습니다.

.exe 및 AppImage는 파일을 넣은 모든 폴더에서 실행되며, 언제든지 이동할 수 있습니다. 앱이 저장하는 내용은
자신의 폴더( [저장 위치](#where-it-keeps-things) 참조)에 있으며, 앱 옆에는 저장되지 않습니다.

## 데이터를 저장하는 위치

- **Windows:** 앱이 저장하는 모든 데이터는 Windows 계정의 한 폴더인 `C:\Users\<you>\aGolden\aGoldenTimer`에 있습니다:
  `Settings` (타이머, 알람, 로그 및 설정), `Files` (저장하는 파일) 및 앱에 헬퍼 프로그램이 필요한 경우 `bin` (시작할 때마다 SHA-256으로 확인; 임시 폴더에서 실행되는 것은 없음). 본인 계정만 열 수 있으므로 공유 PC의 각 계정은 자체 폴더를 갖습니다.
- **Linux:** 동일하게 `~/aGolden/aGoldenTimer`에 저장됩니다.
- **Android:** 타이머와 설정은 앱 내부에 저장되고, 저장하는 파일은 `Documents/aGoldenApps/aGoldenTimer`로 이동합니다.
- **.exe (또는 AppImage)는 어느 폴더에든 위치할 수 있으며** 언제든지 이동할 수 있습니다: 위치에 의존하는 것은 없습니다. 스스로 이동하지 않습니다.

### 이전 버전(1.3 또는 이전)에서 컴퓨터로 넘어오는 경우

이전 버전은 데이터를 다른 곳에 저장했습니다. 이 버전을 처음 열 때 타이머, 로그 및 설정을 해당 위치에서 복사하고 이전 폴더는 그대로 둡니다.

- **Windows:** `%APPDATA%\aGoldenTimer.exe` (파일 탐색기 주소 표시줄에 입력하세요).
- **Linux:** `~/.local/share/aGoldenTimer`.

새 버전에서 타이머와 로그가 표시되면 해당 이전 폴더는 더 이상 사용되지 않으며 삭제할 수 있습니다. 다운로드 파일 크기가 이전보다 커졌습니다(앱이 이제 다른 aGolden 앱과 동일한 셸에서 실행됩니다).

## PC에서 변경되는 부분

### Windows
| | |
|---|---|
| **읽기** | 자체 데이터와 알람용으로 선택한 사운드 파일만 읽습니다. |
| **aGoldenHub 참고 사항** | 앱이 실행되는 동안 자체 `Settings` 폴더에서 두 개의 작은 메모 파일(`quit.txt`, `raise.txt`)를 약 2초마다 확인합니다. `quit.txt`는 [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public)가 업데이트, 제거 또는 앱을 닫기 전에 남기거나, **강제 종료**를 선택했을 때 다른 앱 복사본이 남기는 파일입니다. (열린 복사본은 정상적으로 종료됩니다.) `raise.txt`는 aGoldenHub에서 앱이 이미 열려 있을 때 앱을 클릭하면 남기는 파일입니다. (앱이 전면으로 나옵니다.) 앱은 메모를 삭제하고 그 내용을 읽지 않으며, 시작 시 남은 메모도 삭제합니다. 어떠한 정보도 온라인으로 전송되지 않습니다. |
| **쓰기** | `C:\Users\<you>\aGolden\aGoldenTimer\Settings` (타이머, 알람, 로그, 설정) 및 그 옆의 `Files` (저장하는 내용)에 씁니다. 업데이트를 선택하여 설치하는 경우: 새 `.exe` 파일이 기존 파일 옆에 생성되고 Windows 자체 명령 프롬프트에 의해 제자리에 교체됩니다 (자세한 내용은 [팝업 및 명령 창](#pop-ups-and-command-windows) 참조). |
| **Windows 변경 사항** | *Windows 시작 시 실행*을 켜는 경우에만 사용자 시작 목록에 항목 하나가 추가됩니다 (작업 관리자 → 시작 앱). 끄면 해당 항목이 제거됩니다. |
| **관리자 권한** | 요청하지 않습니다. |

### Linux
| | |
|---|---|
| **읽기** | 자체 데이터와 알람 소리로 선택한 오디오 파일만 읽습니다. |
| **쓰기** | `~/aGolden/aGoldenTimer/Settings` (타이머, 알람, 로그, 설정) 및 그 옆의 `Files` 폴더에 씁니다. 업데이트를 선택하면: 기존 `.AppImage` 파일 옆에 새 파일이 설치되고 제자리에서 교체됩니다. |
| **시스템 변경 사항** | *로그인 시 시작*을 켜는 경우에만 `~/.config/autostart`에 하나의 파일이 생성되며, 끄면 제거됩니다. |
| **관리자 권한** | 요청하지 않습니다. |

### Android
| | |
|---|---|
| **읽기** | 자체 데이터와 사용자가 선택한 음성 파일만 읽습니다. |
| **쓰기** | 자체 개인 저장소; `Documents/aGoldenApps/aGoldenTimer`에 저장하는 파일. |
| **권한** | 인터넷; 전경 서비스 및 알림 (타이머 및 알람 실행); 정확한 알람; 전체 화면 알람; 다른 앱 위에 표시 (플로팅 버블, *상단에 팝업*); 진동; 시작 시 실행 (재시작 후 알람 복원); 자체 업데이트 설치 (Android에서 요청). |
| **루트 (선택 사항)** | 허용하는 경우에만: 휴대폰이 재시작되거나 타이머가 실행되는 동안 앱이 닫힌 후 앱을 다시 엽니다 (`am start`). |

## 인터넷으로 전송하는 정보

**기본적으로:** 아무것도 전송하지 않습니다. *업데이트 확인* (Windows 및 Linux) 또는 아래로 당기기 (Android) 버튼을 누르거나, *앱 시작 시 업데이트 확인*을 켜면 앱이 열릴 때마다 업데이트를 확인합니다. 업데이트는 **지금 설치** 버튼을 누르거나, *앱 시작 시 업데이트 자동 설치* (앱이 열릴 때 확인하는 경우) 또는 *업데이트 확인 시 즉시 설치* (직접 시작하는 확인의 경우)를 켜면 자동으로 다운로드됩니다.

기능을 사용할 때만 다음 작업이 수행됩니다.

- **업데이트 확인:** `github.com`: 이 저장소의 "최신 릴리스" 주소가 가리키는 곳 (최신 버전) 및 **지금 설치** 버튼을 누를 때 파일의 일반 다운로드 링크입니다. GitHub은 이 두 가지를 시간당 제한에 포함시키지 않습니다. 만약 "너무 많음" 메시지가 표시되면 앱이 다시 시도할 시간을 알려줍니다.
- **글꼴:** 없음. Alfa Slab One, Barlow 및 JetBrains Mono는 앱에 내장되어 있습니다 (SIL Open Font License, [FONTS-LICENSE.md](FONTS-LICENSE.md) 참조).

- **aGoldenHub 카드 및 막대** (설정 → aGoldenHub): 카드는 다른 공개 aGolden 앱 중 하나를 표시하며 [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public)로 연결됩니다. **앱 하단에 aGoldenHub 막대 표시** (기본적으로 꺼짐)는 해당 앱들을 통과하는 막대를 추가합니다. 둘 다 일반 링크입니다. 클릭할 때까지 아무것도 로드되거나 전송되지 않습니다.

코드를 통해 접근하는 주소의 전체 목록입니다. 계정, 광고, 분석 또는 로그 서버는 없습니다.

## 팝업 및 명령 창

모든 질문과 메시지는 앱 자체의 팝업으로, 자체적인 모양을 가집니다. 명령 창은 두 가지 경우에만 표시되며, 앱 내 팝업이 먼저 해당 작업을 설명합니다. 업데이트 설치 시 (**v…으로 업데이트**, **강제 업데이트** 또는 **업데이트 확인 시 즉시 설치**: Windows의 명령 프롬프트는 앱이 닫힐 때까지 기다린 후 이전 .exe 파일을 새 버전으로 대체하고 앱을 다시 열고 자체적으로 닫습니다.) 그리고 위험 구역의 **앱 초기화** / **제거** 시 (앱이 닫힌 후 작업을 완료합니다.)

**강제 종료** (이미 실행 중인 앱을 두 번째로 열 때 제공): 실행 중인 앱이 관리자 권한으로 실행되고 Windows에서 종료를 거부하는 경우 팝업이 이를 알리고 먼저 확인합니다. **예**를 클릭하면 앱이 한 번 Windows PowerShell을 창 없이 시작하여 Windows에 관리자 권한을 요청하고 (Windows는 자체 질문을 표시합니다) 해당 복사본을 닫습니다. 다른 작업은 실행되지 않습니다. **아니요**를 선택하면 모든 것이 그대로 유지됩니다.

**종료하시겠습니까?** 질문 (종료 전 확인이 켜져 있을 때 표시)에는 **다시 묻지 않기** 확인란이 있습니다. 이 확인란을 선택하고 **종료**를 누르면 **종료 전 확인**이 꺼지고 설정에서 다시 켤 수 있습니다. 다른 팝업에는 이러한 확인란이 없으며, 위험 구역 및 파일 이동 또는 삭제 작업은 매번 확인합니다.

## 직접 확인하기

- **코드:** 앱이 실행되는 모든 것은 이 저장소에 있습니다 (`desktop/`는 Windows 및 Linux용, `app/`는 Android용).
- **GitHub에서 빌드:** 모든 릴리스는 이 코드([`.github/workflows/build.yml`](.github/workflows/build.yml))에서 GitHub Actions에 의해 생성되며, GitHub 자체 서버에서 빌드됩니다. 수동으로 업로드되는 것은 없습니다. 각 릴리스는 커밋을 명시하고 정확한 빌드에 대한 링크를 제공합니다.
- **서명된 증명:** GitHub는 각 파일을 빌드한 빌드를 기록합니다. [GitHub CLI](https://cli.github.com)를 사용하면:

  ```
  gh attestation verify aGoldenTimer.exe -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.apk -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.AppImage -R SirGoldenTaco/agoldentimer-public
  ```

- **SHA-256 및 VirusTotal:** 모든 릴리스에는 각 파일의 SHA-256 해시 값과 VirusTotal 검사 링크(약 70개의 백신 엔진)가 포함되어 있습니다.
- **로그 서버 없음:** 이 앱은 로그나 보고서를 보낼 주소가 없습니다.
- **Android 서명 키**는 aGolden 공개 버전에서만 사용되며, 인증서 이름에 개인 정보가 없습니다 (`CN=aGolden public edition`).
- **직접 빌드:** 저장소를 포크하고 *앱 빌드* 워크플로우를 실행하거나, PC에서:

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

Android (JDK 17, Android SDK, Gradle 8.9):

  ```
  gradle :app:assembleRelease
  ```

## 제거하기

> ⚠️ **앱을 초기화** 및 **제거**는 되돌릴 수 없습니다: 타이머, 알람, 로그 및 설정을 삭제합니다. **저장한 파일은** 아래 상자를 선택하지 않는 한 유지됩니다.

**앱 내:** 설정 → **위험 구역** (진한 빨간색, 열기 전까지 접혀 있음). 버튼을 3번 누르면 앱에서 삭제되는 항목과 유지되는 항목을 다시 한 번 확인하고 표시합니다. '예'라고 말하지 않으면 아무 일도 발생하지 않습니다.

- **앱을 초기화**하면 `Settings` 폴더를 비우고 다시 엽니다.
- **제거**는 `Settings` 및 `bin`, 바로 가기, Windows 시작 시 (Linux: 로그인 시) 항목을 제거한 다음 .exe 파일의 위치를 알려줍니다 (파일도 앱 폴더 안에 있는 경우에만 삭제되고, 그렇지 않은 경우 직접 삭제해야 합니다). **저장한 파일은** **저장된 파일도 삭제 (N개 파일, X MB)** (기본적으로 선택 해제됨) 상자를 선택하지 않는 한 유지됩니다. 직접 선택한 폴더는 항상 유지됩니다. 앱 폴더는 내용이 남아 있지 않은 경우에만 삭제됩니다.

**수동으로:**

**Windows:** 닫고 (트레이에서도) `aGoldenTimer.exe` 파일을 어디에 두었든 삭제한 다음 `C:\Users\<you>\aGolden\aGoldenTimer` (저장한 파일은 `Files` 폴더에 있습니다: 유지하려면 보관하세요). *Windows 시작 시 시작*을 켜둔 경우 먼저 끄세요. 이전 버전의 `%APPDATA%\aGoldenTimer.exe` 폴더도 아직 남아 있는 경우 삭제할 수 있습니다.

**Linux:** 닫고 (트레이에서도) `aGoldenTimer.AppImage` 파일을 삭제한 다음 `~/aGolden/aGoldenTimer` (및 이전 버전의 `~/.local/share/aGoldenTimer`, 아직 남아 있는 경우)를 삭제합니다. *로그인 시 시작*을 켜둔 경우 먼저 끄세요 (또는 `~/.config/autostart`의 파일을 삭제하세요).

**Android:** 설정 → 위험 구역 → **제거** (동일한 상자: 선택하면 `Documents/aGoldenApps/aGoldenTimer`의 저장된 파일이 즉시 삭제되며, Android 자체 제거를 취소하더라도 삭제됩니다) 또는 앱 아이콘을 길게 눌러 제거 (Uninstall)하세요: 설정 및 키가 함께 삭제됩니다. `Documents/aGoldenApps/aGoldenTimer`에 저장한 파일은 유지됩니다.

## 참고 사항

- Windows 10 / 11 (64비트), Linux (64비트) 및 Android 7 이상.
- Android에서는 앱이 닫혀 있을 때 알람이 울립니다. Windows 및 Linux에서는 앱이 실행 중이어야 합니다 (트레이에 있어도 충분합니다).
- 취미 프로젝트이며 보증 없이 제공됩니다.
- 버그를 발견하셨나요? [새 이슈 열기](../../issues/new/choose) (개인 정보는 포함하지 마십시오). 보안 문제가 있나요? [SECURITY.md](.github/SECURITY.md)를 참조하십시오.

## 변경 사항

[CHANGELOG.md](CHANGELOG.md)를 참고하세요. 각 릴리스에는 이전 릴리스 이후 변경된 파일 목록과 줄별 비교 링크가 포함되어 있습니다.

## Licence

[MIT](LICENSE).

## About

Windows, Linux, Android에서 사용할 수 있는 타이머, 알람, 임의 타이머, 동전 던지기, 주사위. 모든 데이터는 장치 내에 저장됩니다. 계정 생성이나 추적은 없습니다. ⏰✨
