<!-- source-sha256: 8b0943316bad643dda2b970feefcc512bb8f321c770c57b36afab0e6e2681878 -->
> Bu sayfa makine çevirisidir ve hatalar içerebilir. Esas alınan sayfa İngilizce olandır: [README.md](README.md).

<p align="center"><img src="docs/screenshots/banner.png" alt="aGoldenNoise" width="100%"></p>

# aGoldenNoise

Windows, Linux ve Android'de kesintisiz ve tıkırtısız döngüde çalınabilen tek bir uzun gürültü dosyası (kahverengi, pembe, beyaz ve daha fazlası) oluşturur. USB belleğe koyun ve hoparlörlerinizin bunu tekrar tekrar çalmasına izin verin.

Ücretsiz ve açık kaynaklıdır. İndirmeler, bu depodaki koddan GitHub tarafından derlenir ve bunu kendiniz de kontrol edebilirsiniz (bkz. [Kendiniz kontrol edin](#checking-it-yourself)).

> [!WARNING]
> **Yanlış kullanıldığında hoparlörlerinize zarar verebilir.** Saatlerce gürültü, özellikle derin baslı kahverengi gürültü, yüksek ses veya hoparlörlerinizin çalabileceğinden daha düşük ayarlanmış bir kesme frekansı, woofer'ı ve amplifikatörü zorlar. Aşırı ısınabilir, çatırtı yapabilir veya kalıcı olarak hasar görebilir. Güvenli kalmak için: hoparlörlerinizi **Hoparlörlerim** altında ekleyin ve *Kullanılan hoparlörler için güvenli sınırlar içinde Randomize ve Nudge'u koru* seçeneğini açın (ilk olarak kapalıdır) veya, eklenmiş hoparlör yoksa, *Hoparlör eklenmediğinde bası güvenli tut* seçeneğini açın (Ayarlar → Hoparlörler, ilk olarak kapalıdır), düşük sesle başlayın ve çatırtı, gıcırtı veya bozulma duyarsanız durdurun (tekrar çalmadan önce soğumalarına izin verin). Saatlerce çalmaya bırakılan hoparlörler açık ve havadar bir alanda olmalıdır. Seçtiğiniz ses düzeyi ve ayarlardan siz sorumlusunuz.

## Diller

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 dil: English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 ve 繁體中文. English dışındaki tüm diller yerel bir yapay zeka modeliyle çevrildikten sonra
kontrol edildi: birkaç satır İngilizce kalabilir veya biraz sert okunabilir. Düzeltmeler memnuniyetle karşılanır (bir issue açın).

Uygulama, cihazınızın diline sahipse o dilde, yoksa İngilizce olarak açılır. **Ayarlar → Dil** bunu her zaman değiştirir: katlanabilir bir menü, bir arama kutusu ve her dil kendi adıyla yazılmış. Tüm metinler uygulamanın kendisinde (`web/lang/`): çevrimiçi çeviri yapılmaz ve hiçbir şey indirilmez.

## Özel teşekkürler

- **Leyley** ([@ThatGirlLeyley](https://github.com/ThatGirlLeyley)): insan beyni, test ve fikirler
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): insan beyni, test ve fikirler
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): insan beyni, test ve fikirler
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): insan beyni, test ve fikirler

## Önizleme

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-make-dark.png"><img src="docs/screenshots/noise-make-dark.png" width="420" alt="Bir ses oluştur"></a><br><b>Bir ses oluştur</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-make-light.png"><img src="docs/screenshots/noise-make-light.png" width="420" alt="Açık tema"></a><br><b>Açık tema</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-settings-dark.png"><img src="docs/screenshots/noise-settings-dark.png" width="420" alt="Ayarlar"></a><br><b>Ayarlar</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-phone-amoled.png"><img src="docs/screenshots/noise-phone-amoled.png" width="220" alt="Android'da (AMOLED)"></a><br><b>Android'da (AMOLED)</b></td></tr>
</table>

<sub>Ekran görüntüleri, bu kodla oluşturulan uygulamanın kendi arayüzüdür (adının yanındaki küçük *Web* / *Android* etiketi, görüntülerin alındığı önizleme modudur).</sub>

## İlk başlatma

İlk kez açtığınızda (ve bir güncellemeden sonra bir kez daha), kısa bir **Başlangıç kurulumu** her ayarı tek tek, ekran ekran işler. Değiştirmedikçe hiçbir şey değişmez; **Başlangıç kurulumunu atla** her şeyi olduğu gibi bırakır ve Ayarlar → Başlangıç kurulumu → **Başlangıç kurulumunu tekrar çalıştır** bunu tekrar gösterir. **Çıkıştan önce sor** (Ayarlar, kapalı) X ve Çıkış'a önce sormayı sağlar.

## Ne işe yarar

- **Yedi ses:** Derin, Kahverengi, Pembe, Gri, Beyaz, Mavi ve Mor, bir *Renk* kaydırıcısıyla (oktav başına dB).
- **Doku ve şekil:** Pürüzsüz, Düz, Kadife veya Çatırtı, *Yoğunluk* ile; filtre eğimi ve karakteri.
- **🎲 Rastgeleleştir, 〰 Ayarla, Sıfırla:** ve herhangi bir ayarı kilitleyin (sağ tık / uzun basma) ki Rastgeleleştir onu değiştirmesin; önizlemeyi dinlemek için **▶ Dinle**.
- **Ses kodları:** her sesin `AGN1-…` gibi bir kodu vardır: kaydetmek veya paylaşmak için kopyalayın, ayarlarını geri almak için bir kodu yapıştırın. Özel bir sesin dosyası koduna göre adlandırılır.
- **Geçmiş:** ★ favorilerle.
- **▶ Uygulamadan çalın:** Çal sekmesi, dosya olmadan mevcut sesi çalar ve sistem tepsisinde çalmaya devam eder: ses düzeyi, ⛶ Tam ekran ve kademeli olarak kısarak kapanan bir uyku zamanlayıcısı. **Her gün, zamanlamaya göre çal** (kapalı): bir saatten diğerine; uygulamanın çalışıyor olması gerekir (tepe sayacı), Windows'ta uyandırmak için hiçbir şey kurulmaz. **Soğuma notu** (kapalı): 3 ila 5 saat boyunca durdurulmadan sonra 15 dakikalık bir mola önerir ve asla sesi kendiliğinden durdurmaz.
- **İkinci bir ses karıştırın** düzeyiyle ve dosya oluşturmadan önce **🔁 Döngü dikişini duyun** (son 3 saniye doğrudan ilk 3 saniyeye).
- **💾 USB'ye kaydet:** USB anahtarınızı bir kez seçin; sonrasında dosya doğrudan üzerine gider, dosya seçici olmadan (takılı değilse uygulama bunu belirtir).
- **Herhangi bir uzunluk, dikişsiz:** 1, 8, 10, 12 veya 24 saat veya kendi uzunluğunuz, MP3, yüksek kaliteli MP3 veya WAV olarak.
- **Hoparlörlerim (isteğe bağlı):** kendi hoparlörlerinizi elle ekleyin veya spesifikasyonlarını kontrol edin (✨ Özellikleri kontrol et: web'de arama yapabilecek bir yapay zeka, kendi anahtarınızla Claude); *Güvenli hale getir*, Rastgeleleştir ve Ayarla işlemlerini onlar için güvenli olan sınırlar içinde tutar.
- **✨ Yapay Zeka (isteğe bağlı, kapalı: Ayarlar → Yapay Zeka/İnternet Kapalı olarak başlar).** ✨ Özellikleri kontrol et, web'de arama yapabilen bir yapay zeka gerektirir (Claude). Kimin yanıt vereceğini siz seçersiniz: **Claude** (kendi anahtarınız, `api.anthropic.com`), **OpenRouter** (kendi anahtarınız, `openrouter.ai`; ücretsiz modeller, gönderdiklerinizi saklayabilecek sağlayıcılar tarafından çalıştırılır ve kartta bu belirtilir), **Diğer hizmet** (girdiğiniz herhangi bir OpenAI uyumlu adres ve anahtar) veya **Bu bilgisayarda** (Ollama `127.0.0.1:11434`'te: hiçbir şey bilgisayarınızdan çıkmaz). Her kart nereye gittiğini ve neyin gönderildiğini belirtir.
- **Yapay Zeka, istemediğiniz sürece görünmez kalır.** Ayarlar → **Yapay Zeka özelliklerini göster** kapalı olarak başlar: açana kadar, uygulamanın hiçbir yerinde yapay zekaya dair hiçbir şey görünmez, tüm yapay zeka ayarları kapalıdır ve hiçbir zaman bir yapay zekaya hiçbir şey gönderilmez.
- **Hoparlör eklenmediğinde bası güvenli tutun (isteğe bağlı, kapalı):** Ayarlar → Hoparlörler. Açıkken ve hoparlör kullanılmadığında, önizleme ve dosya 40 Hz'in altındaki en derin bası keser (**Dosyayı oluştur** altında bir satır bunu belirtir); kendi Düşük kesim ayarınız değiştirilmez. Hoparlörlerin çalabileceğinin altında, en derin bas ses yapmaz ve sadece woofer'ı hareket ettirir ve ısıtır.
- **Yedekleme (isteğe bağlı, kapalı):** bu uygulamanın ayarlarının kopyaları, seçtiğiniz yerlerde: bir klasör (OneDrive, Google Drive ve Dropbox klasörleri de çalışır), bir USB anahtarı veya WebDAV / Nextcloud (girdiğiniz bir adres). Anahtarlarınız, bir şifreyle kilitlediğinizde yalnızca bir kopyada saklanır (AES-256-GCM).
- **Ayarlar → Kayıtlar:** uygulama, kendi hatalarının kısa bir listesini yalnızca bu bilgisayarda tutar (`Settings\logs\errors.txt`, en fazla 512 KB); hiçbir şey gönderilmez. **Kayıtlarımı dışa aktar**, kullanıcı adınızla, bu bilgisayarın adıyla, ana dizininizle, e-posta ve internet adreslerinizle ve anahtarlarınız çıkarılmış bir kopyayı kaydeder ve kaydetmeden önce gösterir.
- **Güncellemeler:** *Güncellemeleri kontrol et* (Ayarlar → Güncellemeler; Android: aşağı çekin). *Uygulama açıldığında güncellemeleri kontrol et* isteğe bağlıdır. *Güncellemeleri kontrol et'e bastığımda hemen yükle* (Ayarlar → Güncellemeler, kapalı), sizin başlattığınız bir kontrolün bulduğu bir sürümü yükler.
- **Görünümünüz:** Açık, Koyu ve AMOLED temaları, metin boyutu, hareket, tepsi seçenekleri ve *Windows ile başlat* (Linux: *Giriş yaptığımda başlat*), tümü kapalı. Linux'ta tepsi simgesi AppIndicator desteğine ihtiyaç duyar (GNOME'da bir eklenti).

