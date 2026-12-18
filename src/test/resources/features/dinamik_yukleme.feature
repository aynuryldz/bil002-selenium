Feature: Dinamik yuklenen elemanlarin dogrulanmasi

  @SEL-07
  Scenario: Gizli elemanin yukleme sonrasi gorunur olmasi
    Given Dinamik yukleme ornek 1 sayfasindayim
    Then Sonuc elemani mevcut ancak gizli olmalidir
    When Yukleme islemini baslatirim
    Then "Hello World!" sonucunu gormeliyim

  @SEL-08
  Scenario: Baslangicta bulunmayan elemanin olusturulmasi
    Given Dinamik yukleme ornek 2 sayfasindayim
    Then Sonuc elemani henuz mevcut olmamalidir
    When Yukleme islemini baslatirim
    Then "Hello World!" sonucunu gormeliyim