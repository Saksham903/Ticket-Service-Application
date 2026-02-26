package com.example.AiService.Service;

import com.example.AiService.DTO.AIRequest;
import com.example.AiService.DTO.AIResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AIService {

    private final GeminiClient geminiClient;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public AIResponse analyze(AIRequest request) {

        String prompt = """
            You are a support ticket AI.

            Return ONLY valid JSON.
            Do NOT add explanations.
            Do NOT add markdown.
            Do NOT add text before or after JSON.

            The JSON MUST have EXACTLY these fields:
            {
              "category": "string",
              "priority": "LOW | MEDIUM | HIGH",
              "suggestedReply": "string"
            }

            Ticket:
            Title: %s
            Description: %s
            """.formatted(
                request.getTitle(),
                request.getDescription()
        );

        String aiRawResponse = geminiClient.callGemini(prompt);

        return parseAIResponse(aiRawResponse);
    }

    private AIResponse parseAIResponse(String json) {
        try {
            AIResponse response = objectMapper.readValue(json, AIResponse.class);

            if (response.getSuggestedReply() == null || response.getSuggestedReply().isBlank()) {
                response.setSuggestedReply("Thanks for contacting support. Our team will assist you shortly.");
            }

            return response;
        } catch (Exception e) {
            throw new RuntimeException("Invalid AI response: " + json, e);
        }
    }
}
