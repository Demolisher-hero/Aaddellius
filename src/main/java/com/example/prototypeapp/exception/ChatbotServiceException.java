package com.example.prototypeapp.exception;

/**
 * Custom exception for issues encountered during chatbot interaction.
 */
public class ChatbotServiceException extends RuntimeException {
    public ChatbotServiceException(String message) {
        super(message);
    }
}