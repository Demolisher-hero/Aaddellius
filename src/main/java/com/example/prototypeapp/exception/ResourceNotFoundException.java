// src/main/java/com/example/prototypeapp/exception/ResourceNotFoundException.java
package com.example.prototypeapp.exception;

// This provides the clean, specific exception for when a UserProfile is not found.
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}