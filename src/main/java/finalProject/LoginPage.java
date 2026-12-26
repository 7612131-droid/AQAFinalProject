package finalProject;

import com.codeborne.selenide.SelenideElement;
import org.testng.Assert;

import java.time.Duration;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class LoginPage {
    String TITLE_REGISTER_FORM;
    String TEXT_FOR_EMAIL_FIELD;

    String TEXT_ERROR_MESSAGE_EMAIL_FORM;

    public void acceptCoockies() {
        SelenideElement accept = $("[class=\"size-large conversion\"]");
        if (accept.is(visible, Duration.ofSeconds(7))) {
            accept.click();
        }
    }

    public void scrollToRegisterForm() {
        switchTo().frame($("iframe[src*='iframe-ria-login']"));
        $("[href*='iframe-ria-login/registration']")
                .shouldBe(visible, Duration.ofSeconds(7))
                .scrollIntoView(true);
    }

    public void clickOnRegisterButton() {
        switchTo().defaultContent();
        SelenideElement frame = $("[id=\"login_frame\"]");
        frame.shouldBe(visible, Duration.ofSeconds(10));
        switchTo().frame(frame);
        $("[class=\"login-link text-c\"]")
                .shouldBe(visible, Duration.ofSeconds(7)).scrollTo()
                .click();
    }

    public void titleRegisterForm() {
        switchTo().defaultContent();
        TITLE_REGISTER_FORM = $("#heading_login_frame").shouldHave(text("Реєстрація"), Duration.ofSeconds(7)).scrollIntoView(true).getText();

    }

    public void checkOpenRegisterForm() {
        Assert.assertEquals(TITLE_REGISTER_FORM, "Реєстрація на сайті AUTO.RIA");
    }

    public void clickOnEmailField() {
        SelenideElement frame = $("#login_frame");
        frame.shouldBe(visible, Duration.ofSeconds(10));
        switchTo().frame(frame);
        $("[id=\"emailloginform-email\"]").shouldBe(visible, Duration.ofSeconds(7)).click();
    }

    public void textForEmail() {
        String TEXT_FOR_EMAIL_FIELD = "Login page";
        $("#emailloginform-email").setValue(TEXT_FOR_EMAIL_FIELD).pressEnter();
    }

    public void textErrorMessageEmailForm() {
        TEXT_ERROR_MESSAGE_EMAIL_FORM = $("[class=\"error login-link\"]").shouldBe(visible, Duration.ofSeconds(7))
                .getText();
    }

    public void checkErrorMessage() {
        Assert.assertEquals(TEXT_ERROR_MESSAGE_EMAIL_FORM, "Значення" + "«" + TEXT_FOR_EMAIL_FIELD + "»" + "не є правильною email адресою.");
    }


}
