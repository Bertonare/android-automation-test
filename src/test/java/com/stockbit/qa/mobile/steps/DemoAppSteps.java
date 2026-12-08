package com.stockbit.qa.mobile.steps;

import com.stockbit.qa.mobile.context.MobileContext;
import com.stockbit.qa.mobile.pages.CartPage;
import com.stockbit.qa.mobile.pages.CatalogPage;
import com.stockbit.qa.mobile.pages.CheckoutCompletePage;
import com.stockbit.qa.mobile.pages.CheckoutPaymentPage;
import com.stockbit.qa.mobile.pages.CheckoutShippingPage;
import com.stockbit.qa.mobile.pages.HeaderComponent;
import com.stockbit.qa.mobile.pages.LoginPage;
import com.stockbit.qa.mobile.pages.PlaceOrderReviewPage;
import com.stockbit.qa.mobile.pages.ProductDetailPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

/**
 * Cucumber step definitions covering Sauce Labs My Demo App Android user journeys.
 */
public class DemoAppSteps {

    private final MobileContext context;
    private final HeaderComponent header = new HeaderComponent();
    private final CatalogPage catalogPage = new CatalogPage();
    private final ProductDetailPage detailPage = new ProductDetailPage();
    private final CartPage cartPage = new CartPage();
    private final LoginPage loginPage = new LoginPage();
    private final CheckoutShippingPage shippingPage = new CheckoutShippingPage();
    private final CheckoutPaymentPage paymentPage = new CheckoutPaymentPage();
    private final PlaceOrderReviewPage reviewPage = new PlaceOrderReviewPage();
    private final CheckoutCompletePage completePage = new CheckoutCompletePage();

    public DemoAppSteps(MobileContext context) {
        this.context = context;
    }

    @Given("the user is on the Product Catalog screen")
    public void verifyOnCatalogScreen() {
        assertThat(catalogPage.isAtCatalogScreen())
                .as("Product Catalog screen should be visible")
                .isTrue();
    }

    @When("the user opens the navigation menu and selects {string}")
    public void selectNavigationOption(String menuOption) {
        header.tapMenuOption(menuOption);
    }

    @And("confirms logout if prompted")
    public void confirmLogout() {
        header.confirmLogoutIfPrompted();
    }

    @Then("the Login screen should be displayed")
    public void verifyLoginScreenDisplayed() {
        assertThat(loginPage.isAtLoginScreen()).isTrue();
    }

    @When("the user logs in using preset standard credentials")
    public void loginPresetStandardUser() {
        loginPage.loginWithPresetStandardUser();
    }

    @When("the user logs in using preset locked-out credentials")
    public void loginPresetLockedUser() {
        loginPage.loginWithPresetLockedUser();
    }

    @When("the user logs in with username {string} and password {string}")
    public void loginWithCredentials(String username, String password) {
        loginPage.login(username, password);
    }

    @Then("the username validation error {string} should be displayed")
    public void verifyUsernameValidationError(String expectedError) {
        assertThat(loginPage.getUsernameError()).isEqualTo(expectedError);
    }

    @Then("the password validation error {string} should be displayed")
    public void verifyPasswordValidationError(String expectedError) {
        assertThat(loginPage.getPasswordError()).isEqualTo(expectedError);
    }

    @When("the user selects product {string} from the catalog")
    public void selectProductFromCatalog(String productName) {
        catalogPage.openProduct(productName);
        assertThat(detailPage.isAtProductDetail(productName)).isTrue();
        context.setCapturedUnitPrice(detailPage.getUnitPrice());
    }

    @And("selects color option index {int} and sets quantity to {int}")
    public void configureProductOptions(int colorIndex, int quantity) {
        detailPage.selectColorIndex(colorIndex);
        detailPage.setQuantity(quantity);
    }

    @And("taps Add to Cart")
    public void addProductToCart() {
        detailPage.tapAddToCart();
    }

    @Then("the cart badge should display {int}")
    public void verifyCartBadge(int expectedCount) {
        assertThat(header.getCartBadgeCount()).isEqualTo(expectedCount);
    }

    @When("the user opens the Shopping Cart")
    public void openShoppingCart() {
        header.openCart();
    }

    @And("increments the first cart item quantity")
    public void incrementFirstCartItem() {
        cartPage.incrementFirstItemQuantity();
    }

    @And("the user decrements the first cart item quantity")
    public void decrementFirstCartItem() {
        cartPage.decrementFirstItemQuantity();
    }

    @Then("the Shipping Address screen should be displayed")
    public void verifyShippingAddressScreenDisplayed() {
        assertThat(shippingPage.isAtShippingScreen()).isTrue();
    }

    @Then("the cart summary should show {int} items and total equal to {int} times unit price")
    public void verifyCartTotalMatchesQuantity(int expectedItems, int multiplier) {
        assertThat(cartPage.getTotalItemCountLabel()).isEqualTo(expectedItems);
        double expectedTotal = context.getCapturedUnitPrice() * multiplier;
        assertThat(cartPage.getTotalPrice()).isCloseTo(expectedTotal, within(0.01));
    }

    @When("the user removes all items from the cart")
    public void removeAllCartItems() {
        cartPage.removeAllItems();
    }

