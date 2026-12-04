package com.example.demo;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class PlannerService {

    private final TaskAiService aiService;

    private final TaskRepository taskRepository;

    public SmartTaskResponseDto processSmartTask(String rawInput) {
        String smartTitle = aiService.getAbbreviatedText(rawInput);
        String smartDescription = aiService.getCleanedDescription(rawInput);
        LocalDate smartDate = aiService.getDate(rawInput);
        String smartTime = aiService.getTime(rawInput);

        return new SmartTaskResponseDto(smartTitle , smartDescription , smartDate , smartTime);
    }

    public void saveSmartTask(SmartTaskResponseDto dto) {

        Tasks newTask = new Tasks();

        newTask.setTitle(dto.getSmartTitle());
        newTask.setDescription(dto.getSmartDescription());
        newTask.setScheduledAt(dto.getSmartDate());
        newTask.setReminderTime(dto.getSmartTime());

        taskRepository.save(newTask);
    }

}
