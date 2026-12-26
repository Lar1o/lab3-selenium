package ru.lab.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.openqa.selenium.support.ui.ExpectedConditions.stalenessOf;

public final class DemoblazeCatalogPage extends BrowserPage {
    private static final String URL = "https://www.demoblaze.com/";
    private static final By PRODUCT_LINK = By.cssSelector("#tbodyid .card-title a");

    public DemoblazeCatalogPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public DemoblazeCatalogPage open() {
        try {
            loadCatalog();
        } catch (TimeoutException firstLoad) {
            loadCatalog();
        }
        return this;
    }

    public void selectLaptops() {
        changeCatalog(By.linkText("Laptops"));
    }

    public void nextPage() {
        changeCatalog(By.id("next2"));
    }

    public String productPrice(String name) {
        By price = By.xpath("//a[normalize-space()='" + name
                + "']/ancestor::div[contains(@class,'card-block')]/h5");
        return visible(price).getText();
    }

    public DemoblazeProductPage openProduct(String name) {
        click(By.linkText(name));
        return new DemoblazeProductPage(driver, wait);
    }

    private void loadCatalog() {
        driver.get(URL);
        visible(PRODUCT_LINK);
    }

    private void changeCatalog(By control) {
        WebElement previousProduct = visible(PRODUCT_LINK);
        click(control);
        wait.until(stalenessOf(previousProduct));
    }
}
