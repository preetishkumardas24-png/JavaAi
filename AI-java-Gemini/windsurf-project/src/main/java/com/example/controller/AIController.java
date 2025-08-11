package com.example.controller;

import com.example.service.AIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin(origins = "*")
public class AIController {

    private final AIService aiService;

    @Autowired
    public AIController(AIService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/chat")
    public Map<String, Object> chat(@RequestBody Map<String, String> request) {
        try {
            String userMessage = request.get("message");
            if (userMessage == null || userMessage.trim().isEmpty()) {
                Map<String, Object> errorResponse = new HashMap<>();
                errorResponse.put("error", "Message cannot be empty");
                return errorResponse;
            }

            String response = aiService.generateResponse(userMessage);
            
            Map<String, Object> successResponse = new HashMap<>();
            successResponse.put("response", response);
            successResponse.put("status", "success");
            return successResponse;
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", "Failed to process request: " + e.getMessage());
            return errorResponse;
        }
    }

    @GetMapping("/models")
    public Map<String, Object> getAvailableModels() {
        Map<String, Object> response = new HashMap<>();
        response.put("models", new String[]{"gemini-pro", "gemini-pro-vision"});
        response.put("current", "gemini-pro");
        return response;
    }

    @PostMapping("/summarize")
    public Map<String, Object> summarizeText(@RequestBody Map<String, String> request) {
        try {
            String text = request.get("text");
            if (text == null || text.trim().isEmpty()) {
                Map<String, Object> errorResponse = new HashMap<>();
                errorResponse.put("error", "Text cannot be empty");
                return errorResponse;
            }

            String summary = aiService.summarizeText(text);
            
            Map<String, Object> successResponse = new HashMap<>();
            successResponse.put("summary", summary);
            successResponse.put("originalLength", text.length());
            successResponse.put("summaryLength", summary.length());
            return successResponse;
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", "Failed to summarize text: " + e.getMessage());
            return errorResponse;
        }
    }

    @PostMapping("/translate")
    public Map<String, Object> translateText(@RequestBody Map<String, String> request) {
        try {
            String text = request.get("text");
            String targetLanguage = request.get("targetLanguage");
            
            if (text == null || text.trim().isEmpty()) {
                Map<String, Object> errorResponse = new HashMap<>();
                errorResponse.put("error", "Text cannot be empty");
                return errorResponse;
            }
            if (targetLanguage == null || targetLanguage.trim().isEmpty()) {
                Map<String, Object> errorResponse = new HashMap<>();
                errorResponse.put("error", "Target language cannot be empty");
                return errorResponse;
            }

            String translation = aiService.translateText(text, targetLanguage);
            
            Map<String, Object> successResponse = new HashMap<>();
            successResponse.put("translation", translation);
            successResponse.put("sourceText", text);
            successResponse.put("targetLanguage", targetLanguage);
            return successResponse;
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", "Failed to translate text: " + e.getMessage());
            return errorResponse;
        }
    }
}
