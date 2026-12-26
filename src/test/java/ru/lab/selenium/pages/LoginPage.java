package ru.lab.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class LoginPage extends BrowserPage {
    private static final By USERNAME = By.id("username");
    private static final By PASSWORD = By.id("password");
    private static final By SUBMIT = By.cssSelector("button[type='submit']");

    public LoginPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public LoginPage open() {
        driver.get(THE_INTERNET + "/login");
        return this;
    }

    public SecureAreaPage loginAs(String username, String password) {
        submit(username, password);
        return new SecureAreaPage(driver, wait);
    }

    public LoginPage submitInvalidCredentials(String username, String password) {
        submit(username, password);
        return this;
    }

    public String flashMessage() {
        return visible(By.id("flash")).getText().lines().findFirst().orElseThrow().strip();
    }

    public boolean isLoginDisplayed() {
        return driver.getCurrentUrl().endsWith("/login") && visible(USERNAME).isDisplayed();
    }

    private void submit(String username, String password) {
        visible(USERNAME).sendKeys(username);
        visible(PASSWORD).sendKeys(password);
        click(SUBMIT);
    }
}