**Her şey kapalı başlar.** Ayarlar'daki her anahtar, uygulamayı ilk açtığınızda kapalıdır ve bir şeye basmadığınız sürece uygulama çevrimiçi olmaz. Tema, bir seçim yapana kadar cihazınızın açık / koyu ayarını takip eder.
Hoparlör sınırları (*Kullanılan hoparlörler için güvenli olan sınırlar içinde Randomize ve Nudge'u tut*), *Hoparlör eklenmediğinde bası güvenli tut* ve hoparlör başına her kilit de kapalı başlar.

## İndir ve çalıştır

### Windows 10 / 11 (64-bit)
1. [En son sürüm](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest) adresinden **`aGoldenNoise.exe`** dosyasını indirin.
2. Çalıştırın. Kurulacak bir şey yok.
3. Dosya kod imzalı değildir (bu her yıl para maliyeti gerektirir), bu nedenle Windows *"Windows bilgisayarınızı korudu"* mesajını gösterebilir: **Daha fazla bilgi → Yine de çalıştır** seçeneğine tıklayın. Dosyanın gerçekten bu koddan derlendiğinden emin olmak için [Kendiniz kontrol edin](#checking-it-yourself) bölümüne bakın.

### Linux (64-bit)
1. [En son sürüm](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest) adresinden **`aGoldenNoise.AppImage`** dosyasını indirin.
2. Çalıştırılabilir hale getirin: sağ tıklayın → Özellikler → *Dosyayı program olarak çalıştırmaya izin ver*, ya da `chmod +x aGoldenNoise.AppImage` komutunu çalıştırın.
3. Dosyayı açın. Kurulacak bir şey yok, yönetici yetkisi gerekmiyor. Açmazsa, nedenini görmek için terminalden başlatın; bazı sistemlerde AppImage dosyaları için FUSE 2 gereklidir (Ubuntu 24.04 veya daha yeni: `sudo apt install libfuse2t64`).

### Android 8 veya üzeri
1. Telefonunuzda [son sürüm](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest) üzerinden **`aGoldenNoise.apk`** dosyasını indirin.
2. Dosyayı açın ve Android sorduğunda tarayıcınızın uygulama kurmasına izin verin.
3. Kurulumu tamamlayın. Güncellemeler yalnızca bu repodan gelir.

Veya her aGolden uygulamasını kuran ve güncelleyen [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) üzerinden kurabilirsiniz.

.exe ve AppImage dosyaları, bunları koyduğunuz herhangi bir klasörden çalışır ve istediğiniz zaman taşıyabilirsiniz: uygulamanın sakladığı veriler kendi klasöründedir (bkz. [Verileri nerede saklar](#where-it-keeps-things)), asla yanında değil.

## Şeyleri nerede saklar

- **Windows:** Uygulamanın sakladığı her şey, kendi Windows hesabınızın tek bir klasöründedir: `C:\Users\<you>\aGolden\aGoldenNoise`:
  `Settings` (ayarları, geçmişi, favorileri, hoparlörleriniz, eklerseniz yapay zeka anahtarlarınız, Save to USB'nin hangi USB anahtara yazdığını belirten `usb.json`, hata listesi (`logs`) ve bu bilgisayarda tutulan yedek kopyalar) ve uygulama bir yardımcı programa ihtiyaç duyarsa `bin` (her başlatmadan önce SHA-256 ile kontrol edilir; geçici bir klasörden hiçbir şey çalıştırılmaz). Sadece hesabınız açabilir, bu yüzden paylaşılan bir PC'deki her hesabın kendine ait olanı vardır.
- **Linux:** Aynı şey, `~/aGolden/aGoldenNoise` içinde.
- **Android:** Ayarlar ve anahtarlar uygulama içinde kalır; bir gürültü dosyası, onu nereye kaydettiyseniz oraya gider.
- **.exe (veya AppImage) herhangi bir klasörde durabilir** ve istediğiniz zaman taşıyabilirsiniz: hiçbir şey konumuna bağlı değildir. Kendi kendine asla taşınmaz.
- **Daha önceki bir sürümden geliyorsanız:** Ayarları bir kez `%APPDATA%\aGoldenNoise` (Linux `~/.config/aGoldenNoise`) buraya taşınır;
  eski klasör, kopya kontrol edilmeden sonra kaldırılır. Daha önceki bir sürümün kullandığı ve hâlâ dosyalar içeren bir dosyalar klasörü kullanılmaya devam eder (hiçbir şey kendi kendine taşınmaz).
- **Anahtarlar (yapay zeka anahtarlarınız) şifreli olarak saklanır:** Windows'ta hesabınız için Windows'un kendi koruması (DPAPI) ile, Linux'ta
  sistem anahtarlığında (anahtarlık yoksa: sadece uygulama çalışırken, bu yüzden bir sonraki seferde yeniden girmeniz gerekir), Android'de Android Keystore'da.
  Daha önceki bir sürümün düz metin olarak sakladığı bir anahtar, ilk okunduğunda şifrelenir.
- **Gürültü dosyaları** onları nereye kaydettiyseniz oraya gider (Müzik klasörünüzü önerir).

## Bilgisayarınızda neleri etkiler

### Windows
| | |
|---|---|
| **Reads** | Kendi ayarları dışında hiçbir şey okumaz. |
| **Notes from aGoldenHub** | Uygulama çalışırken, kendi `Settings` klasöründe iki küçük not dosyasını yaklaşık saniyede iki kez kontrol eder: `quit.txt`, [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) tarafından güncelleme, kaldırma veya uygulamayı kapatmadan önce bırakılır ya da **Force close** seçtiğinizde bu uygulamanın ikinci bir kopyası tarafından bırakılır (açık kopya o zaman normal şekilde kapanır) ve `raise.txt`, aGoldenHub tarafından zaten açıkken orada uygulamaya tıkladığınızda bırakılır (ön plana gelir). Uygulama notu siler ve içinden hiçbir şey okumaz; başlangıçta kalan bir notu da siler. Hiçbir şey çevrimiçi gitmez. |
| **Writes** | Kaydettiğiniz gürültü dosyası (Windows Müzik klasörünüzü önerir) ve `C:\Users\<you>\aGolden\aGoldenNoise\Settings` (ayarlar, geçmiş, favoriler, hoparlörleriniz, eklerseniz Claude anahtarınız, şifreli). |
| **Başlat menüsü girdisi** | Uygulama ilk kez bir bildirim gösterdiğinde Windows'ta onun için bir girdi oluşur. Uygulama her açılışta bu girdinin (ve görev çubuğuna sabitlenmiş kopyasının) sakladığınız `.exe` dosyasını açtığını denetler; böylece simgesi ve girdi güncellemeden sonra da çalışır. Başlat menüsünde başka hiçbir şeye dokunulmaz. |
| **Changes to Windows** | Yalnızca *Start with Windows*'i açarsanız: kullanıcı başlangıç listenizde bir giriş (Görev Yöneticisi → Başlangıç uygulamaları), kapattığınızda kaldırılır. |
| **Administrator rights** | Hiçbir zaman istenmez. |

### Linux
| | |
|---|---|
| **Reads** | Kendi ayarları dışında hiçbir şey okumaz. |
| **Writes** | `~/aGolden/aGoldenNoise/Settings` (ayarlar, geçmiş, favoriler, hoparlörleriniz, ekleme durumunda Claude anahtarınız, şifreli) ve gürültü dosyasını kaydettiğiniz konum (Müzik klasörünüzü önerir). Seçtiğiniz bir güncelleme yüklenirken: yeni `.AppImage`, çalıştırdığınız dosyanın yanına indirilir ve üzerine yeniden adlandırılır. |
| **Changes to your system** | Yalnızca *Start when I sign in* seçeneğini etkinleştirirseniz: `~/.config/autostart` içinde bir dosya oluşturulur ve seçeneği devre dışı bıraktığınızda kaldırılır. |
| **Administrator rights** | Hiçbir zaman istenmez. |

### Android
| | |
|---|---|
| **Okur** | Kendi ayarlarının dışında hiçbir şeyi okumaz. |
| **Yazar** | Sizin kaydettiğiniz gürültü dosyasına ve kendi özel depolama alanına yazar. Yalnızca Yedekleme açıkken: ayarlarının kopyaları seçtiğiniz klasörde. |
| **İzinler** | İnternet (güncelleme denetimleri ve hoparlör araması); kendi güncellemelerini yükler (Android sorar). |

## İnternet üzerinden ne gönderir

**Kendi başına:** Hiçbir şey. Sadece *Güncellemeleri kontrol et* düğmesine bastığınızda (Windows ve Linux) veya aşağı çektiğinizde (Android) güncellemeleri kontrol eder; ayrıca *Uygulama açıldığında güncellemeleri kontrol et* seçeneğini açtıysanız her açılışta kontrol eder. Kendi kendine asla kurulum yapmaz: *Güncellemeleri kontrol et'e bastığımda hemen yükle* seçeneğini açmadığınız sürece siz Yükle düğmesine basarsınız (açarsanız, başlattığınız kontrol bulduğunu yükler).

- **Windows'ta,** yerleşik yazım denetimi kapalıdır, bu yüzden uygulama açıldığında yazım sözlüğü indirilmez.

Diğer her şey, özelliği kullandığınızda gerçekleşir:

- **Güncelleme kontrolleri:** `github.com`: bu repodaki "en yeni sürüm" adresinin işaret ettiği yer (yani en yeni sürüm) ve güncellediğinizde dosyanın düz indirme bağlantısı. GitHub, bunların hiçbirini saatlik sınırına dahil etmez; eğer bir gün "çok fazla" derse, uygulama tekrar denemek için zamanı size bildirir.
- **Özellikleri kontrol et (isteğe bağlı):** yazdığınız hoparlör markasını / modelini `api.anthropic.com`'a (Claude'un web aramasıyla) ve kendi Claude API anahtarınıza gönderir.
- **✨ AI, kullandığınızda:** ✨ düğmesinin gönderdiğini söylediği şey, seçtiğiniz yapay zekaya gider: `api.anthropic.com` (Claude), `openrouter.ai` (OpenRouter), yazdığınız adres (Diğer hizmet) veya bu bilgisayardan hiçbir yere (Bu PC'de, `127.0.0.1:11434`). **Test** ve **Yenile** o hizmetin model listesini ister.
- **WebDAV / Nextcloud'a yedekleme (sadece o yeri eklediyseniz):** ayarlar kopyası, girdiğiniz kullanıcı adı ve uygulama şifresiyle birlikte yazdığınız adrese gider.

- **aGoldenHub kartı ve çubuğu** (Ayarlar → aGoldenHub): kart, diğer halka açık aGolden uygulamalarından birini,
  [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) bağlantısıyla gösterir; **Uygulamanın alt kısmında aGoldenHub çubuğunu göster** (ilk başta kapalı) bunlar arasında gezinen bir çubuk ekler. İkisi de
  düz bağlantılardır: birine tıklamadan hiçbir şey yüklenmez veya gönderilmez.

Bu, koddaki adreslerin tamamıdır, kendinizin yazdıklarıyla birlikte. Hesap yok, reklam yok, analiz yok ve günlük sunucusu yok. Bir yapay zeka anahtarı eklerseniz, o anahtar cihazınızda kalır ve yalnızca ait olduğu hizmete gider (bir Claude yanıtı, kendi Claude Console hesabınızda birkaç sent tutar).

## Açılır pencereler ve komut pencereleri

Her soru ve mesaj, kendi görünümüne sahip olan uygulamanın kendi açılır penceresidir. Bir komut penceresi yalnızca iki durumda görünür ve uygulama içi bir açılır pencere, ne yaptığını belirterek bunu önceden bildirir: bir güncelleme yüklenirken (**Update to v…**, **Force update** veya **Install right away when I press Check for updates**: Windows'un kendi komut istemcisi uygulamanın kapanmasını bekler, yeni sürümü eski .exe'nin yerine koyar, uygulamayı yeniden açar ve kendini kapatır) ve Tehlike bölgesindeki **Reset the app** / **Uninstall** için (işlem, uygulama kapandıktan sonra tamamlanır).

**Force close** (zaten açık bir kopya varken ikinci bir kopya açtığınızda önerilir): Açık kopya yönetici olarak çalışıyorsa ve Windows kapatmayı reddediyorsa, bir açılır pencere bunu belirtir ve önce sorar. Yalnızca **Yes** seçildikten sonra uygulama, Windows PowerShell'i bir kez, pencere olmadan başlatır, Windows'tan yönetici yetkileri ister (Windows kendi sorusunu gösterir) ve o kopyayı kapatır; başka hiçbir şey çalıştırılmaz. **No** seçeneği her şeyi olduğu gibi bırakır.

**Quit …?** sorusu (**Ask before quitting** açıkken gösterilir) bir **Don't ask again** kutusu içerir: Bu kutuyu işaretleyip **Quit** tuşuna bastığınızda **Ask before quitting** kapatılır ve Ayarlar bunu yeniden açar. Başka hiçbir açılır pencerede böyle bir kutu yoktur; Tehlike bölgesi ve dosyaları taşıyan veya silen her şey her seferinde sorar.

## Kendiniz kontrol edin

- **Kod:** uygulamanın çalıştırdığı her şey bu repoda (`desktop/` ve `web/` Windows ve Linux için, `android/` Android için).
- **GitHub tarafından derlendi:** her sürüm, bu koddan GitHub Actions tarafından ([`.github/workflows/build.yml`](.github/workflows/build.yml)) oluşturulur ve GitHub'ın kendi makinelerinde yapılır; hiçbir şey elle yüklenmez. Her sürüm, commit'i adlandırır ve tam derlemeye bağlantı verir.
- **İmzalı belgeler:** GitHub, hangi derlemenin hangi dosyayı oluşturduğunun kaydını imzalar. [GitHub CLI](https://cli.github.com) ile:

  ```
  gh attestation verify aGoldenNoise.exe -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.apk -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.AppImage -R SirGoldenTaco/agoldennoise-public
  ```

- **SHA-256 and VirusTotal:** her sürüm, her dosyanın SHA-256 değerini ve VirusTotal tarama bağlantısını (yaklaşık 70 antivirüs motoru) listeler.
- **Günlük sunucusu yok:** uygulamanın, günlükleri veya raporları göndereceği bir adresi yoktur.
- **Android imzalama anahtarı** yalnızca aGolden halka açık sürümlerine aittir; sertifikası hiçbir kişiyi adlandırmaz (`CN=aGolden public edition`).
- **Kendiniz derleyin:** repoyu fork'layın ve *Build apps* iş akışını çalıştırın veya bilgisayarınızda:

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

## Kaldırma

> ⚠️ **Uygulamayı Sıfırla** ve **Kaldır** işlemleri geri alınamaz: geçmişinizi, favorilerinizi, kaydedilmiş konuşmacılarınızı, Claude anahtarınızı ve ayarlarınızı silerler. Aşağıdaki kutuyu işaretlememeniz durumunda **kaydettiğiniz dosyalar korunur**.

**Uygulamadan:** Ayarlar → **Tehlike bölgesi** (koyu kırmızı, açana kadar katlanmış durumda). Bir düğmeye 3 kez basın, ardından uygulama bir kez daha sorar ve tam olarak neyin gideceğini ve neyin kalacağını gösterir; Evet demeniz dışında hiçbir işlem gerçekleşmez.

- **Uygulamayı Sıfırla**, `Settings` klasörünü boşaltır ve tekrar açar.
- **Kaldır**, `Settings` ve `bin` klasörlerini, kısayollarını ve Windows ile başlatma özelliğini (Linux: oturum açarken) kaldırır, ardından .exe dosyasının nerede olduğunu bildirir (yalnızca uygulama klasörünün içindeyse o da silinir; aksi halde kendiniz silin). **Oluşturduğunuz Gürültü dosyaları korunur**, ancak **Kaydettiğim dosyaları da sil (N dosya, X MB)** kutusunu işaretlerseniz (ilk açılışta işaretli değildir) farklıdır. Kendi seçtiğiniz bir klasör her zaman korunur. Uygulama klasörü yalnızca içinde hiçbir şey kalmadıysa gider.

**Manuel olarak:**

**Windows:** Kapatın (görev çubuğundan da) ve `aGoldenNoise.exe` dosyasını nereye koyduysanız oradan silin, ardından `C:\Users\<you>\aGolden\aGoldenNoise` klasörünü silin (içindeki `Files` klasörü kaydettiğiniz içerikleri barındırır: isterseniz koruyun). *Windows ile başlat* özelliğini açtıysanız, önce kapatın.

**Linux:** Kapatın (görev çubuğundan da) ve `aGoldenNoise.AppImage` dosyasını silin, ardından `~/aGolden/aGoldenNoise` klasörünü silin. *Oturum açtığımda başlat* özelliğini açtıysanız, önce kapatın (veya `~/.config/autostart` içindeki dosyasını silin). Sistem anahtarlığınızda saklanan bir anahtar, masaüstünüzün anahtarlık uygulamasıyla kaldırmadığınız sürece orada kalır.

**Android:** Ayarlar → Tehlike bölgesi → **Kaldır** (aynı kutuyla: işaretlendiğinde, `Documents/aGoldenApps/aGoldenNoise` içindeki kayıtlı dosyalarınız, ardından Android'in kendi kaldırma işlemini iptal etseniz bile hemen silinir) veya herhangi bir uygulama gibi kaldırın (simgesine uzun basın → Kaldır): ayarları ve anahtarları onunla gider; `Documents/aGoldenApps/aGoldenNoise` içinde kaydettiğiniz dosyalar kalır.

## Notlar

- Windows 10 / 11 (64-bit), Linux (64-bit) ve Android 8 veya üzeri.
- Uzun WAV dosyaları çok büyüktür (saat başına yüzlerce MB); MP3 çok daha küçüktür.
- MP3 kodlaması lamejs kullanır (LGPL, bkz. `web/lamejs-LICENSE.txt`).
- Bir hobi projesidir, olduğu gibi sunulur, garanti verilmemektedir.
- Bir hata mı buldunuz? [Bir sorun açın](../../issues/new/choose) (kişisel bilgileri içerisine dahil etmeyin). Bir güvenlik sorunu mu var? [SECURITY.md](.github/SECURITY.md) dosyasına bakın. Uygulamada: **Ayarlar → Fikir öner veya hata bildir** (bu sayfayı açar; uygulamanın kendisi hiçbir şey göndermez).

## Ne değişti

[CHANGELOG.md](CHANGELOG.md) dosyasına bakın. Her sürüm, bir önceki sürümden bu yana değiştirilen dosyaları da, satır satır karşılaştırma bağlantısıyla birlikte listeler.

## Lisans

[MIT](LICENSE).

## Hakkında

Windows, Linux ve Android'de kesintisiz ve tıkırtısız döngüye sahip tek bir uzun kahverengi, pembe veya beyaz gürültü dosyası oluşturur. Hesap yok, izleme yok.
