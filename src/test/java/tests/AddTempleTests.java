package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.*;

public class AddTempleTests extends BaseTest {

    @Test
    public void addTempleNegative() throws InterruptedException {

        LoginPage login = new LoginPage(driver);
        login.login("saikiran@mtouchlabs.com", "Mtouch@2011");

        SideMenuPage menu = new SideMenuPage(driver);
        menu.clickMenu("Temples");

        TempleListPage list = new TempleListPage(driver);
        list.searchTemple("Test");
        list.clickAddTemple();   // 🔥 THIS WAS MISSING EARLIER

        AddTemplePage addTemple = new AddTemplePage(driver);
        addTemple.submitForm();

        Assert.assertTrue(
                addTemple.isValidationErrorDisplayed(),
                "Validation error should be shown"
        );
    }
}



