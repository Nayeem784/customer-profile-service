package com.logicoy.customerprofile.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * DTO representing the request payload for creating a new customer.
 *
 * This class defines the API contract for the Create Customer endpoint.
 * It contains only client-facing fields and validation rules.
 * No database or internal fields are exposed here.
 */
@Schema(description = "Request payload to create a customer")
public class CreateCustomerRequest {

    @Schema(description = "Customer first name", example = "Nayeem")
    @NotBlank(message = "First name is required")
    private String firstName;

    @Schema(description = "Customer last name", example = "Khan")
    @NotBlank(message = "Last name is required")
    private String lastName;

    @Schema(description = "Customer email address", example = "nayeem@gmail.com")
    @NotBlank(message = "Email is required")
    @Email(message = "Email format is invalid")
    private String email;

    @Schema(description = "Customer mobile number", example = "9876543210")
    @NotBlank(message = "Mobile number is required")
    @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number must be 10 digits")
    private String mobileNumber;

    @Schema(description = "Customer date of birth in ISO format (YYYY-MM-DD)", example = "1999-08-12")
    @NotBlank(message = "Date of birth is required")
    private String dateOfBirth;

    // Getters and Setters

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }
    
    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }
    
    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }
}
