package finalProject;

import com.codeborne.selenide.SelenideElement;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class ProductDetailPageStepDefinition {
    String WIN_AUTO;
    ProductDetailPage prodactDetailPage = new ProductDetailPage();

    @And("Get WIN auto on the product detail page")
    public void searchIdAuto() {
        prodactDetailPage.searchWINAuto();
    }

    @And("Click search field on the product detail page")
    public void clickSearchField() {
        prodactDetailPage.clickSearchField();
    }

    @And("Enter WIN auto in the field on the product detail page")
    public void enterWINAuto() {
        prodactDetailPage.enterWINAuto();
    }

    @And("Get new WIN of the founded auto on the product detail page")
    public void foundedWINAuto() {
        prodactDetailPage.foundedWINAuto();
    }

    @Then("Check search result auto by WIN on the product detail page")
    public void checkFoundedProduct() {
        prodactDetailPage.checkFoundedProduct();
    }

    @And("User click on the logo site from the product detail page")
    public void clickOnLogoButton() {
        prodactDetailPage.clickOnLogoButton();
    }

    @And("User clicks on the Look all options on the product detail page")
    public void clickOnLookAllButton() {
        prodactDetailPage.clickOnLookAllButton();
    }

    @Then("Verify extra options is open on the product detail page")
    public void checkExtraOptionOpen() {
        prodactDetailPage.checkExtraOptionOpen();
    }

    @And("User clicks on the \"Seller's suggestions\" button from the product detail page")
    public void sellerSuggestionButton() {
        prodactDetailPage.sellerSuggestionButton();
    }

    @And("User gets name of seller on the opened seller's page")
    public void sellerOpenedPage() {
        prodactDetailPage.sellerOpenedPage();
    }

    @And("User gets name of seller on the product detail page")
    public void sellerName() {
        prodactDetailPage.sellerName();
    }

    @Then("Verify seller's suggestions is displayed on the new tab")
    public void checkOpenSellerPage() {
        prodactDetailPage.checkOpenSellerPage();
    }

    @And("User check first photo is displayed on the product detail page")
    public void checkFirstPhotoDispayed() {
        prodactDetailPage.checkFirstPhotoDispayed();
    }

    @And("User clicks on the right arrow button on the photo on the product detail page")
    public void clickOnArrowPhoto() {
        prodactDetailPage.clickOnArrowPhoto();
    }

    @Then("Verify the next photo is displayed on the photo on the product detail page")
    public void checkNextPhotoDispayed() {
        prodactDetailPage.checkNextPhotoDispayed();
    }

    @And("User gets name of the car on product detail page")
    public void titleProductForFavoriteList() {
        prodactDetailPage.titleProductForFavoriteList();
    }

    @And("User clicks on the hart button on the product detail page")
    public void clickOnHartButton() {
        prodactDetailPage.clickOnHartButton();
    }

    @And("User clicks on the hart button on the top side on product detail page")
    public void clickOnTopHartButton() {
        prodactDetailPage.clickOnTopHartButton();
    }

    @Then("Verify adding car is displayed on the favorite list")
    public void checkAddingToFavoriteList() {
        prodactDetailPage.checkAddingToFavoriteList();
    }

    @And("User gets name of company on the product detail page")
    public void nameOfCompanyOnPDP() {
        prodactDetailPage.nameOfCompanyOnPDP();
    }

    @And("User click Company button on the product detail page")
    public void clickOnCompanyButton() {
        prodactDetailPage.clickOnCompanyButton();
    }

    @And("User gets Company name of the opened page")
    public void nameOfCompanyOpenedPage() {
        prodactDetailPage.nameOfCompanyOpenedPage();
    }

    @Then("Verify the page of the company opened is correct")
    public void checkOpenedCompanyPage() {
        prodactDetailPage.checkOpenedCompanyPage();
    }
}
