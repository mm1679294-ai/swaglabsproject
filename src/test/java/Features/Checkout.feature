Feature: Checkout Flow

  Scenario: Complete checkout successfully
    Given User has two products in cart and on checkout page
    When User fills checkout information
    Then Total remains same and finish purchase

  Scenario: Missing first name shows error
    Given User has two products in cart and on checkout page
    When User leaves first name empty and continues
    Then Checkout error message contains "Error: First Name is required"