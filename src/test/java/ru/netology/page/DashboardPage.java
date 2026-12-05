package ru.netology.page;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.$;

public class DashboardPage {

    private final SelenideElement dashboardHeading = $("h2.heading");

    public void waitForDashboard() {
        dashboardHeading
                .shouldBe(Condition.visible, Duration.ofSeconds(15))
                .shouldHave(Condition.text("Личный кабинет"), Duration.ofSeconds(15));
    }
}