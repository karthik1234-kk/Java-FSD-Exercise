# User Management API Testing Report

## Test setup

The checks ran as HTTP integration tests against a Spring Boot server on a random local port, backed by an isolated in-memory H2 database in MySQL compatibility mode. They did not use or modify a MySQL database. The valid create request used the provided sample fields: `name`, `email`, and `phone`.

## Results

| Endpoint | Method | Expected result | Actual result |
|---|---|---|---|
| `/users` | POST | Create user; `201 Created`; return ID and user details | `201 Created`; returned Karthik, `karthik@gmail.com`, and `phoneNumber: 9876543210` |
| `/users` | GET | Return all users; `200 OK` | `200 OK`; returned a non-empty list containing the created user |
| `/users/{id}` | GET | Return matching user; `200 OK` | `200 OK`; returned the created user's ID and details |
| `/users/{id}` | PUT | Update user; `200 OK`; return updated details | `200 OK`; name and phone number reflected the update |
| `/users/{id}` | DELETE | Delete user; `204 No Content` | `204 No Content`; a subsequent GET for that ID returned `404 Not Found` |
| `/users` | POST with existing email | Reject duplicate; `409 Conflict` | `409 Conflict` |
| `/users` | POST with invalid email | Reject validation failure; `400 Bad Request` | `400 Bad Request` |
| `/users` | POST with phone number other than 10 digits | Reject validation failure; `400 Bad Request` | `400 Bad Request` |
| `/users/{missingId}` | GET | Missing user; `404 Not Found` | `404 Not Found` |
| `/users/{missingId}` | PUT | Missing user; `404 Not Found` | `404 Not Found` |
| `/users/{missingId}` | DELETE | Missing user; `404 Not Found` | `404 Not Found` |

## Test run

`mvn test` completed successfully: 4 tests run, 0 failures, 0 errors. This includes the HTTP integration test and three service unit tests.

The example's `phone` field was not accepted by the original request DTO, which expected `phoneNumber`. The request DTO now accepts `phone` as an alias while keeping `phoneNumber` as the response field. All checks above were run after that fix.
