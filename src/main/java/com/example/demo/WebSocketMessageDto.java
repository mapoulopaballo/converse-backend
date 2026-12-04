package com.example.demo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class WebSocketMessageDto {
    private String type;
    private String text;
    private SmartTaskResponseDto taskData;
}
