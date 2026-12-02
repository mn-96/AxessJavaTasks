Feature: Job title creation

  Scenario: Successfully create a new job title after logging in
  Given the user goes to the application Login page
  When The user gives the Username "admin" and the Password "admin123"
  And The user is clicking the Login button
  Then the user should be successfully logged in
  And the application dashboard should be displayed
  And the user navigates to the Admin tab and the user selects the Job Titles section
  And User enters the Job details
  Then the user clicks the Save button