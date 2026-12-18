package finalProject;

import finalProject.HomePage;
import org.testng.annotations.Test;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$;

public class HomePageStepDefinition {
    HomePage homePage = new HomePage();

    @Given("User opens home page")
    public void verifySearchField() {
        homePage.openHomePage();

    }

    @When("Scroll down till  visible Recomendation list on the home page")
    public void scrollToRecomendationList() {
        homePage.scrollDownToRecmendationList();
    }


    @And("Click the first product element from the recmendation list on the home page")
    public void clickFirstElement() {
        homePage.clickFirstElement();
    }

    @When("User click on the new auto button on the navigated menu on the home page")
    public void clickOnNewButton() {
        homePage.clickOnNewButton();
    }

    @Then("Verify home page open is correct")
    public void checkOpenHomePage() {
        homePage.checkOpenHomePage();
    }

    @When("User scroll down to \"News about Auto\" on the home page")
    public void scrollToMenuNews() {
        homePage.scrollToMenuNews();
    }

    @And("User click on the Actions button from the menu \"News about Auto\" on the home page")
    public void clickOnActionButton() {
        homePage.clickOnActionButton();
    }

    @When("User click on \"All for cars\" batton in the navigated menu on the home page")
    public void clickOnAllForCarsButton() {
        homePage.clickOnAllForCarsButton();
    }

    @When("User scroll down to the footer of the home page")
    public void scrollToFooterHomePage() {
        homePage.scrollToFooterHomePage();
    }

    @And("User click on the compare button of the Servises menu on the home page")
    public void clickOnCompareButtonOnFooter() {
        homePage.clickOnCompareButtonOnFooter();
    }

    @And("User clicks on the first proposition for compare on the search result page")
    public void clickForCompare() {
        homePage.clickForCompare();
    }

    @Then("Verify the opened page is correct open")
    public void checkCompareOpenedPage() {
        homePage.checkCompareOpenedPage();
    }


    @And("User click on the field region in the filter on the home page")
    public void clickOnRegionFieldInFilter() {
        homePage.clickOnRegionFieldInFilter();
    }

    @And("User selects on the Kiiv region from the drop down list on the home page")
    public void selectRegionInFilter() {
        homePage.selectRegionInFilter();
    }

    @And("User click apply region button in the filter on the home page")
    public void clickApplyRegionButton() {

    }


    @And("User click on the field model in the filter on the home page")
    public void clickOnFieldModelCar() {
        homePage.clickOnFieldModelCar();
    }

    @And("User selects on the Audi model in the filter on the home page")
    public void selectModelInFilter() {
        homePage.selectModelInFilter();
    }

    @And("User click apply model button in the filter on the home page")
    public void clickApplyModelButton() {
        homePage.clickApplyModelButton();
    }


    @And("User clicks on the search button in the filter on the home page")
    public void clickOnSearchButton() {
        homePage.clickOnSearchButton();
    }


    @When("User clicks on the login button on the top side of the home page")
    public void clickOnLoginButton() {
        homePage.clickOnLoginButton();
    }

    @When("User clicks \"Used cars\" on the navigation menu on top home page")
    public void clickUsedCarButton() {
        homePage.clickUsedCarButton();
    }

    @When("User clicks \"New cars\" on the navigation menu on top home page")
    public void clickNewCarButton() {
        homePage.clickNewCarButton();
    }

    @And("User clicks on the region field in the filter on the home page")
    public void clickOnRegionField() {

    }
}
