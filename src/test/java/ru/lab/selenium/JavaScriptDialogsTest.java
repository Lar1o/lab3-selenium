package ru.lab.selenium;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.lab.selenium.pages.JavaScriptAlertsPage;

import static org.junit.jupiter.api.Assertions.assertEquals;

class JavaScriptDialogsTest extends BrowserTest {
    @Test
    @DisplayName("4. Обработка Alert, Confirm и Prompt")
    void handlesDialogs() {
        JavaScriptAlertsPage page = new JavaScriptAlertsPage(driver, wait).open();

        page.acceptAlert();
        assertResult(page, "You successfully clicked an alert");

        page.acceptConfirmation();
        assertResult(page, "You clicked: Ok");

        String answer = "Selenium lab";
        page.acceptPrompt(answer);
        assertResult(page, "You entered: " + answer);
    }

    private static void assertResult(JavaScriptAlertsPage page, String expected) {
        assertEquals(expected, page.result(expected));
    }
}
