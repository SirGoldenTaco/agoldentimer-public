<!-- source-sha256: b7163be405a053b578472ce8ee429bb509ec3044e7892198678d4519cfcf9766 -->
> 이 페이지는 기계 번역되었으며 오류가 있을 수 있습니다. 영어 페이지가 기준입니다: [README.md](README.md)

# aGoldenTimer

타이머, 스톱워치, 알람, 랜덤 타이머, 동전 던지기, 주사위 및 선택할 수 있는 목록을 Windows, Linux, Android에서 제공합니다. 모든 데이터는 기기에만 저장됩니다.

무료 및 오픈 소스입니다. 다운로드 파일은 이 저장소의 코드를 기반으로 GitHub에서 빌드되며, 직접 확인할 수 있습니다(자세한 내용은 [직접 확인하기](#checking-it-yourself) 참조).

## 언어

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15개 언어: English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 및 繁體中文. 영어를 제외한 모든 언어는 로컬 AI 모델로 번역된 후
검토되었습니다: 일부 줄은 영어로 남아 있거나 약간 딱딱하게 읽힐 수 있습니다. 수정 사항 환영합니다 (이슈를 열어 주세요).

앱은 기기의 언어가 지원되는 경우 해당 언어로, 그렇지 않은 경우 영어로 열립니다. **설정 → Language**를 통해 언제든지 변경할 수 있습니다: 접을 수 있는 메뉴로, 검색 상자가 있으며 각 언어는 해당 언어의 고유 이름으로 표시됩니다. 모든 텍스트는 앱 자체에 포함되어 있습니다(`app/src/main/assets/lang/`): 온라인으로 번역되지 않으며 아무것도 다운로드되지 않습니다.

## 특별 감사

- **Leyley** ([@ThatGirlLeyley](https://github.com/ThatGirlLeyley)): 인간 두뇌, 테스트 및 아이디어
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): 인간 두뇌, 테스트 및 아이디어
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): 인간 두뇌, 테스트 및 아이디어
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): 인간 두뇌, 테스트 및 아이디어

## 미리보기

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-coin-dark.png"><img src="docs/screenshots/timer-coin-dark.png" width="420" alt="동전, 주사위 및 랜덤 타이머"></a><br><b>동전, 주사위 및 랜덤 타이머</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-timers-light.png"><img src="docs/screenshots/timer-timers-light.png" width="420" alt="타이머 및 로그"></a><br><b>타이머 및 로그</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-settings-dark.png"><img src="docs/screenshots/timer-settings-dark.png" width="420" alt="설정 (모든 옵션)"></a><br><b>설정 (모든 옵션)</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-phone-amoled.png"><img src="docs/screenshots/timer-phone-amoled.png" width="220" alt="안드로이드(AMOLED)에서"></a><br><b>안드로이드(AMOLED)에서</b></td></tr>
</table>

<sub>스크린샷은 이 코드로 제작된 앱 자체의 인터페이스입니다(이름 옆의 작은 *Web* / *Android* 라벨은 캡처가 수행된 미리보기 모드입니다).</sub>

## 첫 실행

처음 열 때(그리고 업데이트 후 한 번), 짧은 **시작 설정**이 모든 설정을 순서대로 진행합니다: 건너뛸 수 있는 단계의 경로로, 각 단계의 설정은 변경한 내용과 **실행 취소**, 항상 보이는 뒤로 및 다음으로 큰 카드 형태로 표시됩니다. 변경하지 않는 한 아무것도 바뀌지 않으며, **시작 설정 건너뛰기**는 모든 것을 그대로 두며, 설정 → 시작 설정 → **시작 설정 다시 실행**을 통해 다시 표시할 수 있습니다. **종료 전 확인** (설정, 꺼짐)은 X와 종료를 클릭할 때 먼저 확인하도록 합니다.

Windows와 Linux에서 이 컴퓨터의 다른 aGolden 앱이 선택 사항을 저장한 경우, 시작 설정은 **다른 aGolden 앱에서 설정 가져오기** (꺼짐)를 제안합니다: 해당 앱의 테마, 언어, aGoldenHub 바 및 창 전환을 가져옵니다. 해당 앱들의 작은 `look.json` 파일만 읽으며, 아무것도 컴퓨터를 떠나지 않습니다.

## 기능

- **동전 던지기, 주사위 및 목록:** d3부터 d20까지, 여러 주사위를 한 번에 굴리고 추가하거나 빼는 숫자; 앞면 또는 뒷면을 부르고, *3판 2선승, 5판 3선승 또는 7판 4선승*, 동전의 양면을 위한 나만의 단어(설정 → 동전), 내장된 동전 소리 또는 나만의 소리. **목록**: 하나를 고를 나만의 목록, *같은 선택을 두 번 하지 않기*(목록이 소진될 때까지) 및 *모두 되돌리기*. 통계(당신의 부름 승리 및 선택 포함)와 최근 10번의 던지기 및 굴리기.
- **랜덤 타이머:** 최단 시간과 최장 시간 사이의 어딘가에서 울립니다(빠른 범위: 5–20 초, 30 초–3 분, 1–10 분, 10–30 분). 선택 사항: 시간을 비밀로 유지, 자동 반복, 던지기나 굴리기를 이겼을 때 시작.
- **타이머:** 여러 개를 동시에, 프리셋(휴식, 점심, 랜덤, 사용자 지정), 카테고리 및 메모; 나만의 *프리셋으로 저장*, 원하면 각각 고유한 알람 소리. 종류: 길이, 범위 내에서 랜덤 길이, **특정 시간까지**(하루 중 특정 시간에 울림), **스톱워치**(올림; *랩*은 지금까지의 시간을 기록하고, 랩은 로그의 메모에 들어감) 및 **시퀀스**(줄당 단계, 분 다음 이름, 원하는 만큼 연속으로). **종료 시:** 울림만, 울리고 다시 시작, 또는 울리고 나만의 프리셋 중 하나를 시작.
- **⛶ 전체 화면:** 실행 중인 타이머 또는 랜덤 타이머가 화면 전체를 차지합니다(Esc로 나감).
- **알람:** 시간과 요일별; 앱이 닫혀 있어도 울립니다(Android). 다음 알람은 알람 아래에 표시됩니다.
- **타이머 로그:** 측정한 모든 것, 날짜별로 그룹화, 검색, 카테고리, 아카이브, *CSV로 복사*, *카테고리별 시간* 차트, *일별 시간*(7일, 30일 또는 월별 보기) 및 각 카테고리에 대한 분 단위의 **일일 목표**(비어 있음: 없음).
- **시간 종료 시:** 00:00에 빨갛게 빛나는 큰 플립 카드, **5분 더 알림** 및 **다시 시작**(Space 또는 Esc로 닫기, S로 5분 더 알림). 화면 깜빡임, 맨 위에 팝업, 진동만, 나만의 알람 소리(순서대로 또는 랜덤), 알람 볼륨.
- **타이머 실행 중:** 화면을 깨어 있게 유지. Windows 및 Linux: 트레이 옵션, **▣ 작은 창**(다른 창 위에 유지되는 작은 창에 타이머 하나, 경계 없는 창에서 게임도 가능) 및 *작업 표시줄 아이콘, 창 제목 및 트레이에 가장 가까운 타이머 표시*(끔). Android: 닫혀 있으면 앱을 다시 열기, 플로팅 버블(탭하면 앱 열기, 길게 누르면 표시된 타이머 정지) 및 홈 화면 위젯(PC에서는 해당 스위치가 표시되지 않음).
- **키보드:** **Space**로 던지거나 굴리기, **Enter**로 타이머 시작 / 정지. Windows 및 Linux: 어디서나, 게임이 앞에서도 작동하는 **키보드 단축키**(설정): *던지기, 굴리기 또는 고르기*, *마지막 프리셋 시작* 및 *모두 일시 중지 또는 재개*. 설정할 때까지 아무것도 설정되지 않습니다. 시스템 자체의 핫키 서비스에 전달됩니다: 앱은 정확히 그 조합이 눌릴 때만 통보받고, 다른 키는 감시되지 않습니다.
- **업데이트:** *업데이트 확인*(Windows 및 Linux) 또는 아래로 당기기(Android); 화면에 각 단계가 표시되고 현재 진행 중인 내용이 맨 위에 표시됩니다. 발견되면: **지금 설치** 또는 **나중에**; 클릭 없이는 아무것도 다운로드되지 않습니다. 업데이트는 카운트다운이 실행 중이거나 알람이 울리는 동안 대기합니다(설치는 앱을 재시작함), 중단된 다운로드, 프로그램이 아니거나 디스크가 가득 차서 맞지 않는 것은 거부되고 그 이유가 표시됩니다. *앱 실행 시 업데이트 확인* 및 *업데이트 자동 설치*는 선택 사항(끔): 둘 다 켜면 앱 실행 시 발견된 업데이트가 누르지 않아도 설치됩니다. *업데이트 확인을 누르면 바로 설치*(설정 → 업데이트, 끔)는 사용자가 시작한 확인에서 발견된 버전을 설치합니다.
- **Windows 시작 시 실행**(Linux: *로그인 시 시작*, 선택 사항, 끔): 로그인 시 숨겨진 상태로 열립니다.
- **나만의 모양:** 다른 aGolden 앱과 동일합니다. 라이트, 다크 및 AMOLED 테마, 텍스트 크기(창의 실제 줌: 큰 텍스트로 앱은 더 작은 창처럼 레이아웃을 구성하고, 맨 위 행은 한 행으로 유지). 컴퓨터에서는 각 탭이 창 높이와 같은 열에 위치하고, 전화나 태블릿에서는 탭이 아이콘이 있는 하단 바이며, 각 탭은 전체 크기로 표시되고 스크롤됩니다. 터치 화면에서 왼쪽 또는 오른쪽으로 스와이프하여 탭을 변경합니다. 트레이나 최소화 상태에서는 드로잉 전용 작업이 휴식합니다(타이머와 알람은 전체 속도로 유지).
- **설정:** 넓은 창에서는 모든 그룹이 카드이며, 2 또는 3열로 배치되고 맨 위에 검색 하나(거의 일치하는 것도 찾음), 맨 아래에 업데이트와 위험 구역. **앱 위치**(Windows 및 Linux)는 .exe(AppImage)를 **보기** 및 **이동…**로 표시합니다(Windows 시작 시 실행 및 단축키는 따라감).
- **설정 → AI/인터넷:** 설정에서 첫 번째. **인터넷**은 꺼져 시작: 꺼져 있으면 업데이트 확인(자체 스위치가 있음)을 제외하고 앱에서 아무것도 온라인으로 가지 않으며, 백업의 WebDAV 복사가 대기합니다. 그 아래 **누가 응답하는지 ✨** 선택지는 모든 aGolden 앱에서 동일하며 **끔**으로 시작합니다; 이 앱에는 ✨ 버튼이 없으므로 AI에게 아무것도 묻지 않습니다.
- **백업(Windows 및 Linux, 선택 사항, 끔):** 설정 옆의 저장 아이콘. 앱 설정의 사본, 타이머, 프리셋 및 로그 포함(키만 비밀번호로 잠긴 사본에)을 사용자가 선택한 위치로 보냅니다: **폴더**(OneDrive, Google Drive 또는 Dropbox 폴더도 작동), **USB 키**(연결 시 복사) 또는 **WebDAV / Nextcloud**(인터넷이 켜져 있을 때만), 각 변경, 하루에 한 번 또는 누를 때만. **비밀번호로 잠금**은 사본을 암호화합니다(AES-256-GCM, scrypt로 비밀번호에서 키 생성); **비교**는 사본이 변경할 내용을 표시하고 **복원**은 복원합니다(현재 상태의 사본 후, 앱 자체 설정만).
- **로그(Windows 및 Linux):** 앱은 이 컴퓨터에만 자체 오류의 짧은 목록을 유지합니다(`Settings\logs\errors.txt`, 최대 512 KB, 이전 파일 하나 유지; 초기화는 비웁니다). 아무것도 전송되지 않습니다. **내 로그 내보내기**는 개인 정보(사용자 이름, 이 컴퓨터 이름, 홈 폴더, 이메일 및 인터넷 주소, 키)를 먼저 제거한 사본을 저장하고 저장 전에 표시합니다.
- **동전 소리:** [Freesound](https://freesound.org/people/EricsSoundschmiede/sounds/709261/)의 EricsSoundschmiede의 "Coin Flip", CC0(공공 영역); [SOUND-LICENSE.txt](SOUND-LICENSE.txt) 참조. 앱에 내장됨.

**모든 항목은 꺼진 상태로 시작됩니다.** 설정의 모든 스위치는 앱을 처음 열 때 꺼져 있으며, 아무것도 누르기 전까지 앱은 온라인으로 연결되지 않습니다. **인터넷**(설정 → AI/인터넷)은 꺼진 상태로 시작되고, **답변 주체 ✨**는 **끔**으로 시작하며, **백업**은 꺼져 있고, 키보드 단축키는 설정되지 않으며, 로그는 이 컴퓨터에만 저장됩니다. 테마는 사용자가 직접 선택할 때까지 기기의 라이트/다크 설정을 따릅니다.

## 다운로드 및 실행

### Windows 10 / 11 (64-bit)
1. [최신 릴리스](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest)에서 **`aGoldenTimer.exe`**를 다운로드합니다.
2. 실행합니다. 설치할 것이 없습니다.
3. 파일은 코드 서명이 되어 있지 않습니다(매년 비용이 발생하므로), 따라서 Windows에서 *"Windows가 PC를 보호했습니다"*라고 표시할 수 있습니다: **자세한 정보 → 그래도 실행**을 클릭하세요. 이 파일이 실제로 이 코드에서 빌드되었는지 확인하려면 [직접 확인하기](#checking-it-yourself)를 참조하세요.

### Linux (64-bit)
> **Linux 파일은 현재 내려져 있습니다.** 버전 1.10의 파일은 약 70개의 바이러스 검사기 중 1개가 감지하여 2026년 12월 22일에 내렸습니다. 오탐으로 보이지만 원인을 찾아 수정할 때까지 올리지 않습니다. 파일이 다시 올라오면 아래 단계를 다시 사용할 수 있습니다. [자세히](https://github.com/SirGoldenTaco/agoldentimer-public/releases/tag/v1.10).

1. [latest release](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest)에서 **`aGoldenTimer.AppImage`**를 다운로드합니다.
2. 실행 가능하도록 설정합니다: 마우스 오른쪽 버튼 클릭 → 속성 → *프로그램으로 실행 허용*, 또는 `chmod +x aGoldenTimer.AppImage`를 실행합니다.
3. 파일을 엽니다. 설치할 것이 없으며 관리자 권한이 필요하지 않습니다. 열리지 않으면 터미널에서 실행하여 원인을 확인하세요. 일부 시스템에서는 AppImage에 FUSE 2가 필요합니다(Ubuntu 24.04 이상: `sudo apt install libfuse2t64`).

### Android 7 이상
1. 휴대폰에서 [최신 릴리스](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest)에서 **`aGoldenTimer.apk`**를 다운로드하세요.
2. 파일을 열고 Android가 요청할 때 브라우저가 앱을 설치하도록 허용하세요.
3. 설치하세요. 업데이트는 이 저장소에서만 제공됩니다.

또는 모든 aGolden 앱을 설치하고 업데이트하는 [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public)에서 설치할 수 있습니다.

.exe와 AppImage는 어떤 폴더에 두어도 실행되며 언제든지 이동할 수 있습니다: 앱이 유지하는 데이터는
그 자체의 폴더에 있습니다([데이터 저장 위치](#where-it-keeps-things) 참조), 옆에 있지 않습니다.

## 데이터 보관 위치

- **Windows:** 앱이 저장하는 모든 내용은 Windows 계정 내의 한 폴더, `C:\Users\<you>\aGolden\aGoldenTimer`에 있습니다:
  `Settings` (타이머, 알람, 로그 및 설정, 추가한 경우 키와 비밀번호, 암호화되어 있으며 자체 오류를 포함하는 `logs`), `Files` (저장한 파일), `Backups` (백업을 사용하는 경우에만) 및 앱이 헬퍼 프로그램이 필요한 경우 `bin` (모든 시작 전에 SHA-256으로 검증; 임시 폴더에서 실행되지 않음). 해당 폴더는 계정 소유자만 열 수 있으므로 공유 PC의 각 계정은 각자의 폴더를 가집니다.
- **Linux:** `~/aGolden/aGoldenTimer`에 동일하게 저장됩니다.
- **Android:** 타이머와 설정은 앱 내부에 유지되며, 저장하는 파일은 `Documents/aGoldenApps/aGoldenTimer`에 저장됩니다.
- **.exe (또는 AppImage)는 어떤 폴더에나 둘 수 있으며** 언제든지 이동할 수 있습니다: 위치에는 의존하는 것이 없습니다. 스스로 이동하지 않습니다. 설정 → **앱 위치** → **이동…**을 사용하면 자동으로 처리됩니다: 선택한 폴더로 파일을 복사하고, *Windows 시작 시 실행* 및 바로 가기를(데스크톱, 시작 메뉴, 작업 표시줄) 새 파일로 지정하고, 거기서 시작하며, 기존 파일을 삭제합니다. 타이머, 로그 및 설정은 원래 위치에 그대로 유지됩니다.
- **키와 비밀번호(WebDAV 및 백업 비밀번호, 추가한 경우 AI 키)는 암호화되어 저장됩니다:** Windows에서는 계정 보호를 위한 Windows 자체 보호 기능(DPAPI)을 사용하고, Linux에서는 시스템 키링에 저장합니다(키링이 없는 경우: 앱 실행 중에만 유지되므로 다음에 다시 입력해야 합니다).

### 컴퓨터에서 이전 버전(1.3 이하)을 쓰던 경우

이전 버전은 데이터를 다른 위치에 저장했습니다. 이 버전을 처음 열면 해당 위치에서 타이머, 로그 및 설정을 복사하여 가져오며, 기존 폴더는 그대로 유지됩니다:

- **Windows:** `%APPDATA%\aGoldenTimer.exe` (이 경로를 파일 탐색기 주소창에 입력하세요).
- **Linux:** `~/.local/share/aGoldenTimer`.

새 버전에서 타이머와 로그가 정상적으로 표시되면, 해당 기존 폴더는 더 이상 사용되지 않으므로 삭제할 수 있습니다. 다운로드 파일 크기는 이전보다 커졌습니다(이제 앱은 다른 aGolden 앱과 동일한 셸에서 실행됩니다).

## PC에서 건드리는 것

### Windows
| | |
|---|---|
| **Reads** | 자체 데이터와 알람용으로 선택한 사운드 파일만 읽습니다. 시작 설정이 열릴 때: 다른 aGolden 앱의 `Settings\look.json`(테마, 언어, aGoldenHub 바 및 창 전환 설정)을 읽어 **다른 aGolden 앱에서 설정 가져오기**를 제안합니다. 그 외에는 아무것도 읽지 않습니다. |
| **Notes from aGoldenHub** | 앱이 실행되는 동안, 앱 자체의 `Settings` 폴더에 있는 두 개의 작은 노트 파일을 초당 약 2회 확인합니다. `quit.txt`는 [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public)가 앱을 업데이트, 제거 또는 닫기 전에 남기거나, **강제 종료**를 선택할 때 이 앱의 두 번째 복사본이 남기는 파일입니다(열려 있는 복사본은 정상적인 방식으로 종료됩니다). `raise.txt`는 이미 열려 있는 상태에서 aGoldenHub에서 해당 앱을 클릭할 때 aGoldenHub가 남기는 파일입니다(앱이 앞으로 올라옵니다). 앱은 노트를 삭제하고 그 내용에서 아무것도 읽지 않으며, 시작 시 남은 노트도 삭제합니다. 어떤 것도 온라인으로 전송되지 않습니다. |
| **Writes** | `C:\Users\<you>\aGolden\aGoldenTimer\Settings`(타이머, 알람, 로그, 설정, 이 앱의 테마, 언어 및 창 전환 설정이 포함된 `look.json`, 자체 오류가 포함된 `logs`)와 그 옆의 `Files`(저장하는 내용)에 기록합니다. 백업이 켜져 있을 때: 그 옆의 `Backups`와 사용자가 선택한 위치에 기록합니다. 사용자가 선택한 업데이트가 설치되는 동안: 새 `.exe`가 기존 파일 옆에 설치되고, Windows의 자체 명령 프롬프트에 의해 제자리에서 교체됩니다(상세 내용은 [팝업 및 명령 창](#pop-ups-and-command-windows) 참조). **이동…** 사용 시: 사용자가 선택한 폴더에 .exe가 배치됩니다(기존 파일은 이후 삭제됩니다). |
| **Changes to Windows** | *Windows 시작 시 실행*을 켤 때만 변경됩니다: 사용자 시작 목록(작업 관리자 → 시작 앱)에 항목 하나가 추가되며, 꺼지면 제거됩니다. **이동…**은 해당 항목과 사용자 자체의 바로 가기(바탕화면, 시작 메뉴, 작업표시줄)를 이동된 파일로 가리키도록 설정합니다. 사용자가 설정한 키보드 단축키는 앱이 실행되는 동안 Windows의 자체 핫키 서비스에 등록되고, 앱이 종료되면 해제됩니다. |
| **Administrator rights** | 요청하지 않습니다. |

### Linux
| | |
|---|---|
| **Reads** | 자체 데이터와 알람용으로 선택한 사운드 파일만 읽습니다. 시작 설정이 열릴 때: 다른 aGolden 앱의 `Settings/look.json`을 **다른 aGolden 앱에서 설정 가져오기**를 제공하기 위해 읽습니다. 그 외에는 아무것도 읽지 않습니다. |
| **Writes** | `~/aGolden/aGoldenTimer/Settings` (타이머, 알람, 로그, 설정, `look.json`, `logs`)와 그 옆의 `Files`에 기록합니다. 백업이 켜져 있을 때: 그 옆의 `Backups`와 사용자가 선택한 위치에 기록합니다. 사용자가 선택한 업데이트가 설치되는 동안: 기존 `.AppImage` 옆에 새 `.AppImage`를 배치하고 자리에서 교체합니다. **이동…** 사용 시: 사용자가 선택한 폴더에 AppImage를 배치합니다(이후 기존 파일은 삭제됨). |
| **Changes to your system** | *로그인 시 시작*을 켤 때만 변경됩니다: `~/.config/autostart`에 파일 하나를 생성하며, 꺼지면 삭제됩니다(**이동…**은 이동된 파일을 가리킴). 사용자가 설정한 키보드 단축키는 앱 실행 중 데스크톱 자체의 핫키 서비스에 등록됩니다. |
| **Administrator rights** | 절대 요청하지 않습니다. |

### Android
| | |
|---|---|
| **읽기** | 자체 데이터 및 사용자가 선택한 사운드 파일만 읽습니다. |
| **쓰기** | 자체 전용 저장소; `Documents/aGoldenApps/aGoldenTimer`에 저장하는 파일. |
| **권한** | 인터넷; 전경 서비스 및 알림(실행 중인 타이머와 알람); 정확한 알람; 전체 화면 알람; 다른 앱 위에 표시(플로팅 버블, *맨 위에 팝업*); 진동; 시작 시 실행(재부팅 후 알람 복원); 자체 업데이트 설치(Android가 요청). |
| **루트(선택)** | 허용한 경우에만: 전화기가 재부팅된 후 또는 타이머가 실행 중일 때 앱이 닫힌 경우 앱을 다시 엽니다(`am start`). |

## 인터넷으로 전송하는 내용

**자체적으로:** 아무것도 전송하지 않습니다. *업데이트 확인*을 누를 때(Windows 및 Linux)나 아래로 당길 때(Android), 또는 *앱 실행 시 업데이트 확인*을 켜둔 경우 앱이 열릴 때마다 업데이트를 확인합니다. 업데이트는 **지금 설치**를 누를 때만 다운로드되거나, *업데이트 자동 설치*를 켜둔 경우(앱 실행 시 확인에 해당) 또는 *업데이트 확인을 누르면 즉시 설치*를 켜둔 경우(사용자가 시작한 확인에 해당)에 자동으로 다운로드됩니다.

나머지 모든 것은 해당 기능을 사용할 때만 발생합니다:

- **업데이트 확인:** Windows 및 Linux: `github.com`: 이 저장소의 "최신 릴리스" 주소가 가리키는 곳(즉, 최신 버전)과 **지금 설치**를 누를 때 파일의 일반 다운로드 링크입니다. GitHub는 이 둘 중 어느 것도 시간당 한도에 포함하지 않으며, "너무 많습니다"라고 표시되면 앱이 다시 시도할 시간을 알려줍니다. Android: `api.github.com`의 이 저장소 최신 릴리스와 **지금 설치**를 누를 때 `github.com`의 파일 다운로드 링크입니다.
- **폰트:** 없음. Alfa Slab One, Barlow, JetBrains Mono는 앱에 내장되어 있습니다(SIL 오픈 폰트 라이선스, [FONTS-LICENSE.md](FONTS-LICENSE.md) 참조).
- **WebDAV / Nextcloud**(Windows 및 Linux), WebDAV 위치로 백업을 켜고 인터넷이 연결된 경우에만: 백업 사본을 사용자가 입력한 주소로 전송합니다(`https://`로 시작해야 합니다).
- **AI 서비스**(설정 → AI/인터넷, 기본값 끔). 이 앱에는 ✨ 버튼이 없으며 AI에 아무것도 묻지 않습니다. 그래도 여기서 하나를 선택하면, 카드가 모델 목록(OpenRouter, 기타 서비스, 이 PC)만 요청하고 *연결 테스트*를 누를 때 키와 함께 짧은 테스트를 전송합니다. **Claude:** `api.anthropic.com`; **OpenRouter:** `openrouter.ai`; **기타 서비스:** 사용자가 입력한 주소; **이 PC (Ollama):** `127.0.0.1:11434`, 이는 컴퓨터를 절대 벗어나지 않습니다.

- **aGoldenHub 카드 및 바**(설정 → aGoldenHub): 카드는 다른 공개 aGolden 앱 중 하나를 [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) 링크와 함께 표시합니다. **앱 하단에 aGoldenHub 바 표시**(기본값 끔)를 켜면 이들을 순환하는 바가 추가됩니다. 둘 다
  단순 링크입니다: 하나를 클릭할 때까지 아무것도 로드되거나 전송되지 않습니다.

이것이 코드에 있는 주소의 전체 목록입니다. 계정, 광고, 분석, 로그 서버가 없습니다. **인터넷**을 끄면(설정 → AI/인터넷, 기본값 끔) 업데이트 확인만 온라인으로 갈 수 있으며, 위와 같이 설명된 대로만 가능합니다.

## 팝업 및 명령 창

모든 질문과 메시지는 앱 자체의 팝업이며, 고유한 스타일로 표시됩니다. 명령 창은 두 가지 경우에만 표시되며, 앱 내 팝업이 먼저 이를 알리고 해당 창이 수행하는 작업을 설명합니다: 업데이트가 설치되는 동안(**Update to v…**, **Force update**, 또는 **Install right away when I press Check for updates**: Windows 자체의 명령 프롬프트가 앱이 닫힐 때까지 대기한 후, 기존 .exe 대신 새 버전을 배치하고 앱을 다시 실행한 뒤 스스로 종료) 및 Danger zone의 **Reset the app** / **Uninstall** 실행 시(앱이 닫힌 후 작업을 완료).

**Force close**(이미 실행 중인 상태에서 두 번째 복사본을 열 때 제안됨): 실행 중인 복사본이 관리자로 실행 중이고 Windows가 종료를 거부하는 경우, 팝업이 이를 알리고 먼저 확인을 요청합니다. **Yes**를 선택한 후에만 앱이 Windows PowerShell을 창 없이 한 번 실행하여 Windows에 관리자 권한을 요청(Windows가 자체 질문을 표시)하고 해당 복사본을 종료합니다. 그 외 다른 작업은 수행되지 않습니다. **No**를 선택하면 모든 상태가 그대로 유지됩니다.

**Quit …?** 질문(**Ask before quitting**이 켜져 있을 때 표시됨)에는 **Don't ask again** 상자가 있습니다: 이 상자를 체크하고 **Quit**을 누르면 **Ask before quitting**이 꺼지고, 설정에서 다시 켤 수 있습니다. 다른 팝업에는 이러한 상자가 없으며, Danger zone 및 파일을 이동하거나 삭제하는 모든 작업은 매번 확인을 요청합니다.

## 직접 확인하기

- **코드:** 앱 실행에 사용되는 모든 코드는 이 저장소에 있습니다 (Windows와 Linux는 `desktop/`, Android는 `app/`).
- **GitHub에 의해 빌드됨:** 모든 릴리스는 이 코드([`.github/workflows/build.yml`](.github/workflows/build.yml))를 기반으로 GitHub Actions가 GitHub 자체의 머신에서 생성합니다. 수동으로 업로드되는 것은 없습니다. 각 릴리스는 커밋을 명시하고 정확한 빌드로 링크합니다.
- **서명된 증명:** GitHub는 각 파일을 만든 빌드에 대한 기록에 서명합니다. [GitHub CLI](https://cli.github.com)를 사용하여:

  ```
  gh attestation verify aGoldenTimer.exe -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.apk -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.AppImage -R SirGoldenTaco/agoldentimer-public
  ```

- **SHA-256 and VirusTotal:** 모든 릴리스에서 각 파일의 SHA-256을 나열하고 VirusTotal 스캔(약 70개의 안티바이러스 엔진) 링크를 제공합니다.
- **로그 서버 없음:** 앱은 로그나 보고서를 전송할 대상 주소가 없습니다.
- **Android 서명 키**는 aGolden 공개 버전에만 속하며, 해당 인증서에는 어떤 개인 이름도 포함되지 않습니다(`CN=aGolden public edition`).
- **직접 빌드하기:** 저장소를 포크한 후 *Build apps* 워크플로를 실행하거나, PC에서:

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

> ⚠️ **앱 초기화**와 **제거**는 되돌릴 수 없습니다: 타이머, 알람, 해당 로그 및 설정, 키, 오류 로그가 삭제됩니다. 아래 상자를 체크하지 않는 한 **저장한 파일은 유지**되며, 백업의 사본(`Backups` 및 사용자가 선택한 위치)도 유지됩니다: 원하지 않는 경우 직접 삭제하세요.

**앱에서:** 설정 → **위험 구역**(진한 빨간색, 열기까지 접혀 있음). 버튼을 3회 누르면 앱이
한 번 더 확인하고 정확히 무엇이 삭제되고 무엇이 유지되는지 표시합니다; 사용자가 확인하지 않으면 아무 일도 일어나지 않습니다.

- **앱 초기화**는 `Settings` 폴더를 비우고 다시 엽니다.
- **제거**는 `Settings`와 `bin`, 바로가기 및 Windows 시작 시 실행(Linux: 로그인 시)을 제거한 후
  .exe 파일의 위치를 알려줍니다(앱 폴더 안에 있는 경우에만 함께 삭제되며, 그렇지 않으면 직접 삭제해야 합니다).
  **저장한 파일은 유지**되지만, **저장한 파일도 함께 삭제 (N개 파일, X MB)**를 체크한 경우(기본값은 미체크)는 예외입니다.
  사용자가 직접 선택한 폴더는 항상 유지되며, 사본이 있는 경우 `Backups`도 유지됩니다(팝업에서 *이것들은 유지됩니다* 항목으로 나열됨). 앱 폴더는 안에 아무것도 남지 않은 경우에만 삭제됩니다.

**수동으로:**

**Windows:** 종료(트레이에서도)한 후 `aGoldenTimer.exe`를 배치한 위치에 상관없이 삭제하고, `C:\Users\<you>\aGolden\aGoldenTimer`
(해당 `Files` 폴더에는 저장한 파일이, `Backups`에는 백업 사본이 있습니다: 유지하려면 보관하세요)를 삭제합니다. *Windows 시작 시 실행*을 켜둔 경우 먼저 끄세요. 이전 버전의 `%APPDATA%\aGoldenTimer.exe` 폴더가 아직 남아 있다면 이것도 삭제할 수 있습니다.

**Linux:** 종료(트레이에서도)한 후 `aGoldenTimer.AppImage`를 삭제하고, `~/aGolden/aGoldenTimer`(아직 남아 있다면 이전 버전의 `~/.local/share/aGoldenTimer`도 포함)를 삭제합니다. *로그인 시 실행*을 켜둔 경우
먼저 끄세요(또는 `~/.config/autostart`의 해당 파일을 삭제하세요).

**Android:** 설정 → 위험 구역 → **제거**(같은 상자가 있습니다: 체크하면
`Documents/aGoldenApps/aGoldenTimer`에 있는 저장된 파일이 즉시 삭제되며, 이후 Android 자체 제거를 취소해도 마찬가지입니다) 또는
다른 앱처럼 제거(아이콘을 길게 누름 → 제거): 설정과 키는 함께 제거되며,
`Documents/aGoldenApps/aGoldenTimer`에 저장한 파일은 유지됩니다.

## 참고 사항

- Windows 10 / 11 (64-bit), Linux (64-bit) 및 Android 7 이상.
- Android에서는 앱이 닫혀 있어도 알람이 울립니다. Windows와 Linux에서는 앱이 실행 중이어야 합니다(트레이에 있는 것만으로도 충분합니다).
- Backup, Logs, **Where the app is**, 작은 창, 작업표시줄 타이머 및 키보드 단축키는 Windows와 Linux에서만 사용할 수 있습니다.
- 취미 프로젝트로, 있는 그대로 제공되며 보증이 없습니다.
- 버그를 발견하셨나요? [이슈 열기](../../issues/new/choose) (개인 정보는 포함하지 마세요). 보안 문제가 있나요? [SECURITY.md](.github/SECURITY.md)를 참조하세요.

## 변경 사항

[CHANGELOG.md](CHANGELOG.md)를 참조하세요. 각 릴리스에는 이전 릴리스 이후 변경된 파일 목록과 라인별 비교 링크가 포함되어 있습니다.

## 라이선스

[MIT](LICENSE).

## About

타이머, 스톱워치, 알람, 랜덤 타이머, 동전 던지기, 주사위 및 선택할 수 있는 목록을 Windows, Linux 및 Android에서 제공합니다. 모든 데이터는 기기에만 저장됩니다. 계정 없이, 추적도 없습니다.
