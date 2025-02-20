Feature: User Login

  As a registered user
  I want to log in to my account
  So that I can access the application features

  Scenario Outline: User attempts to log in with a JSON file request
    Given the user provides login credentials from file "<fileName>"
    When the user sends a login request
    Then the login system responds with "<responseMessage>"
    And I should receive a <status> status response

    Examples:
      | fileName                                  | responseMessage                                           | status |
      | /requests/login/loginValid.json           | {\"targetCalories\":2000,\"username\":\"existingUser\"}   | 200    |
      | /requests/login/loginInvalidPassword.json | Vaša lozinka je neispravna!                               | 400    |
      | /requests/login/loginNonExistent.json     | Nije pronađen korisnik sa korisničkim imenom: nonExistent | 400    |
      | /requests/login/loginMissingUsername.json | Korisničko ime ne može biti prazno!                       | 400    |
      | /requests/login/loginMissingPassword.json | Lozinka ne može biti prazna!                              | 400    |
