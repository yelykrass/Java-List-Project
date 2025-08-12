package dev.yely;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ManagingDaysWeekTest {

    private ManagingDaysWeek managingDaysWeek;

    @BeforeEach
    void setUp() {
        managingDaysWeek = new ManagingDaysWeek();
        managingDaysWeek.generateList();
    }

    @Test
    void testGenerateList() {
        List<String> expected = new ArrayList<>(
                Arrays.asList(
                        "Monday", "Tuesday", "Wednesday",
                        "Thursday", "Friday", "Saturday", "Sunday"));

        managingDaysWeek.generateList();
        assertThat(managingDaysWeek.daysWeekList, is(equalTo(expected)));

    }

    @Test
    void testReturnDaysWeekList() {
        List<String> expected = new ArrayList<>(
                Arrays.asList(
                        "Monday", "Tuesday", "Wednesday",
                        "Thursday", "Friday", "Saturday", "Sunday"));

        List<String> result = managingDaysWeek.returnDaysWeekList();

        assertThat(result, is(equalTo(expected)));

    }

    @Test
    void testReturnDaysWeekLength() {
        int expected = 7;
        int result = managingDaysWeek.returnDaysWeekLength();

        assertThat(result, is(equalTo(expected)));
    }

    @Test
    void testRemoveOneDayFromDaysWeekList() {
        List<String> expected = new ArrayList<>(
                Arrays.asList("Monday", "Tuesday", "Wednesday",
                        "Thursday", "Saturday", "Sunday"));

        managingDaysWeek.removeOneDayFromDaysWeekList("Friday");

        assertThat(managingDaysWeek.daysWeekList, is(equalTo(expected)));
    }

    @Test
    void testReturnTheDayByDaysWeekListByIndex() {
        int index = 0;

        String expected = "Monday";

        String result = managingDaysWeek.returnTheDayByDaysWeekListByIndex(index);

        assertThat(result, is(equalTo(expected)));
    }

    @Test
    void testIsTheDayIncludeInDaysList() {
        String dayForCheck = "Friday";

        boolean expected = true;

        boolean result = managingDaysWeek.returnTheDayIncludeInDaysList(dayForCheck);

        assertThat(result, is(equalTo(expected)));
    }

    @Test
    void testReturnSortDaysWeekList() {
        List<String> expected = new ArrayList<>(
                Arrays.asList("Friday", "Monday", "Saturday",
                        "Sunday", "Thursday", "Tuesday", "Wednesday"));

        managingDaysWeek.returnSortDaysWeekList();

        assertThat(managingDaysWeek.daysWeekList, is(equalTo(expected)));
    }

    @Test
    void testClearDaysWeekList() {
        List<String> expected = new ArrayList<>();

        managingDaysWeek.clearDaysWeekList();

        assertThat(managingDaysWeek.daysWeekList, is(equalTo(expected)));
    }

}
