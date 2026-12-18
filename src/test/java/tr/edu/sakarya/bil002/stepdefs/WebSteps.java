package tr.edu.sakarya.bil002.stepdefs;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriverException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import tr.edu.sakarya.bil002.pages.LoginPage;
import tr.edu.sakarya.bil002.pages.SecurePage;
import tr.edu.sakarya.bil002.pages.DropdownPage;
import tr.edu.sakarya.bil002.pages.DynamicLoadingPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class WebSteps {

    private WebDriver driver;
    private LoginPage loginPage;
    private SecurePage securePage;
    private DropdownPage dropdownPage;
    private DynamicLoadingPage dynamicLoadingPage;

    @Before
    public void setUp() {
        ChromeOptions options = new ChromeOptions();

        if (Boolean.getBoolean("headless")) {
            options.addArguments("--headless=new");
        }

        options.addArguments("--window-size=1280,900");

        driver = new ChromeDriver(options);

        loginPage = new LoginPage(driver);
        securePage = new SecurePage(driver);
        dropdownPage = new DropdownPage(driver);
        dynamicLoadingPage = new DynamicLoadingPage(driver);
    }

    @After
    public void tearDown(Scenario scenario) {
        if (driver == null) {
            return;
        }

        try {
            if (scenario.isFailed()) {
                byte[] screenshot = ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.BYTES);

                scenario.attach(screenshot, "image/png", "Hata ekran goruntusu");

                Path directory = Path.of("target", "screenshots");
                Files.createDirectories(directory);

                Path file = Files.createTempFile(directory, "failed-", ".png");
                Files.write(file, screenshot);
            }
        } catch (IOException | WebDriverException e) {
            System.err.println("Ekran goruntusu alinamadi: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }

    // Giris ve oturum yonetimi

    @Given("Giris sayfasindayim")
    public void girisSayfasindayim() {
        loginPage.open();
    }

    @When("{string} ve {string} bilgileriyle giris yaparim")
    public void girisYaparim(String kullanici, String parola) {
        loginPage.login(kullanici, parola);
    }

    @Then("Guvenli alan sayfasini gormeliyim")
    public void guvenliAlaniDogrula() {
        assertEquals("Secure Area", securePage.getHeading());
    }

    @Then("{string} hata mesajini gormeliyim")
    public void hataMesajiniDogrula(String mesaj) {
        assertTrue(
                loginPage.getMessage().contains(mesaj),
                "Beklenen hata mesaji gorulmedi"
        );

        assertTrue(loginPage.isLoginPage());
    }

    @When("Oturumu kapatirim")
    public void oturumuKapatirim() {
        securePage.logout();
    }

    @Then("Giris sayfasina donmeliyim")
    public void girisSayfasiniDogrula() {
        assertTrue(loginPage.isLoginPage());

        assertTrue(
                loginPage.getMessage().contains(
                        "You logged out of the secure area!"
                )
        );
    }

    @When("Guvenli alana tekrar erismeye calisirim")
    public void guvenliAlanaTekrarErisirim() {
        securePage.open();
    }

    @Then("Guvenli alana erisim engellenmelidir")
    public void yetkisizErisimiDogrula() {
        assertTrue(loginPage.isLoginPage());
    }

    // Acilir liste islemleri

    @Given("Acilir liste sayfasindayim")
    public void acilirListeSayfasindayim() {
        dropdownPage.open();
    }

    @When("{string} secenegini secerim")
    public void secenekSecerim(String secenek) {
        dropdownPage.selectOption(secenek);
    }

    @Then("{string} secili olmalidir")
    public void secimiDogrula(String beklenen) {
        assertEquals(beklenen, dropdownPage.getSelectedOption());
    }

    @Then("Baslangic secenegi devre disi olmalidir")
    public void baslangicSeceneginiDogrula() {
        assertTrue(dropdownPage.isPlaceholderDisabled());
    }

    @Then("Yalnizca Option 1 ve Option 2 secilebilir olmalidir")
    public void secilebilirSecenekleriDogrula() {
        assertEquals(
                List.of("Option 1", "Option 2"),
                dropdownPage.getEnabledOptions()
        );
    }

    // Dinamik yukleme islemleri

    @Given("Dinamik yukleme ornek {int} sayfasindayim")
    public void dinamikYuklemeSayfasindayim(int ornek) {
        dynamicLoadingPage.open(ornek);
    }

    @Then("Sonuc elemani mevcut ancak gizli olmalidir")
    public void gizliElemaniDogrula() {
        assertTrue(dynamicLoadingPage.isResultPresent());
        assertFalse(dynamicLoadingPage.isResultVisible());
    }

    @Then("Sonuc elemani henuz mevcut olmamalidir")
    public void elemanYoklugunuDogrula() {
        assertFalse(dynamicLoadingPage.isResultPresent());
    }

    @When("Yukleme islemini baslatirim")
    public void yuklemeyiBaslatirim() {
        dynamicLoadingPage.startLoading();
    }

    @Then("{string} sonucunu gormeliyim")
    public void dinamikSonucuDogrula(String beklenen) {
        assertEquals(beklenen, dynamicLoadingPage.getResult());
    }
}