package com.example.aiassistant.controller;

import com.example.aiassistant.service.OpenAiAssistantService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AssistantController {

    private final OpenAiAssistantService assistantService;

    public AssistantController(OpenAiAssistantService assistantService) {
        this.assistantService = assistantService;
    }

    // Accept POST requests with JSON body
    @PostMapping("/ask")
    public String ask(@RequestBody QuestionRequest request) {
        return assistantService.ask(request.getQuestion(), request.getModel());
    }

    // Minimal inner class to hold the request
    public static class QuestionRequest {
        private String question;
        private String model;

        public String getQuestion() {
            return question;
        }
        public void setQuestion(String question) {
            this.question = question;
        }

        public String getModel() {
            return model;
        }
        public void setModel(String model) {
            this.model = model;
        }
    }
}
