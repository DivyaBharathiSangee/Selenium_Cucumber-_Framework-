Feature: Login Functionality

  Scenario Outline: Valid login with multiple users
    Given the user is on the login page
    When the user logs in with username "<username>" and password "<password>"
    Then the user should see the homepage

    Examples:
      | username | password  |
      | correct  | correctpw |
      | wrong    | wrongpw   |
