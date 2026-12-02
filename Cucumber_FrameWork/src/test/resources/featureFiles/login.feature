Feature: Login with different credentials

Background:
 Given The user is on the Login page

  Scenario: Login with correct password
    When The user enters a Username "admin"
    And The user enters a Password "admin123"
    And The user clicks the Login button
    Then I should see the logged in page

  Scenario: Login with wrong password
    When The user enters a Username "admin1"
    And The user enters a Password "admin123"
    And The user clicks the Login button
    Then I should see validation message

