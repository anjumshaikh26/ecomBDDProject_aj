Feature: Validate dashboard page of Velocity Ecom Application

  Scenario: verify login as admin with valid credentials

    When user click on admin button on login page
    And user enters username as "9923478751" on Ecom login page
    And user enters password as "Velocity@123"  on Ecom login page
    And  user click on access dashboard button on login page
    Then  user navigate to dashboard page and validate details