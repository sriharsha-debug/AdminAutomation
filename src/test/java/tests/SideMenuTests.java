package tests;

import base.BaseTest;
import pages.LoginPage;
import pages.SideMenuPage;
import utils.ScreenshotUtil;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SideMenuTests extends BaseTest {

    @Test
    public void sideMenuNavigation() throws InterruptedException {

        System.out.println("===== SIDE MENU TEST STARTED =====");

        // LOGIN FIRST
        LoginPage login = new LoginPage(driver);
        login.login("saikiran@mtouchlabs.com", "Mtouch@2011");

        Assert.assertTrue(login.isLoginSuccess(), "Login failed, cannot continue Side Menu test");

        SideMenuPage menu = new SideMenuPage(driver);

        try {
            menu.clickMenu("Dashboard");
            ScreenshotUtil.takeScreenshot(driver, "dashboard_page", true);
            System.out.println("Dashboard clicked");
            sleep(3);

            menu.clickMenu("Temples");
            ScreenshotUtil.takeScreenshot(driver, "temples_page", true);
            System.out.println("Temples clicked");
            sleep(3);

            menu.clickMenu("States");
            ScreenshotUtil.takeScreenshot(driver, "states_page", true);
            System.out.println("States clicked");
            sleep(3);

            menu.clickMenu("Banners");
            ScreenshotUtil.takeScreenshot(driver, "banners_page", true);
            System.out.println("Banners clicked");
            sleep(3);
            
            menu.clickMenu("Users");
            ScreenshotUtil.takeScreenshot(driver, "users_page", true);
            System.out.println("Users clicked");
            sleep(3);
            
            menu.clickMenu("Approve Requests");
            ScreenshotUtil.takeScreenshot(driver, "approve requests_page", true);
            System.out.println("Approve Requests clicked");
            sleep(3);
            
            menu.clickMenu("Ads");
            ScreenshotUtil.takeScreenshot(driver, "ads_page", true);
            System.out.println("Ads clicked");
            sleep(3);
            
            menu.clickMenu("Categories");
            ScreenshotUtil.takeScreenshot(driver, "categories_page", true);
            System.out.println("Categories clicked");
            sleep(3);
            
            menu.clickMenu("Videos");
            ScreenshotUtil.takeScreenshot(driver, "videos_page", true);
            System.out.println("Videos clicked");
            sleep(3);
            
            menu.clickMenu("Gods");
            ScreenshotUtil.takeScreenshot(driver, "gods_page", true);
            System.out.println("Gods clicked");
            sleep(3);
            
            menu.clickMenu("Config");
            ScreenshotUtil.takeScreenshot(driver, "config_page", true);
            System.out.println("Config clicked");
            sleep(3);
            
            menu.clickMenu("Reports");
            ScreenshotUtil.takeScreenshot(driver, "reports_page", true);
            System.out.println("Reports clicked");
            sleep(3);

            // MOVE BACK TO DASHBOARD AT END
            menu.clickMenu("Dashboard");
            ScreenshotUtil.takeScreenshot(driver, "dashboard_again", true);
            System.out.println("Returned to Dashboard");

            System.out.println("===== SIDE MENU TEST PASSED =====");

        } catch (Exception e) {

            ScreenshotUtil.takeScreenshot(driver, "side_menu_failed", false);
            System.out.println("❌ SIDE MENU TEST FAILED");
            e.printStackTrace();
            Assert.fail("Side menu navigation failed");
        }
    }

	private void sleep(int i) {
		// TODO Auto-generated method stub
		
	}
}

