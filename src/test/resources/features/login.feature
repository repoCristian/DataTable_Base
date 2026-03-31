#languaje:en

  Feature: login

    @CorrectCredentials
    Scenario Outline: insert user info
      Given the user open website
      #When the user sign in
      #|Username   |Pass   |
      #|<username> |<pass> |
      #Then the user should see products in the cart

      Examples:
        |username       |pass         |
        |standard_user  |secret_sauce |