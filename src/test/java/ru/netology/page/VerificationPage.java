package ru.netology.page;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.$;

public class VerificationPage {

    private final SelenideElement codeInput = $("[data-test-id='code'] input");
    private final SelenideElement verifyButton = $("[data-test-id='action-verify']");

    public VerificationPage waitForVisible() {
        codeInput.shouldBe(Condition.visible, Duration.ofSeconds(10));
        return this;
    }

    public DashboardPage verify(String code) {
        codeInput.setValue(code);
        verifyButton.click();
        return new DashboardPage();
    }
}