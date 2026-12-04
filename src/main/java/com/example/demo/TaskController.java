package com.example.demo;

import lombok.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/tasks")

public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping("/schedule")
    public List<EventResponseDto>getScheduledEvents(@RequestParam("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate , @RequestParam("endDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate endDate) {
        return taskService.getScheduledEvents(startDate , endDate);
    }

    @PostMapping("/creation")
    public ResponseEntity<@NonNull Void> createTask(@RequestBody TaskRequestDto requestDto) {
        taskService.saveTask(requestDto);
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<EventResponseDto> updateTask(@PathVariable Long id , @RequestBody  TaskUpdateRequestDto requestDto) {
        EventResponseDto updated = taskService.updateTask(id , requestDto);
        return  ResponseEntity.ok(updated);
    }

}















