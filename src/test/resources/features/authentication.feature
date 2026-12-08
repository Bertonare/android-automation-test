@auth @regression
Feature: Authentication & Validation

  Scenario: Standard user can log in via the navigation drawer and return to catalog
    Given the user is on the Product Catalog screen
    When the user opens the navigation menu and selects "Log In"
    Then the Login screen should be displayed
    When the user logs in using preset standard credentials
    Then the user is on the Product Catalog screen

  Scenario: Standard user authenticating during checkout proceeds directly to shipping
    Given the user is on the Product Catalog screen
    When the user selects product "Sauce Lab Bolt T-Shirt" from the catalog
    And taps Add to Cart
    And the user opens the Shopping Cart
    And the user proceeds to checkout
    Then the Login screen should be displayed
    When the user logs in using preset standard credentials
    Then the Shipping Address screen should be displayed

  Scenario: Locked-out user sees an explicit account locked error message
    Given the user is on the Product Catalog screen
    When the user opens the navigation menu and selects "Log In"
    And the user logs in using preset locked-out credentials
    Then the password validation error "Sorry this user has been locked out." should be displayed

  Scenario: Submitting empty username triggers required username validation
    Given the user is on the Product Catalog screen
    When the user opens the navigation menu and selects "Log In"
    And the user logs in with username "" and password "10203040"
    Then the username validation error "Username is required" should be displayed

  Scenario: Submitting empty password triggers required password validation
    Given the user is on the Product Catalog screen
    When the user opens the navigation menu and selects "Log In"
    And the user logs in with username "bod@example.com" and password ""
    Then the password validation error "Enter Password" should be displayed
