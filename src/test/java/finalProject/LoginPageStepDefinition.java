package finalProject;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class LoginPageStepDefinition {
    LoginPage loginPage = new LoginPage();

    @And("User accepts cookies if banner is shown")
    public void acceptCoockies() {
        loginPage.acceptCoockies();
    }

    @And("User scroll to the registration form on the login page")
    public void scrollToRegisterForm() {
        loginPage.scrollToRegisterForm();
    }

    @And("User click on the registration button on the login page")
    public void clickOnRegisterButton() {
        loginPage.clickOnRegisterButton();
    }

    @And("Get title open form on the login page")
    public void titleRegisterForm() {
        loginPage.titleRegisterForm();
    }

    @Then("The registration form title is  displayed on the login page")
    public void checkOpenRegisterForm() {
        loginPage.checkOpenRegisterForm();
    }

    @And("User click on the text field for phone number on the login page")
    public void clickOnEmailField() {
        loginPage.clickOnEmailField();
    }

    @And("User is writing \"Login page\" in the text email field on the login page")
    public void textForEmail() {
        loginPage.textForEmail();
    }

    @And("User gets text error message")
    public void textErrorMessageEmailForm() {
        loginPage.textErrorMessageEmailForm();
    }


    @Then("Verify error message is displayed")
    public void checkErrorMessage() {
        loginPage.checkErrorMessage();
    }

}
