package test;

import com.codeborne.selenide.Configuration;
import data.DataHelper;
import data.DataMySql;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.firefox.FirefoxOptions;
import page.LoginPage;

import static com.codeborne.selenide.Selenide.open;
import static data.DataMySql.cleanDatabase;

public class SqlTest {
    @BeforeAll
    static void setup() {
        Configuration.browser = "firefox";
        Configuration.browserSize = "1920x1080";

        FirefoxOptions options = new FirefoxOptions();
        //Отключение менеджера паролей и всплывающих окон
        options.addPreference("signon.rememberSignons", false);
        options.addPreference("signon.autologin.proxy", false);
        options.addPreference("signon.privateBrowsingCaptureProfiles", false);
        options.addPreference("network.auth.use-sspi", false);
        options.addPreference("security.insecure_field_warning.contextual.enabled", false);
        options.addPreference("dom.disable_beforeunload", true);
        options.addPreference("browser.popups.showPopupBlocker", false);
        options.addPreference("dom.webnotifications.enabled", false);
        Configuration.browserCapabilities = options;
    }

    @AfterAll
    public static void tearDown() {
        cleanDatabase();
    }
    //Успешная аторизация
    @Test
    public void successLogin() {
        var loginPage = open("http://localhost:9999/", LoginPage.class);
        var authInfo = DataHelper.getAutoInfo();
        var verificationPage = loginPage.validLogin(authInfo);
        var verificationCode = DataMySql.getVerificationCode();
        verificationPage.validVerify(verificationCode.getCode());
    }
    //
    @Test
    public void randomError() {
        var loginPage = open("http://localhost:9999/", LoginPage.class);
        var authInfo = DataHelper.getAutoInfoRandom();
        loginPage.validLogin(authInfo);
        loginPage.verifyErrorNotification();

    }
    //
    @Test
    public void randomCodeError() {
        var loginPage = open("http://localhost:9999/", LoginPage.class);
        var authInfo = DataHelper.getAutoInfo();
        var verificationPage = loginPage.validLogin(authInfo);
        var verificationCode = DataHelper.verificationCodeGenerate();
        verificationPage.verifyButtonClick(verificationCode.getCode());
        verificationPage.errorNotificationVisible();

    }

}
