package tr.edu.sakarya.bil002.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DropdownPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By dropdown = By.id("dropdown");

    public DropdownPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get("https://the-internet.herokuapp.com/dropdown");
        wait.until(ExpectedConditions.visibilityOfElementLocated(dropdown));
    }

    public void selectOption(String option) {
        Select select = new Select(
                wait.until(ExpectedConditions.elementToBeClickable(dropdown))
        );

        select.selectByVisibleText(option);
    }

    public String getSelectedOption() {
        Select select = new Select(
                wait.until(ExpectedConditions.visibilityOfElementLocated(dropdown))
        );

        return select.getFirstSelectedOption().getText();
    }
}