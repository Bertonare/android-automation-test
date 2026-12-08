package com.stockbit.qa.mobile.pages;

import org.openqa.selenium.By;

/**
 * Page Object for Checkout Step 2: Payment Method form.
 */
public class CheckoutPaymentPage extends BasePage {

    private final By title = byId("enterPaymentTitleTV");
    private final By cardHolderNameInput = byId("nameET");
    private final By cardNumberInput = byId("cardNumberET");
    private final By expirationDateInput = byId("expirationDateET");
    private final By securityCodeInput = byId("securityCodeET");
    private final By reviewOrderButton = byId("paymentBtn");

    private final By nameError = byId("nameErrorTV");
    private final By cardNumberError = byId("cardNumberErrorTV");
    private final By expirationError = byId("expirationDateErrorTV");
    private final By securityCodeError = byId("securityCodeErrorTV");

    public boolean isAtPaymentScreen() {
        return isDisplayed(title);
    }

    public void fillPaymentDetails(String cardHolder, String cardNumber, String expiration, String securityCode) {
        type(cardHolderNameInput, cardHolder);
        type(cardNumberInput, cardNumber);
        scrollToId("expirationDateET");
        type(expirationDateInput, expiration);
        type(securityCodeInput, securityCode);
        hideKeyboardIfPresent();
    }

    public void tapReviewOrder() {
        scrollToId("paymentBtn");
        click(reviewOrderButton);
    }

    public boolean hasPaymentValidationErrors() {
        return isDisplayed(nameError)
                || isDisplayed(cardNumberError)
                || isDisplayed(expirationError)
                || isDisplayed(securityCodeError);
    }
}
