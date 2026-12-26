package ru.lab.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.openqa.selenium.support.ui.ExpectedConditions.invisibilityOfElementLocated;

public final class PolytechHomePage extends BrowserPage {
    private static final By TIMETABLE = By.cssSelector("a.user-nav__item-link[title='Расписание']");
    private static final By POPUP = By.id("mp-max-popup-overlay");
    private static final By CLOSE_POPUP = By.id("mp-max-popup-close");

    public PolytechHomePage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public PolytechTimetablePage openTimetable() {
        driver.get("https://mospolytech.ru/");
        try {
            click(TIMETABLE);
        } catch (ElementClickInterceptedException intercepted) {
            if (driver.findElements(POPUP).stream().noneMatch(WebElement::isDisplayed)) {
                throw intercepted;
            }
            click(CLOSE_POPUP);
            wait.until(invisibilityOfElementLocated(POPUP));
            click(TIMETABLE);
        }
        return new PolytechTimetablePage(driver, wait);
    }
}
