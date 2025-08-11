package com.example.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;

@Service
public class AIService {

    @Value("${gemini.api.key:AIzaSyBcyQcu3UzDZ6185R1pYVcDz3pcQOUrB6A}")
    private String apiKey;
    
    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;
    
    public AIService() {
        this.restTemplate = new RestTemplate();
        this.objectMapper = new ObjectMapper();
    }

    public String generateResponse(String userMessage) {
        try {
            String url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash-latest:generateContent?key=" + apiKey;
            
            Map<String, Object> requestBody = new HashMap<>();
            Map<String, Object> content = new HashMap<>();
            Map<String, String> part = new HashMap<>();
            part.put("text", userMessage);
            content.put("parts", Arrays.asList(part));
            requestBody.put("contents", Arrays.asList(content));
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            
            HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestBody, headers);
            ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);
            
            JsonNode jsonResponse = objectMapper.readTree(response.getBody());
            return jsonResponse.path("candidates").get(0).path("content").path("parts").get(0).path("text").asText();
        } catch (Exception e) {
            throw new RuntimeException("Failed to generate AI response: " + e.getMessage(), e);
        }
    }

    public String summarizeText(String text) {
        String promptText = "Please provide a concise summary of the following text. " +
                           "Focus on the main points and key information:\n\n" + text;
        return generateResponse(promptText);
    }

    public String translateText(String text, String targetLanguage) {
        String promptText = String.format(
            "Translate the following text to %s. Provide only the translation without any additional commentary:\n\n%s",
            targetLanguage, text
        );
        return generateResponse(promptText);
    }

    public String generateCodeExplanation(String code, String programmingLanguage) {
        String promptText = String.format(
            "Explain the following %s code in simple terms. " +
            "Describe what it does, how it works, and any important concepts:\n\n%s",
            programmingLanguage, code
        );
        return generateResponse(promptText);
    }

    public String generateCodeReview(String code, String programmingLanguage) {
        String promptText = String.format(
            "Please review the following %s code and provide feedback on:\n" +
            "1. Code quality and best practices\n" +
            "2. Potential bugs or issues\n" +
            "3. Suggestions for improvement\n" +
            "4. Performance considerations\n\n%s",
            programmingLanguage, code
        );
        return generateResponse(promptText);
    }

    public String generateTestCases(String code, String programmingLanguage) {
        String promptText = String.format(
            "Generate comprehensive test cases for the following %s code. " +
            "Include unit tests that cover different scenarios, edge cases, and expected behaviors:\n\n%s",
            programmingLanguage, code
        );
        return generateResponse(promptText);
    }

    public boolean isServiceAvailable() {
        try {
            String testResponse = generateResponse("Hello");
            return testResponse != null && !testResponse.trim().isEmpty();
        } catch (Exception e) {
            return false;
        }
    }
}
