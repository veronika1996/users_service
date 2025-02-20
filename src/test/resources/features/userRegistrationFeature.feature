Feature: User Registration

  As a new user
  I want to register an account
  So that I can access the meal plan application

  Scenario Outline: User attempts to register with a JSON file request
    Given the user provides registration details from file "<fileName>"
    When the user sends a registration request
    Then the registration system responds with "<responseMessage>"
    And I should receive a <status> status response for register

    Examples:
      | fileName                                                      | responseMessage                                          | status |
      | /requests/register/registrationValid.json                     | {\"targetCalories\":1664,\"username\":\"newUser\"}       | 201    |
      | /requests/register/registrationValidMale.json                 | {\"targetCalories\":1355,\"username\":\"newUser\"}       | 201    |
      | /requests/register/registrationValidActivityLight.json        | {\"targetCalories\":1906,\"username\":\"newUser\"}       | 201    |
      | /requests/register/registrationValidActivityModerate.json     | {\"targetCalories\":2149,\"username\":\"newUser\"}       | 201    |
      | /requests/register/registrationValidActivityHigh.json         | {\"targetCalories\":2392,\"username\":\"newUser\"}       | 201    |
      | /requests/register/registrationValidActivityVeryHigh.json     | {\"targetCalories\":2634,\"username\":\"newUser\"}       | 201    |
      | /requests/register/registrationValidActivityLightMale.json    | {\"targetCalories\":1552,\"username\":\"newUser\"}       | 201    |
      | /requests/register/registrationValidActivityModerateMale.json | {\"targetCalories\":1750,\"username\":\"newUser\"}       | 201    |
      | /requests/register/registrationValidActivityHighMale.json     | {\"targetCalories\":1947,\"username\":\"newUser\"}       | 201    |
      | /requests/register/registrationValidActivityVeryHighMale.json | {\"targetCalories\":2145,\"username\":\"newUser\"}       | 201    |
      | /requests/register/registrationValidTargetWeightHigher.json   | {\"targetCalories\":2254,\"username\":\"newUser\"}       | 201    |
      | /requests/register/registrationValidTargetWeightTheSame.json  | {\"targetCalories\":1960,\"username\":\"newUser\"}       | 201    |
      | /requests/register/registrationExistingUser.json              | Već postoji korisnik sa korisničkim imenom: existingUser | 400    |
      | /requests/register/registrationMissingUsername.json           | Korisničko ime ne može biti prazno!                      | 400    |
      | /requests/register/registrationMissingPassword.json           | Lozinka ne može biti prazna!                             | 400    |
      | /requests/register/registrationHeightPositive.json            | Visina mora biti pozitivna vrednost!                     | 400    |
      | /requests/register/registrationHeightNull.json                | Visina ne može prazna!                                   | 400    |
      | /requests/register/registrationCurrentWeightPositive.json     | Trenutna težina mora biti pozitivna vrednost!            | 400    |
      | /requests/register/registrationCurrentWeightNull.json         | Trenutna težina ne može biti prazna!                     | 400    |
      | /requests/register/registrationTargetWeightPositive.json      | Ciljana težina mora biti pozitivna vrednost!             | 400    |
      | /requests/register/registrationTargetWeightNull.json          | Ciljana težina ne može biti prazna!                      | 400    |
      | /requests/register/registrationYearsOldNull.json              | Godine moraju biti pozitivna vrednost!                   | 400    |