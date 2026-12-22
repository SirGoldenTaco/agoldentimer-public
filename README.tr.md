<!-- source-sha256: b7163be405a053b578472ce8ee429bb509ec3044e7892198678d4519cfcf9766 -->
> Bu sayfa makine çevirisidir ve hatalar içerebilir. Esas alınan sayfa İngilizce olandır: [README.md](README.md).

# aGoldenTimer

Zamanlayıcılar, bir kronometre, alarm, rastgele zamanlayıcı, para atma, zar ve seçim yapılacak listeler; Windows, Linux ve Android üzerinde. Her şey cihazınızda kalır.

Ücretsiz ve açık kaynak. İndirmeler, bu depodaki kodlardan GitHub tarafından derlenir ve bunu kendiniz de kontrol edebilirsiniz (bkz. [Kendiniz kontrol edin](#checking-it-yourself)).

## Diller

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 dil: English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 and 繁體中文. İngilizce dışındaki tüm diller yerel bir yapay zeka modeliyle çevrilmiş ve ardından
kontrol edilmiştir: birkaç satır İngilizce kalabilir veya biraz sert okunabilir. Düzeltmeler memnuniyetle karşılanır (bir sorun açın).

Uygulama, dil desteği varsa cihazınızın dilinde, yoksa İngilizce olarak açılır. **Ayarlar → Dil** seçeneği bunu her zaman değiştirir: katlanabilir bir menü, bir arama kutusu ve her dilin kendi adıyla yazılı olduğu bir liste. Tüm metinler uygulamanın kendisinde yer alır (`app/src/main/assets/lang/`): çevrimiçi olarak hiçbir şey çevrilmez ve hiçbir şey indirilmez.

## Özel teşekkürler

- **Leyley** ([@ThatGirlLeyley](https://github.com/ThatGirlLeyley)): insan beyni, test ve fikirler
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): insan beyni, test ve fikirler
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): insan beyni, test ve fikirler
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): insan beyni, test ve fikirler

## Önizleme

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-coin-dark.png"><img src="docs/screenshots/timer-coin-dark.png" width="420" alt="Madeni para, zar ve rastgele zamanlayıcı"></a><br><b>Madeni para, zar ve rastgele zamanlayıcı</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-timers-light.png"><img src="docs/screenshots/timer-timers-light.png" width="420" alt="Zamanlayıcılar ve günlük"></a><br><b>Zamanlayıcılar ve günlük</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-settings-dark.png"><img src="docs/screenshots/timer-settings-dark.png" width="420" alt="Ayarlar (her seçenek)"></a><br><b>Ayarlar (her seçenek)</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-phone-amoled.png"><img src="docs/screenshots/timer-phone-amoled.png" width="220" alt="Android'da (AMOLED)"></a><br><b>Android'da (AMOLED)</b></td></tr>
</table>

<sub>Ekran görüntüleri, bu kodla oluşturulan uygulamanın kendi arayüzüdür (isminin yanındaki küçük *Web* / *Android* etiketi, görüntülerin alındığı önizleme modudur).</sub>

## İlk açılış

İlk açtığınızda (ve bir güncellemeden sonra bir kez), kısa bir **Başlangıç kurulumu** her ayarı üzerinden geçer: üzerinde ileri-geri dolaşabileceğiniz bir adım yolu, her adımın ayarları yaptığınız değişiklikleri ve **Geri Al** seçeneğini gösteren büyük kartlar halinde, Geri ve İleri düğmeleri her zaman görünür durumda. Bir şeyi değiştirmediğiniz sürece hiçbir şey değişmez; **Başlangıç kurulumunu atla** her şeyi olduğu gibi bırakır ve Ayarlar → Başlangıç kurulumu → **Başlangıç kurulumunu tekrar çalıştır** onu tekrar gösterir. **Çıkıştan önce sor** (Ayarlar, kapalı) X ve Çıkış düğmelerinin önce sormasını sağlar.

Windows ve Linux'ta, bu bilgisayardaki başka bir aGolden uygulaması tercihlerini kaydettiğinde, başlangıç kurulumu **Başka bir aGolden uygulamasından ayarları getir** (kapalı) seçeneğini sunar: o uygulamanın temasını, dilini, aGoldenHub çubuğunu ve pencere anahtarlarını alır. Sadece o uygulamaların küçük `look.json` dosyaları okunur ve hiçbir şey bilgisayardan dışarı çıkmaz.

## Ne yapar

- **Para atışı, zar ve listeler:** d3'ten d20'ye, birden fazla zar aynı anda ve ekleyip çıkarılacak bir sayı; tura veya yazı çağırma, *3, 5 veya 7'de en iyi*, madeni paranın iki yüzü için kendi kelimeleriniz (Ayarlar → Madeni para), yerleşik bir madeni para sesi veya kendi sesiniz. **Liste**: içinden birini seçmek için kendi listeleriniz, *Aynı seçeneği iki kez seçme* (liste bitene kadar) ve *Hepsini geri koy*. İstatistikler (kazandığınız çağrılar ve seçimlerinizle) ve son 10 atış ve zar.
- **Rastgele zamanlayıcı:** en kısa ve en uzun süre arasında bir yerde çalar (hızlı aralıklar: 5–20 sn, 30 sn–3 dk, 1–10 dk, 10–30 dk). İsteğe bağlı: süreyi gizli tutma, otomatik tekrarlama, para atışını veya zarı kazandığınızda başlatma.
- **Zamanlayıcılar:** birden fazlası aynı anda, ön ayarlar (mola, öğle yemeği, rastgele, özel), kategoriler ve notlar; kendi ön ayarlarınız için *Ön ayar olarak kaydet*, dilerse her birinin kendi alarm sesi. Türler: bir süre, bir aralıkta rastgele bir süre, **Bir saate kadar** (günün bir saatinde çalar), **Kronometre** (yukarı doğru sayar; *Tur* şu ana kadarki süreyi not eder ve turlar günlüğün notuna gider) ve **Dizi** (satır başına bir adım, önce dakikalar sonra isim, istediğiniz kadar üst üste). **Bittiğinde:** sadece çal, çal ve tekrar başlat veya çal ve ardından ön ayarlarınızdan birini başlat.
- **⛶ Tam ekran:** çalışan bir zamanlayıcı veya rastgele zamanlayıcı tüm ekranı kaplar (Esc ile çıkılır).
- **Alarmlar:** saat ve gün bazında; uygulama kapalıyken bile çalarlar (Android). Bir sonraki alarm Alarmlar altında görünür.
- **Zamanlayıcı günlüğü:** zamanladığınız her şey, gün bazında gruplandırılmış, arama, kategoriler, bir arşiv, *CSV olarak kopyala*, *kategorilere göre zaman* grafiği, *Güne göre zaman* (7 gün, 30 gün veya ay görünümü) ve her kategori için dakikada bir **günlük hedef** (boş: yok).
- **Süre dolduğunda:** 00:00'da kırmızı parlayan büyük atış kartları, **5 dk ertele** ve **Tekrar başlat** (Space veya Esc kapatır, S erteler). Ekranı flaşla, en üste çık, sadece titre, kendi alarm sesleriniz (sırayla veya rastgele), alarm sesi.
- **Zamanlayıcı çalışırken:** ekranı uyandırmayı sürdür. Windows ve Linux: tepsisi seçenekleri, **▣ Küçük pencere** (diğer pencerelerinizin üzerinde kalan küçük bir pencerede tek bir zamanlayıcı, kenarlıksız bir pencerede bir oyun da) ve *En yakın zamanlayıcıyı görev çubuğu simgesinde, pencere başlığında ve tepside göster* (kapalı). Android: kapalıysa uygulamayı yeniden aç, yüzen bir balon (dokunmak uygulamayı açar, basılı tutmak gösterdiği zamanlayıcıyı durdurur) ve ana ekran widget'ı (bir PC'de bu anahtarlar görünmez).
- **Klavye:** **Space** atar veya zar atar, **Enter** zamanlayıcıyı başlatır / durdurur. Windows ve Linux: her yerden, hatta bir oyun ön plandayken bile çalışan **Klavye kısayolları** (Ayarlar): *At, zar at veya seç*, *Son ön ayarımı başlat* ve *Hepsini duraklat veya devam ettir*. Bir tane ayarlayana kadar hiçbiri ayarlı değildir. Bunlar sistemin kendi kısayol hizmetine devredilir: uygulama yalnızca tam olarak o kombinasyon basıldığında bilgilendirilir ve başka hiçbir tuşa bakılmaz.
- **Güncellemeler:** *Güncellemeleri kontrol et* (Windows ve Linux) veya aşağı çek (Android); bir ekran her adımı gösterir, en üstte şu an ne olduğu. Bir tane bulunursa: **Şimdi yükle** veya **Sonra**; bir tıklama olmadan hiçbir şey indirilmez. Bir güncelleme geri sayım çalışırken veya bir alarm çalarken bekler (yükleme uygulamayı yeniden başlatır) ve kesilen, bir program olmayan veya dolu bir diske sığmayan bir indirme reddedilir ve nedenini söyler. *Uygulama açıldığında güncellemeleri kontrol et* ve *Güncellemeleri otomatik olarak yükle* isteğe bağlıdır (kapalı): ikisi de açıkken, uygulama açıldığında bulunan bir güncelleme bir basış olmadan yüklenir. *Güncellemeleri kontrol et'e bastığımda hemen yükle* (Ayarlar → Güncellemeler, kapalı) sizin başlattığınız bir kontrolün bulduğu bir sürümü yükler.
- **Windows ile başlat** (Linux: *Giriş yaptığımda başlat*, isteğe bağlı, kapalı): giriş yaptığınızda gizli açılır.
- **Görünümünüz:** diğer aGolden uygulamalarıyla aynı. Açık, Koyu ve AMOLED temaları, metin boyutu (pencerenin gerçek yakınlaştırması: büyük metinle uygulama kendisini daha küçük bir pencere gibi yerleştirir ve üst satır tek satır kalır). Bir bilgisayarda her sekme, pencere kadar yüksek sütunlarda oturur; bir telefonda veya tablette sekmeler simgeli alt kısımda bir çubuktur ve her sekme tam boyutta gösterilir ve kaydırılır. Dokunmatik ekranda sekmeler arasında geçmek için sola veya sağa kaydırın. Tepside veya küçültülmüşken, yalnızca çizim işi dinlenir (zamanlayıcılar ve alarmlar tam hızda devam eder).
- **Ayarlar:** geniş bir pencerede her grup bir karttır, 2 veya 3 sütunda, üstte tek bir arama (yakın eşleşmeleri de bulur) ve altta boyunca Güncellemeler ve Tehlike bölgesi. **Uygulamanın yeri** (Windows ve Linux) .exe'yi (AppImage) **Göster** ve **Taşı…** ile gösterir (Windows ile başlat ve kısayollarınız onu takip eder).
- **Ayarlar → AI/İnternet:** Ayarlar'da ilk sırada. **İnternet** kapalı başlar: kapalıyken güncelleme kontrolleri dışında (kendi anahtarlarına sahiptirler) uygulamada hiçbir şey çevrimiçi gitmez ve Yedekleme'nin WebDAV kopyaları bekler. Altındaki **Kim cevap verir ✨** seçenekleri her aGolden uygulamasında aynıdır ve **Kapalı** ile başlar; bu uygulamanın bir ✨ düğmesi yoktur, bu yüzden bir yapay zekaya asla bir şey sormaz.
- **Yedekleme (Windows ve Linux, isteğe bağlı, kapalı):** Ayarlar'ın yanındaki kayıt simgesi. Uygulamanın ayarlarının bir kopyası, zamanlayıcılarınız, ön ayarlarınız ve günlüğünüzle (anahtarlarınız yalnızca şifreyle kilitli bir kopyada), seçtiğiniz yerlere gider: **bir klasör** (OneDrive, Google Drive veya Dropbox klasörleri de işe yarar), **bir USB anahtar** (takıldığında kopyalanır) veya **WebDAV / Nextcloud** (yalnızca İnternet açıkken), her değişiklikte, günde bir kez veya yalnızca siz bastığınızda. **Şifreyle kilitle** kopyayı şifreler (AES-256-GCM, anahtar şifrenizden scrypt ile); **Karşılaştır** bir kopyanın neyi değiştireceğini gösterir ve **Geri getir** onu geri yükler (yalnızca uygulamanın kendi ayarları, şu anki durumun bir kopyasından sonra).
- **Günlükler (Windows ve Linux):** uygulama kendi hatalarının kısa bir listesini yalnızca bu bilgisayarda tutar (`Settings\logs\errors.txt`, en fazla 512 KB, bir eski dosya saklanır; Sıfırla onu boşaltır). Hiçbir şey gönderilmez. **Günlüklerimi dışa aktar** önce kişisel ayrıntılar çıkarılarak bir kopya kaydeder (kullanıcı adınız, bu bilgisayarın adı, ana klasörünüz, e-posta ve internet adresleri, anahtarlar) ve kaydetmeden önce gösterir.
- **Madeni para sesi:** "Coin Flip" by EricsSoundschmiede on [Freesound](https://freesound.org/people/EricsSoundschmiede/sounds/709261/), CC0 (public domain); bkz. [SOUND-LICENSE.txt](SOUND-LICENSE.txt). Uygulamaya yerleştirilmiştir.

**Her şey kapalı başlar.** Ayarlar'daki her anahtar, uygulamayı ilk açtığınızda kapalıdır ve bir şeye basana kadar uygulama çevrimiçi olmaz. **İnternet** (Ayarlar → AI/İnternet) kapalı başlar, **Kim cevap verir ✨** **Kapalı** konumunda başlar, **Yedekleme** kapalıdır, klavye kısayolu ayarlanmamıştır ve günlükler yalnızca bu bilgisayarda tutulur. Tema, siz bir seçim yapana kadar cihazınızın açık / koyu ayarını takip eder.

## İndir ve çalıştır

### Windows 10 / 11 (64-bit)
1. [En son sürüm](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) adresinden **`aGoldenTimer.exe`** dosyasını indirin.
2. Çalıştırın. Kurulacak bir şey yok.
3. Dosya kod imzalı değildir (bu her yıl para maliyeti gerektirir), bu nedenle Windows *"Windows bilgisayarınızı korudu"* mesajı gösterebilir: **Daha fazla bilgi → Yine de çalıştır** seçeneğine tıklayın. Dosyanın gerçekten bu koddan derlendiğinden emin olmak için [Kendi başınıza kontrol etme](#checking-it-yourself) bölümüne bakın.

### Linux (64-bit)
> **Linux dosyası şimdilik kaldırıldı.** 1.10 sürümünün dosyası, yaklaşık 70 virüs tarayıcısından biri işaretlediği için 22 Aralık 2026'da kaldırıldı. Yanlış alarm gibi görünüyor, ancak nedeni bulunup düzeltilene kadar geri konmayacak. Dosya geri geldiğinde aşağıdaki adımlar yeniden çalışacak. [Ayrıntılar](https://github.com/SirGoldenTaco/agoldentimer-public/releases/tag/v1.10).

1. [En son sürüm](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) adresinden **`aGoldenTimer.AppImage`** dosyasını indirin.
2. Çalıştırılabilir hale getirin: sağ tıklayın → Özellikler → *Dosyayı program olarak çalıştırmaya izin ver* veya `chmod +x aGoldenTimer.AppImage` komutunu kullanın.
3. Dosyayı açın. Kurulum gerektirmez, yönetici yetkisi istemez. Açılmazsa, nedenini görmek için terminalden başlatın; bazı sistemlerde AppImage dosyaları için FUSE 2 gereklidir (Ubuntu 24.04 veya daha yeni: `sudo apt install libfuse2t64`).

### Android 7 veya üzeri
1. **`aGoldenTimer.apk`** dosyasını telefonunuza [en son sürüm](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) adresinden indirin.
2. Dosyayı açın ve Android istediğinde tarayıcınıza uygulama kurulumuna izin verin.
3. Kurun. Güncellemeler yalnızca bu repodan gelir.

Veya tüm aGolden uygulamalarını kuran ve güncelleyen [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) üzerinden kurabilirsiniz.

.exe ve AppImage dosyaları, koyduğunuz herhangi bir klasörden çalışır ve bunları her zaman taşıyabilirsiniz: uygulamanın sakladığı şeyler kendi klasöründedir (bkz. [Nerede saklar](#where-it-keeps-things)), asla yanındaki klasörde değil.

## Verilerini nerede tutar

- **Windows:** uygulamanın tuttuğu her şey, kendi Windows hesabınızın tek bir klasöründe, `C:\Users\<you>\aGolden\aGoldenTimer`:
  `Settings` (zamanlayıcılarınız, alarmalarınız, günlük ve ayarlar, eklerseniz anahtarlar ve şifreler, şifreli ve kendi hatalarıyla `logs`), `Files` (kaydettikleriniz), `Backups` (sadece Yedekleme kullanıyorsanız) ve uygulama yardımcı bir programa ihtiyaç duyarsa `bin` (her başlatmadan önce SHA-256 ile kontrol edilir; geçici bir klasörden hiçbir şey çalıştırılmaz). Sadece hesabınız açabilir, bu yüzden paylaşılan bir PC'deki her hesabın kendine ait olanı vardır.
- **Linux:** aynı şey, `~/aGolden/aGoldenTimer` içinde.
- **Android:** zamanlayıcılar ve ayarlar uygulamanın içinde kalır; kaydettiğiniz dosyalar `Documents/aGoldenApps/aGoldenTimer` konumuna gider.
- **.exe (veya AppImage) herhangi bir klasörde durabilir** ve her zaman taşıyabilirsiniz: hiçbir şey nerede olduğuna bağlı değildir. Kendi kendine asla taşınmaz. Ayarlar → **Uygulamanın konumu** → **Taşı…** bunu sizin için yapar: dosyayı seçtiğiniz bir klasöre kopyalar, *Windows ile başlat* ve kısayollarınızı (Masaüstü, Başlat menüsü, görev çubuğu) yeni dosyaya yönlendirir, oradan başlatır ve eski dosyayı siler. Zamanlayıcılarınız, günlük ve ayarlar oldukları yerde kalır.
- **Anahtarlar ve şifreler (WebDAV ve Yedekleme şifreleri, eklerseniz bir yapay zeka anahtarı) şifreli olarak saklanır:** Windows'ta hesabınız için Windows'un kendi korumasıyla (DPAPI), Linux'ta sistem anahtar halkasında (anahtar halkası yoksa: sadece uygulama çalışırken, bu yüzden bir sonraki seferde tekrar girersiniz).

### Bilgisayarda önceki bir sürümden (1.3 veya daha eski) geçiş

Daha önceki sürüm verilerini başka bir yerde saklıyordu. Bu sürüm ilk açıldığında, zamanlayıcılarınızı, günlüğünüzü ve ayarlarınızı oradan kopyalar ve eski klasörü olduğu gibi bırakır:

- **Windows:** `%APPDATA%\aGoldenTimer.exe` (bunu Dosya Gezgini adres çubuğuna yazın).
- **Linux:** `~/.local/share/aGoldenTimer`.

Yeni sürüm zamanlayıcılarınızı ve günlüğünüzü gösterdiğinde, o eski klasör artık kullanılmaz ve silinebilir. İndirme boyutu daha öncekinden büyük (uygulama artık diğer aGolden uygulamalarıyla aynı kabukta çalışıyor).

## Bilgisayarınızda nelere dokunur

### Windows
| | |
|---|---|
| **Reads** | Sadece kendi verilerini ve alarm için seçtiğiniz ses dosyalarını. Başlangıç kurulumu açıldığında: diğer aGolden uygulamalarının `Settings\look.json` dosyalarını (temaları, dilleri, aGoldenHub çubuğu ve pencere anahtarları), **Başka bir aGolden uygulamasından ayarları getir** seçeneğini sunmak için; onların başka hiçbir şeyini okumaz. |
| **Notes from aGoldenHub** | Uygulama çalışırken, kendi `Settings` klasöründe iki küçük not dosyasını yaklaşık saniyede iki kez kontrol eder: `quit.txt`, [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) tarafından güncelleme, kaldırma veya uygulamayı kapatmadan önce bırakılır ya da bu uygulamanın ikinci bir kopyasını seçtiğinizde **Zorla kapat** seçeneğini kullanırsanız o kopya tarafından bırakılır (açık kopya o zaman normal şekilde kapanır) ve `raise.txt`, aGoldenHub tarafından uygulama zaten açıkken orada uygulamaya tıkladığınızda bırakılır (ön plana gelir). Uygulama notu siler ve içinden hiçbir şey okumaz; ayrıca başlangıçta kalan bir notu da siler. Hiçbir şey çevrimiçi gitmez. |
| **Writes** | `C:\Users\<you>\aGolden\aGoldenTimer\Settings` (zamanlayıcılar, alarmlar, günlük, ayarlar, bu uygulamanın temasını, dilini ve pencere anahtarlarını içeren `look.json`, kendi hatalarını içeren `logs`) ve yanındaki `Files` (kaydettiğiniz şeyler). Yedekleme açıyken: yanlarındaki `Backups` ve seçtiğiniz konumlar. Seçtiğiniz bir güncelleme kurulurken: eski `.exe` dosyasının yanına yeni `.exe`, Windows'un kendi komut istemcisi tarafından yerinde değiştirilir (bkz. [Pop-ups and command windows](#pop-ups-and-command-windows)). **Move…** ile: seçtiğiniz klasördeki .exe (eski dosya o zaman silinir). |
| **Changes to Windows** | Sadece *Start with Windows*'i açarsanız: kullanıcı başlangıç listenizde bir giriş (Görev Yöneticisi → Başlangıç uygulamaları), kapatınca kaldırılır. **Move…**, o girişi ve kendi kısayollarınızı (Masaüstü, Başlat menüsü, görev çubuğu) taşınan dosyaya yönlendirir. Ayarladığınız klavye kısayolları, uygulama çalışırken Windows'un kendi kısayol servisine kaydedilir ve uygulama kapanınca bırakılır. |
| **Administrator rights** | Asla istenmez. |

### Linux
| | |
|---|---|
| **Reads** | Sadece kendi verilerini ve alarm için seçtiğiniz ses dosyalarını. Başlangıç kurulumu açıldığında: diğer aGolden uygulamalarının `Settings/look.json` dosyalarını, **Bring settings from another aGolden app** seçeneğini sunmak için; bunların dışında hiçbir şeyi okumaz. |
| **Writes** | `~/aGolden/aGoldenTimer/Settings` (zamanlayıcılar, alarmlar, günlük, ayarlar, `look.json`, `logs`) ve yanındaki `Files`. Yedekleme açıkken: yanlarındaki `Backups` ve seçtiğiniz konumlar. Seçtiğiniz bir güncelleme yüklenirken: yeni `.AppImage` dosyası, eskisinin yanına, yerinde değiştirilecek şekilde. **Move…** ile: AppImage dosyası, seçtiğiniz klasöre (eski dosya o zaman silinir). |
| **Changes to your system** | Sadece *Start when I sign in* seçeneğini açarsanız: `~/.config/autostart` içinde bir dosya, seçeneği kapattığınızda kaldırılır (**Move…** bunu taşınan dosyaya yönlendirir). Ayarladığınız klavye kısayolları, uygulama çalışırken masaüstünün kendi kısayol servisine kaydedilir. |
| **Administrator rights** | Hiçbir zaman istenmez. |

### Android
| | |
|---|---|
| **Okur** | Yalnızca kendi verilerini ve seçtiğiniz ses dosyalarını. |
| **Yazar** | Kendi özel depolama alanı; `Documents/aGoldenApps/aGoldenTimer` içinde kaydettiğiniz dosyalar. |
| **İzinler** | İnternet; ön plan servisi ve bildirimler (çalışan zamanlayıcılar ve alarmalar); kesin alarmalar; tam ekran alarmı; diğer uygulamaların üzerine görüntüleme (yüzen baloncuk, *Üstte göster*); titreşim; açılışta çalıştırma (yeniden başlatma sonrası alarmalarınızı geri getirmek için); kendi güncellemelerini yükleme (Android sorar). |
| **Root (isteğe bağlı)** | Yalnızca izin verirseniz: telefon yeniden başlatıldıktan sonra uygulamayı yeniden açar veya bir zamanlayıcı çalışırken kapatıldıysa (`am start`). |

## İnternet üzerinden ne gönderir

**Kendi kendine:** Hiçbir şey. Sadece *Güncellemeleri kontrol et* düğmesine bastığınızda (Windows ve Linux) veya aşağı çektiğinizde (Android), ya da *Uygulama açıldığında güncellemeleri kontrol et* seçeneğini açtıysanız her açılışta güncellemeleri kontrol eder. Bir güncelleme yalnızca **Şimdi yükle** düğmesine bastığınızda indirilir ya da *Güncellemeleri otomatik olarak yükle* (açılışta kontrol için) veya *Güncellemeleri kontrol et'e bastığımda hemen yükle* (başlattığınız kontrol için) seçeneğini açtıysanız kendi kendine indirilir.

Diğer her şey yalnızca özelliği kullandığınızda gerçekleşir:

- **Güncelleme kontrolleri:** Windows ve Linux: `github.com`: bu repodaki "en yeni sürüm" adresinin işaret ettiği yer (yani en yeni sürüm) ve **Şimdi yükle** düğmesine bastığınızda dosyanın düz indirme bağlantısı. GitHub, bunların hiçbirini saatlik limitine saymaz; eğer bir gün "çok fazla" derse, uygulama size tekrar denemek için zamanı söyler. Android: `api.github.com` üzerindeki bu repodaki en yeni sürüm ve **Şimdi yükle** düğmesine bastığınızda `github.com` üzerindeki dosyanın indirme bağlantısı.
- **Yazı tipleri:** Yok. Alfa Slab One, Barlow ve JetBrains Mono uygulamaya gömülüdür (SIL Açık Yazı Tipi Lisansı, bkz. [FONTS-LICENSE.md](FONTS-LICENSE.md)).
- **WebDAV / Nextcloud** (Windows ve Linux), yalnızca WebDAV yeriyle Yedeklemeyi açtıysanız ve İnternet açıksa: yedek kopyası, yazdığınız adrese (başında `https://` olmalıdır).
- **Bir yapay zeka hizmeti** (Ayarlar → AI/İnternet, başlangıçta Kapalı). Bu uygulamanın ✨ düğmesi yoktur ve asla bir yapay zekaya bir şey sormaz. Orada yine de bir tane seçerseniz, kart yalnızca model listesini ister (OpenRouter, Diğer hizmet, Bu bilgisayarda) ve *Bağlantıyı test et* düğmesine bastığınızda anahtarınızla kısa bir test gönderir. **Claude:** `api.anthropic.com`; **OpenRouter:** `openrouter.ai`; **Diğer hizmet:** yazdığınız adres; **Bu bilgisayarda (Ollama):** `127.0.0.1:11434`, ki bu asla bilgisayarınızdan ayrılmaz.

- **aGoldenHub kartı ve çubuğu** (Ayarlar → aGoldenHub): kart, diğer herkese açık aGolden uygulamalarından birini, [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) bağlantısıyla gösterir; **Uygulamanın alt kısmında aGoldenHub çubuğunu göster** (başlangıçta kapalı) bunları gezen bir çubuk ekler. İkisi de düz bağlantılardır: birine tıklamadan hiçbir şey yüklenmez veya gönderilmez.

Bu, koddaki adreslerin tam listesi. Hesap yok, reklam yok, analitik yok ve kayıt sunucusu yok. **İnternet** kapalıyken (Ayarlar → AI/İnternet, başlangıçta kapalı), yalnızca güncelleme kontrolleri çevrimiçi olabilir ve yalnızca yukarıda anlatıldığı gibi.

## Açılır pencereler ve komut pencereleri

Her soru ve mesaj, kendi görünümüne sahip olan uygulamanın kendi açılır penceresidir. Bir komut penceresi yalnızca iki durumda gösterilir ve bir uygulama içi açılır pencere, ne yaptığını belirterek bunu önceden bildirir: bir güncelleme yüklenirken (**Update to v…**, **Force update** veya **Install right away when I press Check for updates**: Windows'un kendi komut istemcisi uygulamanın kapanmasını bekler, yeni sürümü eski .exe'nin yerine koyar, uygulamayı tekrar açar ve kendini kapatır) ve Tehlike bölgesindeki **Reset the app** / **Uninstall** için (işlem, uygulama kapandıktan sonra tamamlanır).

**Force close** (zaten açık bir kopya varken ikinci bir kopya açtığınızda önerilir): Açık kopya yönetici olarak çalışıyorsa ve Windows kapatmayı reddediyorsa, bir açılır pencere bunu belirtir ve önce sorar. Yalnızca **Yes** seçildikten sonra uygulama, Windows PowerShell'i bir kez, pencere olmadan başlatır, Windows'tan yönetici hakları ister (Windows kendi sorusunu gösterir) ve o kopyayı kapatır; başka hiçbir şey çalıştırılmaz. **No** seçeneği her şeyi olduğu gibi bırakır.

**Quit …?** sorusu (**Ask before quitting** açıyken gösterilir) bir **Don't ask again** kutucuğuna sahiptir: Bu kutucuğu işaretleyip **Quit** tuşuna bastığınızda **Ask before quitting** kapatılır ve Ayarlar bunu tekrar açar. Başka hiçbir açılır pencerede böyle bir kutucuğu yoktur; Tehlike bölgesi ve dosyaları taşıyan veya silen her şey her seferinde sorar.

## Kendiniz doğrulayın

- **Kod:** uygulamanın çalıştırdığı her şey bu repodadır (Windows ve Linux için `desktop/`, Android için `app/`).
- **GitHub tarafından derlendi:** her sürüm, bu koddan GitHub Actions tarafından oluşturulur ([`.github/workflows/build.yml`](.github/workflows/build.yml)), GitHub'ın kendi makinelerinde; hiçbir şey elle yüklenmez. Her sürüm, commit'i adlandırır ve tam derlemeye bağlantı verir.
- **İmzalı beyanlar:** GitHub, hangi derlemenin her dosyayı oluşturduğunu belgeleyen bir kaydı imzalar. [GitHub CLI](https://cli.github.com) ile:

  ```
  gh attestation verify aGoldenTimer.exe -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.apk -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.AppImage -R SirGoldenTaco/agoldentimer-public
  ```

- **SHA-256 and VirusTotal:** her sürüm, her dosyanın SHA-256 değerini listeler ve VirusTotal taramasına (yaklaşık 70 antivirüs motoru) bağlantı verir.
- **Günlük sunucusu yok:** uygulamanın, günlükleri veya raporları göndermek için bir adresi yoktur.
- **Android imzalama anahtarı** yalnızca aGolden genel sürümlerine aittir; sertifikası hiçbir kişiyi belirtmez (`CN=aGolden public edition`).
- **Kendiniz derleyin:** repoyu fork edin ve *Build apps* iş akışını çalıştırın veya bilgisayarınızda:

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

## Kaldırma

> ⚠️ **Uygulamayı sıfırla** ve **Kaldır** işlemleri geri alınamaz: zamanlayıcılarınızı, alarmlarınızı, bunların günlüklerini ve ayarlarını, anahtarlarını ve hata günlüğünü siler. **Kaydettiğiniz dosyalar**, aşağıdaki kutuyu işaretlememeniz durumunda kalır; Yedekleme'nin kopyaları da (`Backups` ve seçtiğiniz konumlar) kalır: bunları da silmek istiyorsanız kendiniz silin.

**Uygulamadan:** Ayarlar → **Tehlike bölgesi** (koyu kırmızı, açana kadar katlanmış durumda). Bir düğmeye 3 kez basın, ardından uygulama
bir kez daha sorar ve tam olarak neyin gideceğini ve neyin kalacağını gösterir; Evet demeniz durumunda hiçbir şey gerçekleşmez.

- **Uygulamayı sıfırla**, `Settings` klasörünü boşaltır ve yeniden açar.
- **Kaldır**, `Settings` ve `bin` klasörlerini, kısayollarını ve Windows ile başlatma özelliğini (Linux: oturum açma sırasında) kaldırır, ardından
  .exe dosyasının nerede olduğunu söyler (yalnızca uygulama klasörünün içindeyse silinir; aksi halde kendiniz silin).
  **Kaydettiğiniz dosyalar**, **Kaydettiğim dosyaları da sil (N dosya, X MB)** kutusunu işaretlememeniz durumunda kalır (başlangıçta işaretli değildir). Kendi
  seçtiğiniz bir klasör her zaman kalır; `Backups` içinde kopyalar varsa o da kalır (açılır pencere bunu *Bunlar kalır* altında listeler). Uygulama klasörü yalnızca içinde hiçbir şey kalmadıysa gider.

**Manuel olarak:**

**Windows:** Kapatın (görev çubuğundan da) ve `aGoldenTimer.exe` dosyasını nereye koyduysanız oradan silin, ardından `C:\Users\<you>\aGolden\aGoldenTimer`
( `Files` klasörü kaydettiğiniz dosyaları ve `Backups` Yedekleme'nin kopyalarını içerir: istiyorsanız saklayın). *Windows ile başlat* seçeneğini açtıysanız, önce kapatın. Önceki sürümün `%APPDATA%\aGoldenTimer.exe` klasörü de hâlâ oradaysa silinebilir.

**Linux:** Kapatın (görev çubuğundan da) ve `aGoldenTimer.AppImage` dosyasını silin, ardından `~/aGolden/aGoldenTimer` (ve hâlâ oradaysa önceki sürümün `~/.local/share/aGoldenTimer` klasörünü). *Oturum açtığımda başlat* seçeneğini açtıysanız,
önce kapatın (veya `~/.config/autostart` içindeki dosyasını silin).

**Android:** Ayarlar → Tehlike bölgesi → **Kaldır** (aynı kutuyla: işaretlendiğinde,
`Documents/aGoldenApps/aGoldenTimer` içindeki kaydettiğiniz dosyalar, ardından Android'in kendi kaldırma işlemini iptal etseniz bile hemen silinir) veya herhangi bir
uygulama gibi kaldırın (simgesine uzun basın → Kaldır): ayarları ve anahtarları birlikte gider;
`Documents/aGoldenApps/aGoldenTimer` içinde kaydettiğiniz dosyalar kalır.

## Notlar

- Windows 10 / 11 (64-bit), Linux (64-bit) ve Android 7 veya üzeri.
- Alarmlar, Android'de uygulama kapalıyken çalar; Windows ve Linux'ta uygulamanın çalışıyor olması gerekir (görev çubuğunda olması yeterlidir).
- Yedekleme, Günlükler, **Uygulamanın konumu**, küçük pencere, görev çubuğu zamanlayıcısı ve klavye kısayolları yalnızca Windows ve Linux'ta mevcuttur.
- Bir hobi projesi, olduğu gibi sunulmaktadır, garanti verilmemektedir.
- Bir hata mı buldunuz? [Bir sorun açın](../../issues/new/choose) (kişisel bilgileri içerisine dahil etmeyin). Bir güvenlik sorunu mu var? [SECURITY.md](.github/SECURITY.md) dosyasına bakın.

## Neler değişti

[CHANGELOG.md](CHANGELOG.md) dosyasına bakın. Her sürüm, bir önceki sürümden bu yana değiştirilen dosyaları, satır satır karşılaştırma bağlantısıyla birlikte listeler.

## Lisans

[MIT](LICENSE).

## Hakkında

Zamanlayıcılar, kronometre, alarm, rastgele zamanlayıcı, madeni para atma, zar ve seçim listeleri; Windows, Linux ve Android üzerinde. Her şey cihazınızda kalır. Hesap yok, takip yok.
