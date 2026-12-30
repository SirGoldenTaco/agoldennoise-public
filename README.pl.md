<!-- source-sha256: 8b0943316bad643dda2b970feefcc512bb8f321c770c57b36afab0e6e2681878 -->
> Ta strona została przetłumaczona maszynowo i może zawierać błędy. Wersją odniesienia jest strona po angielsku: [README.md](README.md).

<p align="center"><img src="docs/screenshots/banner.png" alt="aGoldenNoise" width="100%"></p>

# aGoldenNoise

Tworzy jeden długi plik szumu (brązowy, różowy, biały i inne), który odtwarza się w pętli bez przerw ani kliknięć, na Windows, Linux i Android. Włóż go na klucz USB i pozwól swoim głośnikom odtwarzać go w pętli.

Darmowy i otwartoźródłowy. Pliki do pobrania są budowane z kodu w tym repozytorium przez GitHub, a możesz to sam sprawdzić (zobacz [Sprawdzenie samodzielnie](#checking-it-yourself)).

> [!WARNING]
> **Używane w niewłaściwy sposób, może uszkodzić Twoje głośniki.** Godziny szumu, szczególnie brązowego szumu z głębokim basem, głośna głośność lub ustawienie dolnej granicy częstotliwości niższej, niż są w stanie odtworzyć Twoje głośniki, mocno obciążają woofer i wzmacniacz. Mogą się przegrzać, trzeszczeć lub ulec trwałemu uszkodzeniu. Aby zachować bezpieczeństwo: dodaj swoje głośniki w **Moje głośniki** i włącz *Utrzymuj Randomize i Nudge w granicach bezpiecznych dla używanych głośników* (domyślnie wyłączona) lub, jeśli nie dodano głośników, włącz *Utrzymuj bas w bezpiecznych granicach, gdy nie dodano głośników* (Ustawienia → Głośniki, domyślnie wyłączona), zacznij od niskiej głośności i zatrzymaj odtwarzanie, jeśli usłyszysz trzaski, brzęczenie lub zniekształcenia (pozwól im ostygnąć przed ponownym odtwarzaniem). Głośniki pozostawione do odtwarzania przez godziny powinny znajdować się w otwartej, przewiewnej przestrzeni. Odpowiadasz za wybraną głośność i ustawienia.

## Języki

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 języków: English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 and 繁體中文. Wszystkie oprócz angielskiego zostały przetłumaczone za pomocą lokalnego modelu AI, a następnie
sprawdzone: kilka linii może pozostać po angielsku lub brzmieć nieco sztywno. Poprawki są mile widziane (otwórz problem).

Aplikacja otwiera się w języku Twojego urządzenia, jeśli go obsługuje, w przeciwnym razie w języku angielskim. **Ustawienia → Język** pozwala go zmienić w dowolnym momencie: to menu, które można zwijać, z polem wyszukiwania, a każdy język jest zapisany pod własną nazwą. Wszystkie teksty znajdują się w samej aplikacji (`web/lang/`): nic nie jest tłumaczone online i nic nie jest pobierane.

## Specjalne podziękowania

- **Leyley** ([@ThatGirlLeyley](https://github.com/ThatGirlLeyley)): ludzki mózg, testy i pomysły
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): ludzki mózg, testy i pomysły
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): ludzki mózg, testy i pomysły
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): ludzki mózg, testy i pomysły

## Podgląd

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-make-dark.png"><img src="docs/screenshots/noise-make-dark.png" width="420" alt="Utwórz dźwięk"></a><br><b>Utwórz dźwięk</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-make-light.png"><img src="docs/screenshots/noise-make-light.png" width="420" alt="Jasny motyw"></a><br><b>Jasny motyw</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-settings-dark.png"><img src="docs/screenshots/noise-settings-dark.png" width="420" alt="Ustawienia"></a><br><b>Ustawienia</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-phone-amoled.png"><img src="docs/screenshots/noise-phone-amoled.png" width="220" alt="Na Androidzie (AMOLED)"></a><br><b>Na Androidzie (AMOLED)</b></td></tr>
</table>

<sub>Zrzuty ekranu przedstawiają interfejs aplikacji stworzony na podstawie tego kodu (mała etykieta *Web* / *Android* obok nazwy wskazuje tryb podglądu, w którym zostały wykonane).</sub>

## Pierwsze uruchomienie

Pierwszy raz, gdy otworzysz aplikację (oraz raz po aktualizacji), krótkie **Konfiguracja startowa** przeprowadzi Cię przez każde ustawienie, po jednym ekranie na raz. Nic się nie zmieni, jeśli tego nie zmienisz; **Pomiń konfigurację startową** pozostawia wszystko bez zmian, a Ustawienia → Konfiguracja startowa → **Uruchom konfigurację startową ponownie** wyświetli ją ponownie. **Pytaj przed wyjściem** (Ustawienia, wyłączona) sprawia, że przycisk X i Wyjdź najpierw o to pytają.

## Co robi

- **Siedem dźwięków:** Głęboki, Brązowy, Różowy, Szary, Biały, Niebieski i Fioletowy, ze suwakiem *Kolor* (dB na oktawę).
- **Tekstura i kształt:** Gładki, Płaski, Aksamitny lub Trzeszczenie z parametrem *Gęstość*; stromizna i charakter filtra.
- **🎲 Randomize, 〰 Nudge, Resetuj:** oraz blokada dowolnego ustawienia (prawy przycisk myszy / długie przytrzymanie), aby Randomize go nie zmieniał; **▶ Listen**, aby posłuchać podglądu.
- **Kody dźwięków:** każdy dźwięk ma kod, np. `AGN1-…`: skopiuj go, aby go zachować lub udostępnić, wklej, aby odzyskać jego ustawienia. Plik niestandardowego dźwięku jest nazwany według jego kodu.
- **Historia:** z ulubionymi oznaczonymi gwiazdką ★.
- **▶ Odtwarzaj z aplikacji:** zakładka Play odtwarza bieżący dźwięk bez pliku i kontynuuje odtwarzanie w zasobniku systemowym: głośność, ⛶ Pełny ekran i timer snu z płynnym wyciszeniem. **Odtwarzaj wg harmonogramu, codziennie** (wyłączone): od jednej godziny do drugiej; aplikacja musi być uruchomiona (liczy się zasobnik), nic nie jest instalowane w Windows, aby ją obudzić. **Uwaga o przerwie na ochłodzenie** (wyłączone): po 3 do 5 godzinach bez przerwy sugeruje 15-minutową przerwę i nigdy nie zatrzymuje dźwięku samodzielnie.
- **Mieszaj drugi dźwięk** z jego poziomem oraz **🔁 Posłuchaj szwu pętli** (ostatnie 3 sekundy bezpośrednio w pierwsze 3) przed utworzeniem pliku.
- **💾 Zapisz na USB:** wybierz swój pendrive raz; po tym plik trafia bezpośrednio na niego, bez okna wyboru pliku (aplikacja informuje o tym, gdy nie jest podłączony).
- **Dowolna długość, bez szwów:** 1, 8, 10, 12 lub 24 godziny lub własna długość, jako MP3, wysokiej jakości MP3 lub WAV.
- **Moje głośniki (opcjonalnie):** dodaj swoje ręcznie lub sprawdź ich specyfikacje (✨ Sprawdź specyfikacje: AI, która może przeszukiwać internet, Claude z własnym kluczem); *Uczyń to bezpiecznym* utrzymuje Randomize i Nudge w granicach bezpiecznych dla nich.
- **✨ AI (opcjonalnie, wyłączone: Ustawienia → AI/Internet zaczyna się od Wyłącz).** ✨ Sprawdź specyfikacje wymaga modelu, który może przeszukiwać internet (Claude). Wybór, kto odpowiada: **Claude** (własny klucz, `api.anthropic.com`), **OpenRouter** (własny klucz, `openrouter.ai`; darmowe modele są uruchamiane przez dostawców, którzy mogą przechowywać to, co wysyłasz, i karta o tym informuje), **Inna usługa** (dowolny adres i klucz zgodny z OpenAI, które wpiszesz) lub **Na tym komputerze** (Ollama na `127.0.0.1:11434`: nic nie opuszcza Twojego komputera). Każda karta informuje, dokąd dane są wysyłane i co jest przesyłane.
- **AI pozostaje niewidoczna, dopóki jej nie chcesz.** Ustawienia → **Pokaż funkcje AI** zaczyna się od wyłączonego: dopóki jej nie włączysz, nic o AI nie pojawia się nigdzie w aplikacji, wszystkie ustawienia AI są wyłączone i nic nigdy nie jest wysyłane do AI.
- **Utrzymuj bas bezpiecznie, gdy nie dodano głośników (opcjonalnie, wyłączone):** Ustawienia → Głośniki. Gdy jest włączone i nie używa się głośników, podgląd i plik odcinają najgłębszy bas poniżej 40 Hz (linia pod **Utwórz plik** o tym informuje); Twoje własne ustawienie Niskie cięcie nie jest zmieniane. Poniżej zakresu, jaki głośniki mogą odtworzyć, najgłębszy bas nie wydaje dźwięku i jedynie porusza i nagrzewa woofer.
- **Kopia zapasowa (opcjonalnie, wyłączone):** kopie ustawień tej aplikacji w miejscach, które wybierzesz: folder (działają też foldery OneDrive, Google Drive i Dropbox), pendrive lub WebDAV / Nextcloud (adres, który wpiszesz). Twoje klucze trafiają do kopii tylko wtedy, gdy ją zabezpieczysz hasłem (AES-256-GCM).
- **Ustawienia → Logi:** aplikacja przechowuje krótką listę własnych błędów tylko na tym komputerze (`Settings\logs\errors.txt`, maksymalnie 512 KB); nic nie jest wysyłane. **Eksportuj moje logi** zapisuje kopię z Twoim nazwiskiem użytkownika, nazwą tego komputera, folderem domowym, adresem e-mail i adresami internetowymi oraz kluczami usuniętymi, i pokazuje ją przed zapisaniem.
- **Aktualizacje:** *Sprawdzaj dostępność aktualizacji* (Ustawienia → Aktualizacje; Android: pociągnij w dół). *Sprawdzaj dostępność aktualizacji przy uruchomieniu aplikacji* jest opcjonalne. *Instaluj od razu, gdy naciśniesz Sprawdź dostępność aktualizacji* (Ustawienia → Aktualizacje, wyłączone) instaluje wersję, którą znajdzie rozpoczęta przez Ciebie kontrola.
- **Twój wygląd:** motywy Jasny, Ciemny i AMOLED, rozmiar tekstu, ruch, opcje zasobnika i *Uruchamiaj z Windows* (Linux: *Uruchamiaj, gdy się zaloguję*), wszystko wyłączone. Na Linux ikona zasobnika wymaga wsparcia AppIndicator (w GNOME rozszerzenie).

**Wszystko zaczyna się w stanie wyłączonym.** Każdy przełącznik w Ustawieniach jest wyłączony przy pierwszym otwarciu aplikacji, a aplikacja nie łączy się z internetem, dopóki nie naciśniesz czegoś. Motyw podąża za ustawieniem jasnego / ciemnego trybu Twojego urządzenia, dopóki nie wybierzesz jednego.
Ograniczenia głośników (*Keep Randomize and Nudge inside what's safe for the speakers in use*), *Keep the bass safe when no speakers are added* oraz wszystkie blokady dla poszczególnych głośników również zaczynają się w stanie wyłączonym.

## Pobierz i uruchom

### Windows 10 / 11 (64-bit)
1. Pobierz **`aGoldenNoise.exe`** z [najnowszej wersji](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest).
2. Uruchom go. Nie ma nic do instalacji.
3. Plik nie jest podpisany cyfrowo (to kosztuje pieniądze co roku), więc Windows może wyświetlić komunikat *„Windows chronił Twój komputer“*: kliknij **Więcej informacji → Uruchom mimo to**. Aby mieć pewność, że plik został naprawdę zbudowany z tego kodu, zobacz [Sprawdzanie samodzielnie](#checking-it-yourself).

### Linux (64-bit)
1. Pobierz **`aGoldenNoise.AppImage`** z [najnowszej wersji](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest).
2. Umożliw jego uruchomienie: kliknij prawym przyciskiem myszy → Właściwości → *Zezwól na wykonywanie pliku jako programu*, lub `chmod +x aGoldenNoise.AppImage`.
3. Otwórz go. Nie ma nic do instalowania, nie są wymagane uprawnienia administratora. Jeśli się nie otworzy, uruchom go z terminala, aby zobaczyć powód; niektóre systemy wymagają FUSE 2 dla plików AppImage (Ubuntu 24.04 lub nowszy: `sudo apt install libfuse2t64`).

### Android 8 or newer
1. Pobierz **`aGoldenNoise.apk`** z [najnowszej wersji](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest) na swój telefon.
2. Otwórz plik i zezwól przeglądarce na instalowanie aplikacji, gdy Android o to poprosi.
3. Zainstaluj. Aktualizacje pochodzą wyłącznie z tego repozytorium.

Możesz też zainstalować aplikację z [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), który instaluje i aktualizuje każdą aplikację aGolden.

Pliki .exe i AppImage działają z dowolnego folderu, w którym je umieścisz, i możesz je przenosić w dowolnym momencie: aplikacja przechowuje swoje dane we własnym folderze (patrz [Gdzie przechowuje dane](#where-it-keeps-things)), nigdy obok niego.

## Gdzie przechowuje dane

- **Windows:** wszystko, co aplikacja przechowuje, znajduje się w jednym folderze Twojego konta Windows, `C:\Users\<you>\aGolden\aGoldenNoise`:
  `Settings` (jej ustawienia, historia, ulubione, Twoje głośniki, Twoje klucze AI, jeśli je dodasz, do którego klucza USB zapisuje funkcja Save to USB (`usb.json`), jej lista błędów (`logs`) oraz kopie zapasowe przechowywane na tym komputerze) oraz, jeśli aplikacja potrzebuje programu pomocniczego, `bin` (weryfikowany pod kątem zgodności z
  SHA-256 przed każdym uruchomieniem; nic nie jest uruchamiane z folderu tymczasowego). Tylko Twoje konto może go otworzyć, więc każde konto
  na wspólnym komputerze ma własny.
- **Linux:** to samo, w `~/aGolden/aGoldenNoise`.
- **Android:** ustawienia i klucze pozostają wewnątrz aplikacji; plik szumu trafia tam, gdzie go zapiszesz.
- **Plik .exe (lub AppImage) może znajdować się w dowolnym folderze** i możesz go przenosić w dowolnym momencie: nic nie zależy od jego lokalizacji. Nigdy
  nie przenosi się sam.
- **Przechodzenie z wcześniejszej wersji:** jej ustawienia są przenoszone tutaj jednorazowo z `%APPDATA%\aGoldenNoise` (Linux `~/.config/aGoldenNoise`);
  stary folder jest usuwany dopiero po sprawdzeniu kopii. Folder plików używany przez wcześniejszą wersję, który nadal zawiera
  pliki, nadal jest używany (nic nie przenosi się samo).
- **Klucze (Twoje klucze AI) są przechowywane w formie zaszyfrowanej:** na Windows z własną ochroną konta Windows (DPAPI), na Linux w
  systemowym schowku kluczy (bez schowka kluczy: tylko podczas działania aplikacji, więc następnym razem musisz je wprowadzić ponownie), na Android w Android Keystore.
  Jeden z nich, przechowywany w poprzedniej wersji w postaci jawnej, zostanie zaszyfrowany przy pierwszym odczycie.
- **Pliki szumu** trafiają tam, gdzie je zapisujesz (aplikacja sugeruje folder Muzyka).

## Co dotyka na Twoim PC

### Windows
| | |
|---|---|
| **Reads** | Nic poza własnymi ustawieniami. |
| **Notes from aGoldenHub** | Podczas działania aplikacji co około pół sekundy sprawdza dwa małe pliki notatek we własnym folderze `Settings`: `quit.txt`, pozostawiony przez [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) przed aktualizacją, odinstalowaniem lub zamknięciem aplikacji, albo przez drugą kopię tej aplikacji, gdy wybierzesz jej **Force close** (otwarta kopia zamyka się wtedy w normalny sposób), oraz `raise.txt`, pozostawiony przez aGoldenHub, gdy klikniesz aplikację tam, gdy jest już otwarta (przechodzi na pierwszy plan). Aplikacja usuwa notatkę i nie odczytuje z niej niczego; usuwa również pozostałą notatkę przy starcie. Nic nie jest wysyłane do sieci. |
| **Writes** | Plik z szumem, w którym go zapisujesz (Windows sugeruje folder Muzyka), oraz `C:\Users\<you>\aGolden\aGoldenNoise\Settings` (ustawienia, historia, ulubione, Twoje głośniki, Twój klucz Claude, jeśli go dodasz, zaszyfrowane). |
| **Wpis w menu Start** | Windows otrzymuje wpis dla aplikacji, gdy po raz pierwszy pokaże ona powiadomienie. Przy każdym uruchomieniu aplikacja sprawdza, czy ten wpis (i kopia przypięta do paska zadań) otwiera zachowany przez Ciebie plik `.exe`, aby ikona i wpis działały także po aktualizacji. Nic innego w menu Start nie jest zmieniane. |
| **Changes to Windows** | Tylko jeśli włączysz *Start with Windows*: jeden wpis na liście autostartu użytkownika (Menedżer zadań → Aplikacje uruchamiane przy starcie), usuwany po wyłączeniu. |
| **Administrator rights** | Nigdy nie są wymagane. |

### Linux
| | |
|---|---|
| **Reads** | Nic poza własnymi ustawieniami. |
| **Writes** | `~/aGolden/aGoldenNoise/Settings` (ustawienia, historia, ulubione, Twoje głośniki, Twój klucz Claude, jeśli go dodasz, zaszyfrowane) oraz plik z szumem, w którym go zapisujesz (sugeruje folder Muzyka). Podczas instalacji wybranej aktualizacji: nowy `.AppImage` jest pobierany obok tego, którego używasz, i nadpisuje go. |
| **Changes to your system** | Tylko jeśli włączysz *Start when I sign in*: jeden plik w `~/.config/autostart`, usuwany po wyłączeniu tej opcji. |
| **Administrator rights** | Nigdy nie są wymagane. |

### Android
| | |
|---|---|
| **Odczyty** | Nic poza własnymi ustawieniami. |
| **Zapisy** | Plik z szumem, w którym go zapisujesz, oraz własna pamięć prywatna. Tylko przy włączonej kopii zapasowej: kopie ustawień w wybranym folderze. |
| **Uprawnienia** | Internet (sprawdzanie aktualizacji i wyszukiwanie głośników); instalowanie własnych aktualizacji (Android o to pyta). |

## Co wysyła przez internet

**Samo z siebie:** nic. Sprawdza aktualizacje tylko wtedy, gdy naciśniesz *Sprawdź dostępność aktualizacji* (Windows i Linux) lub pociągniesz w dół (Android), albo za każdym razem przy uruchomieniu, jeśli włączysz *Sprawdzaj dostępność aktualizacji przy uruchomieniu aplikacji*. Nigdy nie instaluje sam: naciskasz Aktualizuj, chyba że włączysz *Instaluj od razu, gdy naciśniesz Sprawdź dostępność aktualizacji* (wtedy sprawdzenie, które uruchomisz, instaluje to, co znajdzie).

- **Na Windows,** wbudowany korektor pisowni jest wyłączony, więc przy uruchomieniu aplikacji nie pobiera się słownik ortograficzny.

Wszystko inne dzieje się tylko wtedy, gdy używasz danej funkcji:

- **Sprawdzanie aktualizacji:** `github.com`: adres „najnowszej wersji” tego repozytorium (czyli najnowsza wersja) oraz zwykły link do pobrania pliku podczas aktualizacji. GitHub nie zalicza żadnego z tych zapytań do limitu godzinowego; jeśli kiedykolwiek wyświetli „za dużo”, aplikacja poda czas, po którym należy spróbować ponownie.
- **Sprawdź specyfikacje (opcjonalnie):** marka / model głośnika, który wpisałeś, do `api.anthropic.com` (z wyszukiwaniem w internecie przez Claude) oraz twój własny klucz API Claude.
- **✨ AI, gdy z niego korzystasz:** to, co przycisk ✨ wskazuje jako wysyłane, trafia do wybranego przez ciebie AI: `api.anthropic.com` (Claude), `openrouter.ai` (OpenRouter), adres, który wpisałeś (Inna usługa), lub nigdzie poza tym komputerem (Na tym PC, `127.0.0.1:11434`). **Test** i **Odśwież** proszą tę usługę o listę modeli.
- **Kopia zapasowa do WebDAV / Nextcloud (tylko jeśli dodasz to miejsce):** kopia ustawień trafia do adresu, który wpisałeś, z nazwą użytkownika i hasłem aplikacji, które podałeś.

- **Karta i pasek aGoldenHub** (Ustawienia → aGoldenHub): karta wyświetla jedną z innych publicznych aplikacji aGolden, z linkiem do
  [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public); **Pokaż pasek aGoldenHub na dole aplikacji** (domyślnie wyłączony) dodaje pasek, który przechodzi przez nie. Oba to
  zwykłe linki: nic nie jest ładowane ani wysyłane, dopóki nie klikniesz jednego z nich.

To jest kompletna lista adresów w kodzie, wraz z tymi, które wpisujesz samodzielnie. Nie ma konta, reklam, analityki ani serwera logów. Klucz AI, jeśli go dodasz, pozostaje na twoim urządzeniu i trafia tylko do usługi, do której należy (odpowiedź Claude kosztuje kilka centów na twoim własnym koncie Claude Console).

## Okna wyskakujące i okna poleceń

Każde pytanie i komunikat to własne okno wyskakujące aplikacji, w jej własnym stylu. Okno poleceń pojawia się tylko w dwóch przypadkach, a okno wyskakujące wewnątrz aplikacji informuje o tym wcześniej, podając, co ono robi: podczas instalowania aktualizacji (**Aktualizuj do v…**, **Wymuś aktualizację** lub **Zainstaluj od razu, gdy naciśnięsz Sprawdź aktualizacje**: własny wiersz poleceń Windowsa czeka na zamknięcie aplikacji, zastępuje starą wersję .exe nową, ponownie otwiera aplikację i zamyka się) oraz dla **Resetuj aplikację** / **Odinstaluj** w Strefie niebezpiecznej (zakończa zadanie, gdy aplikacja zostanie zamknięta).

**Wymuś zamknięcie** (oferowane, gdy otwierasz drugi egzemplarz, podczas gdy jeden jest już otwarty): jeśli otwarty egzemplarz działa jako administrator, a Windows odmawia jego zamknięcia, okno wyskakujące informuje o tym i najpierw pyta. Dopiero po naciśnięciu **Tak** aplikacja uruchamia Windows PowerShell raz, bez okna, aby poprosić Windows o uprawnienia administratora (Windows wyświetla własne pytanie) i zamknąć ten egzemplarz; nic innego nie jest uruchamiane. **Nie** pozostawia wszystko bez zmian.

Pytanie **Wyjść …?** (wyświetlane, gdy **Pytaj przed wyjściem** jest włączone) ma pole **Nie pytaj ponownie**: zaznaczenie go i naciśnięcie **Wyjdź** wyłącza **Pytaj przed wyjściem**, a Ustawienia włączają je ponownie. Żadne inne okno wyskakujące nie ma takiego pola; Strefa niebezpieczna i wszystko, co przenosi lub usuwa pliki, pyta za każdym razem.

## Sprawdź to samodzielnie

- **Kod:** wszystko, co uruchamia aplikacja, znajduje się w tym repozytorium (`desktop/` i `web/` dla Windows i Linux, `android/` dla Androida).
- **Budowane przez GitHub:** każda wersja jest tworzona przez GitHub Actions z tego kodu ([`.github/workflows/build.yml`](.github/workflows/build.yml)), na własnych maszynach GitHub; nic nie jest ręcznie wgrane. Każda wersja podaje nazwę commitu i zawiera link do dokładnego buildu.
- **Podpisane poświadczenia:** GitHub podpisuje rekord, który build wygenerował każdy plik. Z użyciem [GitHub CLI](https://cli.github.com):

  ```
  gh attestation verify aGoldenNoise.exe -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.apk -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.AppImage -R SirGoldenTaco/agoldennoise-public
  ```

- **SHA-256 and VirusTotal:** każda wersja zawiera listę sum kontrolnych SHA-256 dla każdego pliku oraz link do skanu VirusTotal (ok. 70 silników antywirusowych).
- **Brak serwera logów:** aplikacja nie posiada adresu, na który wysyłałaby logi lub raporty.
- **Klucz podpisu Androida** należy wyłącznie do publicznych edycji aGolden; jego certyfikat nie wskazuje żadnej osoby (`CN=aGolden public edition`).
- **Zbuduj samodzielnie:** utwórz fork repozytorium i uruchom workflow *Build apps*, lub na swoim komputerze:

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

## Usuwanie

> ⚠️ **Resetuj** aplikację i **Uninstall** nie można cofnąć: usuwają one Twoją historię, ulubione, zapisanych mówców, klucz Claude oraz jego ustawienia. **Zapisane pliki pozostają**, chyba że zaznaczysz pole wyboru poniżej.

**Z aplikacji:** Ustawienia → **Danger zone** (ciemnoczerwona, zwinięta, aż ją otworzysz). Naciśnij przycisk 3 razy, a następnie aplikacja
zapyta ponownie i pokaże dokładnie, co zostanie usunięte, a co pozostanie; nic się nie stanie, dopóki nie powiesz Tak.

- **Resetuj** aplikację opróżnia jej folder `Settings` i otwiera go ponownie.
- **Uninstall** usuwa jej foldery `Settings` i `bin`, jej skróty oraz uruchamianie przy starcie systemu (Linux: przy logowaniu), a następnie informuje,
  gdzie znajduje się plik .exe (jest on usuwany tylko wtedy, gdy znajduje się w folderze aplikacji; w przeciwnym razie usuń go samodzielnie).
  **Pliki szumów, które utworzyłeś, pozostają**, chyba że zaznaczysz **Also delete my saved files (N files, X MB)** (domyślnie niezaznaczone). Folder,
  który wybrałeś samodzielnie, zawsze pozostaje. Folder aplikacji jest usuwany tylko wtedy, gdy nie ma w nim niczego.

**Ręcznie:**

**Windows:** Zamknij aplikację (także z zasobnika systemowego) i usuń `aGoldenNoise.exe` w miejscu, gdzie go umieściłeś, a następnie `C:\Users\<you>\aGolden\aGoldenNoise`
(jego folder `Files` zawiera to, co zapisałeś: zachowaj go, jeśli chcesz). Jeśli włączyłeś *Start with Windows*, najpierw go wyłącz.

**Linux:** Zamknij aplikację (także z zasobnika systemowego) i usuń `aGoldenNoise.AppImage`, a następnie `~/aGolden/aGoldenNoise`. Jeśli włączyłeś *Start when I sign in*,
najpierw go wyłącz (lub usuń jego plik w `~/.config/autostart`). Klucz przechowywany w systemowym skrzynce kluczy pozostaje tam, aż usuniesz
go za pomocą aplikacji do zarządzania kluczami pulpitu.

**Android:** Ustawienia → Danger zone → **Uninstall** (z tym samym polem wyboru: gdy jest zaznaczone, Twoje zapisane pliki w
`Documents/aGoldenApps/aGoldenNoise` są usuwane natychmiast, nawet jeśli następnie anulujesz własne odinstalowanie Androida), lub odinstaluj ją
jak każdą inną aplikację (przytrzymaj jej ikonę → Uninstall): jej ustawienia i klucze zostaną usunięte razem z nią; pliki, które zapisałeś w
`Documents/aGoldenApps/aGoldenNoise`, pozostają.

## Uwagi

- Windows 10 / 11 (64-bit), Linux (64-bit) i Android 8 lub nowszy.
- Długie pliki WAV są bardzo duże (setki MB na godzinę); MP3 jest znacznie mniejsze.
- Kodowanie MP3 używa lamejs (LGPL, patrz `web/lamejs-LICENSE.txt`).
- Projekt hobbystyczny, dostarczany „jaki jest”, bez gwarancji.
- Znalazłeś błąd? [Otwórz zgłoszenie](../../issues/new/choose) (nie umieszczaj w nim danych osobowych). Problem bezpieczeństwa? Zobacz [SECURITY.md](.github/SECURITY.md). W aplikacji: **Ustawienia → Zaproponuj pomysł lub zgłoś błąd** (otwiera tę stronę; sama aplikacja niczego nie wysyła).

## Co się zmieniło

Zobacz [CHANGELOG.md](CHANGELOG.md). Każde wydanie zawiera również listę plików zmienionych od poprzedniego wydania, wraz z linkiem do porównania wiersz po wierszu.

## Licencja

[MIT](LICENSE).

## O aplikacji

Tworzy jeden długi plik szumu brązowego, różowego lub białego, który zapętla się bez przerwy ani kliknięcia, na Windows, Linux i Android. Bez konta, bez śledzenia.
