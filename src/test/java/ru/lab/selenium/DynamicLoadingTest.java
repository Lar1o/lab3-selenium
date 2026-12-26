package ru.lab.selenium;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.lab.selenium.pages.DynamicExamplePage;
import ru.lab.selenium.pages.DynamicLoadingPage;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DynamicLoadingTest extends BrowserTest {
    @Test
    @DisplayName("5. Явное ожидание динамического текста Hello World!")
    void waitsForHelloWorld() {
        DynamicExamplePage example = new DynamicLoadingPage(driver, wait).openExampleTwo();
        example.startLoading();

        assertEquals("Hello World!", example.loadedMessage());
    }
}
