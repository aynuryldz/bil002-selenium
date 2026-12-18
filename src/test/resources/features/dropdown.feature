Feature: Acilir liste secim islemleri

  @SEL-04
  Scenario: Acilir listenin baslangic durumu
    Given Acilir liste sayfasindayim
    Then "Please select an option" secili olmalidir

  @SEL-05
  Scenario: Birinci secenegin secilmesi
    Given Acilir liste sayfasindayim
    When "Option 1" secenegini secerim
    Then "Option 1" secili olmalidir

  @SEL-06
  Scenario: Mevcut secimin degistirilmesi
    Given Acilir liste sayfasindayim
    When "Option 1" secenegini secerim
    And "Option 2" secenegini secerim
    Then "Option 2" secili olmalidir