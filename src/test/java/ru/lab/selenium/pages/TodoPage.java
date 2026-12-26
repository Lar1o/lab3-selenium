package ru.lab.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class TodoPage extends BrowserPage {
    private static final By STATUS = By.cssSelector("header p span");
    private static final By ITEMS = By.cssSelector("li.todo-item");
    private static final By INPUT = By.id("sampletodotext");
    private static final By ADD = By.id("addbutton");

    public TodoPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public TodoPage open(String url) {
        driver.get(url);
        return this;
    }

    public String heading() {
        return visible(By.tagName("h1")).getText();
    }

    public int taskCount() {
        return driver.findElements(ITEMS).size();
    }

    public boolean isChecked(int number) {
        return visible(checkbox(number)).isSelected();
    }

    public boolean isCrossedOut(int number) {
        return crossedOut(visible(label(number)));
    }

    public String taskText(int number) {
        return visible(label(number)).getText();
    }

    public void markComplete(int number) {
        click(checkbox(number));
        wait.withMessage("Задача " + number + " должна быть зачёркнута")
                .until(browser -> crossedOut(browser.findElement(label(number))));
    }

    public void addTask(String text) {
        visible(INPUT).sendKeys(text);
        click(ADD);
    }

    public String status(String expected) {
        return statusElement(expected).getText();
    }

    public boolean waitForGreenStatus(String expected) {
        return wait.withMessage("Ожидался зелёный статус завершения").until(browser -> {
            var color = Color.fromString(statusElement(expected).getCssValue("color")).getColor();
            return color.getGreen() > color.getRed() && color.getGreen() > color.getBlue();
        });
    }

    private WebElement statusElement(String expected) {
        return wait.withMessage("Ожидался статус «" + expected + "»").until(browser ->
                browser.findElements(STATUS).stream()
                        .filter(element -> element.isDisplayed() && expected.equals(element.getText()))
                        .findFirst().orElse(null));
    }

    private static boolean crossedOut(WebElement label) {
        return label.getCssValue("text-decoration-line").contains("line-through");
    }

    private static By checkbox(int number) {
        return By.name("li" + number);
    }

    private static By label(int number) {
        return By.cssSelector("input[name='li" + number + "'] + span");
    }
}
