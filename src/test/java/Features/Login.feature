Feature: Login Functionality

  Scenario: Login with valid data
    Given user is on login page
    When user enters valid data
    Then products page is displayed
