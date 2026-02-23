package tests;

import base.BaseTest;
import pages.LoginPage;
import utils.ScreenshotUtil;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    @Test
    public void loginPositive() throws InterruptedException {
        LoginPage login = new LoginPage(driver);
        login.login("saikiran@mtouchlabs.com", "Mtouch@2011");

        boolean result = login.isLoginSuccess();
        ScreenshotUtil.takeScreenshot(driver, "login_positive", result);
        Assert.assertTrue(result);
    }

    @Test
    public void loginNegative() throws InterruptedException {
        LoginPage login = new LoginPage(driver);
        login.login("wrong@mail.com", "wrong123");

        boolean result = login.isLoginSuccess();
        ScreenshotUtil.takeScreenshot(driver, "login_negative", !result);
        Assert.assertFalse(result);
    }
}

