package ru.lab.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class DynamicExamplePage extends BrowserPage {
    DynamicExamplePage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void startLoading() {
        click(By.cssSelector("#start button"));
    }

    public String loadedMessage() {
        return visible(By.cssSelector("#finish h4")).getText();
    }
}
