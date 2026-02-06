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
@Schema(
    description = "Request payload to create a customer",
    example = """
    {
      "firstName": "Nayeem",
      "lastName": "Khan",
      "email": "nayeem@gmail.com",
      "mobileNumber": "9876543210",
      "dateOfBirth": "1999-08-12"
    }
    """
)
public class CreateCustomerRequest {

    @NotBlank(message = "First name is required")
    @Schema(
        description = "Customer's first name as per official records",
        example = "Nayeem"
    )
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Schema(
        description = "Customer's last name as per official records",
        example = "Khan"
    )
    private String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Email format is invalid")
    @Schema(
        description = "Customer email address (must be unique)",
        example = "nayeem@gmail.com"
    )
    private String email;

    @NotBlank(message = "Mobile number is required")
    @Pattern(
        regexp = "^[0-9]{10}$",
        message = "Mobile number must be a 10-digit Indian mobile number"
    )
    @Schema(
        description = "10-digit Indian mobile number without country code",
        example = "9876543210"
    )
    private String mobileNumber;

    @NotBlank(message = "Date of birth is required")
    @Pattern(
        regexp = "^\\d{4}-\\d{2}-\\d{2}$",
        message = "Date of birth must be in YYYY-MM-DD format"
    )
    @Schema(
        description = "Customer date of birth in ISO format (YYYY-MM-DD)",
        example = "1999-08-12"
    )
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
