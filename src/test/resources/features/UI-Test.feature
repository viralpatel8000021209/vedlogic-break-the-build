@ui
Feature: SauceDemo UI Test

  Scenario: Valid user completes a simple order journey
    Given the user opens the SauceDemo login page
    When the user logs in with valid credentials
    Then the products page should be displayed
    And the user adds a backpack to the cart
    And the user opens the cart
    Then the cart should contain the backpack
    When the user completes checkout
    Then the order should be completed successfully

  Scenario: Locked out user cannot login
    Given the user opens the SauceDemo login page
    When the user logs in with username "locked_out_user" and password "secret_sauce"
    Then a login error message should be displayed

  Scenario: Invalid credentials should not allow login
    Given the user opens the SauceDemo login page
    When the user logs in with username "invalid_user" and password "invalid_password"
    Then a login error message should be displayed

  Scenario: User removes product from cart
    Given the user opens the SauceDemo login page
    When the user logs in with valid credentials
    And the user adds a backpack to the cart
    And the user removes the backpack from the cart
    And the user opens the cart
    Then the cart should be empty

  Scenario Outline: Verify supported users can login successfully
    Given the user opens the SauceDemo login page
    When the user logs in with username "<username>" and password "secret_sauce"
    Then the products page should be displayed

    Examples:
      | username                |
      | problem_user            |
      | performance_glitch_user |
      | error_user              |
      | visual_user             |