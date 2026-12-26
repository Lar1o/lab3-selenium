package ru.lab.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class NewWindowPage extends BrowserPage {
    private final String originalTab;

    NewWindowPage(WebDriver driver, WebDriverWait wait, String originalTab) {
        super(driver, wait);
        this.originalTab = originalTab;
    }

    public String heading() {
        return visible(By.tagName("h3")).getText();
    }

    public WindowsPage closeAndReturn() {
        driver.close();
        driver.switchTo().window(originalTab);
        return new WindowsPage(driver, wait);
    }
}
