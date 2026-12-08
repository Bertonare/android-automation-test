package com.stockbit.qa.mobile.pages;

import org.openqa.selenium.By;

/**
 * Page Object for Checkout Complete confirmation screen.
 */
public class CheckoutCompletePage extends BasePage {

    private final By completeTitle = byId("completeTV");
    private final By thankYouMessage = byId("thankYouTV");
    private final By continueShoppingButton = byId("shoopingBt");

    public boolean isCheckoutComplete() {
        return isDisplayed(completeTitle);
    }

    public String getCompleteTitle() {
        return getText(completeTitle);
    }

    public String getThankYouMessage() {
        return getText(thankYouMessage);
    }

    public void tapContinueShopping() {
        click(continueShoppingButton);
    }
}
