// src/main/java/com/example/prototypeapp/api/ImageResponse.java
package com.example.prototypeapp.api;
import lombok.Data;
import java.util.List;

@Data
public class ImageResponse {
    private List<String> imageUrls; // List of URLs to the generated images
    private String error; // For error messages
}