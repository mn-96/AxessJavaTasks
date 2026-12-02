Feature: Create a New User in the Application

Scenario: Verify successful administrator login and creation of a new user

Given the administrator user navigates to the application's login page

When the administrator user enters the Username "admin" and Password "admin123", then selects the Sign In button

Then the application should validate the correct credentials and grant the administrator user access

And the application dashboard should be displayed successfully for the user

When the administrator user navigates to the Administration section

And opens the User Management page

And enters the required details for the new user EmployeeName "Charles" NewUsername "charlescarter" NewPassword: "Abcdefg!123"

And clicks the Save option to submit the new user information

Then the newly created employee details should be saved successfully in the application.