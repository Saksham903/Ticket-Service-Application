package com.example.AiService.DTO;

import lombok.Data;

import java.util.List;

@Data
public class GeminiRequest {
    private String model;
    private List<ChatMessage> messages;
}