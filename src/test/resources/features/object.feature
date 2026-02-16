Feature: Java API Webservice Automation

  Scenario: Verify an item can be created
    Given an object is created with name "Apple MacBook Pro 16", cpu "Intel Core i9", price 1849.99
    Then the response status should be 200
    And the object name should be "Apple MacBook Pro 16"

  Scenario: Ability to return an item
    Given an object is created with name "iPhone 15", cpu "A17", price 1200
    When the created object is retrieved
    Then the response status should be 200
    And the object name should be "iPhone 15"

  Scenario: Ability to list multiple items
    When all objects are requested
    Then the response status should be 200
    And the response list should not be empty

  Scenario: Negative - Invalid object id
    When an invalid object id is requested
    Then the response status should be 404
