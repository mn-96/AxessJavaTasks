Feature: Add a New Job Title to the Application

  Scenario: Verify that an administrator can register a new job title successfully

    Given the administrator opens the application's sign-in screen
    When the administrator provides the Username "admin" and Password "admin123" and clicks on the Sign In option
    Then the system should authenticate the administrator successfully
    And the home dashboard should be visible
    When the administrator accesses the Administration menu
    And opens the Job Titles management page
    And fills in the required information for a new job Title "Senior QA Engg." and Description "Senior Quality Assurance Engineer"
    And submits the entered details using the Save option
    Then the newly added job title should be saved successfully