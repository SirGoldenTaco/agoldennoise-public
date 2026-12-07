<!-- source-sha256: 8e72b625225a69d7c84dff6c1a2e6ad39999486294487f0c194f7aab0e85243c -->
> 이 페이지는 기계 번역되었으며 오류가 있을 수 있습니다. 영어 페이지가 기준입니다: [README.md](README.md)

# aGoldenNoise

Windows, Linux 및 Android에서 갭이나 클릭 없이 반복되는 긴 노이즈 파일(갈색, 분홍색, 흰색 등)을 생성합니다. USB 키에 넣고 스피커로 반복 재생하세요.

무료 및 오픈 소스입니다. 다운로드는 GitHub에서 이 저장소의 코드로 빌드되며 직접 확인할 수 있습니다 ( [직접 확인하기](#checking-it-yourself) 참조).

> [!WARNING]
> **잘못 사용하면 스피커가 손상될 수 있습니다.** 특히 깊은 저음을 가진 갈색 노이즈, 큰 음량 또는 스피커가 재생할 수 있는 것보다 낮은 저역 통과 필터 설정은 우퍼와 앰프에 과도한 부담을 줄 수 있습니다. 과열, 잡음 또는 영구적인 손상이 발생할 수 있습니다. 안전을 위해: **내 스피커** 아래에 스피커를 추가하고 *사용 중인 스피커에 안전한 범위 내에서 무작위화 및 미세 조정 유지* (처음에는 꺼짐)를 켜거나, 스피커가 추가되지 않은 경우 *스피커가 추가되지 않았을 때 저음 보호* (설정 → 스피커, 처음에는 꺼짐)를 켜고, 낮은 음량으로 시작하고, 잡음, 딸깍거림 또는 왜곡이 들리면 중지하세요 (다시 재생하기 전에 냉각). 몇 시간 동안 재생되는 스피커는 통풍이 잘 되는 곳에 두어야 합니다. 선택한 음량과 설정에 대한 책임은 사용자에게 있습니다.

## Languages

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15개 언어: English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 및 繁體中文. English를 제외한 모든 언어는 로컬 AI 모델로 번역된 후 확인되었습니다. 몇몇 문장은 영어로 남아 있거나 약간 어색하게 읽힐 수 있습니다. 수정 사항은 언제든지 환영합니다 (이슈를 열어주세요).

앱은 장치에 해당 언어가 설정되어 있는 경우 해당 언어로 열리고, 그렇지 않은 경우 영어로 열립니다. **설정 → 언어**에서 언제든지 변경할 수 있습니다. 검색 상자가 있는 접을 수 있는 메뉴이며, 각 언어는 해당 언어 이름으로 표시됩니다. 모든 텍스트는 앱 자체에 포함되어 있습니다 (`web/lang/`): 온라인으로 번역되는 내용도 없고 다운로드되는 내용도 없습니다.

## 특별 감사

- **Leyley** ([@blankedblaze-a11y](https://github.com/blankedblaze-a11y)): 인간 두뇌, 테스트 및 아이디어 제공
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): 인간 두뇌, 테스트 및 아이디어 제공
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): 인간 두뇌, 테스트 및 아이디어 제공
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): 인간 두뇌, 테스트 및 아이디어 제공

## 미리보기

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-make-dark.png"><img src="docs/screenshots/noise-make-dark.png" width="420" alt="소리 만들기"></a><br><b>소리 만들기</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-make-light.png"><img src="docs/screenshots/noise-make-light.png" width="420" alt="라이트 테마"></a><br><b>라이트 테마</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-settings-dark.png"><img src="docs/screenshots/noise-settings-dark.png" width="420" alt="설정"></a><br><b>설정</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-phone-amoled.png"><img src="docs/screenshots/noise-phone-amoled.png" width="220" alt="Android (AMOLED)에서"></a><br><b>Android (AMOLED)에서</b></td></tr>
</table>

<sub>이 스크린샷들은 이 코드로 만들어진 앱 자체 인터페이스입니다 (이름 옆의 작은 *Web* / *Android* 라벨은 스크린샷을 찍은 미리보기 모드입니다).</sub>

## 첫 실행

처음 실행할 때 (그리고 업데이트 후 한 번), 짧은 **시작 설정**이 설정을 하나씩 화면으로 안내합니다. 변경하지 않으면 아무것도 바뀌지 않습니다. **시작 설정 건너뛰기**는 모든 설정을 현재 상태로 유지하며, 설정 → 시작 설정 → **시작 설정 다시 실행**을 통해 다시 표시할 수 있습니다. **종료 전 확인** (설정, 꺼짐)은 X 및 종료 버튼을 누르면 먼저 확인 창을 띄웁니다.

## 기능

- **Seven sounds:** Deep, Brown, Pink, Grey, White, Blue 및 Violet으로, *Colour* 슬라이더(옥타브당 dB)와 함께 제공됩니다.
- **Texture and shape:** Smooth, Flat, Velvet 또는 Crackle과 *Density*; 필터의 가파름 및 특성.
- **🎲 Randomize, 〰 Nudge, Reset:** 설정은 잠금(오른쪽 클릭 / 길게 누르기)하여 Randomize가 변경하지 않도록 하고, **▶ Listen**으로 미리보기를 들을 수 있습니다.
- **Sound codes:** 모든 사운드에는 `AGN1-…`과 같은 코드가 있습니다. 이를 복사하여 저장하거나 공유하고, 붙여넣어 설정을 복원할 수 있습니다. 사용자 지정 사운드의 파일 이름은 해당 코드와 같습니다.
- **History:** ★ 즐겨찾기와 함께.
- **Any length, seamless:** 1, 8, 10, 12 또는 24시간 또는 원하는 길이로, MP3, 고품질 MP3 또는 WAV로 생성됩니다.
- **My speakers (optional):** 직접 추가하거나 사양을 검색할 수 있습니다 (자신의 Claude API 키 사용). *Make it safe*는 Randomize 및 Nudge를 스피커에 안전한 범위 내에서 유지합니다.
- **AI stays out of sight until you want it.** Settings → **Show AI features**를 끄면 시작됩니다. 켜기 전까지 앱 내 어디에도 AI 관련 내용이 표시되지 않고, 모든 AI 설정이 꺼져 있으며, AI로 데이터가 전송되지 않습니다.
- **Keep the bass safe when no speakers are added (optional, off):** Settings → Speakers. 활성화되어 있고 스피커가 사용되지 않는 경우, 미리보기 및 파일에서 40Hz 이하의 가장 낮은 베이스를 차단합니다 (**Create the file** 아래에 해당 내용이 표시됨). Low cut 설정 자체는 변경되지 않습니다. 스피커가 재생할 수 없는 낮은 베이스는 소리가 나지 않고 우퍼만 움직이고 가열됩니다.
- **Updates:** *Check for updates* (Settings → Updates; Android: 아래로 당기기). *Check for updates when the app opens*는 선택 사항입니다. *Install right away when I press Check for updates* (Settings → Updates, off)는 확인을 시작한 버전의 업데이트를 설치합니다.
- **Your look:** Light, Dark 및 AMOLED 테마, 텍스트 크기, 트레이 옵션 및 *Start with Windows* (Linux: *Start when I sign in*)는 모두 꺼져 있습니다. Linux에서는 트레이 아이콘에 AppIndicator 지원이 필요합니다 (GNOME에서는 확장 프로그램).

**Everything starts off.** Settings의 모든 스위치는 처음 앱을 열 때 꺼져 있으며, 앱은 무언가를 누를 때까지 온라인에 접속하지 않습니다. 테마는 장치의 밝기/어두움 설정에 따르다가 직접 선택할 때까지 유지됩니다.
스피커 제한 (*Keep Randomize and Nudge inside what's safe for the speakers in use*), *Keep the bass safe when no speakers are added* 및 모든 스피커별 잠금도 모두 꺼져 있습니다.

## 다운로드 및 실행

### Windows 10 / 11 (64-bit)
1. [최신 릴리스](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest)에서 **`aGoldenNoise.exe`**를 다운로드합니다.
2. 실행합니다. 설치할 필요는 없습니다.
3. 파일이 코드 서명되지 않았기 때문에 (매년 비용이 발생합니다), Windows에서 *"Windows에서 PC를 보호했습니다"*라는 메시지가 표시될 수 있습니다. **자세히 → 그래도 실행**을 클릭하세요. 파일이 실제로 이 코드로 빌드되었는지 확인하려면 [직접 확인하기](#checking-it-yourself)를 참조하세요.

### Linux (64-bit)
1. [최신 릴리스](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest)에서 **`aGoldenNoise.AppImage`**를 다운로드합니다.
2. 실행 가능하도록 설정합니다: 오른쪽 클릭 → 속성 → *파일을 프로그램으로 실행하도록 허용* 또는 `chmod +x aGoldenNoise.AppImage`.
3. 엽니다. 설치할 필요가 없으며 관리자 권한이 필요하지 않습니다. 열리지 않으면 터미널에서 시작하여 이유를 확인합니다. 일부 시스템에서는 AppImage에 FUSE 2가 필요합니다 (Ubuntu 24.04 이상: `sudo apt install libfuse2t64`).

### Android 8 이상
1. 휴대폰에서 [최신 릴리스](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest)에서 **`aGoldenNoise.apk`**를 다운로드합니다.
2. 앱을 열고 Android에서 요청할 때 브라우저가 앱을 설치하도록 허용합니다.
3. 설치합니다. 업데이트는 이 저장소에서만 제공됩니다.

또는 모든 aGolden 앱을 설치하고 업데이트하는 [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public)에서 설치할 수 있습니다.

.exe 및 AppImage는 파일을 넣은 모든 폴더에서 실행되며, 언제든지 이동할 수 있습니다. 앱이 저장하는 내용은
자신의 폴더( [저장 위치](#where-it-keeps-things) 참조)에 있으며, 앱 옆에 저장되지 않습니다.

## 어디에 저장하는가

- **Windows:** 앱이 저장하는 모든 것은 Windows 계정의 한 폴더인 `C:\Users\<you>\aGolden\aGoldenNoise`에 있습니다:
  `Settings` (설정, 기록, 즐겨찾기, 스피커, Claude 키를 추가한 경우) 및 앱에 보조 프로그램이 필요한 경우 `bin` (시작할 때마다 SHA-256으로 확인; 임시 폴더에서 실행되는 것은 없음). 계정만 열 수 있으므로 공유 PC의 각 계정은 자체 폴더를 갖습니다.
- **Linux:** 동일하게 `~/aGolden/aGoldenNoise`에 저장됩니다.
- **Android:** 설정 및 키는 앱 내부에 저장되고, 노이즈 파일은 저장하는 위치에 저장됩니다.
- **.exe (또는 AppImage)는 모든 폴더에 위치할 수 있으며** 언제든지 이동할 수 있습니다. 위치에 의존하는 것은 없습니다. 스스로 이동하지 않습니다.
- **이전 버전에서 전환하는 경우:** 설정이 한 번 `%APPDATA%\aGoldenNoise` (Linux `~/.config/aGoldenNoise`)에서 이곳으로 이동됩니다. 이전 폴더는 복사가 확인된 후에만 제거됩니다. 이전 버전에서 파일을 계속 보관하는 파일 폴더는 그대로 사용됩니다 (스스로 이동하지 않음).
- **키 (Claude API 키)는 암호화되어 저장됩니다:** Windows에서는 계정에 대한 Windows 자체 보호(DPAPI)를 사용하여, Linux에서는 시스템 키링(키링이 없는 경우: 앱이 실행되는 동안만, 따라서 다음에 다시 입력해야 함), Android에서는 Android Keystore를 사용합니다. 이전 버전에서 일반 텍스트로 저장된 키는 처음 읽을 때 암호화됩니다.
- **노이즈 파일**은 저장하는 위치에 저장됩니다 (음악 폴더를 제안합니다).

## PC에서 변경되는 부분

### Windows
| | |
|---|---|
| **읽기** | 자체 설정 외부의 어떤 것도 읽지 않습니다. |
| **aGoldenHub 참고 사항** | 앱이 실행되는 동안 자체 `Settings` 폴더에서 두 개의 작은 메모 파일(`quit.txt`, `raise.txt`)를 약 2초마다 확인합니다. `quit.txt`는 [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public)가 앱을 업데이트, 제거 또는 닫기 전에 남기거나, **강제 종료**를 선택했을 때 앱의 두 번째 복사본이 남기는 파일입니다(열린 복사본은 일반적인 방법으로 종료됨). `raise.txt`는 aGoldenHub에서 앱이 이미 열려 있을 때 앱을 클릭하면 남기는 파일입니다(앱이 전면으로 옴). 앱은 메모를 삭제하고 그 안의 내용을 읽지 않습니다. 시작 시 남은 메모도 삭제합니다. 온라인으로 전송되는 데이터는 없습니다. |
| **쓰기** | 소음 파일을 저장하는 위치 (Windows는 음악 폴더를 제안함) 및 `C:\Users\<you>\aGolden\aGoldenNoise\Settings` (설정, 기록, 즐겨찾기, 스피커, Claude 키를 추가한 경우 암호화됨). |
| **Windows 변경 사항** | *Windows 시작 시 실행*을 켜는 경우에만 해당됩니다. 사용자 시작 목록에 항목 하나가 추가됩니다 (작업 관리자 → 시작 프로그램), 끄면 제거됩니다. |
| **관리자 권한** | 요청하지 않습니다. |

### Linux
| | |
|---|---|
| **읽기** | 자체 설정 외부의 어떤 것도 읽지 않습니다. |
| **쓰기** | `~/aGolden/aGoldenNoise/Settings` (설정, 기록, 즐겨찾기, 스피커, Claude 키를 추가한 경우, 암호화됨) 및 파일을 저장하는 노이즈 파일 (음악 폴더를 제안)입니다. 업데이트를 선택하면: 새 `.AppImage` 파일이 실행 중인 파일 옆에 다운로드되어 덮어씁니다. |
| **시스템 변경 사항** | *로그인 시 시작*을 켜는 경우에만: `~/.config/autostart`의 하나의 파일, 끄면 제거됩니다. |
| **관리자 권한** | 요청하지 않습니다. |

### Android
| | |
|---|---|
| **읽기** | 자체 설정 외부의 어떤 것도 읽지 않습니다. |
| **쓰기** | 파일을 저장하는 노이즈 파일과 자체 개인 저장소. |
| **권한** | 인터넷 (업데이트 확인 및 스피커 조회); 자체 업데이트 설치 (Android에서 요청). |

## 인터넷으로 전송하는 정보

**기본적으로:** 아무것도 전송하지 않습니다. *업데이트 확인* (Windows 및 Linux) 또는 아래로 당기기 (Android) 버튼을 누르거나, *앱 실행 시 업데이트 확인*을 켜면 앱이 열릴 때마다 업데이트를 확인합니다. 스스로 설치하지 않습니다. *업데이트 확인 시 즉시 설치* (켜면 업데이트 확인을 시작하면 찾은 내용을 설치합니다) 버튼을 누르지 않는 한 업데이트를 누릅니다.

- **Windows의 경우,** 기본 맞춤법 검사기가 꺼져 있으므로 앱이 열릴 때 맞춤법 사전이 다운로드되지 않습니다.

기능을 사용할 때만 다음 사항이 발생합니다.

- **업데이트 확인:** `github.com`: 이 저장소의 "최신 릴리스" 주소가 가리키는 곳 (최신 버전) 및 업데이트 시 파일의 일반 다운로드 링크입니다. GitHub은 둘 중 어느 것도 시간당 제한에 포함하지 않습니다. "너무 많음"이라고 표시되면 앱에서 다시 시도할 시간을 알려줍니다.
- **사양 조회 (선택 사항):** 입력한 스피커 브랜드/모델을 `api.anthropic.com` (Claude의 웹 검색 사용) 및 본인의 Claude API 키로 전송합니다.

- **aGoldenHub 카드 및 막대** (설정 → aGoldenHub): 카드는 다른 공개 aGolden 앱 중 하나를 표시하며 [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) 링크가 있습니다. **앱 하단에 aGoldenHub 막대 표시** (기본적으로 꺼짐)는 해당 앱을 탐색하는 막대를 추가합니다. 둘 다 일반 링크입니다. 클릭할 때까지 아무것도 로드되거나 전송되지 않습니다.

이것이 코드에 포함된 주소의 전체 목록입니다. 계정, 광고, 분석 또는 로그 서버는 없습니다. Claude API 키를 추가하면 장치에 남아 `api.anthropic.com`으로만 전송됩니다 (각 답변은 본인의 Claude Console 계정에 몇 센트가 소요됩니다).

## 팝업 및 명령 창

모든 질문과 메시지는 앱 자체의 팝업으로, 자체적인 모양을 가집니다. 명령 창은 두 가지 경우에만 나타나며, 앱 내 팝업이 먼저 해당 작업에 대해 알려줍니다. 업데이트 설치 시 (**v…으로 업데이트**, **강제 업데이트** 또는 **업데이트 확인 시 즉시 설치**: Windows의 명령 프롬프트는 앱이 닫힐 때까지 기다린 후, 이전 .exe 파일을 새 버전으로 대체하고 앱을 다시 열고 스스로 닫습니다), 그리고 위험 구역의 **앱 초기화** / **제거** 시 (앱이 닫힌 후 작업을 완료합니다).

**강제 종료** (이미 실행 중인 앱을 두 번째로 열 때 제공): 실행 중인 앱이 관리자 권한으로 실행되고 Windows에서 종료를 거부하는 경우, 팝업이 이를 알리고 먼저 확인합니다. **예**를 선택한 후에만 앱이 한 번 Windows PowerShell을 창 없이 시작하여 Windows에 관리자 권한을 요청합니다 (Windows는 자체 질문을 표시함). 그리고 해당 복사본을 닫습니다. 다른 작업은 수행되지 않습니다. **아니요**를 선택하면 모든 것이 그대로 유지됩니다.

**종료하시겠습니까?** 질문 (종료 전 확인이 켜져 있을 때 표시)에는 **다시 묻지 않기** 확인란이 있습니다. 이 확인란을 선택하고 **종료**를 누르면 **종료 전 확인**이 꺼지고 설정에서 다시 켤 수 있습니다. 다른 팝업에는 이러한 확인란이 없으며, 위험 구역 및 파일 이동 또는 삭제 작업은 매번 확인합니다.

## 직접 확인하기

- **코드:** 앱이 실행되는 모든 것은 이 저장소에 있습니다 (`desktop/` 및 `web/`은 Windows 및 Linux용, `android/`는 Android용).
- **GitHub에서 빌드:** 모든 릴리스는 이 코드([`.github/workflows/build.yml`](.github/workflows/build.yml))에서 GitHub Actions에 의해 생성되며, GitHub 자체 머신에서 이루어집니다. 수동으로 업로드되는 것은 없습니다. 각 릴리스는 커밋 이름을 지정하고 정확한 빌드에 대한 링크를 제공합니다.
- **서명된 증명:** GitHub는 각 파일을 생성한 빌드를 기록합니다. [GitHub CLI](https://cli.github.com)를 사용하면:

  ```
  gh attestation verify aGoldenNoise.exe -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.apk -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.AppImage -R SirGoldenTaco/agoldennoise-public
  ```

- **SHA-256 및 VirusTotal:** 각 릴리스는 모든 파일의 SHA-256을 나열하고 VirusTotal 검사 링크(약 70개의 백신 엔진)를 제공합니다.
- **로그 서버 없음:** 이 앱은 로그 또는 보고서를 보낼 주소가 없습니다.
- **Android 서명 키**는 aGolden 공개 에디션에만 해당하며, 인증서 이름에 개인 정보가 없습니다 (`CN=aGolden public edition`).
- **직접 빌드:** 저장소를 포크하고 *앱 빌드* 워크플로우를 실행하거나, PC에서:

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

> ⚠️ **앱 초기화** 및 **제거**는 되돌릴 수 없습니다. 기록, 즐겨찾기, 저장된 스피커, Claude 키 및 설정을 삭제합니다. **저장한 파일은** 아래 확인란을 선택하지 않는 한 유지됩니다.

**앱 내:** 설정 → **위험 구역** (진한 빨간색, 열기 전까지 접혀 있음). 버튼을 3번 누르면 앱에서 한 번 더 확인하고 삭제되는 항목과 유지되는 항목을 정확히 보여줍니다. '예'라고 응답해야만 실행됩니다.

- **앱 초기화**는 `Settings` 폴더를 비우고 다시 엽니다.
- **제거**는 `Settings` 및 `bin`, 바로 가기, Windows 시작 시 (Linux: 로그인 시) 제거한 다음 .exe 파일의 위치를 알려줍니다 (파일도 앱 폴더 안에 있는 경우에만 삭제되고, 그렇지 않은 경우 직접 삭제해야 합니다). **사용자가 만든 노이즈 파일은** **저장된 파일도 삭제 (N개 파일, X MB)** (기본적으로 선택 해제됨) 확인란을 선택하지 않는 한 유지됩니다. 사용자가 직접 선택한 폴더는 항상 유지됩니다. 앱 폴더는 내용이 아무것도 남지 않은 경우에만 삭제됩니다.

**수동으로:**

**Windows:** 닫고 (트레이에서도) `aGoldenNoise.exe` 파일을 어디에 두었든 삭제한 다음 `C:\Users\<you>\aGolden\aGoldenNoise` (저장된 파일은 `Files` 폴더에 있습니다. 유지하려면 보관하세요)를 삭제합니다. *Windows 시작 시 시작*을 켜둔 경우 먼저 끄세요.

**Linux:** 닫고 (트레이에서도) `aGoldenNoise.AppImage` 파일을 삭제한 다음 `~/aGolden/aGoldenNoise`를 삭제합니다. *로그인 시 시작*을 켜둔 경우 먼저 끄세요 (또는 `~/.config/autostart`의 파일을 삭제하세요). 시스템 키링에 저장된 키는 데스크톱 키링 앱으로 제거할 때까지 유지됩니다.

**Android:** 설정 → 위험 구역 → **제거** (동일한 확인란: 선택하면 `Documents/aGoldenApps/aGoldenNoise`의 저장된 파일이 즉시 삭제되며, Android 자체 제거를 취소하더라도 삭제됩니다) 또는 앱 아이콘을 길게 눌러 제거 (Uninstall)하세요. 설정 및 키가 함께 삭제됩니다. `Documents/aGoldenApps/aGoldenNoise`에 저장된 파일은 유지됩니다.

## 참고 사항

- Windows 10 / 11 (64비트), Linux (64비트) 및 Android 8 이상.
- 긴 WAV 파일은 매우 큽니다 (시간당 수백 MB). MP3는 훨씬 작습니다.
- MP3 인코딩은 lamejs (LGPL, `web/lamejs-LICENSE.txt` 참조)를 사용합니다.
- 보증 없이 제공되는 취미 프로젝트입니다.
- 버그를 발견하셨나요? [새 이슈 열기](../../issues/new/choose) (개인 정보는 포함하지 마세요). 보안 문제가 있나요? [SECURITY.md](.github/SECURITY.md)를 참조하세요.

## 변경 사항

[CHANGELOG.md](CHANGELOG.md)를 참고하세요. 각 릴리스에는 이전 릴리스 이후 변경된 파일 목록과 함께 줄별 비교 링크가 포함되어 있습니다.

## Licence

[MIT](LICENSE).

## About

Windows, Linux 및 Android에서 갭이나 클릭 없이 반복되는 긴 갈색, 분홍색 또는 흰색 노이즈 파일을 생성합니다. 계정이나 추적은 없습니다. 🎧
