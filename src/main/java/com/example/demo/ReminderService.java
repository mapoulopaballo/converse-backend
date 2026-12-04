package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class ReminderService {

    @Autowired
    private TaskRepository taskRepository;

    @Scheduled(fixedRate = 60000)
    public void monitorTasks() {
        List<Tasks> activeTasks = taskRepository.findByScheduledAtAndStatus(LocalDate.now() , Tasks.Status.PENDING);

        List<Tasks> tasksToUpdate = new ArrayList<>();

        LocalDateTime now = LocalDateTime.now();

        for(Tasks task : activeTasks) {
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("H:mm:ss");

                LocalTime reminderTime = LocalTime.parse(task.getReminderTime().trim() , formatter);

                if(now.toLocalTime().isAfter(reminderTime) || now.toLocalTime().equals(reminderTime)) {
                    sendReminder(task);

                    task.setStatus(Tasks.Status.SENT);

                    tasksToUpdate.add(task);
                }
            }
            catch(Exception e) {
                System.err.println("Error parsing time for task: " + task.getTaskId() + "-" + e.getMessage());
            }
        }
        if(!tasksToUpdate.isEmpty()) {
            taskRepository.saveAll(tasksToUpdate);
        }
    }

    private void sendReminder(Tasks task) {

        System.out.println("REMINDER: " + task.getTitle() + "-" + task.getDescription());
    }

}
