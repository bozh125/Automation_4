package com.stv.design.designtests;

import com.stv.design.designpages.AdminLoginPage;
import com.stv.design.designpages.AdminRoomsPage;
import com.stv.design.designpages.MainPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import static com.stv.framework.core.lib.ImmotionPageURLs.START_URL;

public class MainTest extends BasicTest {

    @BeforeMethod
    public void openStartPage() {
        getDriver().get(START_URL);
    }

    @Test(description = "Assert the main page is loaded and navigation to Admin login page works")
    public void assertAdminLoginPageIsOpened() {
        MainPage mainPage = new MainPage();
        Assert.assertTrue(mainPage.isMainLogoDisplayed(), "Main logo is not displayed");

        AdminLoginPage adminLoginPage = mainPage.clickOnAdminNavigationLink();
        Assert.assertTrue(adminLoginPage.isLoginFormDisplayed(), "Admin login form is not displayed");
    }

    @Test(description = "01 Successful admin login with valid credentials")
    public void assertSuccessfulAdminLogin() {
        MainPage mainPage = new MainPage();
        AdminLoginPage adminLoginPage = mainPage.clickOnAdminNavigationLink();
        AdminRoomsPage adminRoomsPage = adminLoginPage.loginAsAdmin("admin", "password");

        Assert.assertTrue(adminRoomsPage.isAdminRoomsPageLoaded(), "Admin rooms page was not loaded after login");
    }
}