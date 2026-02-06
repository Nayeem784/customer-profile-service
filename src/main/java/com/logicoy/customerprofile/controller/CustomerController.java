package com.logicoy.customerprofile.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.logicoy.customerprofile.dto.CreateCustomerRequest;
import com.logicoy.customerprofile.dto.CustomerResponse;
import com.logicoy.customerprofile.dto.ErrorResponse;
import com.logicoy.customerprofile.service.CustomerService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import jakarta.validation.Valid;

/**
 * REST controller exposing Customer Profile APIs.
 *
 * Responsibilities:
 * - Handle HTTP requests and responses
 * - Validate input
 * - Delegate business logic to service layer
 *
 * This class should NOT contain business rules.
 */
@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {

    // Service dependency (business logic layer)
    private final CustomerService customerService;

    // Constructor-based dependency injection
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    /**
     * API to create a new customer.
     *
     * @param request validated customer creation request
     * @return created customer response
     */
    @Operation(
        summary = "Create a new customer",
        description = "Creates a customer profile and returns a generated customer ID"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "201",
            description = "Customer created successfully",
            content = @Content(schema = @Schema(implementation = CustomerResponse.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Validation error",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))
        )
    })
    @PostMapping
    public ResponseEntity<CustomerResponse> createCustomer(
            @Valid @RequestBody CreateCustomerRequest request) {

        // Delegate business logic to service
        CustomerResponse response = customerService.createCustomer(request);

        // Return HTTP 201 Created with response body
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * API to fetch customer details by customer ID.
     *
     * @param customerId public customer identifier
     * @return customer profile details
     */
    @Operation(
        summary = "Get customer by ID",
        description = "Fetches customer profile details using customer ID"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Customer found",
            content = @Content(schema = @Schema(implementation = CustomerResponse.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Customer not found",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))
        )
    })
    @GetMapping("/{customerId}")
    public ResponseEntity<CustomerResponse> getCustomerById(
            @Parameter(
                description = "Public customer identifier",
                example = "CUST-1001"
            )
            @PathVariable String customerId) {

        // Delegate business logic to service
        CustomerResponse response = customerService.getCustomerById(customerId);

        // Return HTTP 200 OK
        return ResponseEntity.ok(response);
    }
}
