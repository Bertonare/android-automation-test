package com.stockbit.qa.mobile.pages;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

/**
 * Shared top header and navigation drawer component present across fragments in MainActivity.
 */
public class HeaderComponent extends BasePage {

    private final By menuButton = byId("menuIV");
    private final By sortButton = byId("sortIV");
    private final By cartButton = byId("cartRL");
    private final By cartBadgeCount = byId("cartTV");
    private final By logoutConfirmButton = By.id("android:id/button1");

    public void openDrawerMenu() {
        click(menuButton);
    }

    public void tapMenuOption(String optionText) {
        openDrawerMenu();
        By optionLocator = AppiumBy.androidUIAutomator(
                String.format("new UiSelector().resourceId(\"%sitemTV\").text(\"%s\")", PKG, optionText)
        );
        click(optionLocator);
    }

    public void confirmLogoutIfPrompted() {
        if (isDisplayed(logoutConfirmButton)) {
            click(logoutConfirmButton);
        }
    }

    public void openSortDialog() {
        click(sortButton);
    }

    public void openCart() {
        click(cartButton);
    }

    public int getCartBadgeCount() {
        if (!isPresentImmediately(cartBadgeCount)) {
            return 0;
        }
        String raw = getText(cartBadgeCount);
        return raw.isEmpty() ? 0 : Integer.parseInt(raw);
    }
}
