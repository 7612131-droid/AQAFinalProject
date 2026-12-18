Feature: Verify functionality on the Home Page

  Scenario:Verify search by WIN auto from home page
    Given User opens home page
    When Scroll down till  visible Recomendation list on the home page
    And Click the first product element from the recmendation list on the home page
    And Get WIN auto on the product detail page
    And Click search field on the product detail page
    And  Enter WIN auto in the field on the product detail page
    And Click on the searched product element on the search result page
    And Get new WIN of the founded auto on the product detail page
    Then Check search result auto by WIN on the product detail page

  Scenario: Verify loading home page after clicking logo site after several actions
    Given User opens home page
    When User click on the new auto button on the navigated menu on the home page
    And User click on the first product element on the search result page
    And User click on the logo site from the product detail page
    Then Verify home page open is correct

  Scenario: Verify functionality Actons button in the navigation menu "News about Auto"
    Given User opens home page
    When User scroll down to "News about Auto" on the home page
    And User click on the Actions button from the menu "News about Auto" on the home page
    And User get name of the opening page
    Then Verify the Actions page opened is correct

  Scenario:  Verify functionality search list of Auto Servise station on the home page
    Given User opens home page
    When User click on "All for cars" batton in the navigated menu on the home page
    And User select on Catalog Auto Servise stations button from the search result page
    And Get title opening page of servises
    Then Verify title opening page shoud be Auto servise

  Scenario: Verify compare auto button in the servises menu on the footer of home page
    Given User opens home page
    When User scroll down to the footer of the home page
    And User click on the compare button of the Servises menu on the home page
    And User clicks on the first proposition for compare on the search result page
    Then Verify the opened page is correct open


