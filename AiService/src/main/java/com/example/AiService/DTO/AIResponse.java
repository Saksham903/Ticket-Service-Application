package com.example.AiService.DTO;

import lombok.Data;

@Data
public class AIResponse {
    private String category;
    private String priority;
    private String suggestedReply;
}