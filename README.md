# Task Manager API

## Tech Stack
- Java 17
- Spring Boot 3.5
- Spring Data JPA
- H2 Database
- Swagger
- Maven

## How to Run the Project

1. Clone or download the project
2. Open in IntelliJ / Eclipse
3. Run the main class:

TaskManagerApplication.java

Or using Maven:

mvn spring-boot:run

Server will start on:
http://localhost:8080

## Swagger API Documentation

Open:

http://localhost:8080/swagger-ui/index.html

All APIs can be tested from Swagger.

## H2 Database Console

http://localhost:8080/h2-console

JDBC URL:
jdbc:h2:mem:taskdb

Username:
sa

Password:
(blank)

## Implemented APIs

POST /tasks  
GET /tasks/{id}  
PUT /tasks/{id}  
DELETE /tasks/{id}  
GET /tasks  
GET /tasks/search  
GET /tasks/summary  
GET /tasks/recommended  
GET /tasks/paginated  
GET /tasks/export

## Extra Features

- Validation
- DTO Layer
- Global Exception Handling
- Scheduler
- CSV Export
- Manual Pagination
- Swagger Documentation

## Note:

-To quickly populate sample data, run the first 3 APIs in the Postman collection (Create Task APIs).