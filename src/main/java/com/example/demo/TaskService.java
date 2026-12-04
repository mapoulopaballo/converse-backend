package com.example.demo;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoField;
import java.util.List;
import java.util.Locale;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final JdbcTemplate jdbcTemplate;

    public TaskService(TaskRepository taskRepository , JdbcTemplate jdbcTemplate) {
        this.taskRepository = taskRepository;
        this.jdbcTemplate = jdbcTemplate;
    }

    public void saveTask(TaskRequestDto dto) {
        if(dto.getDate() == null || dto.getDate().trim().isBlank()) {
            throw new IllegalArgumentException("Task date cannot be null or empty");
        }

        String rawDate = dto.getDate();

        if(rawDate.contains("(") && rawDate.contains(")")) {
            rawDate = rawDate.substring(rawDate.indexOf("(") + 1 , rawDate.indexOf(")"));
        }

        DateTimeFormatter formatter = new DateTimeFormatterBuilder().appendPattern("EEE MMM dd").parseDefaulting(ChronoField.YEAR , LocalDate.now().getYear()).toFormatter(Locale.ENGLISH);

        LocalDate parsedDate = LocalDate.parse(rawDate , formatter);

        Tasks task = new Tasks();
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setScheduledAt(parsedDate);
        task.setReminderTime(dto.getTime());

        taskRepository.save(task);
    }

    public List<EventResponseDto>getScheduledEvents(LocalDate startDate , LocalDate endDate) {
        String sql = "SELECT title , scheduled_at , reminder_time FROM tasks WHERE scheduled_at BETWEEN ? AND ?";

        return jdbcTemplate.query(sql , (rs , rowNum) -> {
            Long taskId = rs.getLong("tasks_id");
            String title = rs.getString("title");
            Date sqlDate = rs.getDate("scheduled_at");
            Time sqlTime = rs.getTime("reminder_time");

            LocalDate scheduledAt = (sqlDate != null) ? sqlDate.toLocalDate() : null;
            LocalTime reminderTime = (sqlTime != null) ? sqlTime.toLocalTime() : null;

            return new EventResponseDto(taskId , title , scheduledAt , reminderTime);
        }, startDate , endDate);
    }

    public EventResponseDto updateTask(Long id , TaskUpdateRequestDto dto) {
        Tasks task = taskRepository.findById(id).orElseThrow(() -> new RuntimeException("Task not found with id: " + id));

        if(dto.getTitle() != null && !dto.getTitle().trim().isEmpty()) {
            task.setTitle(dto.getTitle().trim());
        }

        if(dto.getReminderTime() != null) {
            String trimmedTime = dto.getReminderTime().trim();
            task.setReminderTime(trimmedTime.isEmpty() ? null : trimmedTime);
        }

        Tasks savedTask = taskRepository.save(task);

        LocalTime parseReminderTime = null;
        if(savedTask.getReminderTime() != null && !savedTask.getReminderTime().isBlank()) {
            parseReminderTime = LocalTime.parse(savedTask.getReminderTime().trim());
        }

        return  new EventResponseDto(savedTask.getTaskId() , savedTask.getTitle()  , savedTask.getScheduledAt() , parseReminderTime);
    }
}











