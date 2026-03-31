Feature: add product to cart

  Background:
    Given the user open website

  @happyPath
  Scenario Outline: checkout flow
    When the user sign in
      | Username   | Pass   |
      | <username> | <pass> |
    And the user adds products to checkout
    And the user make payment
      | Firstname   | Lastname   | ZipCode   |
      | <firstname> | <lastname> | <zipCode> |
    Then the user should see thanks message

    Examples:
      | username      | pass          | firstname | lastname | zipCode |
      | standard_user | secret_sauce  | John      | Doe      | 0000    |