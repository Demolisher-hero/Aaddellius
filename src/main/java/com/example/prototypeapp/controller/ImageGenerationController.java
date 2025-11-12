// src/main/java/com/example/prototypeapp/controller/ImageGenerationController.java
package com.example.prototypeapp.controller;

import com.example.prototypeapp.api.ImageRequest;
import com.example.prototypeapp.api.ImageResponse;
import com.example.prototypeapp.service.ImageGenerationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/imagegen")
public class ImageGenerationController {

    @Autowired
    private ImageGenerationService imageGenerationService;

    @PostMapping("/generate")
    public ImageResponse generateImage(@RequestBody ImageRequest request) {
        return imageGenerationService.generateImage(request);
    }
}