Customer Profile API
Overview

Customer Profile API is a Spring Boot REST service that exposes customer profile endpoints for external consumers.
This project focuses on API contract design, versioning, and Swagger/OpenAPI documentation, without database or business logic implementation.

The API is designed so frontend and backend teams can work independently using the contract.

Tech Stack

Java 17

Spring Boot

Spring Web

Spring Validation

Swagger / OpenAPI (springdoc-openapi)

API Versioning

The API uses path-based versioning.

/api/v1/...


Why versioning?

Ensures backward compatibility

Allows future breaking changes without impacting existing consumers

Makes API contracts stable and predictable

Only v1 is implemented as part of this assignment.

Available APIs
1. Create Customer

Endpoint

POST /api/v1/customers


Description
Creates a customer profile and returns a generated customer ID.

Request Body (JSON)

{
  "firstName": "Nayeem",
  "lastName": "Khan",
  "email": "nayeem@gmail.com",
  "mobileNumber": "9876543210",
  "dateOfBirth": "1999-08-12"
}


Success Response (201)

{
  "customerId": "CUST-1001",
  "firstName": "Nayeem",
  "lastName": "Khan",
  "email": "nayeem@gmail.com",
  "mobileNumber": "9876543210",
  "dateOfBirth": "1999-08-12"
}


Validation Error (400)

{
  "errorCode": "INVALID_REQUEST",
  "message": "Validation error"
}

2. Get Customer by ID

Endpoint

GET /api/v1/customers/{customerId}


Description
Fetches customer profile details using customer ID.

Path Parameter

customerId (required)

Success Response (200)

{
  "customerId": "CUST-1001",
  "firstName": "Nayeem",
  "lastName": "Khan",
  "email": "nayeem@gmail.com",
  "mobileNumber": "9876543210",
  "dateOfBirth": "1999-08-12"
}


Not Found (404)

{
  "errorCode": "NOT_FOUND",
  "message": "Customer not found"
}

Swagger / OpenAPI Documentation

Swagger UI is enabled to provide interactive API documentation.

Swagger URL

http://localhost:8080/swagger-ui.html


Swagger includes:

API descriptions

Request/response schemas

Example JSON payloads

Success and error responses

The documentation is readable by non-developers.

Project Structure
customer-profile-service
├── controller
│   └── CustomerController.java
├── dto
│   ├── CreateCustomerRequest.java
│   ├── CustomerResponse.java
│   └── ErrorResponse.java
├── config
│   └── OpenApiConfig.java
└── application.properties

Notes

No database is used (contract-only implementation)

No service or repository layers are included

Internal IDs are not exposed

API responses are designed for external consumers

Conclusion

This project demonstrates clean API contract design using REST principles, versioning, and Swagger documentation.