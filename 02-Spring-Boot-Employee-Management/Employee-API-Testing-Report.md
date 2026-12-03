# Employee Management API Test Report

**Run date:** 2026-12-03  
**Result:** PASS — 4 Maven tests run, 0 failures, 0 errors, 0 skipped.

## Test setup

The integration test started the Spring Boot application on an ephemeral local HTTP port and sent requests through `TestRestTemplate`. It used an isolated H2 database in MySQL compatibility mode, not the employee_management MySQL database. The valid create request used the supplied Karthik sample JSON, including `joiningDate` `2026-12-03`.

## Endpoint results

| Endpoint | Method | Expected result | Actual result |
|---|---|---|---|
| `/employees` | POST | Create sample employee; 201 Created | 201 Created; response contained the generated ID and submitted employee details |
| `/employees` | GET | Return all employees; 200 OK | 200 OK; returned the created employee |
| `/employees/{id}` | GET | Return employee; 200 OK | 200 OK; returned the created employee by ID |
| `/employees/{id}` | PUT | Update employee; 200 OK | 200 OK; updated name, phone, department, designation, and salary were returned |
| `/employees/{id}` | DELETE | Delete employee; 204 No Content | 204 No Content; a subsequent GET returned 404 Not Found |
| `/employees/search?name=Karthik` | GET | Return name matches; 200 OK | 200 OK; returned the sample employee |
| `/employees/department/IT` | GET | Return department matches; 200 OK | 200 OK; returned the sample employee |
| `/employees` with an existing email | POST | Reject duplicate; 409 Conflict | 409 Conflict |
| `/employees` with an invalid email | POST | Reject validation error; 400 Bad Request | 400 Bad Request |
| `/employees` with a phone number other than 10 digits | POST | Reject validation error; 400 Bad Request | 400 Bad Request |
| `/employees` with salary `0` | POST | Reject validation error; 400 Bad Request | 400 Bad Request |
| `/employees/{missingId}` | GET | Missing employee; 404 Not Found | 404 Not Found |
| `/employees/{missingId}` | PUT | Missing employee; 404 Not Found | 404 Not Found |
| `/employees/{missingId}` | DELETE | Missing employee; 404 Not Found | 404 Not Found |

## MySQL scope

These API tests did not use MySQL. The local MySQL server responded on port 3306, but the passwordless login probe was rejected with MySQL error 1045. `DB_PASSWORD` was unset in the test environment, so authenticated JDBC connectivity to MySQL was not verified.