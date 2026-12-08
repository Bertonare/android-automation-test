package com.stockbit.qa.mobile.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object for the Shopping Cart screen including item quantity controls and empty state.
 */
public class CartPage extends BasePage {

    private final By emptyCartTitle = byId("noItemTitleTV");
    private final By goShoppingBtn = byId("shoppingBt");
    private final By cartItemTitles = byId("titleTV");
    private final By increaseQtyButtons = byId("plusIV");
    private final By decreaseQtyButtons = byId("minusIV");
    private final By removeButtons = byId("removeBt");
    private final By totalItemsText = byId("itemsTV");
    private final By totalPriceText = byId("totalPriceTV");
    private final By proceedToCheckoutBtn = byId("cartBt");

    public boolean isCartEmpty() {
        return isDisplayed(emptyCartTitle);
    }

    public String getEmptyCartMessage() {
        return getText(emptyCartTitle);
    }

    public void tapGoShopping() {
        click(goShoppingBtn);
    }

    public int getTotalItemCountLabel() {
        String raw = getText(totalItemsText).replaceAll("[^0-9]", "");
        return raw.isEmpty() ? 0 : Integer.parseInt(raw);
    }

    public double getTotalPrice() {
        return Double.parseDouble(getText(totalPriceText).replaceAll("[^0-9.]", ""));
    }

    public void incrementFirstItemQuantity() {
        waitForVisible(increaseQtyButtons);
        List<WebElement> buttons = findAll(increaseQtyButtons);
        if (buttons.isEmpty()) {
            throw new IllegalStateException("No cart item plus button found");
        }
        buttons.get(0).click();
    }

    public void decrementFirstItemQuantity() {
        waitForVisible(decreaseQtyButtons);
        List<WebElement> buttons = findAll(decreaseQtyButtons);
        if (buttons.isEmpty()) {
            throw new IllegalStateException("No cart item minus button found");
        }
        buttons.get(0).click();
    }

    public void removeAllItems() {
        waitForVisible(removeButtons);
        while (!findAll(removeButtons).isEmpty()) {
            findAll(removeButtons).get(0).click();
        }
    }

    public List<String> getCartItemTitles() {
        return findAll(cartItemTitles).stream()
                .map(el -> el.getText().trim())
                .toList();
    }

    public void tapProceedToCheckout() {
        click(proceedToCheckoutBtn);
    }
}
