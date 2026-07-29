Feature: OrangeHRM Login
  As a registered OrangeHRM user
  I want to log into the application
  So that I can access my HR dashboard

  Background:
    Given user is on the OrangeHRM login page

  @smoke @login
  Scenario: Login with valid credentials
    When user enters valid username and password
    And user clicks the login button
    Then user should be navigated to the dashboard
    And the dashboard header should be displayed

  @smoke @logout
  Scenario: Logout from the application
    When user enters valid username and password
    And user clicks the login button
    And user logs out from the application
    Then user should be navigated back to the login page
