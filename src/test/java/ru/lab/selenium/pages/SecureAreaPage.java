package ru.lab.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class SecureAreaPage extends BrowserPage {
    SecureAreaPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public String heading() {
        return visible(By.cssSelector("#content h2")).getText();
    }

    public String flashMessage() {
        return visible(By.id("flash")).getText().lines().findFirst().orElseThrow().strip();
    }
}
