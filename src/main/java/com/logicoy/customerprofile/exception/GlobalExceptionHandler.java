package com.logicoy.customerprofile.exception;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import com.logicoy.customerprofile.dto.ErrorResponse;
import com.logicoy.customerprofile.dto.ErrorResponse.FieldError;

/**
 * Global exception handler for the application.
 *
 * Responsibility:
 * - Capture exceptions thrown from controllers/services
 * - Convert them into a consistent ErrorResponse structure
 * - Ensure API error responses match the documented contract
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Handles validation errors triggered by @Valid.
     *
     * Example:
     * - Invalid email
     * - Missing required fields
     *
     * @param ex MethodArgumentNotValidException
     * @return standardized validation error response
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(
            MethodArgumentNotValidException ex) {

        // Extract field-level validation errors
        List<FieldError> fieldErrors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> {
                    FieldError fieldError = new FieldError();
                    fieldError.setField(error.getField());
                    fieldError.setMessage(error.getDefaultMessage());
                    return fieldError;
                })
                .collect(Collectors.toList());

        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.setErrorCode("VALIDATION_ERROR");
        errorResponse.setMessage("Invalid request data");
        errorResponse.setErrors(fieldErrors);

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorResponse);
    }

    /**
     * Handles business and resource-related errors.
     *
     * Example:
     * - Customer not found
     * - Email already exists
     *
     * @param ex ResponseStatusException
     * @return standardized error response
     */
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ErrorResponse> handleResponseStatusException(
            ResponseStatusException ex) {

        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.setErrorCode(ex.getStatusCode().toString());
        errorResponse.setMessage(ex.getReason());

        return ResponseEntity
                .status(ex.getStatusCode())
                .body(errorResponse);
    }

    /**
     * Fallback handler for unexpected exceptions.
     *
     * This prevents stack traces or internal details
     * from leaking to API consumers.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {

        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.setErrorCode("INTERNAL_SERVER_ERROR");
        errorResponse.setMessage("An unexpected error occurred");

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(errorResponse);
    }
}
