package tests;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.logevents.SelenideLogger;
import data.DataGenerator;
import data.DeliveryInfo;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Keys;

import java.time.Duration;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class DeliveryTest {

    @BeforeEach
    void setup() {
        // Листенер: интеграция Allure с Selenide
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(false));

        open("http://localhost:9999");
        AllureHelper.screenshot("Открыли форму");
    }

    @AfterEach
    void tearDown() {
        SelenideLogger.removeListener("AllureSelenide");
    }

    private void fillForm(DeliveryInfo info) {
        $("[data-test-id=city] input").setValue(info.getCity());

        $("[data-test-id=date] input")
                .press(Keys.chord(Keys.SHIFT, Keys.HOME), Keys.BACK_SPACE)
                .setValue(info.getDate());

        $("[data-test-id=name] input").setValue(info.getName());
        $("[data-test-id=phone] input").setValue(info.getPhone());
        $("[data-test-id=agreement]").click();

        AllureHelper.screenshot("Форма заполнена");

        $$("button").filter(text("Запланировать")).first().click();
    }

    @Test
    void shouldOfferToReplanWhenDateChanged() {
        DeliveryInfo info = DataGenerator.getDeliveryInfo();
        fillForm(info);

        $("[data-test-id=success-notification]").shouldBe(visible)
                .shouldHave(text("Встреча успешно запланирована на " + info.getDate()));
        AllureHelper.screenshot("Первое планирование успешно");

        $("[data-test-id=success-notification] .notification__content").click();

        String newDate = DataGenerator.getNewDate();

        $("[data-test-id=date] input")
                .press(Keys.chord(Keys.SHIFT, Keys.HOME), Keys.BACK_SPACE)
                .setValue(newDate);
        $$("button").filter(text("Запланировать")).first().click();

        SelenideElement replanButton = $("[data-test-id=replan-notification] .button__text");
        replanButton.shouldBe(visible).click();
        AllureHelper.screenshot("Подтвердили перепланирование");

        $("[data-test-id=success-notification]")
                .shouldBe(visible, Duration.ofSeconds(5))
                .shouldHave(text("Встреча успешно запланирована на " + newDate));
        AllureHelper.screenshot("Перепланирование успешно");
    }
}