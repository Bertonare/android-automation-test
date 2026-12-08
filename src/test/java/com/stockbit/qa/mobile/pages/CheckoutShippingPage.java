package com.stockbit.qa.mobile.pages;

import org.openqa.selenium.By;

/**
 * Page Object for Checkout Step 1: Shipping Address form and field-level validation.
 */
public class CheckoutShippingPage extends BasePage {

    private final By title = byId("checkoutTitleTV");
    private final By fullNameInput = byId("fullNameET");
    private final By addressLine1Input = byId("address1ET");
    private final By addressLine2Input = byId("address2ET");
    private final By cityInput = byId("cityET");
    private final By stateInput = byId("stateET");
    private final By zipCodeInput = byId("zipET");
    private final By countryInput = byId("countryET");
    private final By toPaymentButton = byId("paymentBtn");

    private final By fullNameError = byId("fullNameErrorTV");
    private final By address1Error = byId("address1ErrorTV");
    private final By cityError = byId("cityErrorTV");
    private final By zipError = byId("zipErrorTV");
    private final By countryError = byId("countryErrorTV");

    public boolean isAtShippingScreen() {
        return isDisplayed(title);
    }

    public void fillShippingAddress(String fullName, String address1, String city, String state, String zip, String country) {
        type(fullNameInput, fullName);
        type(addressLine1Input, address1);
        scrollToId("cityET");
        type(cityInput, city);
        if (state != null && !state.isBlank()) {
            type(stateInput, state);
        }
        scrollToId("zipET");
        type(zipCodeInput, zip);
        scrollToId("countryET");
        type(countryInput, country);
        hideKeyboardIfPresent();
    }

    public void tapToPayment() {
        scrollToId("paymentBtn");
        click(toPaymentButton);
    }

    public boolean hasRequiredAddressErrorsVisible() {
        return isDisplayed(fullNameError)
                || isDisplayed(address1Error)
                || isDisplayed(cityError)
                || isDisplayed(zipError)
                || isDisplayed(countryError);
    }
}
