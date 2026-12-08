@catalog @sorting @regression
Feature: Catalog Sorting & Product Rating

  Scenario Outline: Catalog sorts visible products accurately by "<sortOption>"
    Given the user is on the Product Catalog screen
    When the user sorts the catalog by "<sortOption>"
    Then the visible product <attribute> should be ordered "<direction>"

    Examples:
      | sortOption       | attribute | direction  |
      | Name Ascending   | titles    | ascending  |
      | Name Descending  | titles    | descending |
      | Price Ascending  | prices    | ascending  |
      | Price Descending | prices    | descending |

  Scenario: User submits a 5-star product rating on product detail screen
    Given the user is on the Product Catalog screen
    When the user selects product "Sauce Lab Bolt T-Shirt" from the catalog
    And the user rates the product with 5 stars
    Then the review confirmation "Thank you for submitting your review!" should appear and close cleanly
