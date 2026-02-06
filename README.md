Customer Profile Service – API Contract (Module 6)
Overview

This project exposes a Customer Profile REST API intended for external consumers.
The focus of this module is to design a clear, stable API contract that allows frontend and backend teams to work independently.

The implementation intentionally avoids database and persistence logic to keep the emphasis on:

API structure

Request/response models

Validation

Error handling

Swagger documentation

API Versioning

The API is versioned using a URI-based strategy:

/api/v1/customers

Why URI versioning?

Explicit and easy to understand

Safe for external consumers

Allows backward compatibility when introducing breaking changes

Widely used in real-world REST APIs

Future changes will be introduced under /api/v2 without impacting existing clients.

Exposed APIs
1. Create Customer

Endpoint

POST /api/v1/customers


Description
Creates a new customer profile and returns a system-generated public customer ID.

Request Body Example

{
  "firstName": "Nayeem",
  "lastName": "Khan",
  "email": "nayeem@gmail.com",
  "mobileNumber": "9876543210",
  "dateOfBirth": "1999-08-12"
}


Success Response (201 Created)

{
  "customerId": "CUST-1001",
  "firstName": "Nayeem",
  "lastName": "Khan",
  "email": "nayeem@gmail.com",
  "mobileNumber": "9876543210",
  "dateOfBirth": "1999-08-12"
}

2. Get Customer by ID

Endpoint

GET /api/v1/customers/{customerId}


Description
Fetches customer profile details using a public customer identifier.

Path Variable Example

/api/v1/customers/CUST-1001


Success Response (200 OK)

{
  "customerId": "CUST-1001",
  "firstName": "Nayeem",
  "lastName": "Khan",
  "email": "nayeem@gmail.com",
  "mobileNumber": "9876543210",
  "dateOfBirth": "1999-08-12"
}

Error Handling

The API uses a consistent error response structure across all endpoints.

Validation Error (400 Bad Request)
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

Resource Not Found (404 Not Found)
{
  "errorCode": "NOT_FOUND",
  "message": "Customer not found"
}


A global exception handler ensures all errors follow this structure and prevents internal details from leaking to consumers.

Swagger / OpenAPI Documentation

Swagger UI is enabled to document:

API endpoints

Request and response models

Field-level descriptions

Example payloads

Swagger is designed to be readable by non-developers, including testers and product stakeholders.

Once the application is started, Swagger UI can be accessed at:

/swagger-ui.html


(or /swagger-ui/index.html depending on Spring Boot version)

Design Principles Followed

Clear separation of concerns (Controller, Service, DTO)

No business logic in controllers

No internal database identifiers exposed

Flat and predictable JSON structures

ISO date format (YYYY-MM-DD)

Contract-first API design

Backend and frontend can be developed independently

Notes

Persistence and database integration are intentionally excluded for this module.

Dummy data is used to demonstrate API behavior.

The structure supports easy extension for real database logic in future modules.

Conclusion

This project demonstrates a clean and maintainable API contract that aligns with real-world REST API standards and supports independent frontend and backend development.