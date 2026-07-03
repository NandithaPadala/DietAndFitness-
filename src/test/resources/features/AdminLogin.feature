Feature: API Authentication
  As an application user
  I want to be able to authenticate via the API
  So that I can receive a secure token for further requests

  Scenario Outline: Admin successfully logs in with valid credentials
    Given the authentication API is available
    When I submit a login request with username "<username>" and password "<password>"
    Then the response status code should be "<statusCode>"
    And the response should contain a valid JWT token
    Examples:
      | username | password  | statusCode |
      | admin    | admin123  | 200        |
#      | admin    | admin@123 | 401        |