package ru.lab.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class PolytechTimetablePage extends BrowserPage {
    private static final By SEARCH_LINK = By.xpath("//li[contains(@class,'entry-step')]"
            + "[.//*[normalize-space()='Расписание занятий']]"
            + "//a[normalize-space()='Смотрите на сайте']");

    PolytechTimetablePage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public GroupSearchPage openClassSchedule() {
        openInNewTab(SEARCH_LINK);
        return new GroupSearchPage(driver, wait);
    }
}
