@cart @validation @regression
Feature: Shopping Cart Arithmetic & Checkout Negative Validations

  Scenario: Cart recalculates item count and total price when adjusting quantities and clearing cart
    Given the user is on the Product Catalog screen
    When the user selects product "Sauce Lab Onesie" from the catalog
    And taps Add to Cart
    Then the cart badge should display 1
    When the user opens the Shopping Cart
    And increments the first cart item quantity
    Then the cart summary should show 2 items and total equal to 2 times unit price
    When the user decrements the first cart item quantity
    Then the cart summary should show 1 items and total equal to 1 times unit price
    When the user removes all items from the cart
    Then the empty cart state should be shown
    When the user taps Go Shopping from the empty cart
    Then the user is on the Product Catalog screen

  Scenario: Submitting empty checkout shipping form displays required field errors
    Given the user is on the Product Catalog screen
    When the user selects product "Sauce Lab Bolt T-Shirt" from the catalog
    And taps Add to Cart
    And the user opens the Shopping Cart
    And the user proceeds to checkout
    And the user logs in using preset standard credentials
    When the user submits the shipping form without filling required fields
    Then shipping address validation errors should be displayed

  Scenario: Submitting empty checkout payment form displays required field errors
    Given the user is on the Product Catalog screen
    When the user selects product "Sauce Lab Bolt T-Shirt" from the catalog
    And taps Add to Cart
    And the user opens the Shopping Cart
    And the user proceeds to checkout
    And the user logs in using preset standard credentials
    And the user enters shipping address:
      | fullName | Rebecca Winter |
      | address1 | Mandorley 112  |
      | city     | Truro          |
      | state    | Cornwall       |
      | zip      | 89750          |
      | country  | United Kingdom |
    When the user submits the payment form without filling required fields
    Then payment validation errors should be displayed
