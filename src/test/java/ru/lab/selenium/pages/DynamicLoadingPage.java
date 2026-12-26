package ru.lab.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class DynamicLoadingPage extends BrowserPage {
    public DynamicLoadingPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public DynamicExamplePage openExampleTwo() {
        driver.get(THE_INTERNET + "/dynamic_loading");
        click(By.partialLinkText("Example 2:"));
        return new DynamicExamplePage(driver, wait);
    }
}
