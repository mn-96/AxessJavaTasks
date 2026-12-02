Feature: User Authentication Using Driver and Hooks

  Scenario: Successful Login with Valid User Credentials
  Given the user navigates to the application Login screen
  When The user provides the Username "admin" 
  And The user provides the Password "admin123"
  And The user selects the Login button
  Then The page should appear successfully