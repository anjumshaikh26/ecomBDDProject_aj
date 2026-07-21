Feature: Validate Velocity Ecom Application

  Background:
  Given user click on admin button on login page
    And user enters username as "9923478751" on Ecom login page
    And user enters password as "Velocity@123"  on Ecom login page
    And  user click on access dashboard button on login page

  Scenario: validate product menu on Dashboard page
    When user click on product menu
    Then user naviagte to product page and validate card details