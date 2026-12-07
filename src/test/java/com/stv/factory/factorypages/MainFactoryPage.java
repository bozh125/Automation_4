package com.stv.factory.factorypages;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/* Created by tati on 11/21/2026*/
public class MainFactoryPage extends FactoryPage{

    @FindBy(css = ".navbar-brand")
    private WebElement brandLogo;

    public boolean isMainLogoDisplayed() {
        return brandLogo.isDisplayed();
    }
}
