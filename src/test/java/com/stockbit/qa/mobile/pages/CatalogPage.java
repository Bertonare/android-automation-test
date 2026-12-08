package com.stockbit.qa.mobile.pages;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Page Object for the Product Catalog screen and its Sort modal.
 */
public class CatalogPage extends BasePage {

    private final By catalogHeader = byId("productTV");
    private final By productTitles = byId("titleTV");
    private final By productPrices = byId("priceTV");

    private final By sortNameAsc = byId("nameAscCL");
    private final By sortNameDesc = byId("nameDesCL");
    private final By sortPriceAsc = byId("priceAscCL");
    private final By sortPriceDesc = byId("priceDesCL");

    public boolean isAtCatalogScreen() {
        return isDisplayed(catalogHeader);
    }

    public void openProduct(String productName) {
        By productImage = AppiumBy.accessibilityId(productName);
        if (!isPresentImmediately(productImage)) {
            scrollToDescription(productName);
        }
        click(productImage);
    }

    public void selectSortOption(String sortOption) {
        switch (sortOption.toLowerCase()) {
            case "name ascending" -> click(sortNameAsc);
            case "name descending" -> click(sortNameDesc);
            case "price ascending" -> click(sortPriceAsc);
            case "price descending" -> click(sortPriceDesc);
            default -> throw new IllegalArgumentException("Unknown sort option: " + sortOption);
        }
    }

    public List<String> getVisibleProductTitles() {
        waitForVisible(productTitles);
        return findAll(productTitles).stream()
                .map(el -> el.getText().trim())
                .collect(Collectors.toList());
    }

    public List<Double> getVisibleProductPrices() {
        waitForVisible(productPrices);
        return findAll(productPrices).stream()
                .map(WebElement::getText)
                .map(raw -> Double.parseDouble(raw.replaceAll("[^0-9.]", "")))
                .collect(Collectors.toList());
    }
}
