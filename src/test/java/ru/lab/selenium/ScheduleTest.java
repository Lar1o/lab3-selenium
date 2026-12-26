package ru.lab.selenium;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.lab.selenium.model.ScheduleDay;
import ru.lab.selenium.pages.GroupSchedulePage;
import ru.lab.selenium.pages.GroupSearchPage;
import ru.lab.selenium.pages.PolytechHomePage;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class ScheduleTest extends BrowserTest {
    @Test
    @DisplayName("6. Поиск группы Мосполитеха и проверка подсветки текущего дня")
    void findsGroupAndHighlightsToday() {
        String group = System.getProperty("schedule.group", "251-672");
        GroupSearchPage groups = new PolytechHomePage(driver, wait).openTimetable()
                .openClassSchedule();

        assertEquals("rasp.dmami.ru", groups.host());
        assertEquals(List.of(group), groups.search(group),
                "В результатах должна быть только искомая группа");

        GroupSchedulePage schedule = groups.openGroup(group);
        assertEquals("Расписание " + group, schedule.title());
        List<ScheduleDay> days = schedule.days();
        String today = LocalDate.now(ZoneId.of("Europe/Moscow")).getDayOfWeek()
                .getDisplayName(TextStyle.FULL_STANDALONE, Locale.forLanguageTag("ru"));
        ScheduleDay todayBlock = days.stream()
                .filter(day -> day.name().equalsIgnoreCase(today))
                .findFirst()
                .orElseThrow(() -> new AssertionError("В расписании группы " + group
                        + " нет блока для текущего дня: " + today));

        assertEquals(todayBlock, schedule.highlightedDay(),
                "Подсветка должна относиться к текущему дню");
        ScheduleDay other = days.stream().filter(day -> !day.equals(todayBlock))
                .findFirst().orElseThrow();
        assertNotEquals(other.backgroundColor(), todayBlock.backgroundColor(),
                "Фон текущего дня должен отличаться цветом");
    }
}
