Feature: Acilir liste secim islemleri

  @SEL-04
  Scenario: Acilir listenin baslangic durumu ve secim kurallari
    Given Acilir liste sayfasindayim
    Then "Please select an option" secili olmalidir
    And Baslangic secenegi devre disi olmalidir
    And Yalnizca Option 1 ve Option 2 secilebilir olmalidir
    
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