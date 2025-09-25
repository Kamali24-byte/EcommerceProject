Feature: Login Feature

  Scenario: Login with valid credentials
    Given User is on Login page
    When User enters username and password
    Then User should be navigated to the Home page