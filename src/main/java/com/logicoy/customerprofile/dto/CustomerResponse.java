package com.logicoy.customerprofile.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * DTO representing the successful response returned by customer APIs.
 *
 * This class is used for:
 * - Create Customer success response
 * - Get Customer by ID success response
 *
 * It exposes only public, client-facing customer information.
 */
@Schema(
    description = "Customer response payload",
    example = """
    {
      "customerId": "CUST-1001",
      "firstName": "Nayeem",
      "lastName": "Khan",
      "email": "nayeem@gmail.com",
      "mobileNumber": "9876543210",
      "dateOfBirth": "1999-08-12"
    }
    """
)
public class CustomerResponse {

    @Schema(
        description = "System-generated public customer identifier used for future references",
        example = "CUST-1001"
    )
    private String customerId;

    @Schema(description = "Customer first name", example = "Nayeem")
    private String firstName;

    @Schema(description = "Customer last name", example = "Khan")
    private String lastName;

    @Schema(description = "Customer email address", example = "nayeem@gmail.com")
    private String email;

    @Schema(description = "Customer mobile number", example = "9876543210")
    private String mobileNumber;

    @Schema(
        description = "Customer date of birth in ISO format (YYYY-MM-DD)",
        example = "1999-08-12"
    )
    private String dateOfBirth;

    // Getters and Setters

    public String getCustomerId() {
        return customerId;
    }
    
    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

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
