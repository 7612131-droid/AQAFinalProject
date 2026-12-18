package finalProject;

import org.testng.Assert;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class SearchResultPage {
    String TITLE_ACTION;
    String TITLE_AUTO_SERVISES;

    public void clickFoundByWINElement() {

        $("[class=\"common-text size-16-20 titleS fw-bold mb-4\"]").click();
    }

    public void clickOnFirstNewAuto() {
        $$("[class=\"title\"]").first().scrollTo().shouldBe(visible).click();
    }

    public String nameOfActionPage() {
        TITLE_ACTION = $("[class=\"news-head-title\"]").getText();
        return TITLE_ACTION;
    }

    public void checkOpenActionPage() {
        Assert.assertEquals(TITLE_ACTION, "Акції На правах реклами");
    }

    public void clickCatalogAutoServise() {
        $("[onclick=\"_gaq.push(['_trackEvent', 'all_for_auto', 'Click_on_autoservice', 'Want_to_sell'])\"]").shouldBe(visible, Duration.ofSeconds(7)).click();
    }

    public String titleAutoServieseList() {
        TITLE_AUTO_SERVISES = $("[class=\"m-padding mb-15\"]").getText();
        return TITLE_AUTO_SERVISES;
    }

    public void checkOpeningPageAutoServiseList() {
        Assert.assertEquals(TITLE_AUTO_SERVISES, "Станції технічного обслуговування\n" +
                "2 100+ пропозицій");
    }

    public void cleanAllFilterButton() {
        $("[class=\"size-small elevated\"]").shouldBe(visible).click();
    }

    public void checkCleanedFilter() {
        String text = $("[class=\"common-text ws-pre-wrap footnote\"]").getText();
        Assert.assertNotEquals(text, "Chips container is not empty");

//        Assert.assertFalse($$("[class=\"size-small elevated\"]").get(0).isDisplayed());
    }

    public void firstProductUsedCar() {
        $("[class=\"structure-row mb-8\"]").click();
    }

    public void firstProductNewCar() {
        $("[class=\"proposition_area\"]").shouldBe(visible, Duration.ofSeconds(10)).click();
    }

    public void clickOnYearsButton() {
        $$("[class=\"select-head\"]").get(5).shouldBe(visible, Duration.ofSeconds(10)).click();

    }

    public void selectFirstYearPoint() {
        $("[for=\"gte2026\"]").scrollTo().shouldBe(visible, Duration.ofSeconds(10)).click();
    }

    public void selectSecondYearPoint() {
        $("[for=\"lte-2026\"]").shouldBe(visible, Duration.ofSeconds(10)).click();
    }

    public void clickOnApplyYearsButton() {
        $("[class=\"size-large primary\"]").scrollTo().shouldBe(visible, Duration.ofSeconds(10)).click();
    }

    public void checkYearInEachItem() {
        $$("[class=\"common-text size-16-20 titleS fw-bold mb-4\"]").forEach(element ->
                element.shouldHave(text("2026")));
    }

    public void checkRegionSearchResult() {

        $$("[class=\"overflowed\"]").forEach(element ->
                element.shouldHave(text("2026")));
    }
}
