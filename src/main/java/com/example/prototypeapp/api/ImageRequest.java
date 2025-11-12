// src/main/java/com/example/prototypeapp/api/ImageRequest.java
package com.example.prototypeapp.api;
import lombok.Data;

@Data
public class ImageRequest {
    private String prompt;
    private int numberOfImages = 1; // Optional: how many images to generate
    private String size = "512x512"; // Optional: image size (e.g., "256x256", "512x512", "1024x1024")
}