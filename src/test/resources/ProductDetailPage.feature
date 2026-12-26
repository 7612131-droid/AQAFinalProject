Feature: Verify functionality on the product detail page

  Scenario:Verify Look all characteristics button from the product detail page
    Given User opens home page
    When User clicks "Used cars" on the navigation menu on top home page
    And User clicks on the search button in the filter on the home page
    And User clicks on the first item in the used cars list on the search result page
    And User clicks on the Look all options on the product detail page
    Then Verify extra options is open on the product detail page


  Scenario:Verify user can see all advertisement after clicking "Seller's suggestions" button on the product detail page
    Given User opens home page
    When User accepts cookies if banner is shown
    And User clicks "New cars" on the navigation menu on top home page
    And User clicks on the search button in the filter on the home page
    And User clicks on the first item in the new cars list on the search result page
    And User gets name of seller on the product detail page
    And User clicks on the "Seller's suggestions" button from the product detail page
    And User gets name of seller on the opened seller's page
    Then Verify seller's suggestions is displayed on the new tab

  Scenario:Verify user can swipe photo of the auto on the product detail page
    Given User opens home page
    When User clicks "New cars" on the navigation menu on top home page
    And User accepts cookies if banner is shown
    And User clicks on the search button in the filter on the home page
    And User clicks on the first item in the new cars list on the search result page
    And User check first photo is displayed on the product detail page
    And User clicks on the right arrow button on the photo on the product detail page
    Then Verify the next photo is displayed on the photo on the product detail page


  Scenario:Verify user can add product element to the favorite list from the product detail page
    Given User opens home page
    When User clicks "Used cars" on the navigation menu on top home page
    And User accepts cookies if banner is shown
    And User clicks on the search button in the filter on the home page
    And User clicks on the first item in the used cars list on the search result page
    And User gets name of the car on product detail page
    And User clicks on the hart button on the product detail page
    And User clicks on the hart button on the top side on product detail page
    Then Verify adding car is displayed on the favorite list

  Scenario: Verify user can see information about company after clicking Company button on the product detail page
    Given User opens home page
    When User accepts cookies if banner is shown
    And User clicks "New cars" on the navigation menu on top home page
    And User clicks on the search button in the filter on the home page
    And User clicks on the first item in the new cars list on the search result page
    And User gets name of company on the product detail page
    And User click Company button on the product detail page
    And User gets Company name of the opened page
    Then Verify the page of the company opened is correct
