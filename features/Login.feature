
Feature: User Login via Google
 
  Scenario: Attempting login with an invalid email
 
    Given the user navigates to the ZigWheels website
    When the user clicks on the Login button
    And selects Login with Google
    And enters email "test@gmail.com"
    And click on next Button
    Then an error message should be displayed