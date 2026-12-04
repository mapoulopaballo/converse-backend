package com.example.demo;

import java.util.Map;

public class TaskAiServiceHelper {

    protected boolean isValidDay(String day) {
        return day.contains("MONDAY") || day.contains("TUESDAY") || day.contains("WEDNESDAY") || day.contains("THURSDAY") || day.contains("FRIDAY") || day.contains("SATURDAY") || day.contains("SUNDAY");
    }

    protected boolean isTargetingTomorrow(String day) {
        String input = day.trim().toLowerCase();

        return input.contains("tomorrow") || input.contains("next day");
    }

    protected boolean dateOfToday(String day) {
        String input = day.trim().toLowerCase();

        return input.contains("today");
    }

    protected String replaceWordsWithNumbers(String input) {

        Map<String , String> words = Map.of("one" , "1" , "two" , "2" , "three" , "3" , "four" , "4" , "five" , "5" , "six" , "6" , "seven" , "7" , "eight" , "8" , "nine" , "9" , "ten" , "10");

        String result = input.toLowerCase();

        for(Map.Entry<String , String> entry : words.entrySet()) {
            result = result.replace(entry.getKey() , entry.getValue());
        }
        return result;
    }

}
