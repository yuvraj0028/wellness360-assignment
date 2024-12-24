package com.application.taskmanagement.util;

import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.net.MalformedURLException;
import java.util.Map;

/**
 * Global exception handler to catch all exceptions across the application.
 * Provides centralized handling for exceptions and generates appropriate responses.
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Handles Invalid Format Exception and generates a response with error details.
     *
     * @param ex The exception to be handled.
     * @return A ResponseEntity containing the error details and HTTP status.
     */
    @ExceptionHandler(InvalidFormatException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<Map<String, Object>> handleInvalidFormatException(InvalidFormatException ex) {
        Map<String, Object> errorResponse = TaskUtil.responseJson(null, "Invalid value for enum field: " + ex.getValue() + ". Must be one of [PENDING, IN_PROGRESS, COMPLETED]");
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    /**
     * Handle NoResourceFoundException and generates a response with error details.
     *
     * @param ex The exception to be handled.
     * @return A ResponseEntity containing the error details and HTTP status.
     */
    @ExceptionHandler(NoResourceFoundException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<Map<String, Object>> handleNotFound(Exception ex) {
        Map<String, Object> errorResponse = TaskUtil.responseJson(null, ex.getMessage()+" Id not found.");
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    /**
     * Handles HttpRequestMethodNotSupportedException and generates a response with error details.
     *
     * @param ex The exception to be handled.
     * @return A ResponseEntity containing the error details and HTTP status.
     */
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    @ResponseStatus(HttpStatus.METHOD_NOT_ALLOWED)
    public ResponseEntity<Map<String, Object>> handleException(Exception ex) {
        Map<String, Object> errorResponse = TaskUtil.responseJson(null, ex.getMessage() + ", Method not allowed.");
        return new ResponseEntity<>(errorResponse, HttpStatus.METHOD_NOT_ALLOWED);
    }

    /**
     * Handles MalformedURLException and generates a response with error details.
     *
     * @param ex The exception to be handled.
     * @return A ResponseEntity containing the error details and HTTP status.
     */
    @ExceptionHandler(MalformedURLException.class)
    public ResponseEntity<Map<String, Object>> handleMalformedURLException(MalformedURLException ex) {
        Map<String, Object> errorResponse = TaskUtil.responseJson(null, ex.getMessage());
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }
}