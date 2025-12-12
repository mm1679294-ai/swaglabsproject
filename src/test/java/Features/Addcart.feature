Feature: Cart Functionality

  Scenario: Add two products and verify cart total
    Given User is logged in
    When User adds first product to cart
    And User adds second product to cart
    Then Cart total should be sum of items
