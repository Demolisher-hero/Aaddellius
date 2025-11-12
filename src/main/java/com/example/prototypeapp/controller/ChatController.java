package com.example.prototypeapp.controller;

import com.example.prototypeapp.api.ChatRequest;
import com.example.prototypeapp.api.ChatResponse;
import com.example.prototypeapp.service.ChatbotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController // Marks the class to handle web requests and return data (JSON/XML)
@RequestMapping("/api/chatbot") // Base URL for all endpoints in this controller
public class ChatController {

    // Spring injects the service we created earlier
    @Autowired
    private ChatbotService chatbotService;

    /**
     * Handles POST requests to /api/chatbot/send
     * Takes a ChatRequest (user's message) as JSON, and returns a ChatResponse (bot's reply) as JSON.
     */
    @PostMapping("/send")
    public ChatResponse sendMessage(@RequestBody ChatRequest request) {

        // The error you were seeing, 'request.getPrompt()', is used here:
        String userMessage = request.getPrompt();

        // Pass the message to the service, which will return the mock response
        return chatbotService.getChatResponse(userMessage);
    }
}