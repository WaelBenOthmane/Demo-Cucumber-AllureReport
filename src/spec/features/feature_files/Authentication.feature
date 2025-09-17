Feature: User Login

  @login
  Scenario: Login with valid credentials
    Given User connect on mercury site
    When User enters username as "Test"
    And User enters password as "Test"
    And User clicks on Submit button
    Then User should be redirected to the dashboard "Login Successfully"
