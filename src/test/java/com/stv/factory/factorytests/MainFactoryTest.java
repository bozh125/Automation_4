package com.stv.factory.factorytests;


import com.stv.design.designpages.MainPage;
import com.stv.factory.factorypages.MainFactoryPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/* Created by tati on 11/21/2026*/
public class MainFactoryTest extends BasicFactoryTest{
    MainFactoryPage mainFactoryPage = new MainFactoryPage();

    @Test(description = "Validate the main page is loaded and the main logo is visible")
    public void assertMainLogoIsDisplayed() throws InterruptedException {
        Assert.assertEquals(mainFactoryPage.isMainLogoDisplayed(), true, "The main page isn't loaded properly");
    }
}
