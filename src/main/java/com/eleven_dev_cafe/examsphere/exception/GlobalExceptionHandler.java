package com.eleven_dev_cafe.examsphere.exception;

import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotExistException.class)
    public ResponseEntity<?> handleNotFoundException(
            ResourceNotExistException ex, WebRequest request
    ) {

        return error(ex.getMessage(), request, HttpStatus.NOT_FOUND, "Data Not Found Error");
    }

    @ExceptionHandler(InternalServiceException.class)
    public ResponseEntity<?> HandleInterServiceError(
            InternalServiceException ex, WebRequest request
    ) {
        Throwable root = ex;
        while (root.getCause() != null && root.getCause() != root) {
            root = root.getCause();
        }

        root.printStackTrace();

        return error(
                root.getMessage(),
                request,
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Internal Server Error"
        );
        //return error(ex.getMessage(), request, HttpStatus.BAD_REQUEST, "Internal Service Error");
    }

    @ExceptionHandler(DuplicateDataException.class)
    public ResponseEntity<?> handleDuplicateException(
            DuplicateDataException ex, WebRequest request
    ) {
        return error(ex.getMessage(), request, HttpStatus.CONFLICT, "Duplicate Resource Error");
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleServerException(Exception ex, WebRequest request) {
        return error(ex.getMessage(), request, HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationErrors(
            MethodArgumentNotValidException ex, WebRequest request
    ) {
        Map<String, Object> errors = new HashMap<>();
        // Field-level errors (e.g. @NotBlank, @Positive, etc.)
        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage())
        );

        // Class-level errors (e.g. validate with class)
        ex.getBindingResult().getGlobalErrors().forEach(error ->
                errors.put(error.getObjectName(), error.getDefaultMessage())
        );

        Map<String, Object> response = new HashMap<>();
        response.put("timestamp", LocalDateTime.now());
        response.put("path", request.getDescription(false));
        response.put("status", HttpStatus.BAD_REQUEST.value());
        response.put("error", "Parameter Validation Failed");
        response.put("details", errors);

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }


    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Map<String, Object>> handleConstraintViolation(
            ConstraintViolationException ex, WebRequest request
    ) {
        Map<String, Object> errors = new HashMap<>();
        ex.getConstraintViolations().forEach(error -> {
            String field = error.getPropertyPath().toString();
            String message = error.getMessage();
            errors.put(field, message);
        });

        Map<String, Object> response = new HashMap<>();
        response.put("timestamp", LocalDateTime.now());
        response.put("path", request.getDescription(false));
        response.put("status", HttpStatus.BAD_REQUEST.value());
        response.put("error", "Validation Failed Error");
        response.put("details", errors);

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<?> error(
            String errorMessage,
            WebRequest request,
            HttpStatus status,
            String errorType
    ) {
        Map<String, Object> response = new HashMap<>();
        response.put("timestamp", LocalDateTime.now());
        response.put("path", request.getDescription(false));
        response.put("status", status.value());
        response.put("error", errorType);
        response.put("details", errorMessage);

        return new ResponseEntity<>(response, status);
    }
}
