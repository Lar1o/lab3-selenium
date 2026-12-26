package ru.lab.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URI;
import java.util.List;

import static org.openqa.selenium.support.ui.ExpectedConditions.titleIs;
import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfAllElementsLocatedBy;

public final class GroupSearchPage extends BrowserPage {
    private static final By SEARCH = By.cssSelector("input.groups[placeholder='группа ...']");
    private static final By RESULTS = By.cssSelector(".found-groups .group");

    GroupSearchPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public String host() {
        visible(SEARCH);
        return URI.create(driver.getCurrentUrl()).getHost();
    }

    public List<String> search(String group) {
        visible(SEARCH).sendKeys(group);
        return wait.until(visibilityOfAllElementsLocatedBy(RESULTS)).stream()
                .map(WebElement::getText).toList();
    }

    public GroupSchedulePage openGroup(String group) {
        click(By.xpath("//*[contains(concat(' ', normalize-space(@class), ' '), ' found-groups ')]"
                + "//*[contains(concat(' ', normalize-space(@class), ' '), ' group ')"
                + " and normalize-space()='" + group + "']"));
        wait.until(titleIs("Расписание " + group));
        return new GroupSchedulePage(driver, wait);
    }
}
