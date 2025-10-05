package tests;

import pages.TextBoxPage;
import com.codeborne.selenide.WebDriverRunner;
import org.junit.jupiter.api.AfterEach;

import org.junit.jupiter.api.BeforeEach;

import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.logevents.SelenideLogger.step;

public class OpenBrowser {

    TextBoxPage textBoxPage = new TextBoxPage();

    @BeforeEach
    public void baseUrl(){
        step("Перейти на https://demoqa.com/", () -> {
            open("https://demoqa.com/text-box");
            WebDriverRunner.getWebDriver().manage().window().maximize();
        });
    }

    @AfterEach
    public void closeBrowser(){
        WebDriverRunner.getWebDriver().quit();
    }
}
