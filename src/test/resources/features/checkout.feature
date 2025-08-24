Feature: Calculate total cost of a shopping basket
  As a customer
  I want to calculate the total cost of my shopping basket
  So that I know how much I need to pay

  Background:
    Given I have a shopping basket

  Scenario: Calculate the cost of a basket with no items
    When I check the total cost
    Then the total cost should be 0p

  Scenario: Calculate the cost of a basket with a single Apple
    When I add "Apple" to the basket
    And I check the total cost
    Then the total cost should be 35p

  Scenario: Calculate the cost of multiple items without offers
    Given I add "Apple" to the basket
    And I add "Apple" to the basket
    And I add "Banana" to the basket
    When I check the total cost
    Then the total cost should be 90p

  Scenario: Calculate the cost of a mixed basket with offers
    Given I add "Apple" to the basket
    And I add "Melon" to the basket
    And I add "Melon" to the basket
    And I add "Lime" to the basket
    And I add "Lime" to the basket
    And I add "Lime" to the basket
    When I check the total cost
    Then the total cost should be 115p

  Scenario Outline: Calculate the cost of Melons with 'buy one get one free' offer
    When I add <count> "Melon" to the basket
    And I check the total cost
    Then the total cost should be <expected_cost>p

    Examples:
      | count | expected_cost |
      | 1     | 50            |
      | 2     | 50            |
      | 3     | 100           |
      | 4     | 100           |
      | 5     | 150           |

  Scenario Outline: Calculate the cost of Limes with 'three for the price of two' offer
    When I add <count> "Lime" to the basket
    And I check the total cost
    Then the total cost should be <expected_cost>p

    Examples:
      | count | expected_cost |
      | 1     | 15            |
      | 2     | 30            |
      | 3     | 30            |
      | 4     | 45            |
      | 5     | 60            |
      | 6     | 60            |
