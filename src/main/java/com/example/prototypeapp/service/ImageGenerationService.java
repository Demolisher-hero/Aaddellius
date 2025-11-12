// src/main/java/com/example/prototypeapp/service/ImageGenerationService.java
package com.example.prototypeapp.service;

import com.example.prototypeapp.api.ImageRequest;
import com.example.prototypeapp.api.ImageResponse;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Service
public class ImageGenerationService {

    // This method generates mock URLs to avoid incurring any costs.
    public ImageResponse generateImage(ImageRequest request) {
        ImageResponse response = new ImageResponse();

        if (request.getPrompt() == null || request.getPrompt().trim().isEmpty()) {
            response.setError("Image prompt cannot be empty.");
            return response;
        }

        // Use a free placeholder service (via.placeholder.com)
        List<String> mockUrls = IntStream.range(0, request.getNumberOfImages())
                .mapToObj(i -> String.format(
                        "https://via.placeholder.com/%s.png?text=%s+%d",
                        // Takes the width part of the "512x512" size string
                        request.getSize().split("x")[0],
                        request.getPrompt().replaceAll("\\s+", "+"),
                        i + 1
                ))
                .collect(Collectors.toList());

        response.setImageUrls(mockUrls);
        response.setError(null);
        return response;
    }
}