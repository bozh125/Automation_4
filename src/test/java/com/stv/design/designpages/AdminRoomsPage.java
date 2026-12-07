package com.stv.design.designpages;
import com.stv.framework.core.utils.Waiters;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.time.Duration;

public class AdminRoomsPage extends Page {
    private final By LOGOUT_BUTTON = By.xpath("//button[text()='Logout'] | //a[text()='Logout']");
    private final By ROOM_NAME_INPUT = By.id("roomName");

    public boolean isAdminRoomsPageLoaded() {
        WebElement roomInput = getDriver().findElement(ROOM_NAME_INPUT);
        Waiters.waitForElementVisible(getDriver(), Duration.ofSeconds(10), roomInput);
        WebElement logoutBtn = getDriver().findElement(LOGOUT_BUTTON);
        return roomInput.isDisplayed() && logoutBtn.isDisplayed();
    }
}
