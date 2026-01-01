@ZigZag

Feature: I want filter products using stylesize checkbox
  @ProductStyleSize
  Scenario: Style Size validation
    Given I want to open Google chrome browser
    And I enter the url "https://int.zigzag.lk/collections/blazers-jackets?" in the address bar
    Then I go to Style Size filter
    And I click on XXL size
    And I check XXL size is checked
    And I want to close browser

    

