@sanity
Feature: To create a new account

  Background: 
    Given user opens the application
    And user enters the username as "mngr654937"
    And user enters the password as "dehAjAg"
    When user clicks on the login button
    Then user navigated to the homepage

  Scenario: Create a new account with all the details
    Given user is on the home page of the application
    And user clicks on the New Account link
    And user enters account details
      | Customer_id | Account type | Initial deposit |
      |        1234 | current      |            5000 |
      
    When user clicks on the submit button of the account form
    Then account is created succesfully
    And user captures account_id
 

