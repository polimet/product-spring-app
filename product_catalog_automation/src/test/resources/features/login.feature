Feature: Login to Product Catalog Portal

  Scenario: Successful login navigates to home/dashboard screen
    Given the user is on the Product Catalog login page
    When the user logs in with username "abc" and password "abc"
    Then the user should be navigated to the home screen
