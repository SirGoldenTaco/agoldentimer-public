<!-- source-sha256: 79ae1c043eba983b9857cd87f9ee4b29e338df66091367e6360342478c11bf40 -->
> Bu sayfa makine çevirisidir ve hatalar içerebilir. Esas alınan sayfa İngilizce olandır: [README.md](README.md).

# aGoldenTimer

Windows, Linux ve Android için zamanlayıcılar, alarmlar, rastgele zamanlayıcı, yazı tura ve zar atma. Her şey cihazınızda kalır.

Ücretsiz ve açık kaynaklıdır. İndirmeler, bu depodaki koddan GitHub tarafından oluşturulmuştur ve bunu kendiniz kontrol edebilirsiniz (bkz. [Kendiniz Kontrol Etme](#checking-it-yourself)).

## Languages

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 dil: English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 ve 繁體中文. English dışındaki tüm diller yerel bir yapay zeka modeliyle çevrildi ve ardından
kontrol edildi: birkaç satır İngilizce kalabilir veya biraz garip okunabilir. Düzeltmeler bekliyoruz (bir sorun açın).

Uygulama, cihazınızın diline sahipse o dilde açılır, aksi takdirde İngilizce olarak açılır. **Ayarlar → Dil** istediğiniz zaman değiştirmenizi sağlar: bir arama kutusu içeren, katlanabilir bir menü, her dil kendi adıyla yazılmıştır. Tüm metin uygulamanın kendisindedir (`app/src/main/assets/lang/`): hiçbir şey çevrimiçi olarak çevrilmez ve hiçbir şey indirilmez.

## Özel Teşekkürler

- **Leyley** ([@blankedblaze-a11y](https://github.com/blankedblaze-a11y)): insan beyni, testler ve fikirler
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): insan beyni, testler ve fikirler
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): insan beyni, testler ve fikirler
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): insan beyni, testler ve fikirler

## Önizleme

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-coin-dark.png"><img src="docs/screenshots/timer-coin-dark.png" width="420" alt="Coin, dice and random timer"></a><br><b>Para, zar ve rastgele zamanlayıcı</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-timers-light.png"><img src="docs/screenshots/timer-timers-light.png" width="420" alt="Timers and log"></a><br><b>Zamanlayıcılar ve günlük</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-settings-dark.png"><img src="docs/screenshots/timer-settings-dark.png" width="420" alt="Settings (every option)"></a><br><b>Ayarlar (her seçenek)</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-phone-amoled.png"><img src="docs/screenshots/timer-phone-amoled.png" width="220" alt="On Android (AMOLED)"></a><br><b>Android'de (AMOLED)</b></td></tr>
</table>

<sub>Ekran görüntüleri, bu kodla oluşturulan uygulamanın kendi arayüzüdür (adının yanındaki küçük *Web* / *Android* etiketi, çekildikleri önizleme modudur).</sub>

## İlk Başlatma

Uygulamayı ilk açtığınızda (ve bir güncellemeden sonra bir kez), kısa bir **Başlangıç Ayarı** her ayarı tek tek ekranlarda size sunar. Değiştirmediğiniz sürece hiçbir şey değişmez; **Başlangıç Ayarını Atla** her şeyi olduğu gibi bırakır ve Ayarlar → Başlangıç Ayarı → **Başlangıç Ayarını Tekrar Çalıştır** tekrar gösterir. **Çıkışta Onay İste** (Ayarlar, kapalı) X ve Çıkış'ın önce onay istemesini sağlar.

## Ne İşe Yarar

- **Madeni para atışı ve zar:** d3'ten d20'ye: yazı veya tura deyin, *En İyi 3*, yerleşik bir madeni para sesi veya kendi sesiniz, istatistikler ve son 10 atış ve yuvarlama.
- **Rastgele zamanlayıcı:** en kısa ve en uzun süre arasında bir yerde tetiklenir (hızlı aralıklar: 5–20 s, 30 s–3 dk, 1–10 dk, 10–30 dk). İsteğe bağlı: süreyi gizli tutun, otomatik olarak tekrarlayın, bir atış veya yuvarlamayı kazandığınızda başlatın.
- **Zamanlayıcılar:** aynı anda birden fazla, ön ayarlar (molalar, öğle yemeği, rastgele, özel), kategoriler ve notlar; kendi için *Ön ayar olarak kaydet*.
- **Alarmlar:** saat ve hafta gününe göre; uygulama kapalıyken bile çalar.
- **Zamanlayıcı günlüğü:** zamanladığınız her şey, güne göre gruplandırılmış, arama, kategoriler, bir arşiv, *CSV olarak kopyala* ve bir *kategoriye göre süre* grafiği.
- **Süre dolduğunda:** ekranı yanıp sönün, en üste çıkın, yalnızca titreşim, kendi alarm sesleriniz (sırayla veya rastgele), alarm sesi.
- **Zamanlayıcı çalışırken:** ekranı açık tutun, sistem tepsisi seçenekleri (Windows ve Linux); uygulamayı kapalıysa yeniden açın, yüzen bir baloncuk ve ana ekran widget'ı (yalnızca Android: bir PC'de bu anahtarlar görünmez).
- **Klavye:** **Boşluk** atış veya yuvarlama yapar, **Enter** zamanlayıcıyı başlatır / durdurur.
- **Güncellemeler:** *Güncellemeleri kontrol et* (Windows) veya aşağı çek (Android). Bir tane bulunduğunda: **Şimdi yükle** veya **Sonra**; hiçbir şey bir tıklama olmadan indirilmez. *Uygulama açıldığında güncellemeleri kontrol et* ve *Güncellemeleri otomatik olarak yükle* isteğe bağlıdır (kapalı): her ikisi de açık olduğunda, uygulama açıldığında bulunan bir güncelleme bir tuşa basmadan yüklenir. *Güncellemeleri kontrol ettiğimde hemen yükle* (Ayarlar → Güncellemeler, kapalı) başlattığınız bir kontrolün bulduğu bir sürümü yükler.
- **Windows ile başlat** (Linux: *Oturum açtığımda başlat*, isteğe bağlı, kapalı): oturum açtığınızda gizli olarak açılır.
- **Görünümünüz:** Açık, Koyu ve AMOLED temaları, metin boyutu.
- **Madeni para sesi:** EricsSoundschmiede tarafından [Freesound](https://freesound.org/people/EricsSoundschmiede/sounds/709261/) üzerinde "Coin Flip", CC0 (kamu malı); [SOUND-LICENSE.txt](SOUND-LICENSE.txt) adresine bakın. Uygulamanın içine yerleştirildi.

**Her şey kapalı başlar.** Ayarlardaki her anahtar, uygulamayı ilk açtığınızda kapalıdır ve uygulama bir şeye tıklayana kadar çevrimiçi olmaz. Tema, bir tane seçene kadar cihazınızın açık / koyu ayarını izler.

## İndirip Çalıştırın

### Windows 10 / 11 (64-bit)
1. En son sürümü [indirin](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) **`aGoldenTimer.exe`** dosyasını.
2. Çalıştırın. Kurulum gerektirmez.
3. Dosya kod imzalı değil (her yıl para ödemek gerekiyor), bu yüzden Windows *"Windows bilgisayarınızı korudu"* uyarısı verebilir*: **Diğer Bilgiler → Yine de Çalıştır**'a tıklayın. Dosyanın gerçekten bu koddan oluşturulduğundan emin olmak için [kendiniz kontrol edin](#checking-it-yourself).

### Linux (64-bit)
1. **`aGoldenTimer.AppImage`** dosyasını [en son sürümden](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) indirin.
2. Çalıştırma izni verin: sağ tıklayın → Özellikler → *Dosyanın program olarak çalışmasına izin ver*, veya `chmod +x aGoldenTimer.AppImage`.
3. Açın. Kurulum gerektirmez, yönetici hakları gerekmez. Açılmazsa, nedeni görmek için bir terminalden başlatın; bazı sistemlerin AppImage'ler için FUSE 2'ye ihtiyacı vardır (Ubuntu 24.04 veya daha yeni: `sudo apt install libfuse2t64`).

### Android 7 veya daha yenisi
1. **`aGoldenTimer.apk`** dosyasını [en son sürümden](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) telefonunuza indirin.
2. Açın ve Android sorunca tarayıcınızın uygulamaları yüklemesine izin verin.
3. Yükleyin. Güncellemeler yalnızca bu depodan gelir.

Veya her aGolden uygulamasını yükleyen ve güncelleyen [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) üzerinden yükleyin.

.exe ve AppImage, koyduğunuz herhangi bir klasörden çalışır ve istediğiniz zaman taşıyabilirsiniz: uygulamanın sakladığı şeyler kendi klasöründe (bkz. [Nereye saklar](#where-it-keeps-things)), asla yanında değil.

## Neleri Saklar

- **Windows:** Uygulamanın sakladığı her şey, kendi Windows hesabınızdaki tek bir klasörde bulunur: `C:\Users\<you>\aGolden\aGoldenTimer`:
  `Settings` (zamanlayıcılarınız, alarmlarınız, günlük ve ayarlar), `Files` (kaydettikleriniz) ve uygulamanın yardımcı bir programa ihtiyacı varsa `bin` (her başlatmada SHA-256 ile kontrol edilir; hiçbir şey geçici bir klasörden çalıştırılmaz). Sadece hesabınız bu klasöre erişebilir, böylece paylaşımlı bir bilgisayardaki her hesabın kendi klasörü olur.
- **Linux:** Aynı şekilde, `~/aGolden/aGoldenTimer` içinde.
- **Android:** Zamanlayıcılar ve ayarlar uygulama içinde kalır; kaydettğiniz dosyalar `Documents/aGoldenApps/aGoldenTimer` konumuna gider.
- **.exe (veya AppImage) herhangi bir klasörde bulunabilir** ve istediğiniz zaman taşıyabilirsiniz: hiçbir şey bulunduğu yere bağlı değildir. Kendiliğinden hareket etmez.

### Daha eski bir sürümden (1.3 veya daha eski) bilgisayardan geçiş

Önceki sürüm verilerinizi başka bir yerde saklıyordu. Bu sürüm ilk açıldığında, zamanlayıcılarınızı, günlüğünüzü ve
ayarlarınızı oradan kopyalar ve eski klasörü olduğu gibi bırakır:

- **Windows:** `%APPDATA%\aGoldenTimer.exe` (bunu Dosya Gezgini adres çubuğuna yazın).
- **Linux:** `~/.local/share/aGoldenTimer`.

Yeni sürüm zamanlayıcılarınızı ve günlüğünüzü gösterdiğinde, eski klasör artık kullanılmaz ve silinebilir. İndirme, eskisine göre daha büyüktür (uygulama artık diğer aGolden uygulamalarıyla aynı kabukta çalışıyor).

## Bilgisayarınızda Neleri Değiştiriyor

### Windows
| | |
|---|---|
| **Okur** | Yalnızca kendi verilerini ve alarmlar için seçtiğiniz ses dosyalarını. |
| **aGoldenHub'dan Notlar** | Uygulama çalışırken, kendi `Settings` klasöründe iki küçük not dosyası ( `quit.txt` ve `raise.txt`) için yaklaşık iki saniyede bir kontrol eder. `quit.txt`, [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) tarafından güncelleme, kaldırma veya uygulamayı kapatmadan önce veya uygulamanın ikinci bir kopyası tarafından **Zorla Kapat** seçeneğini seçtiğinizde (açık kopya daha sonra normal şekilde çıkar) bırakılır. `raise.txt` ise aGoldenHub'da uygulama zaten açıkken uygulamaya tıkladığınızda (öne gelir) bırakılır. Uygulama notu siler ve içinden hiçbir şey okumaz; ayrıca başlatıldığında kalan bir notu da siler. Hiçbir şey çevrimiçi gitmez. |
| **Yazar** | `C:\Users\<you>\aGolden\aGoldenTimer\Settings` (zamanlayıcılar, alarmlar, günlük, ayarlar) ve yanındaki `Files` (kaydettikleriniz). Seçtiğiniz bir güncelleme kurulurken: yeni `.exe` eskiyanın yanına yerleştirilir ve Windows'un kendi komut istemi tarafından yer değiştirilir (bkz. [Açılır Pencereler ve Komut Penceresi](#pop-ups-and-command-windows)). |
| **Windows'ta Değişiklikler** | Yalnızca *Windows ile Başlat*'ı açarsanız: kullanıcınızın başlangıç listesinde bir girdi (Görev Yöneticisi → Başlangıç Uygulamaları), kapattığınızda kaldırılır. |
| **Yönetici Hakları** | Asla istenmez. |

### Linux
| | |
|---|---|
| **Okur** | Yalnızca kendi verilerini ve alarmlar için seçtiğiniz ses dosyalarını. |
| **Yazar** | `~/aGolden/aGoldenTimer/Settings` (zamanlayıcılar, alarmlar, günlük, ayarlar) ve bunun yanındaki `Files`. Seçtiğiniz bir güncelleme yüklenirken: eski olanın yerine yeni `.AppImage` dosyası takılır. |
| **Sisteminizde yaptığı değişiklikler** | Yalnızca *Oturum açtığımda başla* seçeneğini açarsanız: `~/.config/autostart` içinde bir dosya, kapatıldığında kaldırılır. |
| **Yönetici hakları** | Asla istenmez. |

### Android
| | |
|---|---|
| **Okur** | Yalnızca kendi verilerini ve seçtiğiniz ses dosyalarını. |
| **Yazar** | Kendi özel depolama alanını; `Documents/aGoldenApps/aGoldenTimer` içinde kaydettiğiniz dosyaları. |
| **İzinler** | İnternet; ön plan hizmeti ve bildirimler (çalışan zamanlayıcılar ve alarmlar); kesin alarmlar; tam ekran alarm; diğer uygulamaların üzerinde görüntüleme (kayan baloncuk, *Üstte Açılır*); titreşim; başlatmada çalışma (alarmlarınızı yeniden başlatma sonrası geri getirir); kendi güncellemelerini yükleme (Android sorar). |
| **Root (isteğe bağlı)** | Yalnızca izin verirseniz: telefon yeniden başlatıldıktan sonra uygulamayı yeniden açar veya bir zamanlayıcı çalışırken uygulama kapatılırsa (`am start`). |

## İnternet Üzerinden Ne Gönderir

**Kendi başına:** hiçbir şey. Yalnızca *Güncellemeleri Kontrol Et* (Windows ve Linux) veya aşağı çekme (Android) tuşuna bastığınızda veya uygulamayı açtığınızda *Uygulama açıldığında güncellemeleri kontrol et* seçeneğini etkinleştirdiğinizde güncelleme kontrolü yapar. Bir güncelleme yalnızca **Şimdi Kur** tuşuna bastığınızda veya *Güncellemeleri otomatik olarak yükle* (açılışta yapılan kontrol için) veya *Güncellemeleri Kontrol Et tuşuna bastığımda hemen yükle* (başlattığınız bir kontrol için) seçeneğini etkinleştirdiğinizde indirilir.

Geri kalan her şey yalnızca özelliği kullandığınızda gerçekleşir:

- **Güncelleme kontrolleri:** `github.com`: bu deponun "en son sürüm" adresinin işaret ettiği yer (yani en son sürüm) ve **Şimdi Kur** tuşuna bastığınızda dosyanın düz indirme bağlantısı. GitHub, ikisini de saatlik sınıra dahil etmez; eğer hiç "çok fazla" derse, uygulama size tekrar denemeniz gereken zamanı bildirir.
- **Yazı Tipleri:** hiçbiri. Alfa Slab One, Barlow ve JetBrains Mono uygulamaya dahildir (SIL Open Font License, [FONTS-LICENSE.md](FONTS-LICENSE.md) bölümüne bakın).

- **aGoldenHub kartı ve çubuğu** (Ayarlar → aGoldenHub): kart, diğer herkese açık aGolden uygulamalarından birini ve [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) bağlantısını gösterir; **Uygulamanın alt kısmında aGoldenHub çubuğunu göster** (başlangıçta kapalı) bunları geçen bir çubuk ekler. Her ikisi de
  düz bağlantıdır: hiçbir şey yüklenmez veya gönderilmez, tıklayana kadar.

Bu, kod içindeki adreslerin tam listesidir. Hesap, reklam, analiz veya günlük sunucusu yoktur.

## Açılır Pencereler ve Komut Penceresi

Her soru ve mesaj, uygulamanın kendi görünümünde, kendi açılır penceresidir. Bir komut penceresi yalnızca iki durumda görünür ve uygulama içi bir açılır pencere önce bunun ne yapacağını belirtir: bir güncelleme kurulurken (**v…'ye Güncelle**, **Zorla Güncelle** veya **Güncellemeleri Kontrol Et'e bastığımda hemen kur**: Windows'un kendi komut istemi, uygulamanın kapanmasını bekler, yeni sürümü eski .exe dosyasının yerine koyar, uygulamayı yeniden açar ve kendisini kapatır) ve Tehlike Bölgesi'ndeki **Uygulamayı Sıfırla** / **Kaldır** seçeneklerinde (işlemi uygulama kapandıktan sonra tamamlar).

**Zorla Kapat** (zaten açık bir tane varken ikinci bir kopya açtığınızda sunulur): açık kopya yönetici olarak çalışıyorsa ve Windows kapatmasına izin vermiyorsa, bir açılır pencere bunu söyler ve önce sorar. Yalnızca **Evet**'e bastıktan sonra uygulama bir kez Windows PowerShell'i penceresiz başlatır, Windows'tan yönetici hakları ister (Windows kendi sorusunu gösterir) ve o kopyayı kapatır; başka hiçbir şey çalıştırılmaz. **Hayır** her şeyi olduğu gibi bırakır.

**Çıkış Yap…?** sorusu (**Çıkış Yapmadan Önce Sor** açık olduğunda gösterilir) bir **Tekrar Sorma** kutusuna sahiptir: bunu işaretleyip **Çıkış Yap**'a bastırmak **Çıkış Yapmadan Önce Sor**'u kapatır ve Ayarlar tekrar açar. Başka hiçbir açılır pencerede böyle bir kutu yoktur; Tehlike Bölgesi ve dosyaları taşıyan veya silen her şey her seferinde sorar.

## Kendi Kontrolünüz

- **Kod:** uygulamanın çalıştığı her şey bu depoda (`desktop/` Windows ve Linux için, `app/` Android için).
- **GitHub tarafından oluşturuldu:** her sürüm, bu koddan ([`.github/workflows/build.yml`](.github/workflows/build.yml)), GitHub'ın kendi makinelerinde GitHub Actions tarafından oluşturulur; hiçbir şey elle yüklenmez. Her sürüm, commit'i adlandırır ve tam derlemeye bağlantı verir.
- **İmzalı onaylar:** GitHub, her dosyayı oluşturan derlemenin kaydını imzalar. [GitHub CLI](https://cli.github.com) ile:

  ```
  gh attestation verify aGoldenTimer.exe -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.apk -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.AppImage -R SirGoldenTaco/agoldentimer-public
  ```

- **SHA-256 ve VirusTotal:** Her sürüm, her dosyanın SHA-256 değerini listeler ve VirusTotal taramasını (yaklaşık 70 antivirüs motoru) içeren bağlantıları içerir.
- **Günlük sunucusu yok:** Uygulama, günlük veya rapor göndermek için bir adrese sahip değildir.
- **Android imzalama anahtarı** yalnızca aGolden genel sürümlerine aittir; sertifikası hiçbir kişiyi (`CN=aGolden public edition`) belirtmez.
- **Kendiniz oluşturun:** Depoyu çatallayın ve *Uygulamaları oluştur* iş akışını çalıştırın veya bilgisayarınızda:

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

## Removing it

> ⚠️ **Uygulamayı Sıfırla** ve **Kaldır** geri alınamaz: zamanlayıcılarınızı, alarmlarınızı, günlüklerini ve ayarlarını silerler. **Kaydettiğiniz dosyalar kalır** aşağıda işaret kutusunu seçmediğiniz sürece.

**Uygulamadan:** Ayarlar → **Tehlike Bölgesi** (koyu kırmızı, açılana kadar katlanmış). Bir düğmeye 3 kez basın, ardından uygulama bir kez daha sorar ve nelerin gideceğini, nelerin kalacağını tam olarak gösterir; Evet demediğiniz sürece hiçbir şey olmaz.

- **Uygulamayı Sıfırla**, `Settings` klasörünü boşaltır ve yeniden açar.
- **Kaldır**, `Settings` ve `bin` klasörlerini, kısayollarını ve Windows ile birlikte başlatmayı (Linux: oturum açmada) kaldırır, ardından size
  .exe dosyasının nerede olduğunu söyler (o da yalnızca uygulamanın klasörü içindeyse silinir; aksi takdirde kendiniz silin).
  **Kaydettiğiniz dosyalar kalır**, **Ayrıca Kaydedilmiş Dosyalarımı Sil (N dosya, X MB)** (başlangıçta işaretli değil) seçeneğini işaretlemediğiniz sürece. Kendi seçtiğiniz bir klasör her zaman kalır. Uygulamanın klasörü yalnızca içinde hiçbir şey kalmadığında gider.

**Elle:**

**Windows:** Kapatın (tepsiden de) ve nereye koyduysanız `aGoldenTimer.exe` dosyasını silin, ardından `C:\Users\<you>\aGolden\aGoldenTimer`
(içindeki `Files` klasörü kaydettiklerinizi tutar: isterseniz saklayın). *Windows ile Başlatmayı* etkinleştirdiyseniz, önce kapatın. Önceki sürümün `%APPDATA%\aGoldenTimer.exe` klasörü de hala varsa kaldırılabilir.

**Linux:** Kapatın (tepsiden de) ve `aGoldenTimer.AppImage` dosyasını silin, ardından `~/aGolden/aGoldenTimer` (ve önceki sürümün `~/.local/share/aGoldenTimer`, hala varsa). *Oturum açtığımda başlatmayı* etkinleştirdiyseniz,
önce kapatın (veya `~/.config/autostart` içindeki dosyasını silin).

**Android:** Ayarlar → Tehlike Bölgesi → **Kaldır** (aynı kutuyla: işaretlendiğinde, `Documents/aGoldenApps/aGoldenTimer` içindeki kaydedilmiş dosyalarınız hemen silinir, hatta Android'in kendi kaldırma işlemini iptal etseniz bile), veya herhangi bir uygulamayı kaldırdığınız gibi kaldırın (simgeye uzun basın → Kaldır): ayarlarınız ve anahtarlarınız onunla birlikte gider; `Documents/aGoldenApps/aGoldenTimer` içinde kaydettiğiniz dosyalar kalır.

## Notlar

- Windows 10 / 11 (64-bit), Linux (64-bit) ve Android 7 veya daha yeni.
- Alarmlar Android'de uygulama kapalıyken çalar; Windows ve Linux'ta uygulamanın çalışır durumda olması gerekir (tepside yeterlidir).
- Bir hobi projesi, herhangi bir garanti olmaksızın, olduğu gibi sağlanmıştır.
- Bir hata buldunuz mu? [Yeni bir sorun açın](../../issues/new/choose) (kişisel bilgilerinizi dışarıda tutun). Bir güvenlik sorunu mu? [SECURITY.md](.github/SECURITY.md) dosyasına bakın.

## Ne değişti

See [CHANGELOG.md](CHANGELOG.md). Her sürüm, önceki sürüme göre değişen dosyaları ve satır satır karşılaştırma bağlantısını da içerir.

## Licence

[MIT](LICENSE).

## About

Windows, Linux ve Android'de zamanlayıcılar, alarmlar, rastgele zamanlayıcı, yazı tura ve zar atma. Her şey cihazınızda kalır. Hesap yok, takip yok. ⏰✨
