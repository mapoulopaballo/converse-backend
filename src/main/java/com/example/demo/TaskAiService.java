package com.example.demo;

import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.TemporalAdjusters;

@Service
public class TaskAiService extends TaskAiServiceHelper {

    private final OllamaChatModel chatModel;

    @Autowired
    public TaskAiService(OllamaChatModel chatModel) {
         this.chatModel = chatModel;
    }

    public String getAbbreviatedText(String rawInput) {
        String prompt = "Act as text compressor.Summarize the following text to a few words: " + rawInput + "Do not include any introductory remarks and conversation fillers.The output will be stored to the database.";

        return chatModel.call(prompt);
    }

    public String getCleanedDescription(String rawInput) {
        String prompt = "Remove only filler words from the text: " + rawInput + "Do not include any introductory remarks and conversation fillers.The output will be stored to the database.";

        return chatModel.call(prompt);
    }

    public LocalDate getDate(String rawInput) {
        String prompt = "Extract only the day of the week from this text: " + rawInput + "Do not include any introductory remarks and conversation fillers.The output will be stored to the database.";

        String dayFromAi = chatModel.call(prompt);

        if(dayFromAi == null) {
            return LocalDate.now();
        }

        if(isValidDay(dayFromAi)) {
        try {
            String cleanDay = dayFromAi.trim().toUpperCase();

            DayOfWeek dayOfWeek = DayOfWeek.valueOf(cleanDay);

            return LocalDate.now().with(TemporalAdjusters.nextOrSame(dayOfWeek));
        }
        catch (Exception e) {
            System.err.println("AI failed to provide a clean day.Received: " + dayFromAi);

            return LocalDate.now();
        }
        }

        else if(isTargetingTomorrow(dayFromAi)) {
            return LocalDate.now().plusDays(1);
        }

        else if(dateOfToday(dayFromAi)) {
                return LocalDate.now();
        }
        return LocalDate.now();
    }

    public String getTime(String rawInput) {
        String now = LocalTime.now().toString();

        String cleanInput = replaceWordsWithNumbers(rawInput);

        String prompt = "You are a time extraction tool.Current time is: " + now + "Extract the time from this text: " + cleanInput + "'." + "Convert it to HH:mm:ss format." + "Ignore  quantities of items (e.g''two books)." + "Do not include any introductory remarks and conversation fillers.The output will be stored to the database." + "Return Only the time string.No text.";

        String response = chatModel.call(prompt);

        if(response == null) {
            return "";
        }
        return response.trim();
    }

}




