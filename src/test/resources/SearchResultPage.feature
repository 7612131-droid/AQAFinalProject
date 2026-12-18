Feature: Verify functionality on the search result page

  Scenario:Verify Clear all button in the search filter
    Given User opens home page
    When User accepts cookies if banner is shown
    And User click on the field region in the filter on the home page
    And User selects on the Kiiv region from the drop down list on the home page
    And User click apply region button in the filter on the home page
    And User click on the field model in the filter on the home page
    And User selects on the Audi model in the filter on the home page
    And User click apply model button in the filter on the home page
    And User clicks on the "Clean all" button on the search result page
    Then Verify filter row is empty

  Scenario:Verify search auto by years from the filter on the search result page
    Given User opens home page
    When User accepts cookies if banner is shown
    And User clicks on the search button in the filter on the home page
    And User click on years field on the search result page
    And User select on the first point From 2026 button from drop down list on the search result page
    And User select on the second point To 2026 button from drop down list on the search result page
    And User clicks on the apply button on the search result page
    Then Verify 2026 in the each elements displayed of the search result page


  Scenario: Verify search result by region on the search result page
    Given User opens home page
    When User clicks "New cars" on the navigation menu on top home page
    And User accepts cookies if banner is shown
    And User click on the field region in the filter on the home page
    And User selects on the Kiiv region from the drop down list on the home page
    And User clicks on the apply button on the search result page
    And User clicks on the search button in the filter on the home page
    Then Verify Kiiv in the each elements displayed of the search result page




