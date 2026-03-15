@sanity
Feature: To logout from the application

  Background: 
    Given user opens the application
    And user enters the username as "mngr654937"
    And user enters the password as "dehAjAg"
    When user clicks on the login button
    Then user navigated to the homepage
    
   Scenario: Validate logout functionality by clicking the button
   
   Given user is on the home page of the application
   When user clicks on the logout button
   Then user is logged out and an aleter pop-up is displayed
 
   