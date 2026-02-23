package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    By email = By.xpath("//input[@type='email']");
    By password = By.xpath("//input[@type='password']");
    By loginBtn = By.xpath("//button[@type='submit']");
    By sideMenu = By.xpath("//nav");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String user, String pass) throws InterruptedException {

        Thread.sleep(2000);

        // iframe safety
        if (driver.findElements(By.tagName("iframe")).size() > 0) {
            driver.switchTo().frame(0);
        }

        driver.findElement(email).sendKeys(user);
        Thread.sleep(1000);

        driver.findElement(password).sendKeys(pass);
        Thread.sleep(1000);

        driver.findElement(loginBtn).click();
        Thread.sleep(5000);

        driver.switchTo().defaultContent();
    }

    public boolean isLoginSuccess() {
        return driver.findElements(sideMenu).size() > 0;
    }
}

