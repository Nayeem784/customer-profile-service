package com.logicoy.customerprofile.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.logicoy.customerprofile.dto.CreateCustomerRequest;
import com.logicoy.customerprofile.dto.CustomerResponse;

/**
 * Implementation of CustomerService.
 *
 * This class contains business logic.
 * In a real application, this would interact with repositories/databases.
 */
@Service
public class CustomerServiceImpl implements CustomerService {

    /**
     * Business logic for creating a customer.
     *
     * @param request validated customer creation request
     * @return created customer response
     */
    @Override
    public CustomerResponse createCustomer(CreateCustomerRequest request) {

        // Business rule example:
        // Email must be unique (simulated check for assignment)
        if ("existing@gmail.com".equalsIgnoreCase(request.getEmail())) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Email already exists"
            );
        }

        // Build response object (system-generated data)
        CustomerResponse response = new CustomerResponse();
        response.setCustomerId("CUST-1001"); // dummy generated ID
        response.setFirstName(request.getFirstName());
        response.setLastName(request.getLastName());
        response.setEmail(request.getEmail());
        response.setMobileNumber(request.getMobileNumber());
        response.setDateOfBirth(request.getDateOfBirth());

        return response;
    }

    /**
     * Business logic for fetching customer by ID.
     *
     * @param customerId public customer identifier
     * @return customer profile details
     */
    @Override
    public CustomerResponse getCustomerById(String customerId) {

        // Business rule:
        // Customer ID must follow expected format
        if (!customerId.startsWith("CUST")) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Customer not found"
            );
        }

        // Dummy response for assignment (no DB)
        CustomerResponse response = new CustomerResponse();
        response.setCustomerId(customerId);
        response.setFirstName("Nayeem");
        response.setLastName("Khan");
        response.setEmail("nayeem@gmail.com");
        response.setMobileNumber("9876543210");
        response.setDateOfBirth("1999-08-12");

        return response;
    }
}
