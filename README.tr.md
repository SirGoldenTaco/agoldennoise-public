<!-- source-sha256: 8e72b625225a69d7c84dff6c1a2e6ad39999486294487f0c194f7aab0e85243c -->
> Bu sayfa makine çevirisidir ve hatalar içerebilir. Esas alınan sayfa İngilizce olandır: [README.md](README.md).

# aGoldenNoise

Windows, Linux ve Android'de boşluk veya tıklama olmadan sürekli döngüde çalan uzun bir gürültü dosyası (kahverengi, pembe, beyaz ve daha fazlası) oluşturur. Bir USB belleğe koyun ve hoparlörlerinizin tekrar tekrar çalmasına izin verin.

Ücretsiz ve açık kaynaklıdır. İndirmeler, bu depodaki koddan GitHub tarafından oluşturulmuştur ve bunu kendiniz kontrol edebilirsiniz ([Kendiniz Kontrol Etme](#checking-it-yourself)).

> [!WARNING]
> **Yanlış kullanıldığında, hoparlörlerinize zarar verebilir.** Özellikle derin baslara sahip kahverengi gürültü, yüksek ses veya hoparlörlerinizin çalabileceğinden daha düşük bir alçak kesim ayarı gibi saatlerce süren gürültü, woofer'ı ve amplifikatörü zorlar. Aşırı ısınabilir, cızırdama yapabilir veya kalıcı olarak hasar görebilir. Güvenli kalmak için: hoparlörlerinizi **Hoparlörlerim** bölümüne ekleyin ve *Kullanılan hoparlörler için güvenli sınırlar içinde rastgeleleştirme ve hafif ayarlamayı etkinleştir* (başlangıçta kapalı) seçeneğini açın veya hoparlör eklenmediyse *Hoparlör eklenmediğinde bası güvenli tut* (Ayarlar → Hoparlörler, başlangıçta kapalı) seçeneğini açın, düşük bir ses seviyesinden başlayın ve cızırdama, tıkırtı veya bozulma duyarsanız durun (tekrar çalmadan önce soğumasına izin verin). Saatlerce çalmaya bırakılan hoparlörler açık ve havadar bir yerde olmalıdır. Seçtiğiniz ses seviyesi ve ayarlardan siz sorumlusunuz.

## Languages

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 dil: English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 ve 繁體中文. English dışındaki tüm diller yerel bir yapay zeka modeliyle çevrildi ve ardından
kontrol edildi: birkaç satır İngilizce kalabilir veya biraz garip okunabilir. Düzeltmeler bekliyoruz (bir sorun açın).

Uygulama, cihazınızda varsa cihazınızın dilinde açılır, aksi takdirde İngilizce olarak açılır. **Ayarlar → Dil** istediğiniz zaman değiştirir: bir arama kutusu içeren, katlanabilir bir menü, her dil kendi adıyla yazılmıştır. Tüm metin uygulamanın kendisindedir (`web/lang/`): hiçbir şey çevrimiçi çevrilmez ve hiçbir şey indirilmez.

## Özel Teşekkürler

- **Leyley** ([@blankedblaze-a11y](https://github.com/blankedblaze-a11y)): insan beyni, testler ve fikirler
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): insan beyni, testler ve fikirler
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): insan beyni, testler ve fikirler
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): insan beyni, testler ve fikirler

## Önizleme

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-make-dark.png"><img src="docs/screenshots/noise-make-dark.png" width="420" alt="Ses Üret"></a><br><b>Ses Üret</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-make-light.png"><img src="docs/screenshots/noise-make-light.png" width="420" alt="Açık Tema"></a><br><b>Açık Tema</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-settings-dark.png"><img src="docs/screenshots/noise-settings-dark.png" width="420" alt="Ayarlar"></a><br><b>Ayarlar</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-phone-amoled.png"><img src="docs/screenshots/noise-phone-amoled.png" width="220" alt="Android'de (AMOLED)"></a><br><b>Android'de (AMOLED)</b></td></tr>
</table>

<sub>Ekran görüntüleri, bu koddan oluşturulan uygulamanın kendi arayüzüdür (adının yanındaki küçük *Web* / *Android* etiketi, çekildikleri önizleme modudur).</sub>

## İlk Başlatma

Uygulamayı ilk açışınızda (ve bir güncellemeden sonra bir kez), kısa bir **Başlangıç Ayarı** her ayarı tek tek ekranlarda size sunar. Değiştirmediğiniz sürece hiçbir şey değişmez; **Başlangıç Ayarını Atla** her şeyi olduğu gibi bırakır ve Ayarlar → Başlangıç Ayarı → **Başlangıç Ayarını Tekrar Çalıştır** tekrar gösterir. **Çıkışta Onayla** (Ayarlar, kapalı) X ve Çıkış'ın önce sormasını sağlar.

## Ne İşe Yarar

- **Yedi ses:** Derin, Kahverengi, Pembe, Gri, Beyaz, Mavi ve Mor, *Renk* kaydırıcısı (oktav başına dB) ile.
- **Doku ve şekil:** Pürüzsüz, Düz, Kadife veya Çatırdama; *Yoğunluk*; filtre dikliği ve karakter.
- **🎲 Rastgeleleştir, 〰 İt, Sıfırla:** ve herhangi bir ayarı kilitleyin (sağ tıklayın / uzun basın) böylece Rastgeleleştir onu yalnız bıraksın; **▶ Dinle** önizleme için.
- **Ses kodları:** her ses `AGN1-…` gibi bir koda sahiptir: kaydetmek veya paylaşmak için kopyalayın, ayarlarını geri getirmek için bir kod yapıştırın. Özel bir sesin dosyası, koduna göre adlandırılır.
- **Geçmiş:** ★ favorilerle.
- **Her uzunlukta, kesintisiz:** 1, 8, 10, 12 veya 24 saat veya kendi uzunluğunuz, MP3, yüksek kaliteli MP3 veya WAV olarak.
- **Hoparlörlerim (isteğe bağlı):** hoparlörlerinizi elle ekleyin veya özelliklerini arayın (kendi Claude API anahtarınızla); *Güvenli hale getir* Rastgeleleştir ve İt'i onlar için güvenli olanın içinde tutar.
- **AI, istediğiniz zamana kadar gözden uzak kalır.** Ayarlar → **AI özelliklerini göster** başlangıçta kapalıdır: siz açana kadar uygulamada hiçbir yerde AI görünmez, her AI ayarı kapalıdır ve hiçbir şey asla bir AI'ye gönderilmez.
- **Hoparlör eklenmediğinde bası güvenli tutun (isteğe bağlı, kapalı):** Ayarlar → Hoparlörler. Açıkken ve hoparlör kullanılmadığında, önizleme ve dosya en derin bası 40 Hz'nin altında keser (**Dosyayı oluştur** altındaki bir satır bunu söyler); Kendi Düşük kesme ayarınız değişmez. Hoparlörlerin çalabileceği şeyin altında, en derin bas ses çıkarmaz ve yalnızca wooferi hareket ettirir ve ısıtır.
- **Güncellemeler:** *Güncellemeleri kontrol et* (Ayarlar → Güncellemeler; Android: aşağı çekin). *Uygulama açıldığında güncellemeleri kontrol et* isteğe bağlıdır. *Güncellemeleri kontrol ettiğimde hemen yükle* (Ayarlar → Güncellemeler, kapalı) başlattığınız bir kontrolün bulduğu bir sürümü yükler.
- **Görünümünüz:** Açık, Koyu ve AMOLED temaları, metin boyutu, tepsi seçenekleri ve *Windows ile Başlat* (Linux: *Oturum açtığımda başlat*), hepsi kapalı. Linux'ta tepsi simgesi AppIndicator desteği gerektirir (GNOME'da bir uzantı).

