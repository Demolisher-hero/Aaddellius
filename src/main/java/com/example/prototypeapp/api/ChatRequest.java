package com.example.prototypeapp.api;

import lombok.Data; // Provides getPrompt(), setPrompt(), etc.

@Data
public class ChatRequest {

    private String prompt; // <--- The field for which getPrompt() is generated

    // The Lombok @Data annotation automatically generates:
    // - public String getPrompt()
    // - public void setPrompt(String prompt)
}