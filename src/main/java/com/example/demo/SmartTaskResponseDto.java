package com.example.demo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class SmartTaskResponseDto {

    private String smartTitle;
    private String smartDescription;
    private LocalDate smartDate;
    private String smartTime;
}
