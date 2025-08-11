package com.example.controller;

import com.example.service.AIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class HelloController {
    
    private final AIService aiService;
    
    @Autowired
    public HelloController(AIService aiService) {
        this.aiService = aiService;
    }
    

    
    @GetMapping("/api/status")
    public Map<String, Object> getStatus() {
        boolean aiAvailable = aiService.isServiceAvailable();
        Map<String, Object> response = new HashMap<>();
        response.put("status", "running");
        response.put("aiService", aiAvailable ? "available" : "unavailable");
        response.put("message", aiAvailable ? "Spring AI application is ready!" : "Please configure Gemini API key");
        return response;
    }
}
