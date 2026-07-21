Feature: validate inventory update functionality of Velocity Ecom Application

  Background:
    Given user click on admin button on login page
    And user enters username as "9923478751" on Ecom login page
    And user enters password as "Velocity@123"  on Ecom login page
    And  user click on access dashboard button on login page

  Scenario: validate inventory update functionality
    When user click on inventory update menu
    Then user validate the inventory update table details