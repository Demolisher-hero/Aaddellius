package com.example.prototypeapp.exception;

import com.example.prototypeapp.api.ErrorResponse; // Import the new DTO
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

@ControllerAdvice // Applies exception handling globally across all Controllers
public class GlobalExceptionHandler {

    // 1. HANDLER FOR WEB PAGES (Returns HTML View Name)
    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleWebResourceNotFound(ResourceNotFoundException ex, Model model) {
        // Adds the error message to the model so it can be displayed on an error page
        model.addAttribute("errorMessage", ex.getMessage());
        return "error/404"; // Renders src/main/resources/templates/error/404.html
    }

    // 2. HANDLER FOR REST APIs (Returns JSON ErrorResponse)
    @ExceptionHandler({
            ImageGenerationFailedException.class,
            ChatbotServiceException.class
    })
    public ResponseEntity<ErrorResponse> handleApiException(RuntimeException ex, WebRequest request) {

        // Determine the HTTP status code (Default to 500, services should use more specific exceptions)
        HttpStatus status = (ex instanceof ImageGenerationFailedException || ex instanceof ChatbotServiceException)
                ? HttpStatus.BAD_REQUEST // 400 for a service-level operational error
                : HttpStatus.INTERNAL_SERVER_ERROR; // 500 for general server errors

        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(LocalDateTime.now().toString())
                .status(status.value())
                .error(status.getReasonPhrase())
                .message(ex.getMessage())
                .path(request.getDescription(false).replace("uri=", ""))
                .build();

        return new ResponseEntity<>(errorResponse, status);
    }
}