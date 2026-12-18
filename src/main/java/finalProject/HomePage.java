package finalProject;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import org.testng.Assert;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverConditions.url;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

public class HomePage {

    String TITLE_OPENED_COMPARE;

    public void openHomePage() {
        Selenide.open("https://auto.ria.com/uk/");
    }

    public void scrollDownToRecmendationList() {
        $$("[class=\"common-text ws-pre-wrap titleL\"]").get(3).isDisplayed();
    }

    public void clickFirstElement() {
        $$("[class=\"common-text ws-pre-wrap titleS\"]").first().click();
    }

    public void clickOnNewButton() {
        $$("[class=\"nav-link\"]").get(1).click();
    }

    public void checkOpenHomePage() {
        webdriver().shouldHave(url("https://auto.ria.com/uk/"));
    }

    public void scrollToMenuNews() {
        $("[id=\"newsTitle\"]").scrollTo().shouldBe(visible, Duration.ofSeconds(7));
    }

    public void clickOnActionButton() {
        $("[id=\"newsLinks5\"]").click();
    }

    public void clickOnAllForCarsButton() {
        $("[class=\"dropdown-arrow\"]").click();
    }

    public void scrollToFooterHomePage() {
        $("[href=\"/uk/compare/\"]").scrollTo().shouldBe(visible, Duration.ofSeconds(7));
    }

    public void clickOnCompareButtonOnFooter() {
        $("[href=\"/uk/compare/\"]").click();
    }

    public void clickForCompare() {
        $$("span.link").first().shouldBe(visible).click();
    }


    public void checkCompareOpenedPage() {
        webdriver().shouldHave(urlContaining("/compare/"));
        Assert.assertTrue(WebDriverRunner.url().contains("/compare/"));
    }

    public void selectPassengerCar() {
        $$("[class=\"event-none field-btn\"]").get(1).click();

    }

    public void selectPassengerCarDropDownMenu() {
        $$("[class=\"label-radio\"]").get(2).shouldBe(visible).click();
    }

    public void clickOnRegionFieldInFilter() {
        $("[type=\"search\"]").shouldBe(visible, Duration.ofSeconds(7)).click();

    }

    public void selectRegionInFilter() {
        $$("[class=\"label-checkbox\"]").get(23).shouldBe(visible).click();
    }

    public void clickApplyRegionButton() {
        $$("[class=\"size-large primary\"]").get(2).click();
    }

    public void clickOnFieldModelCar() {
        $("[class=\"select select-brand-model\"").click();

    }

    public void selectModelInFilter() {
        $("[class=\"label-radio\"]").shouldBe(visible).click();
    }

    public void clickApplyModelButton() {
        $$("[class=\"size-large primary\"]").get(1).click();
    }


    public void clickOnSearchButton() {
        $("[class=\"size-large primary\"]").shouldBe(visible, Duration.ofSeconds(10)).click();
    }

    public void clickOnLoginButton() {
        $("[aria-label=\"Увійти в кабінет\"]").click();
    }

    public void clickUsedCarButton() {
        $$("[class=\"common-text body\"]").get(1).shouldBe(visible, Duration.ofSeconds(7)).click();
    }

    public void clickNewCarButton() {
        $$("[class=\"common-text body\"]").get(2).shouldBe(visible, Duration.ofSeconds(7)).click();

    }

    public void clickOnRegionField() {

    }
}


