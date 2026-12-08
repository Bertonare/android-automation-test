package com.stockbit.qa.mobile.pages;

import org.openqa.selenium.By;

/**
 * Page Object for Checkout Step 3: Order Review & Place Order confirmation.
 */
public class PlaceOrderReviewPage extends BasePage {

    private final By reviewTitle = byId("checkoutTitleTV");
    private final By shippingFullName = byId("fullNameTV");
    private final By shippingAmount = byId("amountTV");
    private final By totalItemCount = byId("itemNumberTV");
    private final By totalAmount = byId("totalAmountTV");
    private final By placeOrderButton = byId("paymentBtn");

    public boolean isAtReviewScreen() {
        return isDisplayed(reviewTitle);
    }

    public String getShippingFullName() {
        scrollToId("fullNameTV");
        return getText(shippingFullName);
    }

    public double getShippingFee() {
        scrollToId("amountTV");
        return Double.parseDouble(getText(shippingAmount).replaceAll("[^0-9.]", ""));
    }

    public double getTotalAmount() {
        return Double.parseDouble(getText(totalAmount).replaceAll("[^0-9.]", ""));
    }

    public int getTotalItemCount() {
        String raw = getText(totalItemCount).replaceAll("[^0-9]", "");
        return raw.isEmpty() ? 0 : Integer.parseInt(raw);
    }

    public void tapPlaceOrder() {
        click(placeOrderButton);
    }
}
