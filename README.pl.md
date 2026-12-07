<!-- source-sha256: 8e72b625225a69d7c84dff6c1a2e6ad39999486294487f0c194f7aab0e85243c -->
> Ta strona została przetłumaczona maszynowo i może zawierać błędy. Wersją odniesienia jest strona po angielsku: [README.md](README.md).

# aGoldenNoise

Tworzy jeden długi plik dźwiękowy (brązowy, różowy, biały i inne), który zapętla się bez przerw i trzasków, na Windows, Linux i Android. Umieść go na pamięci USB i pozwól głośnikom odtwarzać go w pętli.

Darmowy i otwartego oprogramowania. Pliki do pobrania są tworzone z kodu w tym repozytorium przez GitHub, i możesz to sprawdzić sam (zobacz [Sprawdź to sam](#checking-it-yourself)).

> [!WARNING]
> **Używany w niewłaściwy sposób, może uszkodzić głośniki.** Godziny szumu, zwłaszcza brązowego z głębokim basem, głośna głośność lub filtr dolnoprzepustowy ustawiony poniżej możliwości odtwarzania przez głośniki, mocno obciążają głośnik niskotonowy i wzmacniacz. Mogą się przegrzać, trzeszczeć lub ulec trwałemu uszkodzeniu. Aby zachować bezpieczeństwo: dodaj swoje głośniki w sekcji **Moje głośniki** i włącz *Utrzymuj losowość i delikatne zmiany w bezpiecznych granicach dla używanych głośników* (na początku wyłączone), lub, bez dodanych głośników, włącz *Zabezpiecz bas, gdy nie dodano głośników* (Ustawienia → Głośniki, na początku wyłączone), zacznij od niskiej głośności i zatrzymaj się, jeśli usłyszysz trzaski, grzechotanie lub zniekształcenia (pozostaw je do ostygnięcia przed ponownym odtworzeniem). Głośniki pozostawione do odtwarzania przez kilka godzin powinny znajdować się w otwartej, przewiewnej przestrzeni. Jesteś odpowiedzialny za wybraną głośność i ustawienia.

## Languages

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 języków: English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 i 繁體中文. Wszystkie poza angielskim zostały przetłumaczone za pomocą lokalnego modelu AI, a następnie sprawdzone: kilka linii może pozostać w języku angielskim lub brzmieć nieco sztywno. Poprawki mile widziane (otwórz zgłoszenie).

Aplikacja otwiera się w języku Twojego urządzenia, jeśli go posiada, w przeciwnym razie w języku angielskim. **Ustawienia → Język** zmienia go w dowolnym momencie: menu, które można zwinąć, z polem wyszukiwania, każdy język zapisany własną nazwą. Każdy tekst znajduje się w samej aplikacji (`web/lang/`): nic nie jest tłumaczone online i nic nie jest pobierane.

## Specjalne podziękowania

- **Leyley** ([@blankedblaze-a11y](https://github.com/blankedblaze-a11y)): mózg, testowanie i pomysły
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): mózg, testowanie i pomysły
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): mózg, testowanie i pomysły
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): mózg, testowanie i pomysły

## Podgląd

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-make-dark.png"><img src="docs/screenshots/noise-make-dark.png" width="420" alt="Wygeneruj dźwięk"></a><br><b>Wygeneruj dźwięk</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-make-light.png"><img src="docs/screenshots/noise-make-light.png" width="420" alt="Tryb jasny"></a><br><b>Tryb jasny</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-settings-dark.png"><img src="docs/screenshots/noise-settings-dark.png" width="420" alt="Ustawienia"></a><br><b>Ustawienia</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-phone-amoled.png"><img src="docs/screenshots/noise-phone-amoled.png" width="220" alt="Na Androidzie (AMOLED)"></a><br><b>Na Androidzie (AMOLED)</b></td></tr>
</table>

<sub>Zrzuty ekranu przedstawiają interfejs aplikacji stworzony z tego kodu (mała etykieta *Web* / *Android* obok nazwy wskazuje tryb podglądu, w którym zostały wykonane).</sub>

## Pierwsze uruchomienie

Za pierwszym uruchomieniem (i raz po aktualizacji) krótki **Start setup** przeprowadzi Cię przez wszystkie ustawienia, po jednym ekranie na raz. Nic się nie zmieni, chyba że sam to zmienisz; **Pomiń start setup** pozostawi wszystko bez zmian, a Ustawienia → Start setup → **Uruchom start setup ponownie** wyświetli go ponownie. **Zapytaj przed zamknięciem** (Ustawienia, wyłączone) spowoduje, że X i Zamknij najpierw poproszą o potwierdzenie.

## Co to robi

- **Siedem dźwięków:** Głęboki, Brązowy, Różowy, Szary, Biały, Niebieski i Fioletowy, z suwakiem *Koloru* (dB na oktawę).
- **Tekstura i kształt:** Gładki, Płaski, Aksamitny lub Trzaskający z *Gęstością*; stromość i charakter filtra.
- **🎲 Losuj, 〰 Popchnij, Zresetuj:** i zablokuj dowolne ustawienie (prawym przyciskiem myszy / długie naciśnięcie), aby Losuj je pominął; **▶ Posłuchaj** podglądu.
- **Kody dźwięków:** każdy dźwięk ma kod, taki jak `AGN1-…`: skopiuj go, aby zachować lub udostępnić, wklej, aby przywrócić ustawienia. Plik niestandardowego dźwięku jest nazwany według jego kodu.
- **Historia:** z ★ ulubionymi.
- **Dowolna długość, bez szwów:** 1, 8, 10, 12 lub 24 godziny lub własna długość, jako MP3, wysokiej jakości MP3 lub WAV.
- **Moje głośniki (opcjonalnie):** dodaj je ręcznie lub wyszukaj ich specyfikacje (z własnym kluczem API Claude); *Zapewnij bezpieczeństwo* utrzymuje Losuj i Popchnij w bezpiecznych granicach dla nich.
- **AI pozostaje niewidoczne, dopóki go nie chcesz.** Ustawienia → **Pokaż funkcje AI** wyłącza je na początku: dopóki go nie włączysz, nic o AI nie pojawia się w aplikacji, każde ustawienie AI jest wyłączone i nic nie jest wysyłane do AI.
- **Chroń bas, gdy nie dodano głośników (opcjonalnie, wyłączone):** Ustawienia → Głośniki. Gdy jest włączone i nie używasz głośników, podgląd i plik odcinają najgłębszy bas poniżej 40 Hz (informacja o tym znajduje się pod **Utwórz plik**); Twoje ustawienie Niskie cięcie pozostaje niezmienione. Poniżej tego, co głośniki mogą odtworzyć, najgłębszy bas nie wydaje dźwięku, a jedynie porusza i nagrzewa głośnik niskotonowy.
- **Aktualizacje:** *Sprawdź dostępność aktualizacji* (Ustawienia → Aktualizacje; Android: przeciągnij w dół). *Sprawdzaj dostępność aktualizacji przy uruchomieniu aplikacji* jest opcjonalne. *Zainstaluj od razu po naciśnięciu Sprawdź dostępność aktualizacji* (Ustawienia → Aktualizacje, wyłączone) instaluje wersję znalezioną przez rozpoczęte przez Ciebie sprawdzenie.
- **Twój wygląd:** Jasny, Ciemny i motyw AMOLED, rozmiar tekstu, opcje tacy systemowej i *Uruchom z Windows* (Linux: *Uruchom przy logowaniu*), wszystkie wyłączone. Na Linuxie ikona tacy systemowej wymaga obsługi AppIndicator (na GNOME, rozszerzenie).

**Wszystko zaczyna się wyłączone.** Każdy przełącznik w Ustawieniach jest wyłączony za pierwszym uruchomieniem, a aplikacja nie łączy się z Internetem, dopóki nie naciśniesz czegokolwiek. Motyw podąża za ustawieniem jasnego/ciemnego Twojego urządzenia, dopóki nie wybierzesz innego.
Limity głośników (*Utrzymuj Losuj i Popchnij w bezpiecznych granicach dla używanych głośników*), *Chroń bas, gdy nie dodano głośników* i każda blokada dla głośnika również są wyłączone na początku.

## Pobieranie i uruchamianie

### Windows 10 / 11 (64-bit)
1. Pobierz **`aGoldenNoise.exe`** z [najnowszej wersji](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest).
2. Uruchom. Nic nie trzeba instalować.
3. Plik nie jest podpisany cyfrowo (to kosztuje pieniądze każdego roku), więc Windows może wyświetlić komunikat *"Windows chroni twój komputer"*: kliknij **Więcej informacji → Uruchom mimo wszystko**. Aby upewnić się, że plik został rzeczywiście zbudowany z tego kodu, zobacz [Sprawdzenie samodzielnie](#checking-it-yourself).

### Linux (64-bit)
1. Pobierz **`aGoldenNoise.AppImage`** z [najnowszej wersji](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest).
2. Uczyń go wykonywalnym: prawy przycisk myszy → Właściwości → *Zezwól na uruchamianie pliku jako programu*, lub `chmod +x aGoldenNoise.AppImage`.
3. Otwórz go. Nic nie trzeba instalować, nie są wymagane uprawnienia administratora. Jeśli się nie otwiera, uruchom go z terminala, aby zobaczyć przyczynę; niektóre systemy wymagają FUSE 2 dla AppImages (Ubuntu 24.04 lub nowsze: `sudo apt install libfuse2t64`).

### Android 8 lub nowszy
1. Pobierz plik **`aGoldenNoise.apk`** z [najnowszej wersji](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest) na swój telefon.
2. Otwórz go i zezwól przeglądarce na instalowanie aplikacji, gdy Android o to zapyta.
3. Zainstaluj. Aktualizacje pobierane są tylko z tego repozytorium.

Lub zainstaluj go z [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), który instaluje i aktualizuje wszystkie aplikacje aGolden.

Plik .exe i AppImage uruchamiają się z dowolnego folderu, w którym je umieścisz, i możesz je przenosić w dowolnym momencie: aplikacja przechowuje dane w
swoim własnym folderze (zobacz [Gdzie przechowuje dane](#where-it-keeps-things)), nigdy obok niego.

## Gdzie przechowuje dane

- **Windows:** wszystko, co aplikacja przechowuje, znajduje się w jednym folderze w Twoim koncie Windows, `C:\Users\<you>\aGolden\aGoldenNoise`:
  `Settings` (jej ustawienia, historia, ulubione, Twoje głośniki, Twój klucz Claude, jeśli go dodasz) i, jeśli aplikacja potrzebuje programu pomocniczego, `bin` (sprawdzany pod kątem SHA-256 przed każdym uruchomieniem; nic nie jest uruchamiane z folderu tymczasowego). Tylko Twoje konto może go otworzyć, więc każde konto
  na współdzielonym komputerze ma swój własny.
- **Linux:** to samo, w `~/aGolden/aGoldenNoise`.
- **Android:** ustawienia i klucze pozostają w aplikacji; plik szumu jest zapisywany tam, gdzie go zapiszesz.
- **Plik .exe (lub AppImage) może znajdować się w dowolnym folderze** i możesz go przenieść w dowolnym momencie: nic od tego nie zależy. Nigdy
  nie przesuwa się samodzielnie.
- **Migracja ze starszej wersji:** jej ustawienia są przenoszone tutaj raz z `%APPDATA%\aGoldenNoise` (Linux `~/.config/aGoldenNoise`);
  stary folder jest usuwany dopiero po sprawdzeniu kopiowania. Folder z plikami, którego używała starsza wersja i który nadal zawiera
  pliki, pozostaje używany (nic nie przesuwa się samodzielnie).
- **Klucze (Twój klucz API Claude) są przechowywane w postaci zaszyfrowanej:** w systemie Windows za pomocą wbudowanej ochrony konta Windows (DPAPI), w systemie Linux w
  systemowym keyringu (bez keyringu: tylko podczas działania aplikacji, więc wpisujesz go ponownie następnym razem), na Androidzie w Android Keystore.
  Klucz ze starszej wersji przechowywany w postaci zwykłego tekstu jest szyfrowany za pierwszym razem, gdy jest odczytywany.
- **Pliki szumu** są zapisywane tam, gdzie je zapiszesz (sugeruje folder Muzyka).

## Co dotyka w Twoim komputerze PC

### Windows
| | |
|---|---|
| **Reads** | Nic poza własnymi ustawieniami. |
| **Notes from aGoldenHub** | Podczas działania aplikacja sprawdza mniej więcej dwa razy na sekundę obecność dwóch małych plików notatek w swoim folderze `Settings`: `quit.txt`, pozostawianego przez [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) przed aktualizacją, odinstalowaniem lub zamknięciem aplikacji, lub przez drugą kopię tej aplikacji, gdy wybierzesz **Force close** (otwarta kopia wtedy zamyka się normalnie), oraz `raise.txt`, pozostawianego przez aGoldenHub, gdy klikniesz aplikację tam, gdy jest już otwarta (przechodzi na wierzch). Aplikacja usuwa notatkę i nic z niej nie odczytuje; usuwa również pozostałą przy starcie. Nic nie jest wysyłane online. |
| **Writes** | Plik z szumem, w którym go zapisujesz (Windows sugeruje folder Muzyka), oraz `C:\Users\<you>\aGolden\aGoldenNoise\Settings` (ustawienia, historia, ulubione, twoje głośniki, twój klucz Claude, jeśli go dodasz, zaszyfrowane). |
| **Changes to Windows** | Tylko jeśli włączysz *Start with Windows*: jeden wpis na liście uruchamiania użytkownika (Task Manager → Startup apps), usuwany po wyłączeniu. |
| **Administrator rights** | Nigdy nie wymagane. |

### Linux
| | |
|---|---|
| **Reads** | Nic poza własnymi ustawieniami. |
| **Writes** | `~/aGolden/aGoldenNoise/Settings` (ustawienia, historia, ulubione, twoje głośniki, twój klucz Claude, jeśli go dodasz, zaszyfrowane) oraz plik z szumem, w którym go zapisujesz (sugeruje folder Muzyka). Podczas aktualizacji, którą wybierzesz: nowy `.AppImage` jest pobierany obok aktualnie uruchomionego i go nadpisuje. |
| **Changes to your system** | Tylko jeśli włączysz *Uruchom przy logowaniu*: jeden plik w `~/.config/autostart`, usuwany po wyłączeniu. |
| **Administrator rights** | Nigdy nie wymagane. |

### Android
| | |
|---|---|
| **Odczytuje** | Nic poza własnymi ustawieniami. |
| **Zapisuje** | Plik z szumem, w którym go zapisujesz, oraz własne prywatne miejsce przechowywania. |
| **Uprawnienia** | Internet (sprawdzanie aktualizacji i wyszukiwanie głośnika); instalacja własnych aktualizacji (Android pyta). |

## Co wysyła przez internet

**Samo w sobie:** nic. Sprawdza dostępność aktualizacji tylko wtedy, gdy naciśniesz *Sprawdź aktualizacje* (Windows i Linux) lub przeciągniesz w dół (Android), albo za każdym razem, gdy się uruchomi, jeśli włączysz *Sprawdź aktualizacje przy uruchomieniu aplikacji*. Nigdy nie instaluje się samodzielnie: naciskasz Aktualizuj, chyba że włączysz *Zainstaluj od razu po naciśnięciu Sprawdź aktualizacje* (wtedy sprawdzenie, które uruchomisz, zainstaluje to, co znajdzie).

- **W systemie Windows,** wbudowana korekta pisowni jest wyłączona, więc żaden słownik nie jest pobierany podczas uruchamiania aplikacji.

Wszystko inne dzieje się tylko wtedy, gdy korzystasz z funkcji:

- **Sprawdzanie aktualizacji:** `github.com`: gdzie wskazuje adres „najnowsze wydanie” tego repozytorium (czyli najnowsza wersja) oraz bezpośredni link do pobrania pliku podczas aktualizacji. GitHub nie liczy żadnego z nich do swojego limitu godzinowego; jeśli kiedykolwiek wyświetli się „za dużo”, aplikacja poinformuje Cię, kiedy spróbować ponownie.
- **Wyszukiwanie specyfikacji (opcjonalne):** marka / model głośnika, który wpisałeś do `api.anthropic.com` (z wyszukiwaniem w sieci Claude) oraz Twój klucz API Claude.

- **Karta i pasek aGoldenHub** (Ustawienia → aGoldenHub): karta wyświetla jedną z innych publicznych aplikacji aGolden, z linkiem do [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public); **Pokaż pasek aGoldenHub na dole aplikacji** (wyłączony domyślnie) dodaje pasek, który przechodzi przez nie. Obydwa to zwykłe linki: nic nie jest ładowane ani wysyłane, dopóki w nie nie klikniesz.

To kompletna lista adresów w kodzie. Nie ma konta, reklam, analizy ani serwera logów. Klucz API Claude, jeśli go dodasz, pozostaje na Twoim urządzeniu i trafia tylko do `api.anthropic.com` (każda odpowiedź kosztuje kilka centów na Twoim koncie Claude Console).

## Okna wyskakujące i okna poleceń

Każde pytanie i wiadomość to własne okno wyskakujące aplikacji, o jej własnym wyglądzie. Okno poleceń pojawia się tylko w dwóch przypadkach, a okno wyskakujące w aplikacji informuje o tym wcześniej, co robi: podczas instalacji aktualizacji (**Aktualizacja do v…**, **Wymuś aktualizację** lub **Zainstaluj od razu po naciśnięciu Sprawdź aktualizacje**: własne okno poleceń Windows czeka na zamknięcie aplikacji, umieszcza nową wersję w miejscu starego .exe, otwiera aplikację ponownie i zamyka się), oraz dla **Zresetuj aplikację** / **Odinstaluj** w Strefie Zagrożenia (kończy zadanie po zamknięciu aplikacji).

**Wymuś zamknięcie** (oferowane po otwarciu drugiej kopii, gdy jedna już jest otwarta): jeśli otwarta kopia działa jako administrator i Windows odmawia jej zamknięcia, pojawia się okno wyskakujące z informacją o tym i prosi o potwierdzenie. Dopiero po naciśnięciu **Tak** aplikacja uruchamia Windows PowerShell raz, bez okna, aby poprosić Windows o uprawnienia administratora (Windows wyświetla własne pytanie) i zamknąć tę kopię; nic innego nie jest uruchamiane. **Nie** pozostawia wszystko bez zmian.

Pytanie **Czy na pewno zamknąć…?** (wyświetlane, gdy włączona jest opcja **Zapytaj przed zamknięciem**) ma pole wyboru **Nie pytaj ponownie**: zaznaczenie go i naciśnięcie **Zamknij** wyłącza opcję **Zapytaj przed zamknięciem**, a Ustawienia pozwalają ją ponownie włączyć. Żadne inne okno wyskakujące nie ma takiego pola wyboru; Strefa Zagrożenia i wszystko, co przenosi lub usuwa pliki, pytają za każdym razem.

## Sprawdzanie samodzielnie

- **Kod:** wszystko, co uruchamia aplikacja, znajduje się w tym repozytorium (`desktop/` i `web/` dla Windows i Linux, `android/` dla Androida).
- **Zbudowane przez GitHub:** każda wersja jest tworzona przez GitHub Actions z tego kodu ([`.github/workflows/build.yml`](.github/workflows/build.yml)), na maszynach samego GitHub; nic nie jest przesyłane ręcznie. Każda wersja podaje nazwę commita i linkuje do dokładnego procesu budowania.
- **Podpisane potwierdzenia:** GitHub podpisuje rekord, który plik został zbudowany z którego procesu. Z użyciem [GitHub CLI](https://cli.github.com):

  ```
  gh attestation verify aGoldenNoise.exe -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.apk -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.AppImage -R SirGoldenTaco/agoldennoise-public
  ```

- **SHA-256 i VirusTotal:** każda wersja zawiera sumę SHA-256 każdego pliku i link do skanu VirusTotal (około 70 silników antywirusowych).
- **Brak serwera logów:** aplikacja nie ma adresu do wysyłania logów ani raportów.
- **Klucz podpisu Android** należy tylko do publicznych edycji aGolden; nazwa jego certyfikatu nie zawiera imienia osoby (`CN=aGolden public edition`).
- **Skompiluj samodzielnie:** rozwidl repozytorium i uruchom workflow *Build apps*, lub na swoim komputerze:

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

## Removing it

> ⚠️ **Zresetuj aplikację** i **Odinstaluj** są nieodwracalne: usuwają twoją historię, ulubione, zapisane głośniki, klucz Claude i jego ustawienia. **Zapisane pliki pozostają** chyba że zaznaczysz pole poniżej.

**Z poziomu aplikacji:** Ustawienia → **Strefa zagrożenia** (ciemnoczerwona, zwinięta, dopóki jej nie rozwiniesz). Naciśnij przycisk 3 razy, a następnie aplikacja
zadaje jeszcze jedno pytanie i pokazuje dokładnie, co zostanie usunięte, a co pozostanie; nic się nie stanie, dopóki nie powiesz Tak.

- **Zresetuj aplikację** czyści jej folder `Settings` i otwiera go ponownie.
- **Odinstaluj** usuwa jej foldery `Settings` i `bin`, skróty oraz uruchamianie wraz z Windows (Linux: przy logowaniu), a następnie informuje
  o lokalizacji .exe (zostanie usunięty tylko wtedy, gdy znajduje się w folderze aplikacji; w przeciwnym razie usuń go samodzielnie).
  **Wygenerowane pliki szumów pozostają**, chyba że zaznaczysz **Usuń również moje zapisane pliki (N plików, X MB)** (domyślnie odznaczone). Folder wybrany przez Ciebie zawsze pozostaje. Folder aplikacji zostanie usunięty tylko wtedy, gdy nic w nim nie zostanie.

**Ręcznie:**

**Windows:** Zamknij ją (również z zasobnika systemowego) i usuń `aGoldenNoise.exe` gdziekolwiek go umieściłeś, a następnie `C:\Users\<you>\aGolden\aGoldenNoise`
(jej folder `Files` zawiera twoje zapisane dane: zachowaj go, jeśli chcesz). Jeśli włączyłeś *Uruchom z Windowsem*, wyłącz go najpierw.

**Linux:** Zamknij ją (również z zasobnika systemowego) i usuń `aGoldenNoise.AppImage`, a następnie `~/aGolden/aGoldenNoise`. Jeśli włączyłeś *Uruchamiaj przy logowaniu*,
wyłącz go najpierw (lub usuń jego plik w `~/.config/autostart`). Klucz zapisany w menedżerze kluczy systemu pozostaje tam, dopóki nie usuniesz
go za pomocą aplikacji do zarządzania kluczami pulpitu.

**Android:** Ustawienia → Strefa zagrożenia → **Odinstaluj** (z tym samym polem: po zaznaczeniu twoje zapisane pliki w
`Documents/aGoldenApps/aGoldenNoise` zostaną usunięte od razu, nawet jeśli następnie anulujesz odinstalowanie przez Androida), lub odinstaluj ją
jak każdą inną aplikację (długo naciśnij ikonę → Odinstaluj): jej ustawienia i klucze zostaną z nią usunięte; zapisane pliki w
`Documents/aGoldenApps/aGoldenNoise` pozostaną.

## Uwagi

- Windows 10 / 11 (64-bit), Linux (64-bit) i Android 8 lub nowszy.
- Długie pliki WAV są bardzo duże (setki MB na godzinę); MP3 jest znacznie mniejsze.
- Kodowanie MP3 wykorzystuje lamejs (LGPL, zobacz `web/lamejs-LICENSE.txt`).
- Projekt hobbystyczny, dostarczany w takim stanie, w jakim jest, bez gwarancji.
- Znalazłeś błąd? [Zgłoś problem](../../issues/new/choose) (nie podawaj w nim danych osobowych). Problem z bezpieczeństwem? Zobacz [SECURITY.md](.github/SECURITY.md).

## Co się zmieniło

Zobacz [CHANGELOG.md](CHANGELOG.md). Każda wersja zawiera również listę zmienionych plików od poprzedniej, z linkiem do porównania wiersz po wierszu.

## Licence

[MIT](LICENSE).

## About

Tworzy jeden długi plik szumu brązowego, różowego lub białego, który zapętla się bez przerwy i kliknięć, na Windows, Linux i Android. Bez konta, bez śledzenia.
