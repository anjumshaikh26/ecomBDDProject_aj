Feature: validate order menu functionality of Velocity Ecom Application

  Background:
    Given user click on admin button on login page
    And user enters username as "9923478751" on Ecom login page
    And user enters password as "Velocity@123"  on Ecom login page
    And  user click on access dashboard button on login page

  Scenario: validate order menu functionality
    When user click on order menu
    Then user validate the total order count