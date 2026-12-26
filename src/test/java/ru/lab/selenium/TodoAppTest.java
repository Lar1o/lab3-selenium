package ru.lab.selenium;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.lab.selenium.pages.TodoPage;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TodoAppTest extends BrowserTest {
    private static final String COMPLETED = "All tasks completed! Great work!";
    private static final String TASK_TEXT = "Submit the lab assignment";

    @Test
    @DisplayName("1. Завершение пяти задач, добавление и завершение шестой")
    void completesAndAddsTasks() throws IOException {
        try (TodoFixture fixture = TodoFixture.start()) {
            TodoPage page = new TodoPage(driver, wait).open(fixture.url());
            assertEquals("Sample To-Do App", page.heading());
            assertRemaining(page, 5, 5);
            assertEquals(5, page.taskCount());

            for (int number = 1; number <= 5; number++) {
                assertOpenTask(page, number);
                completeTask(page, number);
                if (number < 5) {
                    assertRemaining(page, 5 - number, 5);
                } else {
                    assertAllCompleted(page);
                }
            }

            page.addTask(TASK_TEXT);
            assertRemaining(page, 1, 6);
            assertEquals(6, page.taskCount());
            assertEquals(TASK_TEXT, page.taskText(6));
            assertOpenTask(page, 6);

            completeTask(page, 6);
            assertAllCompleted(page);
        }
    }

    private static void assertRemaining(TodoPage page, int remaining, int total) {
        String expected = "You have %d of %d tasks remaining.".formatted(remaining, total);
        assertEquals(expected, page.status(expected));
    }

    private static void assertOpenTask(TodoPage page, int number) {
        assertFalse(page.isChecked(number), "Задача " + number + " уже отмечена");
        assertFalse(page.isCrossedOut(number), "Задача " + number + " уже зачёркнута");
    }

    private static void completeTask(TodoPage page, int number) {
        page.markComplete(number);
        assertTrue(page.isChecked(number), "Задача " + number + " должна быть отмечена");
        assertTrue(page.isCrossedOut(number), "Задача " + number + " должна быть зачёркнута");
    }

    private static void assertAllCompleted(TodoPage page) {
        assertEquals(COMPLETED, page.status(COMPLETED));
        assertTrue(page.waitForGreenStatus(COMPLETED));
    }
}