**Her şey kapalı başlar.** Ayarlardaki her anahtar, uygulamayı ilk açtığınızda kapalıdır ve uygulama siz bir şeye tıklayana kadar çevrimiçi olmaz. Tema, bir tane seçene kadar cihazınızın açık/koyu ayarını izler.
Hoparlör limitleri (*Kullanılan hoparlörler için güvenli olanın içinde Rastgeleleştir ve İt'i tut*), *Hoparlör eklenmediğinde bası güvenli tut* ve her hoparlör başına kilit de kapalı başlar.

## İndirin ve çalıştırın

### Windows 10 / 11 (64-bit)
1. En son sürümü [indirin](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest) **`aGoldenNoise.exe`** dosyasını.
2. Çalıştırın. Kurulum gerektirmez.
3. Dosya kod imzalı değil (her yıl para tutuyor), bu yüzden Windows *"Windows bilgisayarınızı korudu"* uyarısı verebilir*: **Diğer Bilgiler → Yine de Çalıştır**'a tıklayın. Dosyanın gerçekten bu koddan oluşturulduğundan emin olmak için [kendiniz kontrol edin](#checking-it-yourself).

### Linux (64-bit)
1. **`aGoldenNoise.AppImage`** dosyasını [en son sürümden](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest) indirin.
2. Çalıştırma izni verin: sağ tıklayın → Özellikler → *Dosyanın program olarak çalışmasına izin ver*, veya `chmod +x aGoldenNoise.AppImage`.
3. Açın. Kurulum gerektirmez, yönetici hakları gerekmez. Açılmazsa, nedeni görmek için bir terminalden başlatın; bazı sistemlerin AppImage'ler için FUSE 2'ye ihtiyacı vardır (Ubuntu 24.04 veya daha yeni: `sudo apt install libfuse2t64`).

### Android 8 veya daha yenisi
1. **`aGoldenNoise.apk`** dosyasını [en son sürümden](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest) telefonunuza indirin.
2. Açın ve Android sorunca tarayıcınızın uygulamaları yüklemesine izin verin.
3. Yükleyin. Güncellemeler yalnızca bu depodan gelir.

Veya her aGolden uygulamasını yükleyen ve güncelleyen [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) üzerinden yükleyin.

.exe ve AppImage, koyduğunuz herhangi bir klasörden çalışır ve istediğiniz zaman taşıyabilirsiniz: uygulamanın sakladığı şeyler kendi klasöründe (bkz. [Nereye saklar](#where-it-keeps-things)), asla yanında değil.

## Neleri Saklar

- **Windows:** Uygulamanın sakladığı her şey, kendi Windows hesabınızdaki tek bir klasörde bulunur: `C:\Users\<you>\aGolden\aGoldenNoise`:
  `Settings` (ayarları, geçmişi, favorileri, hoparlörleriniz, bir tane eklerseniz Claude anahtarınız) ve uygulama yardımcı bir programa ihtiyaç duyarsa `bin` (her başlatmada SHA-256 ile kontrol edilir; hiçbir şey geçici bir klasörden çalıştırılmaz). Sadece hesabınız bunu açabilir, böylece paylaşımlı bir bilgisayardaki her hesabın kendi klasörü olur.
- **Linux:** Aynı şekilde, `~/aGolden/aGoldenNoise` içinde.
- **Android:** Ayarlar ve anahtarlar uygulama içinde kalır; bir gürültü dosyası ise kaydettiğiniz yere gider.
- **.exe (veya AppImage) herhangi bir klasörde bulunabilir** ve istediğiniz zaman taşıyabilirsiniz: hiçbir şey bulunduğu yere bağlı değildir. Kendiliğinden hareket etmez.
- **Daha eski bir sürümden geçiş:** Ayarları bir kez `%APPDATA%\aGoldenNoise` (Linux `~/.config/aGoldenNoise`) konumundan buraya taşır; eski klasör sadece kopyalama kontrol edildikten sonra kaldırılır. Daha eski bir sürümün hala dosya tuttuğu bir dosya klasörü kullanılmaya devam eder (hiçbir şey kendiliğinden hareket etmez).
- **Anahtarlar (Claude API anahtarınız) şifreli olarak saklanır:** Windows'ta hesabınız için Windows'un kendi korumasıyla (DPAPI), Linux'ta sistem anahtar halkasında (anahtar halkası yoksa: sadece uygulama çalışırken, böylece bir sonraki sefer tekrar girersiniz), Android'de Android Keystore'da. Daha eski bir sürümde düz metin olarak saklanan ilk okunduğunda şifrelenir.
- **Gürültü dosyaları** kaydettiğiniz yere gider (Müzik klasörünüzü önerir).

## Bilgisayarınızda Neleri Değiştiriyor

### Windows
| | |
|---|---|
| **Okur** | Kendi ayarlarının dışındaki hiçbir şeyi okumaz. |
| **aGoldenHub'dan Notlar** | Uygulama çalışırken, kendi `Settings` klasöründe iki küçük not dosyası ( `quit.txt` ve `raise.txt`) için saniyede yaklaşık iki kez kontrol yapar. `quit.txt`, [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) tarafından güncelleme, kaldırma veya uygulamayı kapatmadan önce bırakılır veya uygulamanın **Zorla Kapat** seçeneğini seçtiğinizde (açık olan kopya daha sonra normal şekilde kapanır). `raise.txt` ise, uygulamayı aGoldenHub'da zaten açıkken tıkladığınızda bırakılır (öne çıkar). Uygulama notu siler ve ondan hiçbir şey okumaz; ayrıca başlatıldığında kalan bir notu da siler. Hiçbir şey çevrimiçi gitmez. |
| **Yazar** | Gürültü dosyasını kaydettiğiniz yere (Windows Müzik klasörünüzü önerir) ve `C:\Users\<you>\aGolden\aGoldenNoise\Settings` (ayarlar, geçmiş, favoriler, hoparlörleriniz, bir tane eklerseniz Claude anahtarınız, şifrelenmiş). |
| **Windows'ta Değişiklikler** | Yalnızca *Windows ile Başlat*'ı açarsanız: kullanıcınızın başlangıç listesinde bir girdi (Görev Yöneticisi → Başlangıç Uygulamaları), kapattığınızda kaldırılır. |
| **Yönetici Hakları** | Asla istenmez. |

### Linux
| | |
|---|---|
| **Okur** | Kendi ayarlarının dışındaki hiçbir şeyi okumaz. |
| **Yazar** | `~/aGolden/aGoldenNoise/Settings` (ayarlar, geçmiş, favoriler, hoparlörleriniz, eğer eklerseniz Claude anahtarınız, şifrelenmiş) ve kaydettiğiniz gürültü dosyası (Müzik klasörünüzü önerir). Bir güncelleme seçtiğinizde: yeni `.AppImage` çalıştırmakta olduğunuzun yanına indirilir ve onun üzerine yeniden adlandırılır. |
| **Sisteminizde yaptığı değişiklikler** | Yalnızca *Oturum açtığımda başlat* seçeneğini açarsanız: `~/.config/autostart` içinde bir dosya, kapatıldığında kaldırılır. |
| **Yönetici hakları** | Asla istenmez. |

### Android
| | |
|---|---|
| **Okur** | Kendi ayarlarının dışındaki hiçbir şeyi okumaz. |
| **Yazar** | Kaydettiğiniz gürültü dosyasını ve kendi özel depolama alanını. |
| **İzinler** | İnternet (güncelleme kontrolleri ve hoparlör araması); kendi güncellemelerini yükler (Android sorar). |

## İnternet Üzerinden Ne Gönderir

**Kendi başına:** hiçbir şey. Yalnızca *Güncellemeleri Kontrol Et* (Windows ve Linux) veya aşağı çekme (Android) tuşuna bastığınızda veya uygulamayı açtığınızda *Uygulama açıldığında güncellemeleri kontrol et* seçeneğini etkinleştirdiğinizde güncelleme kontrolü yapar. Kendi kendine yükleme yapmaz: Güncelle tuşuna basarsınız, *Güncellemeleri Kontrol Et* tuşuna bastığımda hemen yükle* seçeneğini etkinleştirmediğiniz sürece (o zaman başlattığınız bir kontrol bulduğu şeyi yükler).

- **Windows'ta,** yerleşik yazım denetleyicisi kapalıdır, bu nedenle uygulama açıldığında herhangi bir yazım sözlüğü indirilmez.

Geri kalan her şey yalnızca özelliği kullandığınızda gerçekleşir:

- **Güncelleme kontrolleri:** `github.com`: bu deponun "en son sürüm" adresinin işaret ettiği yer (yani en son sürüm) ve güncelleme yaptığınızda dosyanın düz indirme bağlantısı. GitHub, ikisini de saatlik sınıra dahil etmez; eğer hiç "çok fazla" derse, uygulama size tekrar denemeniz gereken zamanı söyler.
- **Özellikleri Ara (isteğe bağlı):** yazdığınız hoparlör markası / modeli `api.anthropic.com`'a (Claude'un web aramasıyla) ve kendi Claude API anahtarınıza.

- **aGoldenHub kartı ve çubuğu** (Ayarlar → aGoldenHub): kart, diğer herkese açık aGolden uygulamalarından birini gösterir ve [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) bağlantısını içerir; **Uygulamanın alt kısmında aGoldenHub çubuğunu göster** (başlangıçta kapalı) bunların içinden geçen bir çubuk ekler. Her ikisi de
  düz bağlantıdır: herhangi bir şey yüklenmez veya tıklayana kadar gönderilmez.

Bu, kodda bulunan adreslerin tam listesidir. Hesap, reklam, analiz veya günlük sunucusu yoktur. Eklediğiniz bir Claude API anahtarı cihazınızda kalır ve yalnızca `api.anthropic.com`'a gider (her yanıt kendi Claude Konsol hesabınızda birkaç sent tutar).

## Açılır Pencereler ve Komut Penceresi

Her soru ve mesaj, uygulamanın kendi görünümünde kendi açılır penceresidir. Bir komut penceresi yalnızca iki durumda görünür ve uygulama içi bir açılır pencere önce ne yapacağını belirtir: bir güncelleme yüklenirken (**v…'ye Güncelle**, **Zorla Güncelle** veya **Güncellemeleri Kontrol Et'e bastığımda hemen yükle**: Windows'un kendi komut istemi uygulamanın kapanmasını bekler, yeni sürümü eski .exe dosyasının yerine koyar, uygulamayı yeniden açar ve kendisini kapatır) ve Tehlike Bölgesi'ndeki **Uygulamayı Sıfırla** / **Kaldır** seçeneklerinde (işlemi uygulama kapandıktan sonra tamamlar).

**Zorla Kapat** (zaten açık bir tane varken ikinci bir kopya açtığınızda sunulur): açık kopya yönetici olarak çalışıyorsa ve Windows kapatmasına izin vermiyorsa, bir açılır pencere bunu söyler ve önce sorar. Yalnızca **Evet**'e tıkladıktan sonra uygulama bir kez Windows PowerShell'i penceresiz başlatır, Windows'tan yönetici hakları ister (Windows kendi sorusunu gösterir) ve o kopyayı kapatır; başka hiçbir şey çalıştırılmaz. **Hayır** her şeyi olduğu gibi bırakır.

**Çıkış Yap…?** sorusu (**Çıkış Yapmadan Önce Sor** açık olduğunda gösterilir) bir **Tekrar Sorma** kutusuna sahiptir: işaretlemek ve **Çıkış Yap**'a basmak **Çıkış Yapmadan Önce Sor**'u kapatır ve Ayarlar tekrar açar. Başka hiçbir açılır pencerede böyle bir kutu yoktur; Tehlike Bölgesi ve dosyaları taşıyan veya silen her şey her seferinde sorar.

## Kendi Kontrolünüz

- **Kod:** Uygulamanın çalıştığı her şey bu depoda (`desktop/` ve `web/` Windows ve Linux için, `android/` Android için).
- **GitHub tarafından oluşturuldu:** Her sürüm, bu koddan ([`.github/workflows/build.yml`](.github/workflows/build.yml)), GitHub'ın kendi makinelerinde GitHub Actions tarafından oluşturulur; hiçbir şey elle yüklenmez. Her sürüm, commit'i adlandırır ve tam derlemeye bağlantı verir.
- **İmzalı onaylar:** GitHub, her dosyayı oluşturan derlemenin kaydını imzalar. [GitHub CLI](https://cli.github.com) ile:

  ```
  gh attestation verify aGoldenNoise.exe -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.apk -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.AppImage -R SirGoldenTaco/agoldennoise-public
  ```

- **SHA-256 ve VirusTotal:** Her sürüm, her dosyanın SHA-256 değerini listeler ve VirusTotal taramasını (yaklaşık 70 antivirüs motoru) içeren bağlantıları içerir.
- **Günlük sunucusu yok:** Uygulama, günlük veya rapor göndermek için bir adrese sahip değildir.
- **Android imzalama anahtarı** yalnızca aGolden genel sürümlerine aittir; sertifikası hiçbir kişiyi (`CN=aGolden public edition`) belirtmez.
- **Kendiniz oluşturun:** Depoyu çatallayın ve *Uygulamaları oluştur* iş akışını çalıştırın veya PC'nizde:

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

> ⚠️ **Uygulamayı Sıfırla** ve **Kaldır** geri alınamaz: geçmişinizi, favorilerinizi, kaydedilmiş hoparlörlerinizi, Claude anahtarınızı ve ayarlarınızı silerler. **Kaydettiğiniz dosyalar kalır** aşağıdaki kutuyu işaretlemediğiniz sürece.

**Uygulamadan:** Ayarlar → **Tehlike Bölgesi** (koyu kırmızı, açılana kadar katlanmış). Bir düğmeye 3 kez basın, ardından uygulama bir kez daha sorar ve nelerin gideceğini, nelerin kalacağını tam olarak gösterir; Evet demediğiniz sürece hiçbir şey olmaz.

- **Uygulamayı Sıfırla** `Settings` klasörünü boşaltır ve tekrar açar.
- **Kaldır** `Settings` ve `bin` klasörlerini, kısayollarını ve Windows ile birlikte başlatmayı (Linux: oturum açmada) kaldırır, ardından size
  .exe dosyasının nerede olduğunu söyler (o da yalnızca uygulamanın klasörü içinde oturuyorsa silinir; aksi takdirde kendiniz silin).
  **Oluşturduğunuz gürültü dosyaları kalır**, **Ayrıca kaydedilmiş dosyalarımı sil (N dosya, X MB)** kutusunu işaretlemediğiniz sürece (başlangıçta işaretli değil). Kendi seçtiğiniz bir klasör her zaman kalır. Uygulamanın klasörü yalnızca içinde hiçbir şey kalmadığında gider.

**Elle:**

**Windows:** Kapatın (tepsiden de) ve nereye koyduysanız `aGoldenNoise.exe` dosyasını silin, ardından `C:\Users\<you>\aGolden\aGoldenNoise`
(sizin kaydettikleriniz `Files` klasöründe bulunur: isterseniz saklayın). *Windows ile birlikte başlatmayı* etkinleştirdiyseniz, önce kapatın.

**Linux:** Kapatın (tepsiden de) ve `aGoldenNoise.AppImage` dosyasını silin, ardından `~/aGolden/aGoldenNoise`. *Oturum açtığımda başlatmayı* etkinleştirdiyseniz,
önce kapatın (veya `~/.config/autostart` içindeki dosyasını silin). Sistem anahtar zincirinizde saklanan bir anahtar, masaüstünüzün anahtar zinciri uygulamasıyla silene kadar orada kalır.

**Android:** Ayarlar → Tehlike Bölgesi → **Kaldır** (aynı kutuyla: işaretlendiğinde, `Documents/aGoldenApps/aGoldenNoise` içindeki kaydedilmiş dosyalarınız hemen silinir, hatta Android'in kendi kaldırma işlemini iptal etseniz bile) veya herhangi bir uygulamayı kaldırmanız gibi (simgeye uzun basın → Kaldır): ayarlarınız ve anahtarlarınız onunla birlikte gider; `Documents/aGoldenApps/aGoldenNoise` içinde kaydettiğiniz dosyalar kalır.

## Notlar

- Windows 10 / 11 (64-bit), Linux (64-bit) ve Android 8 veya daha yeni.
- Uzun WAV dosyaları çok büyüktür (saat başına yüzlerce MB); MP3 çok daha küçüktür.
- MP3 kodlaması lamejs'i kullanır (LGPL, `web/lamejs-LICENSE.txt` bölümüne bakın).
- Bir hobi projesi, herhangi bir garanti olmaksızın, olduğu gibi sağlanmıştır.
- Bir hata buldunuz mu? [Yeni bir sorun açın](../../issues/new/choose) (kişisel bilgilerinizi dışarıda tutun). Bir güvenlik sorunu mu? [SECURITY.md](.github/SECURITY.md) bölümüne bakın.

## Ne değişti

See [CHANGELOG.md](CHANGELOG.md). Her sürüm, önceki sürüştürülmüş dosyaları ve satır satır karşılaştırma bağlantısını içeren bir liste içerir.

## Licence

[MIT](LICENSE).

## About

Windows, Linux ve Android'de boşluk veya tıklama olmadan döngüye giren uzun, kahverengi, pembe veya beyaz gürültü dosyası oluşturur. Hesap gerekmez, izleme yapılmaz.
