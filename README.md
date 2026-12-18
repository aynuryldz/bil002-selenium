
# BIL002 - Selenium ve Cucumber Web Otomasyonu

## Öğrenci Bilgileri

- Öğrenci: Aynur Yıldız
- Öğrenci No: 24010903084
- Ders: Yazılım Doğrulama ve Sınama
- Proje: Kısım 2

## Test Edilen Uygulama

**The Internet:** https://the-internet.herokuapp.com/

Web otomasyonu için tasarlanmış, herkese açık bir deneme
uygulaması olması ve farklı web işlevleri sunması nedeniyle
tercih edilmiştir. Yalnızca demo kullanıcı bilgileri kullanılmıştır.

## Kullanılan Teknolojiler

- Java 17
- Maven
- Selenium WebDriver 4.27.0
- Cucumber-JVM 7.20.1
- JUnit 5
- Google Chrome
- Page Object Model

## Test Senaryoları

| Test ID | Açıklama | Tür |
|---|---|---|
| SEL-01 | Başarılı kullanıcı girişi | Pozitif |
| SEL-02 | Geçersiz giriş bilgilerinin reddedilmesi | Negatif / Scenario Outline |
| SEL-03 | Oturum kapatma ve yetkisiz erişimin engellenmesi | Pozitif / Negatif |
| SEL-04 | Açılır listenin başlangıç durumu ve seçim kuralları | Pozitif |
| SEL-05 | Birinci seçeneğin seçilmesi | Pozitif |
| SEL-06 | Mevcut seçimin değiştirilmesi | Pozitif |
| SEL-07 | Gizli elemanın yükleme sonrasında görünür olması | Pozitif |
| SEL-08 | Başlangıçta bulunmayan elemanın oluşturulması | Pozitif |

Üç feature dosyasında sekiz senaryo tanımlanmıştır.
Scenario Outline üç veri satırı içerdiğinden toplam
10 test vakası çalıştırılmaktadır.

## Page Object Model

| Sınıf | Sorumluluk |
|---|---|
| LoginPage | Giriş işlemleri ve hata mesajları |
| SecurePage | Güvenli alan ve oturum kapatma |
| DropdownPage | Açılır liste ve seçenek kontrolleri |
| DynamicLoadingPage | Dinamik elemanların doğrulanması |

Locator tanımları Page Object sınıflarında tutulmuştur.
Step Definitions sınıfında doğrudan locator kullanılmamıştır.

## Bekleme Stratejisi

Web elemanlarının görünürlük ve tıklanabilirlik kontrollerinde
WebDriverWait ve ExpectedConditions kullanılmıştır.
Thread.sleep kullanılmamıştır.

## Kurulum ve Çalıştırma

Java 17, Maven ve Google Chrome gereklidir.

```bash
git clone https://github.com/aynuryldz/bil002-selenium.git
cd bil002-selenium
```

Normal çalışma:

```bash
mvn test
```

Headless çalışma:

```bash
mvn "-Dheadless=true" test
```

## Test Sonuçları

| Ölçüt | Sonuç |
|---|---:|
| Feature dosyası | 3 |
| Senaryo tanımı | 8 |
| Toplam test vakası | 10 |
| Başarılı | 10 |
| Başarısız | 0 |
| Hata | 0 |
| Başarı oranı | %100 |

Cucumber HTML raporu `target/cucumber.html` altında üretilmektedir.

[Güncel Cucumber raporu](docs/cucumber.html)

Başarısız senaryolarda otomatik ekran görüntüsü alınarak
`target/screenshots/` altında saklanmakta ve Cucumber
raporuna eklenmektedir.

## Karşılaşılan Sorunlar

SEL-08 senaryosunda bir çalıştırmada ERR_TIMED_OUT hatası
görülmüştür. Otomatik ekran görüntüsü ile erişim zaman aşımı
teşhis edilmiştir. İlgili test, kod ve beklenen davranış
değiştirilmeden yeniden çalıştırılmıştır. Ardından tüm
testler başarıyla tamamlanmıştır.

## Kısım 1 - BankAccount API Testleri

https://github.com/aynuryldz/bil002-bankaccount
