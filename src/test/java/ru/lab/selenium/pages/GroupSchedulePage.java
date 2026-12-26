package ru.lab.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.lab.selenium.model.ScheduleDay;

import java.util.List;

import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfAllElementsLocatedBy;

public final class GroupSchedulePage extends BrowserPage {
    private static final By DAYS = By.cssSelector(".schedule .schedule-day");
    private static final By HIGHLIGHTED = By.cssSelector(".schedule .schedule-day_today");
    private static final By DAY_TITLE = By.cssSelector(".schedule-day__title");

    GroupSchedulePage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public String title() {
        return driver.getTitle();
    }

    public List<ScheduleDay> days() {
        return wait.until(visibilityOfAllElementsLocatedBy(DAYS)).stream()
                .map(GroupSchedulePage::readDay).toList();
    }

    public ScheduleDay highlightedDay() {
        return readDay(visible(HIGHLIGHTED));
    }

    private static ScheduleDay readDay(WebElement day) {
        return new ScheduleDay(day.findElement(DAY_TITLE).getText(), day.getCssValue("background-color"));
    }
}
