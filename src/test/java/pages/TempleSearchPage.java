package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TempleSearchPage {

    WebDriver driver;
    WebDriverWait wait;

    By searchInput = By.xpath("//input[contains(@placeholder,'Search temples')]");
    By searchBtn = By.xpath("//button[contains(text(),'Search')]");

    // Results
    By tableRows = By.xpath("//table//tbody/tr");
    By noDataText = By.xpath("//*[contains(text(),'No data')]");

    public TempleSearchPage(WebDriver driver) {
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
        try {
            // Wait for either rows OR no-data message
            wait.until(driver ->
                    driver.findElements(tableRows).size() > 0 ||
                    driver.findElements(noDataText).size() > 0
            );

            return driver.findElements(tableRows).size() > 0;

        } catch (Exception e) {
            return false;
        }
    }

    public boolean isNoResultDisplayed() {
        return !driver.findElements(noDataText).isEmpty();
    }

	public boolean isNoResultDisplayed1() {
		// TODO Auto-generated method stub
		return false;
	}
}