    @Then("the empty cart state should be shown")
    public void verifyEmptyCartState() {
        assertThat(cartPage.isCartEmpty()).isTrue();
        assertThat(cartPage.getEmptyCartMessage()).containsIgnoringCase("No Items");
    }

    @When("the user taps Go Shopping from the empty cart")
    public void tapGoShopping() {
        cartPage.tapGoShopping();
    }

    @When("the user proceeds to checkout")
    public void proceedToCheckout() {
        context.setCapturedCartTotal(cartPage.getTotalPrice());
        cartPage.tapProceedToCheckout();
    }

    @When("the user enters shipping address:")
    public void enterShippingAddress(DataTable dataTable) {
        assertThat(shippingPage.isAtShippingScreen()).isTrue();
        Map<String, String> data = dataTable.asMap(String.class, String.class);
        shippingPage.fillShippingAddress(
                data.get("fullName"),
                data.get("address1"),
                data.get("city"),
                data.getOrDefault("state", ""),
                data.get("zip"),
                data.get("country")
        );
        shippingPage.tapToPayment();
    }

    @When("the user submits the shipping form without filling required fields")
    public void submitEmptyShippingForm() {
        assertThat(shippingPage.isAtShippingScreen()).isTrue();
        shippingPage.tapToPayment();
    }

    @Then("shipping address validation errors should be displayed")
    public void verifyShippingValidationErrors() {
        assertThat(shippingPage.hasRequiredAddressErrorsVisible()).isTrue();
    }

    @When("the user enters payment method:")
    public void enterPaymentDetails(DataTable dataTable) {
        assertThat(paymentPage.isAtPaymentScreen()).isTrue();
        Map<String, String> data = dataTable.asMap(String.class, String.class);
        paymentPage.fillPaymentDetails(
                data.get("cardHolder"),
                data.get("cardNumber"),
                data.get("expiration"),
                data.get("securityCode")
        );
        paymentPage.tapReviewOrder();
    }

    @When("the user submits the payment form without filling required fields")
    public void submitEmptyPaymentForm() {
        assertThat(paymentPage.isAtPaymentScreen()).isTrue();
        paymentPage.tapReviewOrder();
    }

    @Then("payment validation errors should be displayed")
    public void verifyPaymentValidationErrors() {
        assertThat(paymentPage.hasPaymentValidationErrors()).isTrue();
    }

    @Then("the Review Order screen should show shipping name {string}, {int} items, and cart total plus shipping fee")
    public void verifyReviewOrderTotals(String expectedFullName, int expectedItemCount) {
        assertThat(reviewPage.isAtReviewScreen()).isTrue();
        assertThat(reviewPage.getShippingFullName()).isEqualTo(expectedFullName);
        assertThat(reviewPage.getTotalItemCount()).isEqualTo(expectedItemCount);
        double expectedGrandTotal = context.getCapturedCartTotal() + reviewPage.getShippingFee();
        assertThat(reviewPage.getTotalAmount()).isCloseTo(expectedGrandTotal, within(0.01));
    }

    @When("the user places the order")
    public void placeOrder() {
        reviewPage.tapPlaceOrder();
    }

    @Then("the Checkout Complete confirmation should be displayed")
    public void verifyCheckoutComplete() {
        assertThat(completePage.isCheckoutComplete()).isTrue();
        assertThat(completePage.getCompleteTitle()).isEqualTo("Checkout Complete");
        assertThat(completePage.getThankYouMessage()).containsIgnoringCase("Thank you");
    }

    @When("the user sorts the catalog by {string}")
    public void sortCatalog(String sortOption) {
        header.openSortDialog();
        catalogPage.selectSortOption(sortOption);
    }

    @Then("the visible product titles should be ordered {string}")
    public void verifyCatalogTitleSorting(String direction) {
        List<String> titles = catalogPage.getVisibleProductTitles();
        assertThat(titles).hasSizeGreaterThanOrEqualTo(2);
        if ("ascending".equalsIgnoreCase(direction)) {
            assertThat(titles).isSortedAccordingTo(String.CASE_INSENSITIVE_ORDER);
        } else {
            assertThat(titles).isSortedAccordingTo(String.CASE_INSENSITIVE_ORDER.reversed());
        }
    }

    @Then("the visible product prices should be ordered {string}")
    public void verifyCatalogPriceSorting(String direction) {
        List<Double> prices = catalogPage.getVisibleProductPrices();
        assertThat(prices).hasSizeGreaterThanOrEqualTo(2);
        if ("ascending".equalsIgnoreCase(direction)) {
            assertThat(prices).isSorted();
        } else {
            assertThat(prices).isSortedAccordingTo(Comparator.reverseOrder());
        }
    }

    @When("the user rates the product with {int} stars")
    public void rateProduct(int stars) {
        detailPage.rateProductStars(stars);
    }

    @Then("the review confirmation {string} should appear and close cleanly")
    public void verifyAndCloseReviewDialog(String expectedMessage) {
        assertThat(detailPage.getReviewDialogMessage()).isEqualTo(expectedMessage);
        detailPage.closeReviewDialog();
    }
}
