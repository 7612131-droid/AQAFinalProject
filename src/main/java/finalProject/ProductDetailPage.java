package finalProject;

import com.codeborne.selenide.SelenideElement;
import org.testng.Assert;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class ProductDetailPage {
    String WIN_AUTO;
    String FOUND_WIN_AUTO;
    String SELLER_NAME;
    String SELLER_NAME_PAGE;

    String NAME_OF_COMPANY_PDP;
    String NAME_OF_COMPANY_OPENED_PAGE;
    String TITLE_ELEMENT_FOR_FAVORITE;


    public void clickLogoButton() {
        $("[class=\"logo\"]").click();
    }

    public String searchWINAuto() {
        WIN_AUTO = $("[id=\"badgesVin\"]").scrollTo().shouldBe(visible, Duration.ofSeconds(7)).getText();
        return WIN_AUTO;
    }

    public void enterWINAuto() {
        $("[type=\"text\"]").shouldBe(visible).setValue(WIN_AUTO).pressEnter();
    }

    public void clickSearchField() {
        $("div.ai-search").click();
    }

    public String foundedWINAuto() {
        FOUND_WIN_AUTO = $("[class=\"common-badge strokeContrast medium\"]").scrollTo().shouldBe(visible, Duration.ofSeconds(7)).getText();
        return FOUND_WIN_AUTO;
    }

    public void checkFoundedProduct() {
        Assert.assertEquals(FOUND_WIN_AUTO, WIN_AUTO);
    }

    public void clickOnLogoButton() {
        $("[class=\"logo\"]").click();
    }

    public void clickOnLookAllButton() {
        $$("[class=\"size-large secondary\"]").first().shouldBe(visible, Duration.ofSeconds(7)).scrollTo().click();
    }

    public void checkExtraOptionOpen() {
        SelenideElement button = $$("[class=\"common-text ws-pre-wrap action\"]").get(2).shouldBe(visible, Duration.ofSeconds(7));
        Assert.assertTrue(button.isDisplayed());
    }

    public void sellerName() {
        SELLER_NAME = $$("[class=\"seller_info_autosalon-title\"]").get(1).shouldBe(visible, Duration.ofSeconds(7)).getText();
    }

    public void sellerSuggestionButton() {
        $$("[class=\"i-flex f-center gap-4 unlink goToAutosalon\"]").get(1).shouldBe(visible, Duration.ofSeconds(7)).click();
        switchTo().window(1);
    }

    public void sellerOpenedPage() {

        SELLER_NAME_PAGE = $("[class=\"salon-head_title bold\"]").shouldBe(visible, Duration.ofSeconds(7)).getText();
    }

    public void checkOpenSellerPage() {
        String actualSellerName = SELLER_NAME_PAGE.replace("Автосалон ", "").trim();
        Assert.assertEquals(actualSellerName, SELLER_NAME);
    }

    public void checkFirstPhotoDispayed() {
        SelenideElement photo1 = $$("[class=\"image-gallery-slide loading-car\"]").get(0).shouldBe(visible, Duration.ofSeconds(7));
        Assert.assertTrue(photo1.isDisplayed());
    }

    public void clickOnArrowPhoto() {
        $("[id=\"photo-right\"]").shouldBe(visible, Duration.ofSeconds(7)).click();
    }

    public void checkNextPhotoDispayed() {
        SelenideElement photo2 = $$("[class=\"image-gallery-slide loading-car\"]").get(1).shouldBe(visible, Duration.ofSeconds(7));
        Assert.assertTrue(photo2.isDisplayed());
    }

    public void titleProductForFavoriteList() {

        TITLE_ELEMENT_FOR_FAVORITE = $("[id=\"sideTitleTitle\"]").shouldBe(visible, Duration.ofSeconds(7)).getText();
    }

    public void clickOnHartButton() {
        $("[id=\"notepadAdd\"]").shouldBe(visible, Duration.ofSeconds(7)).click();
    }

    public void clickOnTopHartButton() {
        $$("a.ghost").first().shouldBe(visible, Duration.ofSeconds(7)).click();
    }

    public void checkAddingToFavoriteList() {
        String titleAddingProduct = $$("a.size18").get(1).shouldBe(visible, Duration.ofSeconds(7)).getText();
        Assert.assertEquals(titleAddingProduct, TITLE_ELEMENT_FOR_FAVORITE);
    }

    public void nameOfCompanyOnPDP() {
        NAME_OF_COMPANY_PDP = $$("[class=\"size20 overflowed link\"]").get(2).shouldBe(visible, Duration.ofSeconds(7)).getText();
    }

    public void clickOnCompanyButton() {
        $$("[class=\"link--line w500\"]").get(4).shouldBe(visible, Duration.ofSeconds(7)).click();
    }

    public void nameOfCompanyOpenedPage() {
        switchTo().window(1, Duration.ofSeconds(8));
        NAME_OF_COMPANY_OPENED_PAGE = $("[class=\"salon-head_title bold\"]").shouldBe(visible, Duration.ofSeconds(7)).getText();
    }

    public void checkOpenedCompanyPage() {
        Assert.assertEquals(NAME_OF_COMPANY_OPENED_PAGE, NAME_OF_COMPANY_PDP);
    }
}
