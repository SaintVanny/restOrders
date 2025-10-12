package com.vanna.restorders.exception;

import com.vanna.restorders.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponse> handleRuntimeException(RuntimeException ex) {
        // Determine status based on message content
        HttpStatus status = determineStatus(ex.getMessage());

        ErrorResponse errorResponse = ErrorResponse.builder()
                .status(status.value())
                .error(status.getReasonPhrase())
                .message(ex.getMessage())
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.status(status).body(errorResponse);
    }

    /**
     * Handle validation errors (@Valid)
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(MethodArgumentNotValidException ex) {
        String message = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .reduce((a, b) -> a + "; " + b)
                .orElse("Validation failed");

        ErrorResponse errorResponse = ErrorResponse.builder()
                .status(HttpStatus.BAD_REQUEST.value())
                .error("Validation Error")
                .message(message)
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    /**
     * Determine HTTP status based on exception message
     */
    private HttpStatus determineStatus(String message) {
        if (message.contains("already exists")) {
            return HttpStatus.CONFLICT; // 409
        } else if (message.contains("not found")) {
            return HttpStatus.NOT_FOUND; // 404
        } else if (message.contains("Access denied") || message.contains("Invalid password")) {
            return HttpStatus.FORBIDDEN; // 403
        } else if (message.contains("Unauthorized")) {
            return HttpStatus.UNAUTHORIZED; // 401
        } else {
            return HttpStatus.INTERNAL_SERVER_ERROR; // 500
        }
    }
}