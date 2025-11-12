package com.example.prototypeapp.api;

import lombok.Builder;
import lombok.Value;

/**
 * Standard, immutable DTO for sending API error messages (non-200 responses).
 */
@Value
@Builder
public class ErrorResponse {
    String timestamp;
    int status;
    String error;
    String message;
    String path;
}