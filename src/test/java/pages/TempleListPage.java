package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TempleListPage {

    WebDriver driver;
    WebDriverWait wait;

    // Search field
    By searchInput = By.xpath("//input[contains(@placeholder,'Search temples')]");

    By searchBtn = By.xpath("//button[contains(text(),'Search')]");

    // Add Temple button
    By addTempleBtn = By.xpath("//button[contains(text(),'Add Temple')]");

    // Search result (table or card)
    By searchResult = By.xpath("//table | //div[contains(@class,'table')]");

    public TempleListPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void searchTemple(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput))
                .clear();
        driver.findElement(searchInput).sendKeys(name);
        driver.findElement(searchBtn).click();
    }

    public boolean isSearchResultDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(searchResult))
                .isDisplayed();
    }

    public void clickAddTemple() {
        wait.until(ExpectedConditions.elementToBeClickable(addTempleBtn)).click();
    }
}

