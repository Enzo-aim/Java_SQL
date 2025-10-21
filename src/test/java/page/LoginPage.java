package page;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import data.DataHelper;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.$;

public class LoginPage {
    private SelenideElement loginType = $("[data-test-id='login'] input");
    private SelenideElement passType = $("[data-test-id='password'] input");
    private SelenideElement button = $("[data-test-id='action-login']");
    private SelenideElement errorNotification = $("[data-test-id='error-notification'] .notification__content");

    public VerificationPage validLogin(DataHelper.AuthInfo authInfo) {
        loginType.setValue(authInfo.getLogin());
        passType.setValue(authInfo.getPassword());
        button.click();
        return new VerificationPage();
    }

    public void verifyErrorNotification() {
        errorNotification.shouldBe(Condition.visible, Duration.ofSeconds(10)).shouldHave(Condition.text("Ошибка! Неверно указан логин или пароль"));
    }


}
