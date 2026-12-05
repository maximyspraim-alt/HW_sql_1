package ru.netology.test;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.netology.data.AuthData;
import ru.netology.data.DbHelper;
import ru.netology.page.DashboardPage;
import ru.netology.page.LoginPage;
import ru.netology.page.VerificationPage;

import static com.codeborne.selenide.Selenide.open;

class LoginTest {

    private LoginPage loginPage;

    @BeforeEach
    void setUp() {
        open("http://localhost:9999");
        loginPage = new LoginPage();
    }

    @AfterAll
    static void tearDown() {
        DbHelper.cleanDatabase();
    }

    @Test
    void shouldLoginWithValidCredentials() {
        VerificationPage verificationPage = loginPage.login(AuthData.LOGIN, AuthData.PASSWORD);
        verificationPage.waitForVisible();

        String code = DbHelper.getVerificationCode(AuthData.LOGIN);
        DashboardPage dashboardPage = verificationPage.verify(code);
        dashboardPage.waitForDashboard();
    }
}