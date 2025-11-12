package com.example.prototypeapp.exception;

/**
 * Custom exception for issues encountered during AI image generation.
 */
public class ImageGenerationFailedException extends RuntimeException {
    public ImageGenerationFailedException(String message) {
        super(message);
    }
}