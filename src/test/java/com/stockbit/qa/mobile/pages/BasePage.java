package com.stockbit.qa.mobile.pages;

import com.stockbit.qa.mobile.config.ConfigReader;
import com.stockbit.qa.mobile.driver.DriverManager;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Base Page Object providing explicit wait, interaction, and Android UiScrollable helpers.
 */
public abstract class BasePage {

    protected static final String PKG = "com.saucelabs.mydemoapp.android:id/";

    protected AndroidDriver driver() {
        return DriverManager.getDriver();
    }

    protected WebDriverWait waitDriver() {
        return new WebDriverWait(driver(), Duration.ofSeconds(ConfigReader.getInt("explicit.wait.seconds")));
    }

    protected By byId(String resourceName) {
        return AppiumBy.id(PKG + resourceName);
    }

    protected WebElement waitForVisible(By locator) {
        return waitDriver().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitForClickable(By locator) {
        return waitDriver().until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void click(By locator) {
        waitForClickable(locator).click();
    }

    protected void type(By locator, String text) {
        WebElement element = waitForVisible(locator);
        element.click();
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(By locator) {
        return waitForVisible(locator).getText().trim();
    }

    protected List<WebElement> findAll(By locator) {
        return driver().findElements(locator);
    }

    protected boolean isDisplayed(By locator) {
        try {
            return waitDriver().until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
        } catch (TimeoutException | NoSuchElementException e) {
            return false;
        }
    }

    protected boolean isPresentImmediately(By locator) {
        List<WebElement> elements = driver().findElements(locator);
        return !elements.isEmpty() && elements.get(0).isDisplayed();
    }

    protected WebElement scrollToText(String visibleText) {
        String uiSelector = String.format(
                "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().textContains(\"%s\"))",
                visibleText
        );
        return driver().findElement(AppiumBy.androidUIAutomator(uiSelector));
    }

    protected WebElement scrollToDescription(String description) {
        By locator = AppiumBy.accessibilityId(description);
        if (isPresentImmediately(locator)) {
            return findAll(locator).get(0);
        }
        String uiSelector = String.format(
                "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().description(\"%s\"))",
                description
        );
        return driver().findElement(AppiumBy.androidUIAutomator(uiSelector));
    }

    protected WebElement scrollToId(String resourceName) {
        By locator = byId(resourceName);
        if (isPresentImmediately(locator)) {
            return findAll(locator).get(0);
        }
        String uiSelector = String.format(
                "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().resourceId(\"%s%s\"))",
                PKG, resourceName
        );
        return driver().findElement(AppiumBy.androidUIAutomator(uiSelector));
    }

    protected void hideKeyboardIfPresent() {
        try {
            driver().hideKeyboard();
        } catch (Exception ignored) {
            // Soft keyboard is not open on screen
        }
    }
}
