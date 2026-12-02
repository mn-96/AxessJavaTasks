Feature: Register functionality

Scenario: Successfull Register

Given The user is on the Register page1
When The user enter a valid Firstname "MN" and Lastname "SS"
And The user enter a valid email "mnss00s9@mail.com"
And The user enter a valid password "mnSS09" and ConfirmPassword "mnSS09"
And The user clicks the Register submit button
Then I should see the registration completed message

Scenario: Registration Failure

Given The user is on the Register page1
When The user enter a valid Firstname "MN" and Lastname "SS"
And The user enter a valid email "mnss9@mail.com"
And The user enter a valid password "mnSS09" and ConfirmPassword "mnSS09"
And The user clicks the Register submit button
Then The registration fails