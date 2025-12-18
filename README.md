# Job Tracker API

A backend REST API built using Spring Boot for managing job applications with user authentication and authorization.

## Features
- User registration and login with JWT authentication
- Secure REST APIs using Spring Security
- Role-based and user-level access control
- CRUD operations for job applications
- Global exception handling and input validation
- MySQL database integration using JPA & Hibernate

## Tech Stack
- Java 17
- Spring Boot
- Spring Security (JWT)
- Spring Data JPA (Hibernate)
- MySQL
- Maven

## API Testing
- All APIs are tested using Postman
- Authentication is handled via JWT tokens passed in request headers

## Database
- MySQL (local environment)
- Hibernate used for ORM and schema management

## How to Run Locally

1. Clone the repository
2. Create a MySQL database
3. Update database credentials in `application.properties`
4. Run the application
5. Test APIs using Postman

## Project Focus
This project focuses on backend development concepts such as authentication, authorization, data persistence, and REST API design.
