Feature: Verify functionality on the login page

  Scenario:Verify error message for invalid phone number format in the phone/email field on the login page
    Given User opens home page
    When User clicks on the login button on the top side of the home page
    And  User accepts cookies if banner is shown
    And User click on the text field for phone number on the login page
    And User is writing "Login page" in the text email field on the login page
    And User gets text error message
    Then Verify error message is displayed


  Scenario:Verify functionality registration button on the login page
    Given User opens home page
    When User clicks on the login button on the top side of the home page
    And  User accepts cookies if banner is shown
    And User scroll to the registration form on the login page
    And User click on the registration button on the login page
    And Get title open form on the login page
    Then The registration form title is  displayed on the login page


