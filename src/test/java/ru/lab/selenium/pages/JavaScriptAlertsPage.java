package ru.lab.selenium.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.openqa.selenium.support.ui.ExpectedConditions.alertIsPresent;
import static org.openqa.selenium.support.ui.ExpectedConditions.textToBe;

public final class JavaScriptAlertsPage extends BrowserPage {
    private static final By RESULT = By.id("result");

    public JavaScriptAlertsPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public JavaScriptAlertsPage open() {
        driver.get(THE_INTERNET + "/javascript_alerts");
        return this;
    }

    public void acceptAlert() {
        openDialog("Click for JS Alert").accept();
    }

    public void acceptConfirmation() {
        openDialog("Click for JS Confirm").accept();
    }

    public void acceptPrompt(String text) {
        Alert prompt = openDialog("Click for JS Prompt");
        prompt.sendKeys(text);
        prompt.accept();
    }

    public String result(String expected) {
        wait.until(textToBe(RESULT, expected));
        return visible(RESULT).getText();
    }

    private Alert openDialog(String buttonText) {
        click(By.xpath("//button[normalize-space()='" + buttonText + "']"));
        return wait.until(alertIsPresent());
    }
}
