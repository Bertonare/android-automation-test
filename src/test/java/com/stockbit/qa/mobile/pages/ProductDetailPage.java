package com.stockbit.qa.mobile.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object for Product Detail screen including color selection, quantity stepper, and star rating.
 */
public class ProductDetailPage extends BasePage {

    private final By productTitle = byId("productTV");
    private final By productPrice = byId("priceTV");
    private final By quantityText = byId("noTV");
    private final By increaseQtyBtn = byId("plusIV");
    private final By decreaseQtyBtn = byId("minusIV");
    private final By addToCartBtn = byId("cartBt");
    private final By colorSwatches = byId("colorIV");
    private final By reviewSuccessTitle = byId("sortTV");
    private final By reviewDialogCloseBtn = byId("closeBt");

    public boolean isAtProductDetail(String expectedTitle) {
        return getText(productTitle).equalsIgnoreCase(expectedTitle);
    }

    public double getUnitPrice() {
        return Double.parseDouble(getText(productPrice).replaceAll("[^0-9.]", ""));
    }

    public void selectColorIndex(int zeroBasedIndex) {
        List<WebElement> colors = findAll(colorSwatches);
        if (colors.size() > zeroBasedIndex) {
            colors.get(zeroBasedIndex).click();
        }
    }

    public void setQuantity(int targetQuantity) {
        int current = Integer.parseInt(getText(quantityText));
        while (current < targetQuantity) {
            click(increaseQtyBtn);
            current++;
        }
        while (current > targetQuantity) {
            click(decreaseQtyBtn);
            current--;
        }
    }

    public void tapAddToCart() {
        scrollToId("cartBt");
        click(addToCartBtn);
    }

    public void rateProductStars(int stars) {
        if (stars < 1 || stars > 5) {
            throw new IllegalArgumentException("Star rating must be between 1 and 5, got: " + stars);
        }
        click(byId("start" + stars + "IV"));
    }

    public String getReviewDialogMessage() {
        return getText(reviewSuccessTitle);
    }

    public void closeReviewDialog() {
        click(reviewDialogCloseBtn);
    }
}
