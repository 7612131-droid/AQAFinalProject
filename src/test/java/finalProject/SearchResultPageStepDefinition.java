package finalProject;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.testng.Assert;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class SearchResultPageStepDefinition {
    SearchResultPage searchResultPage = new SearchResultPage();

    @And("Click on the searched product element on the search result page")
    public void clickFoundByWINElement() {
        searchResultPage.clickFoundByWINElement();

    }

    @And("User click on the first product element on the search result page")
    public void clickOnFirstNewAuto() {
        searchResultPage.clickOnFirstNewAuto();
    }

    @And("User get name of the opening page")
    public void nameOfActionPage() {
        searchResultPage.nameOfActionPage();
    }

    @Then("Verify the Actions page opened is correct")
    public void checkOpenActionPage() {
        searchResultPage.checkOpenActionPage();
    }

    @And("User select on Catalog Auto Servise stations button from the search result page")
    public void clickCatalogAutoServise() {
        searchResultPage.clickCatalogAutoServise();
    }

    @And("Get title opening page of servises")
    public void titleAutoServieseList() {
        searchResultPage.titleAutoServieseList();
    }

    @Then("Verify title opening page shoud be Auto servise")
    public void checkOpeningPageAutoServiseList() {
        searchResultPage.checkOpeningPageAutoServiseList();
    }

    @And("User clicks on the \"Clean all\" button on the search result page")
    public void cleanAllFilterButton() {
        searchResultPage.cleanAllFilterButton();
    }

    @Then("Verify filter row is empty")
    public void checkCleanedFilter() {
        searchResultPage.checkCleanedFilter();

    }

    @And("User clicks on the first item in the used cars list on the search result page")
    public void firstProductUsedCar() {
        searchResultPage.firstProductUsedCar();
    }

    @And("User clicks on the first item in the new cars list on the search result page")
    public void firstProductNewCar() {
        searchResultPage.firstProductNewCar();
    }

    @And("User click on years field on the search result page")
    public void clickOnYearsButton() {
        searchResultPage.clickOnYearsButton();
    }

    @And("User select on the first point From 2026 button from drop down list on the search result page")
    public void selectFirstYearPoint() {
        searchResultPage.selectFirstYearPoint();
    }

    @And("User select on the second point To 2026 button from drop down list on the search result page")
    public void selectSecondYearPoint() {
        searchResultPage.selectSecondYearPoint();
    }

    @And("User clicks on the apply button on the search result page")
    public void clickOnApplyYearsButton() {
        searchResultPage.clickOnApplyYearsButton();
    }

    @Then("Verify 2026 in the each elements displayed of the search result page")
    public void checkYearInEachItem() {
        searchResultPage.checkYearInEachItem();
    }

    @Then("Verify Kiiv in the each elements displayed of the search result page")
    public void checkRegionSearchResult() {
        searchResultPage.checkRegionSearchResult();
    }
}
