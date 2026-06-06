@api
Feature: ReqRes API Test

  Scenario: Fetch a single user by id
    Given the ReqRes API client is available
    When the user fetches user with id 2
    Then the API response status should be 200
    And the response should contain first name "Janet"

  Scenario: Fetch users list
    Given the ReqRes API client is available
    When the user fetches users list page 2
    Then the API response status should be 200
    And the response page should be 2

  Scenario: Fetch non existing user
    Given the ReqRes API client is available
    When the user fetches user with id 23
    Then the API response status should be 404

  Scenario: Create a new user
    Given the ReqRes API client is available
    When the user creates a new ReqRes user with name "Vedlogic" and job "QA Engineer"
    Then the API response status should be 201
    And the created response should contain name "Vedlogic"

  Scenario: Update existing user
    Given the ReqRes API client is available
    When the user updates ReqRes user with id 2 name "Vedlogic" and job "Senior QA Engineer"
    Then the API response status should be 200
    And the updated response should contain job "Senior QA Engineer"

  Scenario: Delete existing user
    Given the ReqRes API client is available
    When the user deletes ReqRes user with id 2
    Then the API response status should be 204