# Student Management API

## Overview

Student Management API is a RESTful web service built using Spring Boot and MongoDB. The application provides CRUD (Create, Read, Update, Delete) operations for managing student records.

This project was developed as part of the HKCS Java Developer Internship Assignment.

---

## Features

* Create a Student
* Retrieve All Students
* Retrieve Student by ID
* Update Student Information
* Delete Student
* Input Validation
* Exception Handling
* MongoDB Integration
* Swagger API Documentation

---

## Tech Stack

* Java 21
* Spring Boot 4
* Spring Data MongoDB
* MongoDB
* Maven
* Swagger OpenAPI
* Lombok
* Jakarta Validation

---

## Project Structure

```text
src/main/java/com/hkcs/student_management_api

├── controller
│   └── StudentController.java
│
├── service
│   └── StudentService.java
│
├── repository
│   └── StudentRepository.java
│
├── model
│   └── Student.java
│
├── exception
│   ├── ResourceNotFoundException.java
│   └── GlobalExceptionHandler.java
│
└── StudentManagementApiApplication.java
```

---

## Database Configuration

Configure MongoDB in:

```properties
src/main/resources/application.properties
```

```properties
spring.application.name=student-management-api

spring.data.mongodb.uri=mongodb://localhost:27017/studentdb
```

---

## Installation & Setup

### Prerequisites

* Java 21
* Maven
* MongoDB Community Server
* MongoDB Compass (Optional)
* IntelliJ IDEA / VS Code

### Clone Repository

```bash
git clone https://github.com/coderranjit03/hkcs-student-management-api.git
```

### Navigate to Project

```bash
cd student-management-api
```

### Start MongoDB

Ensure MongoDB is running locally on port 27017.

### Run Application

```bash
mvn spring-boot:run
```

Or run:

```text
StudentManagementApiApplication.java
```

from your IDE.

---

## API Endpoints

### Create Student

```http
POST /api/students
```

Request Body

```json
{
  "name": "Ranjit",
  "email": "ranjit@gmail.com",
  "course": "Java"
}
```

---

### Get All Students

```http
GET /api/students
```

---

### Get Student By ID

```http
GET /api/students/{id}
```

---

### Update Student

```http
PUT /api/students/{id}
```

Request Body

```json
{
  "name": "Ranjit Kadam",
  "email": "ranjit@gmail.com",
  "course": "Spring Boot"
}
```

---

### Delete Student

```http
DELETE /api/students/{id}
```

---

## Validation

The application validates incoming requests using Jakarta Validation.

Examples:

* Name cannot be blank
* Email must be in valid format
* Course cannot be blank

---

## Exception Handling

Custom exception handling has been implemented using:

* ResourceNotFoundException
* GlobalExceptionHandler

Appropriate HTTP status codes are returned for invalid requests and missing resources.

---

## Swagger Documentation

After starting the application, access Swagger UI using:

```text
http://localhost:8080/swagger-ui/index.html
```

Swagger provides interactive API documentation and testing.

---

## Testing

The APIs were tested using:

* Postman
* Swagger UI

---

## Screenshots

Screenshots for API testing, Swagger UI, and MongoDB data can be found in the `screenshots` folder.

---

## Author

Ranjit Kadam

Java Developer Intern Candidate
HKCS Internship Assignment
