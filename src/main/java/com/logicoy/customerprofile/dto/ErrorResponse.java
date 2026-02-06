package com.logicoy.customerprofile.dto;

import java.util.List;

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
@Schema(
    description = "Error response payload",
    example = """
    {
      "errorCode": "VALIDATION_ERROR",
      "message": "Invalid request data",
      "errors": [
        {
          "field": "email",
          "message": "Email format is invalid"
        },
        {
          "field": "mobileNumber",
          "message": "Mobile number must be 10 digits"
        }
      ]
    }
    """
)
public class ErrorResponse {

    @Schema(
        description = "Application-specific error code",
        example = "VALIDATION_ERROR"
    )
    private String errorCode;

    @Schema(
        description = "Human-readable error message",
        example = "Invalid request data"
    )
    private String message;

    @Schema(
        description = "List of field-level validation errors (present only for validation failures)"
    )
    private List<FieldError> errors;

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

    public List<FieldError> getErrors() {
        return errors;
    }

    public void setErrors(List<FieldError> errors) {
        this.errors = errors;
    }

    /**
     * DTO representing a single field validation error.
     */
    public static class FieldError {

        @Schema(description = "Name of the field that failed validation", example = "email")
        private String field;

        @Schema(description = "Validation error message", example = "Email format is invalid")
        private String message;

        public String getField() {
            return field;
        }

        public void setField(String field) {
            this.field = field;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }
    }
}
