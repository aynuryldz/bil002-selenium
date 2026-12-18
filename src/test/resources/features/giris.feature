Feature: Kullanici girisi ve oturum yonetimi

  @SEL-01
  Scenario: Gecerli bilgilerle basarili giris
    Given Giris sayfasindayim
    When "tomsmith" ve "SuperSecretPassword!" bilgileriyle giris yaparim
    Then Guvenli alan sayfasini gormeliyim

  @SEL-02
  Scenario Outline: Gecersiz giris bilgilerinin reddedilmesi
    Given Giris sayfasindayim
    When "<kullanici>" ve "<parola>" bilgileriyle giris yaparim
    Then "<mesaj>" hata mesajini gormeliyim

    Examples:
      | kullanici | parola               | mesaj                     |
      | yanlis    | SuperSecretPassword! | Your username is invalid! |
      | tomsmith  | yanlis               | Your password is invalid! |
      |           | SuperSecretPassword! | Your username is invalid! |

    @SEL-03
  Scenario: Oturum kapatildiktan sonra guvenli alana erisimin engellenmesi
    Given Giris sayfasindayim
    When "tomsmith" ve "SuperSecretPassword!" bilgileriyle giris yaparim
    And Oturumu kapatirim
    Then Giris sayfasina donmeliyim
    When Guvenli alana tekrar erismeye calisirim
    Then Guvenli alana erisim engellenmelidir