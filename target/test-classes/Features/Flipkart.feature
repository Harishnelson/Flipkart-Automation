Feature: Flipkart Mobile Search

  Scenario: Capture first mobile details
    Given I launch the Flipkart website
    When I search for "Realme mobile"
    Then I capture the first mobile details
    And I store them in Excel
    And I print them in console table format
