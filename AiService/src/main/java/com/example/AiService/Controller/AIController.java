package com.example.AiService.Controller;



import com.example.AiService.DTO.AIRequest;
import com.example.AiService.DTO.AIResponse;
import com.example.AiService.Service.AIService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ai")
@RequiredArgsConstructor
public class AIController {

    private final AIService aiService;

    @PostMapping("/analyze")
    public AIResponse analyze(@RequestBody AIRequest request) {
        return aiService.analyze(request);
    }
}
