Feature: Inventory Management

  Scenario: Sale reduces stock and triggers low stock alert
    Given the product "Gaming Laptop" by "Asus" has 6 units in stock
    When a sale of 2 units is made
    Then the current stock should be 4
    And a low stock alert should be sent

  Scenario: Sale fails due to insufficient stock
    Given the product "Headphones" by "Sony" has 5 units in stock
    When a sale of 10 units is attempted
    Then the sale should be rejected with an error
    And the stock should remain 5