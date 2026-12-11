# CampusConnect – College Academic Management System

**A Backend Application built using Java, Spring Boot, Hibernate and PostgreSQL.**

![Java](https://img.shields.io/badge/Java-25-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1.1-brightgreen)
![PostgreSQL](https://img.shields.io/badge/Database-PostgreSQL-blue)
![Hibernate](https://img.shields.io/badge/ORM-Hibernate-yellow)
![Maven](https://img.shields.io/badge/Build-Maven-red)
![Status](https://img.shields.io/badge/Status-In%20Development-orange)

## 1. Project Overview

CampusConnect is a College Academic Management System designed to simplify and organize academic administration through a centralized application.

The system aims to manage student information, departments, faculty, courses, enrollments and attendance records.

The project is being developed using Java and Spring Boot for backend development, PostgreSQL for database management, and Hibernate/JPA for object-relational mapping.

The primary focus of the project is to develop a structured, scalable and maintainable backend application following layered architecture and RESTful API principles.

**Project Status:** Ongoing Development.

## 2. Problem Statement

Managing academic information manually or through disconnected systems can lead to data duplication, difficulty in maintaining records and inefficient information retrieval.

CampusConnect aims to address these challenges by providing a centralized system for managing college academic information.

The application is being developed incrementally, beginning with student and department management before expanding into other academic modules.

## 3. Project Objectives

- Develop a centralized academic management system.
- Implement RESTful APIs using Java and Spring Boot.
- Manage student and department information efficiently.
- Establish relationships between database entities using Hibernate and JPA.
- Maintain data consistency through validation and exception handling.
- Implement a layered backend architecture.
- Extend the application with authentication, faculty, courses and attendance management.

## 4. Technology Stack

| Technology | Purpose |
|---|---|
| Java 25 | Backend programming language |
| Spring Boot 4.1.1 | Backend application development |
| Spring Data JPA | Database interaction |
| Hibernate ORM | Object-relational mapping |
| PostgreSQL 18 | Relational database |
| Maven 3.10.0 | Dependency and build management |
| Postman | API testing |
| IntelliJ IDEA | Development environment |
| Git and GitHub | Version control |

## 5. System Architecture

The application follows a layered architecture to separate responsibilities and improve maintainability.

### Architecture Flow

Client (Postman / Frontend)

↓

Controller Layer

↓

Service Layer

↓

Repository Layer

↓

Hibernate / Spring Data JPA

↓

PostgreSQL Database

### Layer Responsibilities

**1. Controller Layer**

- Handles incoming HTTP requests.
- Exposes REST API endpoints.
- Communicates with the service layer.
- Returns appropriate HTTP responses.

**2. Service Layer**

- Contains business logic.
- Processes application requests.
- Performs validations and business rule checks.
- Coordinates repository operations.

**3. Repository Layer**

- Handles database operations.
- Uses Spring Data JPA.
- Provides methods for retrieving, saving, updating and deleting records.

**4. Entity Layer**

- Represents database tables.
- Defines entity attributes and relationships.
- Uses Hibernate and JPA annotations.

**5. DTO Layer**

- Separates API request and response objects from database entities.
- Handles request validation.
- Controls the information exposed through APIs.

**6. Exception Layer**

- Handles application-specific exceptions.
- Provides centralized exception handling.
- Returns meaningful error responses.

## 6. Implemented Features

### Student Management

The Student Management module provides functionality for managing student records.

Implemented functionality:

- Create student records.
- Retrieve student details.
- Update student information.
- Partially update student details.
- Delete student records.
- Search students by first name, last name and full name.
- Filter students using department and academic year.
- Pagination and sorting support.
- Duplicate email validation.
- Student-specific exception handling.

### Department Management

The Department Management module is being developed to maintain department information.

Department attributes:

- Department ID
- Department Name
- Department Code
- Department Description

Implemented and ongoing functionality:

- Department entity and database table.
- Department repository.
- Department service and controller.
- Department CRUD API development.
- Department data retrieval and management.
- Integration with the Student module through entity relationships.

### Validation and Exception Handling

The application incorporates validation and exception-handling mechanisms.

- Request validation using Jakarta Validation annotations.
- Duplicate email checking.
- Student not found exception.
- Department not found exception.
- Centralized exception handling using GlobalExceptionHandler.

### Database Integration

- PostgreSQL database integration.
- Hibernate ORM configuration.
- Spring Data JPA repositories.
- Entity-to-table mapping.
- Database schema updates using Hibernate's `ddl-auto=update` configuration.

## 7. Database Design

The application currently focuses on two primary entities.

### Student Entity

Stores student-related information.

| Attribute | Description |
|---|---|
| id | Unique student identifier |
| firstName | Student's first name |
| lastName | Student's last name |
| email | Student email address |
| phoneNumber | Contact number |
| dateOfBirth | Date of birth |
| gender | Gender information |
| address | Residential address |
| enrollmentDate | Enrollment date |
| year | Academic year |
| studentStatus | Current student status |
| dept | Associated department |

### Department Entity

Stores department-related information.

| Attribute | Description |
|---|---|
| deptid | Unique department identifier |
| name | Department name |
| code | Unique department code |
| description | Department description |
| students | Associated students |

### Entity Relationship

One Department can have multiple Students.

Each Student belongs to one Department.

Relationship: One-to-Many (Department to Student).

The relationship is implemented using JPA annotations such as `@OneToMany` and `@ManyToOne`.

**Note:** The Student–Department relationship is currently under integration and verification.

## 8. REST API Endpoints

The following endpoints describe the intended API structure. Verify each endpoint against the current controller implementation before marking it as tested.

### Student APIs

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | /students | Create a student |
| GET | /students | Retrieve student records |
| GET | /students/{id} | Retrieve student by ID |
| PUT | /students/{id} | Update student details |
| PATCH | /students/{id} | Partially update student details |
| DELETE | /students/{id} | Delete a student |

### Department APIs

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | /departments | Create a department |
| GET | /departments | Retrieve departments |
| GET | /departments/{id} | Retrieve department by ID |
| PUT | /departments/{id} | Update department details |
| DELETE | /departments/{id} | Delete a department |

**Note:** Endpoint availability and exact request formats should be confirmed against the latest controller code.

## 9. Project Structure

The project follows a layered package structure.

```text
student_management/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/student_management/
│   │   │       │
│   │   │       ├── StudentManagementApplication.java
│   │   │       │
│   │   │       ├── Entity/
│   │   │       │   ├── Student.java
│   │   │       │   └── department.java
│   │   │       │
│   │   │       ├── Controller/
│   │   │       │   ├── StudentController.java
│   │   │       │   └── DepartmentController.java
│   │   │       │
│   │   │       ├── Service/
│   │   │       │   ├── StudentService.java
│   │   │       │   └── DepartmentService.java
│   │   │       │
│   │   │       ├── Repository/
│   │   │       │   ├── StudentRepository.java
│   │   │       │   └── DepartmentRepository.java
│   │   │       │
│   │   │       ├── dto/
│   │   │       │   ├── StudentRequest.java
│   │   │       │   ├── StudentResponse.java
│   │   │       │   └── StudentPatchRequest.java
│   │   │       │
│   │   │       └── exception/
│   │   │           ├── StudentNotFoundException.java
│   │   │           ├── DepartmentNotFoundException.java
│   │   │           ├── DuplicateEmailException.java
│   │   │           └── GlobalExceptionHandler.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│
├── pom.xml
└── README.md
```

*The above is a representative structure. Update filenames and folders to match your actual repository.*

## 10. Installation and Setup

Follow these steps to run the project locally.

### Prerequisites

Install the following:

- Java JDK 25
- Apache Maven 3.10.0
- PostgreSQL 18
- IntelliJ IDEA
- Postman

### Step 1: Clone the Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

### Step 2: Open the Project

Open the cloned project in IntelliJ IDEA.

### Step 3: Create the Database

Create a PostgreSQL database named:

```sql
CREATE DATABASE student_management;
```

### Step 4: Configure Database Connection

Update the following properties in `application.properties`:

```properties
spring.application.name=student_management

server.port=8080

spring.datasource.url=jdbc:postgresql://localhost:5432/student_management
spring.datasource.username=YOUR_DB_USERNAME
spring.datasource.password=YOUR_DB_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

Replace the database username and password with your local PostgreSQL credentials.

**Security Note:** Never upload actual database passwords or other sensitive credentials to GitHub.

### Step 5: Run the Application

Run the following Maven command:

```bash
mvn spring-boot:run
```

Alternatively, run `StudentManagementApplication.java` from IntelliJ IDEA.

The application runs at:

```text
http://localhost:8080
```

## 11. API Testing

The REST APIs are tested using Postman.

Testing includes:

- Creating student records.
- Retrieving student information.
- Updating student records.
- Partially updating student information.
- Deleting student records.
- Retrieving and managing departments.
- Checking validation errors.
- Testing duplicate email handling.
- Verifying database records.

Postman screenshots and sample request/response examples will be added as development progresses.

## 12. Future Enhancements

The following modules are planned for future development:

- User Authentication and Authorization using Spring Security.
- Password encryption using BCrypt.
- JWT-based authentication.
- Faculty Management.
- Course Management.
- Faculty-Course Assignment.
- Student Course Enrollment.
- Attendance Management.
- Unit and integration testing using JUnit and Mockito.
- API documentation using Swagger/OpenAPI.
- React-based frontend integration.
- Docker containerization and deployment.

## 13. Learning Outcomes

Through this project, I am gaining practical experience in:

- Java backend development.
- Spring Boot application development.
- REST API design and implementation.
- Layered architecture.
- Hibernate and Spring Data JPA.
- Entity relationships and relational database design.
- DTOs and request validation.
- Exception handling.
- PostgreSQL database integration.
- API testing using Postman.
- Git and GitHub version control.

## 14. Current Development Status

CampusConnect is actively under development.

The project is being implemented incrementally, with the initial focus on Student and Department Management.

The next development stages include completing entity relationship integration, verifying database consistency and implementing additional academic modules.

## 15. Author

**Vaishnavi Kota**

B.Tech – Computer Science and Engineering (AI & ML)

GitHub: [vaishnavi12075](https://github.com/vaishnavi12075)

LinkedIn: [Vaishnavi Kota](https://www.linkedin.com/in/vaishnavi-kota-5a1936390/)

---

*CampusConnect is an academic project developed to strengthen practical knowledge of Java, Spring Boot, backend engineering and database management.*
