package com.stv.design.designpages;
import com.stv.framework.core.utils.Waiters;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.time.Duration;

public class AdminLoginPage extends Page {
    private final By USERNAME_INPUT = By.id("username");
    private final By PASSWORD_INPUT = By.id("password");
    private final By LOGIN_BUTTON = By.id("doLogin");

    public boolean isLoginFormDisplayed() {
        WebElement usernameField = getDriver().findElement(USERNAME_INPUT);
        Waiters.waitForElementVisible(getDriver(), Duration.ofSeconds(10), usernameField);
        return usernameField.isDisplayed() && getDriver().findElement(LOGIN_BUTTON).isDisplayed();
    }

    public AdminRoomsPage loginAsAdmin(String username, String password) {
        WebElement usernameField = getDriver().findElement(USERNAME_INPUT);
        Waiters.waitForElementVisible(getDriver(), Duration.ofSeconds(10), usernameField);
        usernameField.clear();
        usernameField.sendKeys(username);

        WebElement passwordField = getDriver().findElement(PASSWORD_INPUT);
        passwordField.clear();
        passwordField.sendKeys(password);

        getDriver().findElement(LOGIN_BUTTON).click();
        return new AdminRoomsPage();
    }
}
