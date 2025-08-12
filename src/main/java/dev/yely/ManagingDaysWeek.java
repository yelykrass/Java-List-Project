package dev.yely;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class ManagingDaysWeek {
    List<String> daysWeekList = new ArrayList<>();

    public void generateList() {
        daysWeekList.clear();
        daysWeekList.addAll(Arrays.asList(
                "Monday", "Tuesday", "Wednesday",
                "Thursday", "Friday", "Saturday", "Sunday"));
    }

    public List<String> returnDaysWeekList() {
        return daysWeekList;
    }

    public Integer returnDaysWeekLength() {
        return daysWeekList.size();
    }

    public void removeOneDayFromDaysWeekList(String day) {
        daysWeekList.remove(day);
    }

    public String returnTheDayByDaysWeekListByIndex(int index) {
        return daysWeekList.get(index);
    }

    public boolean returnTheDayIncludeInDaysList(String day) {
        return daysWeekList.contains(day);
    }

    public void returnSortDaysWeekList() {
        daysWeekList.sort(Comparator.naturalOrder());
    }

    public void clearDaysWeekList() {
        daysWeekList.clear();
    }
}

