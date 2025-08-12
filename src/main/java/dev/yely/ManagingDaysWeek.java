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

/*
 * Створіть клас, який буде відповідати за управління днями тижня.
 * 
 * 1. Клас повинен мати такі методи:
 * 
 * Метод для створення списку днів тижня. generateList
 * Метод, який повертає дні тижня. returnDaysWeekList
 * Метод, який повертає довжину списку. returnDaysWeekLength
 * Метод для видалення дня тижня. removeOneDayFromDaysWeekList
 * Метод, який повертає запитуваний день тижня returnTheDayByDaysWeekListByIndex
 * Метод, який повертає, чи існує запитуваний день у списку
 * returnTheDayIncludeInDaysList
 * Метод для сортування списку днів за алфавітом returnSortDaysWeekList
 * Метод для очищення списку
 * Вимоги:
 * Необхідно виконати модульне тестування кожного методу
 * Необхідно використовувати колекцію «List» з java.util
 * Подання:
 * Репозиторій Github
 */