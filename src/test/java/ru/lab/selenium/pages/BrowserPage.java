package ru.lab.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.Set;

import static org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable;
import static org.openqa.selenium.support.ui.ExpectedConditions.numberOfWindowsToBe;
import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated;

abstract class BrowserPage {
    static final String THE_INTERNET = "https://the-internet.herokuapp.com";

    final WebDriver driver;
    final WebDriverWait wait;

    BrowserPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    WebElement visible(By locator) {
        return wait.until(visibilityOfElementLocated(locator));
    }

    void click(By locator) {
        wait.until(elementToBeClickable(locator)).click();
    }

    void openInNewTab(By link) {
        Set<String> before = driver.getWindowHandles();
        click(link);
        wait.until(numberOfWindowsToBe(before.size() + 1));
        String newTab = driver.getWindowHandles().stream()
                .filter(handle -> !before.contains(handle))
                .findFirst().orElseThrow();
        driver.switchTo().window(newTab);
    }
}
