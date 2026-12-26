package ru.lab.selenium;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.lab.selenium.pages.LoginPage;
import ru.lab.selenium.pages.SecureAreaPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LoginTest extends BrowserTest {
    @Test
    @DisplayName("2. Вход с корректными логином и паролем")
    void acceptsValidCredentials() {
        SecureAreaPage page = new LoginPage(driver, wait).open()
                .loginAs("tomsmith", "SuperSecretPassword!");

        assertEquals("You logged into a secure area!", page.flashMessage());
        assertEquals("Secure Area", page.heading());
    }

    @Test
    @DisplayName("2. Отклонение неверного пароля")
    void rejectsInvalidPassword() {
        LoginPage page = new LoginPage(driver, wait).open()
                .submitInvalidCredentials("tomsmith", "wrong-password");

        assertEquals("Your password is invalid!", page.flashMessage());
        assertTrue(page.isLoginDisplayed());
    }
}
