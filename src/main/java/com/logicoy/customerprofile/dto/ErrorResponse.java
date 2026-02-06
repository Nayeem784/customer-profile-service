package com.logicoy.customerprofile.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * DTO representing error responses returned by the API.
 *
 * This class provides a consistent error structure for:
 * - Validation errors (400)
 * - Resource not found errors (404)
 *
 * It helps frontend consumers handle errors predictably.
 */
@Schema(description = "Error response payload")
public class ErrorResponse {

    @Schema(description = "Application-specific error code", example = "INVALID_REQUEST")
    private String errorCode;

    @Schema(description = "Human-readable error message", example = "Email format is invalid")
    private String message;

    // Getters and Setters

    public String getErrorCode() {
        return errorCode;
    }
    
    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
}
