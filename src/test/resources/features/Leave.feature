Feature: OrangeHRM Leave Module
  As a logged-in OrangeHRM employee
  I want to apply for, search, and cancel my leave
  So that I can manage my time-off requests

  Background:
    Given user is on the OrangeHRM login page
    When user enters valid username and password
    And user clicks the login button
    Then user should be navigated to the dashboard

  @leave @smoke
  Scenario: Apply for leave successfully
    When user navigates to the Leave module
    And user applies for "Annual Leave" from "2026-08-10" to "2026-08-12"
    Then the leave should be submitted successfully

  @leave
  Scenario: Search applied leave
    When user navigates to the Leave module
    And user applies for "Annual Leave" from "2026-08-15" to "2026-08-16"
    And the leave should be submitted successfully
    And user opens the My Leave list
    And user searches for applied leave
    Then the search results should contain at least one leave record

  @leave
  Scenario: Cancel an applied leave
    When user navigates to the Leave module
    And user applies for "Annual Leave" from "2026-08-20" to "2026-08-21"
    And the leave should be submitted successfully
    And user opens the My Leave list
    And user searches for applied leave
    And user cancels the first leave record
    Then the first leave record status should be "Cancelled"
