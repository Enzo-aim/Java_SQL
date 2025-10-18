package data;

import com.github.javafaker.Faker;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Value;

import java.util.Locale;

public class DataHelper {
    private static Faker faker = new Faker(new Locale("en"));

    private DataHelper() {
    }

    @Value
    public static class AuthInfo {
        private String login;
        private String password;
    }

    //создание обьекта с зарегистрированными данными
    public static AuthInfo getAutoInfo() {
        return new AuthInfo("vasya", "qwerty123");
    }

    // генерация случайного логина
    private static String generateLogin() {
        return faker.elderScrolls().firstName();
    }

    //генерация пароля
    public static String generatePassword() {
        return faker.internet().password();
    }

    //создание обьекта с случайными данными
    public static AuthInfo getAutoInfoRandom() {
        return new AuthInfo(generateLogin(), generatePassword());
    }

    // обьект содержаший код
    @Value
    public static class VerificationCode {
        String code;
    }

    // создание обьекта с случайнным кодом
    public static VerificationCode verificationCodeGenerate() {
        return new VerificationCode(faker.numerify("######"));
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class AuthCode {
        private String id;
        private String user_id;
        private String code;
        private String created;
    }

}

