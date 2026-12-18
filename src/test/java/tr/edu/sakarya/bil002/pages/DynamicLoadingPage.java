package tr.edu.sakarya.bil002.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DynamicLoadingPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By startButton = By.cssSelector("#start button");
    private final By result = By.cssSelector("#finish h4");

    public DynamicLoadingPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void open(int example) {
        driver.get(
                "https://the-internet.herokuapp.com/dynamic_loading/" + example
        );

        wait.until(ExpectedConditions.elementToBeClickable(startButton));
    }

    public boolean isResultPresent() {
        return !driver.findElements(result).isEmpty();
    }

    public boolean isResultVisible() {
        return driver.findElements(result)
                .stream()
                .anyMatch(WebElement::isDisplayed);
    }

    public void startLoading() {
        wait.until(
                ExpectedConditions.elementToBeClickable(startButton)
        ).click();
    }

    public String getResult() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(result)
        ).getText();
    }
}