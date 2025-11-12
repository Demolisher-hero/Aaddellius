// src/main/java/com/example/prototypeapp/service/ChatbotService.java
package com.example.prototypeapp.service;

import com.example.prototypeapp.api.ChatResponse;
import org.springframework.stereotype.Service;

@Service
public class ChatbotService {

    public ChatResponse getChatResponse(String userMessage) {
        ChatResponse response = new ChatResponse();

        String reply = (userMessage == null || userMessage.trim().isEmpty())
                ? "Hello! The chat feature is running on a working prototype server."
                : "Received: '" + userMessage + "'. The full AI model will be integrated next.";

        response.setBotMessage(reply);
        return response;
    }
}