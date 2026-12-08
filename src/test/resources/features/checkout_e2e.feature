@e2e @checkout @smoke
Feature: End-to-End Purchase Checkout Flow

  Scenario: Complete purchase from catalog selection through order confirmation
    Given the user is on the Product Catalog screen
    When the user selects product "Sauce Lab Back Packs" from the catalog
    And selects color option index 1 and sets quantity to 2
    And taps Add to Cart
    Then the cart badge should display 2
    When the user opens the Shopping Cart
    And the user proceeds to checkout
    Then the Login screen should be displayed
    When the user logs in using preset standard credentials
    And the user enters shipping address:
      | fullName | Rebecca Winter          |
      | address1 | Mandorley 112           |
      | city     | Truro                   |
      | state    | Cornwall                |
      | zip      | 89750                   |
      | country  | United Kingdom          |
    And the user enters payment method:
      | cardHolder   | Rebecca Winter      |
      | cardNumber   | 325812657568789     |
      | expiration   | 03/25               |
      | securityCode | 123                 |
    Then the Review Order screen should show shipping name "Rebecca Winter", 2 items, and cart total plus shipping fee
    When the user places the order
    Then the Checkout Complete confirmation should be displayed
