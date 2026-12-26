package ru.lab.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.Set;

public final class WindowsPage extends BrowserPage {
    public WindowsPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public WindowsPage open() {
        driver.get(THE_INTERNET + "/windows");
        return this;
    }

    public NewWindowPage followNewWindowLink() {
        String original = driver.getWindowHandle();
        openInNewTab(By.linkText("Click Here"));
        return new NewWindowPage(driver, wait, original);
    }

    public String heading() {
        return visible(By.tagName("h3")).getText();
    }

    public String tabId() {
        return driver.getWindowHandle();
    }

    public Set<String> openTabIds() {
        return driver.getWindowHandles();
    }
}
