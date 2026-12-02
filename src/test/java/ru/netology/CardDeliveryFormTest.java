package ru.netology;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Keys;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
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
                .shouldBe(visible)
                .setValue("Москва");

        String planningDate = generateDate(5, "dd.MM.yyyy");
        $("[data-test-id='date'] input")
                .press(Keys.chord(Keys.SHIFT, Keys.HOME), Keys.DELETE);
        $("[data-test-id='date'] input")
                .shouldBe(visible)
                .setValue(planningDate);



        $("[data-test-id='name'] input")
                .should(visible)
                .setValue("Петров Иван");

        $("[data-test-id='phone'] input")
                .should(visible)
                .setValue("+79600000000");

        $( "[data-test-id='agreement']")
                .click();
        $$("[class=button__text]")
                .find(text("Забронировать"))
                .click();

        $( "[data-test-id='agreement']")
                .should(visible);

    }

}
