package ru.lab.selenium;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.lab.selenium.pages.NewWindowPage;
import ru.lab.selenium.pages.WindowsPage;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NewTabTest extends BrowserTest {
    @Test
    @DisplayName("3. Открытие, проверка и закрытие новой вкладки")
    void opensAndClosesNewTab() {
        WindowsPage windows = new WindowsPage(driver, wait).open();
        String original = windows.tabId();

        NewWindowPage newWindow = windows.followNewWindowLink();
        assertEquals("New Window", newWindow.heading());

        WindowsPage returned = newWindow.closeAndReturn();
        assertEquals(Set.of(original), returned.openTabIds());
        assertEquals("Opening a new window", returned.heading());
    }
}
