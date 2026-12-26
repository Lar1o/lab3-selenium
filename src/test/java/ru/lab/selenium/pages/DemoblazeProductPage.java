package ru.lab.selenium.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.openqa.selenium.support.ui.ExpectedConditions.alertIsPresent;

public final class DemoblazeProductPage extends BrowserPage {
    DemoblazeProductPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public String name() {
        return visible(By.cssSelector(".name")).getText();
    }

    public String price() {
        return visible(By.cssSelector(".price-container")).getText().split("\\s+", 2)[0];
    }

    public String addToCart() {
        click(By.linkText("Add to cart"));
        Alert confirmation = wait.until(alertIsPresent());
        String message = confirmation.getText();
        confirmation.accept();
        return message;
    }
}
