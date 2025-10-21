package page;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.$;

public class VerificationPage {
    private SelenideElement codeType = $("[data-test-id=\"code\"] input");
    private SelenideElement button = $("[data-test-id=\"action-verify\"]");
    private SelenideElement errorNotification = $("[data-test-id=\"error-notification\"] .notification__content");


    public void errorNotificationVisible() {
        errorNotification.shouldBe(Condition.visible, Duration.ofSeconds(4)).shouldHave(Condition.text("Ошибка! Неверно указан код! Попробуйте ещё раз."));

    }

    public void verifyButtonClick(String verificationCode) {
        codeType.setValue(verificationCode);
        button.click();
    }

    public DashboardPage validVerify(String verificationCode) {
        verifyButtonClick(verificationCode);
        return new DashboardPage();
    }

}

