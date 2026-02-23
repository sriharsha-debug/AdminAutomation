package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AddTemplePage {

    WebDriver driver;
    WebDriverWait wait;

    By templeNameInput =
            By.xpath("//label[text()='Temple Name']/following::input[1]");

    By submitBtn =
            By.xpath("//button[contains(text(),'Add Temple')]");

    By validationError =
            By.xpath("//*[contains(text(),'required')]");

    public AddTemplePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void enterTempleName(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(templeNameInput))
                .sendKeys(name);
    }

    public void submitForm() {
        driver.findElement(submitBtn).click();
    }

    public boolean isValidationErrorDisplayed() {
        return !driver.findElements(validationError).isEmpty();
    }
}

