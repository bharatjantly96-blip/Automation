@sanity
Feature: To create a new customer

  Background: 
    Given user opens the application
    And user enters the username as "mngr654937"
    And user enters the password as "dehAjAg"
    When user clicks on the login button
    Then user navigated to the homepage

  Scenario: Create a new customer with all the details
    Given user is on the home page of the application
    And user clicks on the New Customer link
    And user enters customer details
      | cust_name | dob        | address | city      | state     | pin    | phone      | email          | password       |
      | Sam       | 05-12-1997 | MG Road | Bangalore | Karnataka | 560016 | 8073055933 | test@gmail.com | tetghhggh@1234 |
    When user clicks on the submit button
    Then user a new customer is created
    And user captures the cust_id
