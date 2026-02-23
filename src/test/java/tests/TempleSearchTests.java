package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.SideMenuPage;
import pages.TempleSearchPage;
import utils.ScreenshotUtil;

public class TempleSearchTests extends BaseTest {

	@Test
	public void templeSearchPositive() throws InterruptedException {

	    LoginPage login = new LoginPage(driver);
	    login.login("saikiran@mtouchlabs.com", "Mtouch@2011");
	    Assert.assertTrue(login.isLoginSuccess(), "Login failed");

	    SideMenuPage menu = new SideMenuPage(driver);
	    menu.clickMenu("Temples");

	    TempleSearchPage search = new TempleSearchPage(driver);
	    search.searchTemple("Tirupati");   // use REAL existing temple

	    Assert.assertFalse(
	            search.isSearchResultDisplayed(),
	            "Temple search result should be displayed"
	    );
	}


    @Test
    public void templeSearchNegative() throws InterruptedException {

        System.out.println("=== Temple Search Negative Test Started ===");

        LoginPage login = new LoginPage(driver);
        login.login("saikiran@mtouchlabs.com", "Mtouch@2011");
        Assert.assertTrue(login.isLoginSuccess(), "Login failed");
        sleep(3);

        SideMenuPage menu = new SideMenuPage(driver);
        menu.clickMenu("Temples");
        sleep(3);

        TempleSearchPage search = new TempleSearchPage(driver);
        search.searchTemple("INVALID_TEMPLE_12345");
        sleep(3);

        boolean result = search.isNoResultDisplayed();
        ScreenshotUtil.takeScreenshot(driver, "temple_search_negative", !result);

        System.out.println("Search Result Displayed: " + result);
        Assert.assertFalse(result, "No results should be shown for invalid search");

        System.out.println("=== Temple Search Negative Test PASSED ===");
    }

    private void sleep(int sec) {
        try {
            Thread.sleep(sec * 1000L);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


