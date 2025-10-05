package tests;

import org.junit.jupiter.api.Test;

import static io.qameta.allure.Allure.step;


public class TestClass extends OpenBrowser {

        @Test
        public void textBoxPositiveTest () {
            String fullname = "Имя";
            String email = "Qa@qa.com";
            String currentAddress = "Москва, Холодильный переулок, 3";
            String permanentAddress = "Уфа, улица Ленина, 70";

            step("Заполнить поля: Full Name, Email, Current Address, Permanent Address", stepContext -> {
                textBoxPage.setUserName(fullname).setEmail(email).currentAddress(currentAddress).permanentPage(permanentAddress);
            });
            step("Нажать на кнопку «Submit»", stepContext -> {
                textBoxPage.submit();
            });
            step("Проверить, что данные в блоке сохранены корректно", stepContext -> {
                textBoxPage.verifyIsDataSavedCorrectly(fullname, email, currentAddress, permanentAddress);
            });
    }

        @Test
        public void textBoxWrongEmailTest () {
            String fullname = "Имя";
            String email = "Qaqa.com";
            String currentAddress = "Москва, Холодильный переулок, 3";
            String permanentAddress = "Уфа, улица Ленина, 70";

            step("Заполнить поля: Full Name, Email, Current Address, Permanent Address", stepContext -> {
                textBoxPage.setUserName(fullname).setEmail(email).currentAddress(currentAddress).permanentPage(permanentAddress);
            });
            step("Нажать на кнопку «Submit»", stepContext -> {
                textBoxPage.submit();
            });
            step("Проверить, что блок output не отобразился", stepContext -> {
                textBoxPage.verifyThatOutputIsNotVisible();
            });
    }
}

