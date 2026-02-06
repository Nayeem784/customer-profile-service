package com.logicoy.customerprofile.controller;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.logicoy.customerprofile.dto.CreateCustomerRequest;
import com.logicoy.customerprofile.dto.CustomerResponse;
import com.logicoy.customerprofile.dto.ErrorResponse;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import jakarta.validation.Valid;

/**
 * REST controller exposing Customer Profile APIs.
 *
 * This controller defines the API contract for external consumers.
 * It does not contain any database or business logic.
 */
@RestController
@RequestMapping("/api/v1/customers")
@Validated
public class CustomerController {

    /**
     * Creates a new customer.
     */
    @Operation(summary = "Create a new customer",
               description = "Creates a customer profile and returns a generated customer ID")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Customer created successfully"),
        @ApiResponse(responseCode = "400", description = "Validation error")
    })
    @PostMapping
    public ResponseEntity<CustomerResponse> createCustomer(
            @Valid @RequestBody CreateCustomerRequest request) {

        // Dummy response (no DB, contract-only)
        CustomerResponse response = new CustomerResponse();
        response.setCustomerId("CUST-" + UUID.randomUUID());
        response.setFirstName(request.getFirstName());
        response.setLastName(request.getLastName());
        response.setEmail(request.getEmail());
        response.setMobileNumber(request.getMobileNumber());
        response.setDateOfBirth(request.getDateOfBirth());

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    /**
     * Retrieves a customer by customer ID.
     */
    @Operation(summary = "Get customer by ID",
               description = "Fetches customer profile details using customer ID")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Customer found"),
        @ApiResponse(responseCode = "404", description = "Customer not found")
    })
    @GetMapping("/{customerId}")
    public ResponseEntity<?> getCustomerById(@PathVariable String customerId) {

        // Dummy condition for assignment
        if (!customerId.startsWith("CUST")) {
            ErrorResponse error = new ErrorResponse();
            error.setErrorCode("NOT_FOUND");
            error.setMessage("Customer not found");
            return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
        }

        CustomerResponse response = new CustomerResponse();
        response.setCustomerId(customerId);
        response.setFirstName("Nayeem");
        response.setLastName("Khan");
        response.setEmail("nayeem@gmail.com");
        response.setMobileNumber("9876543210");
        response.setDateOfBirth("1999-08-12");

        return ResponseEntity.ok(response);
    }
}
