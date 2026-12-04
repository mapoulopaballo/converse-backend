package com.example.demo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class EventResponseDto {
    private Long taskId;
    private String title;
    private LocalDate scheduledAt;
    private LocalTime reminderTime;
}
