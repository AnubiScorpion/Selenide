package ru.netology;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Keys;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;



class CardDeliveryFormTest {
    public String generateDate(int days, String pattern){
        return LocalDate.now().plusDays(days).format(DateTimeFormatter.ofPattern(pattern));
    }


    @Test
    void shouldDeliverCard() {
        Selenide.open("http://localhost:9999");
        $( "[data-test-id='city'] input")
                .setValue("Москва");

        String planningDate = generateDate(5, "dd.MM.yyyy");
        $("[data-test-id='date'] input")
                .press(Keys.chord(Keys.SHIFT, Keys.HOME), Keys.DELETE);
        $("[data-test-id='date'] input")
                .setValue(planningDate);



        $("[data-test-id='name'] input")
                .setValue("Петров Иван");

        $("[data-test-id='phone'] input")
                .setValue("+79600000000");

        $( "[data-test-id='agreement']")
                .click();
        $$("[class=button__text]")
                .find(text("Забронировать"))
                .click();

        $("[data-test-id='notification']")
                .shouldBe(Condition.visible, Duration.ofSeconds(10));

        $("[data-test-id='notification'] .notification__title")
                .shouldHave(Condition.exactText("Успешно!"), Duration.ofSeconds(15));

        $("[data-test-id='notification'] .notification__content")
                .shouldHave(Condition.text("Встреча успешно забронирована на " + planningDate),
                        Duration.ofSeconds(15));

    }

}
