<!-- source-sha256: 8b0943316bad643dda2b970feefcc512bb8f321c770c57b36afab0e6e2681878 -->
> 이 페이지는 기계 번역되었으며 오류가 있을 수 있습니다. 영어 페이지가 기준입니다: [README.md](README.md)

<p align="center"><img src="docs/screenshots/banner.png" alt="aGoldenNoise" width="100%"></p>

# aGoldenNoise

갈색, 분홍색, 흰색 등 다양한 노이즈를 하나의 긴 파일로 만들어, Windows, Linux, Android에서 간격이나 클릭음 없이 무한 반복 재생할 수 있습니다. USB 메모리에 저장한 후 스피커에서 반복 재생하도록 설정하세요.

무료이며 오픈소스입니다. 다운로드 파일은 이 저장소의 코드를 기반으로 GitHub에서 빌드되며, 직접 확인할 수 있습니다([직접 확인하기](#checking-it-yourself)).

> [!WARNING]
> **잘못 사용하면 스피커가 손상될 수 있습니다.** 특히 깊은 베이스를 가진 갈색 노이즈를 큰 볼륨으로, 또는 스피커가 재생할 수 있는 주파수보다 낮은 저역 차단 설정으로 몇 시간 동안 재생하면 우퍼와 증폭기에 과부하가 걸립니다. 이로 인해 과열, 크래클링(파열음) 또는 영구적인 손상이 발생할 수 있습니다. 안전하게 사용하려면: **내 스피커**에 스피커를 추가하고 *사용 중인 스피커에 안전한 범위 내에서 Randomize와 Nudge 유지*를 켜세요(기본값: 꺼짐). 또는, 스피커를 추가하지 않은 경우 *스피커가 추가되지 않았을 때 베이스 안전하게 유지*를 켜세요(설정 → 스피커, 기본값: 꺼짐), 볼륨을 낮게 시작하고, 크래클링, 떨림 또는 왜곡음이 들리면 재생을 중단하세요(다시 재생하기 전에 충분히 식히세요). 몇 시간 동안 계속 재생하는 스피커는 통풍이 잘되는 개방된 공간에 두어야 합니다. 사용자가 선택한 볼륨과 설정에 대한 책임은 사용자에게 있습니다.

## 언어

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15개 언어: English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 및 繁體中文. English를 제외한 모든 언어는 로컬 AI 모델로 번역된 후
검토되었습니다: 일부 줄은 English로 남아 있거나 약간 어색하게 읽힐 수 있습니다. 수정 사항 환영 (이슈를 열어 주세요).

앱은 기기의 언어가 지원되는 경우 해당 언어로, 그렇지 않으면 영어로 열립니다. **설정 → Language**를 통해 언제든지 변경할 수 있습니다: 접을 수 있는 메뉴로, 검색 상자가 있으며 각 언어는 해당 언어의 고유 이름으로 표시됩니다. 모든 텍스트는 앱 자체에 포함되어 있습니다(`web/lang/`): 온라인으로 번역되지 않으며 아무것도 다운로드되지 않습니다.

## 특별 감사

- **Leyley** ([@ThatGirlLeyley](https://github.com/ThatGirlLeyley)): 인간 두뇌, 테스트 및 아이디어
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): 인간 두뇌, 테스트 및 아이디어
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): 인간 두뇌, 테스트 및 아이디어
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): 인간 두뇌, 테스트 및 아이디어

## 미리보기

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-make-dark.png"><img src="docs/screenshots/noise-make-dark.png" width="420" alt="소리 만들기"></a><br><b>소리 만들기</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-make-light.png"><img src="docs/screenshots/noise-make-light.png" width="420" alt="라이트 테마"></a><br><b>라이트 테마</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-settings-dark.png"><img src="docs/screenshots/noise-settings-dark.png" width="420" alt="설정"></a><br><b>설정</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-phone-amoled.png"><img src="docs/screenshots/noise-phone-amoled.png" width="220" alt="안드로이드(AMOLED)에서"></a><br><b>안드로이드(AMOLED)에서</b></td></tr>
</table>

<sub>스크린샷은 이 코드로 제작된 앱 자체의 인터페이스입니다(이름 옆의 작은 *Web* / *Android* 라벨은 캡처가 수행된 미리보기 모드입니다).</sub>

## 첫 실행

처음 열 때(그리고 업데이트 후 한 번), 짧은 **시작 설정**이 모든 설정을 화면별로 하나씩 안내합니다. 변경하지 않는 한 아무것도 바뀌지 않으며, **시작 설정 건너뛰기**는 모든 항목을 그대로 유지합니다. 설정 → 시작 설정 → **시작 설정 다시 실행**을 통해 다시 표시할 수 있습니다. **종료 전 확인** (설정, 꺼짐)은 X와 종료 시 먼저 확인하도록 합니다.

## 기능

- **7가지 소리:** Deep, Brown, Pink, Grey, White, Blue, Violet, *Colour* 슬라이더(옥타브당 dB).
- **질감 및 형태:** Smooth, Flat, Velvet 또는 Crackle, *Density*; 필터 기울기와 특성.
- **🎲 Randomize, 〰 Nudge, 초기화:** 설정을 잠그면(우클릭 / 길게 누르기) Randomize가 해당 설정을 건드리지 않습니다; **▶ Listen**으로 미리듣기.
- **소리 코드:** 모든 소리는 `AGN1-…` 같은 코드가 있습니다: 복사하여 보관하거나 공유하고, 붙여넣으면 해당 설정을 다시 가져옵니다. 사용자 정의 소리의 파일 이름은 그 코드와 같습니다.
- **기록:** ★ 즐겨찾기 포함.
- **▶ 앱에서 재생:** Play 탭은 파일 없이 현재 소리를 재생하고 시스템 트레이에서 계속 재생합니다: 볼륨, ⛶ Fullscreen, 페이드아웃 수면 타이머. **일정대로 재생, 매일** (끔): 한 시간에서 다른 시간까지; 앱이 실행 중이어야 합니다(트레이가 카운트), Windows에 깨우기 위해 설치된 것은 없습니다. **쿨다운 알림** (끔): 3~5시간 동안 정지 없이 재생하면 15분 휴식을 제안하며, 소리를 스스로 정지하지는 않습니다.
- **두 번째 소리 믹싱** 및 레벨, 그리고 파일 만들기 전에 **🔁 루프 이음새 듣기** (마지막 3초를 처음 3초로 바로 연결).
- **💾 USB에 저장:** USB 키를 한 번 선택하면, 이후에는 파일 선택기 없이 바로 USB에 저장됩니다(연결되지 않은 경우 앱이 알려줌).
- **길이 무제한, 이음새 없음:** 1, 8, 10, 12 또는 24시간 또는 사용자 지정 길이, MP3, 고품질 MP3 또는 WAV.
- **내 스피커 (선택 사항):** 수동으로 추가하거나 사양을 조회합니다(✨ 사양 확인: 웹 검색이 가능한 AI, 자체 키를 사용하는 Claude); *안전하게 만들기*는 Randomize와 Nudge가 스피커에 안전한 범위 내에 있도록 유지합니다.
- **✨ AI (선택 사항, 끔: 설정 → AI/인터넷은 끔으로 시작).** ✨ 사양 확인은 웹 검색이 가능한 것이 필요합니다(Claude). 답변 주체는 사용자가 선택합니다: **Claude** (자체 키, `api.anthropic.com`), **OpenRouter** (자체 키, `openrouter.ai`; 무료 모델은 제공업체가 전송한 내용을 보관할 수 있으며, 카드에 명시됨), **Other service** (입력하는 OpenAI 호환 주소 및 키) 또는 **On this PC** (`127.0.0.1:11434`의 Ollama: 컴퓨터를 나가는 것은 없음). 각 카드에는 전송 위치와 전송 내용이 표시됩니다.
- **AI는 원할 때까지 보이지 않습니다.** 설정 → **AI 기능 표시**는 끔으로 시작: 켜기 전까지 앱 어디에도 AI 관련 내용이 표시되지 않으며, 모든 AI 설정이 꺼져 있고, AI로 전송되는 것은 아무것도 없습니다.
- **스피커가 추가되지 않았을 때 베이스를 안전하게 유지 (선택 사항, 끔):** 설정 → 스피커. 켜져 있고 스피커가 사용되지 않을 때, 미리듣기와 파일은 40 Hz 이하의 가장 깊은 베이스를 차단합니다(**Create the file** 아래에 줄이 있음); Low cut 설정 자체는 변경되지 않습니다. 스피커가 재생할 수 있는 범위 이하에서, 가장 깊은 베이스는 소리를 내지 않고 우퍼만 움직이고 가열시킵니다.
- **백업 (선택 사항, 끔):** 사용자가 선택한 위치에 이 앱의 설정 복사본: 폴더(OneDrive, Google Drive, Dropbox 폴더도 작동), USB 키, 또는 WebDAV / Nextcloud (입력하는 주소). 키는 비밀번호로 잠글 때만 복사본에 포함됩니다(AES-256-GCM).
- **설정 → 로그:** 앱은 이 컴퓨터에만 자체 오류의 짧은 목록을 유지합니다(`Settings\logs\errors.txt`, 최대 512 KB); 전송되는 것은 없습니다. **내 로그 내보내기**는 사용자 이름, 이 컴퓨터 이름, 홈 폴더, 이메일 및 인터넷 주소와 키를 제거한 복사본을 저장하고, 저장 전에 표시합니다.
- **업데이트:** *업데이트 확인* (설정 → 업데이트; Android: 아래로 당기기). *앱 실행 시 업데이트 확인*은 선택 사항입니다. *Check for updates를 누르면 즉시 설치* (설정 → 업데이트, 끔)는 사용자가 시작한 확인에서 발견된 버전을 설치합니다.
- **사용자 테마:** Light, Dark, AMOLED 테마, 텍스트 크기, 움직임, 트레이 옵션 및 *Windows 시작 시 실행* (Linux: *로그인 시 실행*), 모두 끔. Linux에서는 트레이 아이콘에 AppIndicator 지원이 필요합니다(GNOME에서는 확장 프로그램).

**모든 것이 꺼진 상태로 시작됩니다.** 설정의 모든 스위치는 앱을 처음 열 때 꺼져 있으며, 아무것도 누르기 전까지 앱은 온라인으로 연결되지 않습니다. 테마는 사용자가 직접 선택할 때까지 기기의 밝은 모드 / 어두운 모드 설정을 따릅니다.
스피커 제한(*사용 중인 스피커에 안전한 범위 내에서 Randomize와 Nudge 유지*), *스피커가 추가되지 않은 경우 베이스를 안전하게 유지* 및 모든 스피커별 잠금도 기본적으로 꺼져 있습니다.

## 다운로드 및 실행

### Windows 10 / 11 (64-bit)
1. [최신 릴리스](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest)에서 **`aGoldenNoise.exe`**를 다운로드하세요.
2. 실행하세요. 설치할 필요가 없습니다.
3. 파일은 코드 서명이 되어 있지 않습니다(매년 비용이 발생하기 때문) 따라서 Windows에서 *"Windows가 PC를 보호했습니다"*라는 메시지가 표시될 수 있습니다: **자세한 정보 → 그래도 실행**을 클릭하세요. 이 파일이 실제로 이 코드에서 빌드되었는지 확인하려면 [직접 확인하기](#checking-it-yourself)를 참조하세요.

### Linux (64-bit)
1. [최신 릴리스](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest)에서 **`aGoldenNoise.AppImage`**를 다운로드하세요.
2. 실행 가능하게 설정하세요: 우클릭 → 속성 → *프로그램으로 실행 허용*, 또는 `chmod +x aGoldenNoise.AppImage`.
3. 파일을 열면 됩니다. 설치할 것이 없으며 관리자 권한이 필요하지 않습니다. 열리지 않으면 터미널에서 실행하여 원인을 확인하세요. 일부 시스템에서는 AppImage에 FUSE 2가 필요합니다 (Ubuntu 24.04 이상: `sudo apt install libfuse2t64`).

### Android 8 이상
1. 휴대폰에서 [최신 릴리스](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest)에서 **`aGoldenNoise.apk`**를 다운로드합니다.
2. 파일을 열고 Android가 요청할 때 브라우저가 앱을 설치할 수 있도록 허용합니다.
3. 설치합니다. 업데이트는 이 저장소에서만 제공됩니다.

또는 모든 aGolden 앱을 설치하고 업데이트하는 [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public)에서 설치할 수도 있습니다.

.exe와 AppImage는 어떤 폴더에 두어도 실행되며, 언제든지 이동할 수 있습니다: 앱이 유지하는 데이터는 해당 앱의 자체 폴더(자세한 내용은 [데이터 저장 위치](#where-it-keeps-things) 참조)에 있으며, 절대 실행 파일 옆에 저장되지 않습니다.

## 저장 위치

- **Windows:** 앱이 유지하는 모든 항목은 Windows 계정 내의 단일 폴더, `C:\Users\<you>\aGolden\aGoldenNoise`에 있습니다:
  `Settings`(설정, 히스토리, 즐겨찾기, 스피커 정보, 추가한 AI 키, Save to USB가 기록하는 USB 키(`usb.json`), 오류 목록(`logs`), 이 컴퓨터에 유지되는 백업 복사본)과, 앱이 헬퍼 프로그램이 필요할 경우 `bin`(모든 시작 전에 SHA-256으로 검증됨; 임시 폴더에서 실행되지 않음). 계정만 열 수 있으므로 공유 PC의 각 계정은 각각 독립적으로 유지됩니다.
- **Linux:** `~/aGolden/aGoldenNoise`에 동일하게 저장됩니다.
- **Android:** 설정과 키는 앱 내부에 유지되며, 노이즈 파일은 저장한 위치에 저장됩니다.
- **.exe(또는 AppImage)는 어떤 폴더에나 둘 수 있으며** 언제든 이동할 수 있습니다: 어디에 있는지와 무관합니다. 스스로 이동하지 않습니다.
- **이전 버전에서 넘어오는 경우:** 설정은 `%APPDATA%\aGoldenNoise`(Linux `~/.config/aGoldenNoise`)에서 한 번만 이곳으로 이동됩니다;
  복사본이 확인된 후에만 이전 폴더가 삭제됩니다. 이전 버전이 사용했고 여전히 파일을 포함하는 파일 폴더는 계속 사용되며(스스로 이동하지 않음).
- **키(AI 키)는 암호화되어 유지됩니다:** Windows에서는 계정 보호를 위한 Windows 자체 보호(DPAPI)를 사용하고, Linux에서는
  시스템 키링에 저장하며(키링이 없는 경우: 앱 실행 중에만 유지되므로 다음에 다시 입력해야 함), Android에서는 Android Keystore에 저장됩니다.
  이전 버전이 평문으로 유지했던 키는 처음 읽을 때 암호화됩니다.
- **노이즈 파일**은 저장한 위치에 저장됩니다(음악 폴더를 제안합니다).

## PC에서 접근하는 항목

### Windows
| | |
|---|---|
| **Reads** | 자체 설정 외에는 아무것도 읽지 않습니다. |
| **Notes from aGoldenHub** | 앱이 실행되는 동안, 앱은 자체 `Settings` 폴더 내의 두 개의 작은 메모 파일을 약 2초에 한 번씩 확인합니다: `quit.txt`는 [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public)가 앱을 업데이트하거나, 제거하거나, 닫기 전에 남기거나, 또는 **Force close**를 선택할 때 이 앱의 두 번째 복사본이 남긴 것입니다(열려 있는 복사본은 그 후 정상적인 방식으로 종료됩니다). 그리고 `raise.txt`는 이미 열려 있는 상태에서 aGoldenHub에서 해당 앱을 클릭할 때 aGoldenHub가 남기는 것입니다(앱이 앞으로 올라옵니다). 앱은 메모를 삭제하고 그 안에서 아무것도 읽지 않으며, 시작 시 남은 메모도 삭제합니다. 온라인으로 전송되는 것은 아무것도 없습니다. |
| **Writes** | 저장하는 노이즈 파일(Windows는 음악 폴더를 제안합니다)과 `C:\Users\<you>\aGolden\aGoldenNoise\Settings` (설정, 기록, 즐겨찾기, 스피커, 추가하는 경우 Claude 키, 암호화됨). |
| **시작 메뉴 항목** | 앱이 처음 알림을 표시할 때 Windows에 이 앱의 항목이 하나 만들어집니다. 앱은 시작할 때마다 이 항목(및 작업 표시줄에 고정된 사본)이 보관 중인 `.exe`를 여는지 확인하므로 업데이트 후에도 아이콘과 항목이 제대로 작동합니다. 시작 메뉴의 다른 것은 건드리지 않습니다. |
| **Changes to Windows** | *Start with Windows*를 켤 경우에만: 사용자 시작 목록에 항목 하나가 추가됩니다(작업 관리자 → 시작 앱), 끄면 제거됩니다. |
| **Administrator rights** | 절대 요청하지 않습니다. |

### Linux
| | |
|---|---|
| **Reads** | 자체 설정 외에는 아무것도 읽지 않습니다. |
| **Writes** | `~/aGolden/aGoldenNoise/Settings` (설정, 기록, 즐겨찾기, 스피커 정보, 추가한 경우 Claude 키 포함, 암호화됨) 및 노이즈 파일을 저장하는 위치(음악 폴더를 제안합니다). 선택한 업데이트가 설치되는 동안: 새 `.AppImage`가 실행 중인 파일 옆에 다운로드된 후 해당 파일로 이름이 변경됩니다. |
| **Changes to your system** | *로그인 시 시작*을 켠 경우에만: `~/.config/autostart`에 파일 하나가 생성되며, 꺼지면 삭제됩니다. |
| **Administrator rights** | 절대 요청하지 않습니다. |

### Android
| | |
|---|---|
| **읽기** | 자체 설정 외에는 아무것도 읽지 않습니다. |
| **쓰기** | 사용자가 저장한 노이즈 파일과 자체 전용 저장소입니다. 백업이 켜져 있을 때만: 선택한 폴더에 설정 사본. |
| **권한** | 인터넷 (업데이트 확인 및 스피커 조회); 자체 업데이트 설치 (Android가 확인 요청). |

## 인터넷으로 전송하는 내용

**기본적으로:** 아무것도 전송하지 않습니다. *업데이트 확인*을 누를 때(Windows 및 Linux)나 아래로 당길 때(Android), 또는 *앱 실행 시 업데이트 확인*을 켜둔 경우 앱이 열릴 때마다 업데이트만 확인합니다. 스스로 설치하지는 않습니다: *업데이트 확인을 누르면 즉시 설치*를 켜지 않는 한 Update를 눌러야 합니다(켜둔 경우, 사용자가 시작한 확인에서 발견된 항목이 설치됩니다).

- **Windows의 경우,** 내장 철자 검사기가 꺼져 있어 앱이 열릴 때 철자 사전이 다운로드되지 않습니다.

나머지 모든 동작은 해당 기능을 사용할 때만 발생합니다:

- **업데이트 확인:** `github.com`: 이 저장소의 "최신 릴리스" 주소가 가리키는 곳(즉, 최신 버전)과 업데이트 시 파일의 일반 다운로드 링크입니다. GitHub는 이 둘 중 어느 것도 시간당 한도에 포함하지 않습니다; "너무 많습니다"라고 표시되면 앱이 다시 시도할 시간을 알려줍니다.
- **사양 확인 (선택 사항):** 입력한 스피커 브랜드/모델을 `api.anthropic.com`(Claude 웹 검색 사용)과 사용자 자신의 Claude API 키로 전송합니다.
- **✨ AI, 사용 시:** ✨ 버튼이 전송한다고 명시한 내용은 사용자가 선택한 AI로 전송됩니다: `api.anthropic.com`(Claude), `openrouter.ai`(OpenRouter), 입력한 주소(Other service), 또는 이 컴퓨터 밖으로 어디에도 전송되지 않습니다(On this PC, `127.0.0.1:11434`). **Test**와 **Refresh**는 해당 서비스에 모델 목록을 요청합니다.
- **WebDAV / Nextcloud 백업 (해당 장소를 추가한 경우에만):** 설정 사본을 사용자가 입력한 주소로 전송하며, 제공한 사용자 이름과 앱 비밀번호를 함께 사용합니다.

- **aGoldenHub 카드와 바** (설정 → aGoldenHub): 카드는 다른 공개 aGolden 앱 중 하나를 표시하며
  [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public)로 가는 링크가 있습니다; **앱 하단에 aGoldenHub 바 표시** (처음에는 꺼짐)를 켜면 그 앱들을 순회하는 바가 추가됩니다. 둘 다
  단순한 링크입니다: 하나를 클릭할 때까지 아무것도 로드되거나 전송되지 않습니다.

이것은 사용자가 직접 입력하는 항목을 포함하여 코드에 있는 주소의 완전한 목록입니다. 계정, 광고, 분석 및 로그 서버가 없습니다. 추가하는 AI 키는 사용자 기기에 남아 있으며 해당 키가 속한 서비스로만 전송됩니다(Claude 응답은 사용자 자신의 Claude Console 계정에서 몇 센트의 비용이 듭니다).

## 팝업 및 명령 창

모든 질문과 메시지는 앱 자체의 팝업이며, 고유한 스타일을 가집니다. 명령 창은 두 가지 경우에만 표시되며, 앱 내 팝업이 먼저 이를 알리고 해당 창이 수행하는 작업을 설명합니다: 업데이트가 설치되는 동안(**Update to v…**, **Force update**, 또는 **Install right away when I press Check for updates**: Windows의 자체 명령 프롬프트가 앱이 닫힐 때까지 대기한 후, 이전 .exe 대신 새 버전을 배치하고 앱을 다시 열며 스스로 닫힘)과 위험 구역(Danger zone)의 **Reset the app** / **Uninstall** 실행 시(앱이 닫힌 후 작업을 완료).

**Force close**(이미 하나 열려 있는 상태에서 두 번째 복사본을 열 때 제공): 열려 있는 복사본이 관리자 권한으로 실행 중이고 Windows가 닫기를 거부하면, 팝업이 이를 알려 먼저 질문합니다. **Yes**를 선택한 후에만 앱이 Windows PowerShell을 창 없이 한 번 실행하여 Windows에 관리자 권한을 요청(Windows가 자체 질문을 표시)하고 해당 복사본을 닫습니다. 그 외 다른 작업은 수행되지 않습니다. **No**를 선택하면 모든 것이 그대로 유지됩니다.

**Quit …?** 질문(**Ask before quitting**이 켜져 있을 때 표시)에는 **Don't ask again** 상자가 있습니다: 이 상자를 체크하고 **Quit**을 누르면 **Ask before quitting**이 꺼지며, 설정(Settings)에서 다시 켤 수 있습니다. 다른 팝업에는 이러한 상자가 없으며, 위험 구역(Danger zone)과 파일을 이동하거나 삭제하는 모든 작업은 매번 질문합니다.

## 직접 확인하기

- **코드:** 앱이 실행하는 모든 것은 이 저장소에 있습니다 (Windows와 Linux용 `desktop/` 및 `web/`, Android용 `android/`).
- **GitHub에 의해 빌드됨:** 모든 릴리스는 이 코드([`.github/workflows/build.yml`](.github/workflows/build.yml))를 기반으로 GitHub Actions가 GitHub 자체의 머신에서 생성합니다. 수동으로 업로드되는 것은 없습니다. 각 릴리스는 커밋을 명시하고 정확한 빌드로 링크합니다.
- **서명된 증빙:** GitHub는 각 파일을 만든 빌드에 대한 기록에 서명합니다. [GitHub CLI](https://cli.github.com)를 사용하여:

  ```
  gh attestation verify aGoldenNoise.exe -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.apk -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.AppImage -R SirGoldenTaco/agoldennoise-public
  ```

- **SHA-256 and VirusTotal:** 모든 릴리스에서 각 파일의 SHA-256을 나열하고 VirusTotal 스캔(약 70개의 안티바이러스 엔진) 링크를 제공합니다.
- **로그 서버 없음:** 앱에는 로그나 보고서를 전송할 대상 주소가 없습니다.
- **Android 서명 키**는 aGolden 공개 버전에만 속하며, 해당 인증서에는 특정 인물이 명시되지 않습니다(`CN=aGolden public edition`).
- **직접 빌드하기:** 저장소를 포크한 후 *Build apps* 워크플로를 실행하거나, PC에서:

  Windows (Node.js 22):

  ```
  cd desktop
  xcopy /E /I ..\web web
  npm install
  npm run dist
  ```

  Linux (Node.js 22):

  ```
  cd desktop
  cp -r ../web web
  npm install
  npm run dist:linux
  ```

  Android (JDK 17, Android SDK, Gradle 8.9):

  ```
  cd android
  gradle :app:assembleRelease
  ```

## 제거하기

> ⚠️ **초기화**와 **Uninstall**은 되돌릴 수 없습니다: 이 기능들은 사용자의 히스토리, 즐겨찾기, 저장된 스피커, Claude 키 및 해당 설정을 삭제합니다. 아래 상자를 체크하지 않는 한 **저장한 파일은 유지**됩니다.

**앱에서:** 설정 → **Danger zone** (짙은 빨간색, 열기 전까지 접혀 있음). 버튼을 3회 누르면, 앱이 한 번 더 확인을 요청하고 정확히 무엇이 삭제되고 무엇이 유지되는지 표시합니다. 사용자가 Yes라고 답하지 않는 한 아무 일도 일어나지 않습니다.

- **초기화**는 `Settings` 폴더를 비운 후 다시 엽니다.
- **Uninstall**은 `Settings`와 `bin`, 단축키 및 Windows 시작 시 실행(Linux: 로그인 시)을 제거한 후 .exe 파일의 위치를 알려줍니다(앱 폴더 안에 있는 경우에만 함께 삭제되며, 그렇지 않으면 직접 삭제해야 합니다).
  **사용자가 만든 노이즈 파일은 유지**되지만, **저장한 파일도 함께 삭제 (N개 파일, X MB)**를 체크한 경우를 제외합니다(처음에는 체크되어 있지 않음). 사용자가 직접 선택한 폴더는 항상 유지됩니다. 앱 폴더는 안에 아무것도 남지 않은 경우에만 삭제됩니다.

**수동으로:**

**Windows:** 종료(트레이에서도)한 후 `aGoldenNoise.exe`를 어디에 두었든 삭제하고, `C:\Users\<you>\aGolden\aGoldenNoise`를 삭제합니다(그 안의 `Files` 폴더에는 저장한 내용이 들어 있으므로 유지하고 싶으면 남겨두세요). *Windows 시작 시 실행*을 켰다면 먼저 끄세요.

**Linux:** 종료(트레이에서도)한 후 `aGoldenNoise.AppImage`를 삭제하고, `~/aGolden/aGoldenNoise`를 삭제합니다. *로그인 시 실행*을 켰다면 먼저 끄세요(또는 `~/.config/autostart`의 해당 파일을 삭제하세요). 시스템 키링에 저장된 키는 데스크톱의 키링 앱으로 제거할 때까지 남아 있습니다.

**Android:** 설정 → Danger zone → **Uninstall**(같은 상자가 있습니다: 체크하면 `Documents/aGoldenApps/aGoldenNoise`에 있는 저장된 파일이 즉시 삭제되며, 이후 Android 자체의 설치를 취소하더라도 마찬가지입니다) 또는 다른 앱처럼 설치 해제(아이콘을 길게 누름 → Uninstall): 설정과 키가 함께 제거됩니다; `Documents/aGoldenApps/aGoldenNoise`에 저장한 파일은 유지됩니다.

## 참고 사항

- Windows 10 / 11 (64-bit), Linux (64-bit) 및 Android 8 이상.
- 긴 WAV 파일은 매우 큽니다(1시간당 수백 MB); MP3는 훨씬 작습니다.
- MP3 인코딩은 lamejs(LGPL, `web/lamejs-LICENSE.txt` 참조)를 사용합니다.
- 취미 프로젝트로, 있는 그대로 제공되며 보증이 없습니다.
- 버그를 발견하셨나요? [이슈를 열기](../../issues/new/choose) (개인 정보는 포함하지 마세요). 보안 문제가 있나요? [SECURITY.md](.github/SECURITY.md)를 참조하세요. 앱에서는 **설정 → 아이디어 제안 또는 버그 신고** (이 페이지가 열리며, 앱 자체는 아무것도 보내지 않습니다).

## 변경 사항

[CHANGELOG.md](CHANGELOG.md)를 참조하세요. 각 릴리스에는 이전 릴리스 이후 변경된 파일 목록과 라인별 비교 링크가 함께 제공됩니다.

## 라이선스

[MIT](LICENSE).

## About

Windows, Linux, Android에서 간격이나 클릭음 없이 무한 반복되는 긴 갈색, 분홍색 또는 흰색 노이즈 파일을 하나 생성합니다. 계정 없이, 추적 없음.
