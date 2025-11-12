package com.example.prototypeapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "index"; // Renders src/main/resources/templates/index.html
    }

    // Placeholder for chatbot UI page - you'll build this later
    @GetMapping("/chatbot")
    public String chatbotPage() {
        return "chatbot-ui"; // Will render src/main/resources/templates/chatbot-ui.html
    }

    @GetMapping("/license")
    public String license() {
        return "license"; // Renders src/main/resources/templates/license.html
    }

    @GetMapping("/video")
    public String video() {
        return "video"; // Renders src/main/resources/templates/video.html
    }

    @GetMapping("/image-generator")
    public String imageGeneratorPage() {
        return "image-generator"; // Renders src/main/resources/templates/image-generator.html
    }
}
