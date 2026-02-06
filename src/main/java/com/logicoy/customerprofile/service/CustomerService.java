package com.logicoy.customerprofile.service;

import com.logicoy.customerprofile.dto.CreateCustomerRequest;
import com.logicoy.customerprofile.dto.CustomerResponse;

/**
 * Service interface that defines business operations
 * related to Customer Profile.
 *
 * This layer contains business logic and rules.
 * Controllers should depend on this interface, not implementations.
 */
public interface CustomerService {

    /**
     * Creates a new customer based on the given request.
     *
     * @param request client-provided customer details
     * @return created customer response with generated customerId
     */
    CustomerResponse createCustomer(CreateCustomerRequest request);

    /**
     * Retrieves customer details using customerId.
     *
     * @param customerId public customer identifier
     * @return customer profile details
     */
    CustomerResponse getCustomerById(String customerId);
}
