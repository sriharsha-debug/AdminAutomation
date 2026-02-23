package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SideMenuPage {

    WebDriver driver;

    public SideMenuPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openSideMenu() {
        driver.findElement(By.xpath("//button[@aria-label='menu']")).click();
    }

    public void clickMenu(String menuName) {
        driver.findElement(By.xpath("//span[text()='" + menuName + "']")).click();
    }
}
