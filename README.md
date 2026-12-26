# Student CRUD REST API

A simple Student Management REST API built using **Java 21, Spring Boot, Spring Data JPA, and PostgreSQL (Neon)**.

This project provides REST APIs to create, read, update, and delete student records.

## Features

- Create a new student
- Get all students
- Get a student by ID
- Update student details
- Delete a student
- Input validation
- Email format validation
- Unique email constraint
- Global exception handling
- PostgreSQL database integration

## Tech Stack

| Technology | Usage |
|---|---|
| Java 21 | Programming Language |
| Spring Boot 4.2.1 | Backend Framework |
| Spring Web MVC | REST APIs |
| Spring Data JPA | Database Operations |
| Hibernate | ORM |
| PostgreSQL | Database |
| Neon | Cloud PostgreSQL Database |
| Maven | Build Tool |
| Postman | API Testing |

## Project Structure

```text
crudSpringBootDemo/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/rcaderavi/crudSpringBootDemo/
│   │   │       │
│   │   │       ├── Controller/
│   │   │       │   └── StudentController.java
│   │   │       │
│   │   │       ├── Entity/
│   │   │       │   └── StudentEntity.java
│   │   │       │
│   │   │       ├── Repository/
│   │   │       │   └── StudentRepository.java
│   │   │       │
│   │   │       ├── Service/
│   │   │       │   └── StudentService.java
│   │   │       │
│   │   │       ├── Exception/
│   │   │       │   └── GlobalExceptionHandler.java
│   │   │       │
│   │   │       └── CrudSpringBootDemoApplication.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│
├── pom.xml
└── README.md
```

## Requirements

Install the following before running the project:

- Java 21 or later
- Maven
- Git
- Postman (for API testing)
- PostgreSQL database (Neon recommended)

## Getting Started

### 1. Clone the Repository then

Navigate into the project:

```bash
cd crudSpringBootDemo
```

### 2. Configure the Database

Create a free PostgreSQL database on [Neon](https://neon.tech/).

Open:

```text
src/main/resources/application.properties
```

Add your database configuration:

```properties
spring.application.name=crudSpringBootDemo

spring.datasource.url=jdbc:postgresql://YOUR_NEON_HOST/YOUR_DATABASE?sslmode=require&channelBinding=require
spring.datasource.username=YOUR_DATABASE_USERNAME
spring.datasource.password=YOUR_DATABASE_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
```

Replace the database placeholders with your own Neon credentials.

**Important:** Never upload your actual database password or credentials to GitHub.

### 3. Run the Application

Using Maven:

```bash
mvn spring-boot:run
```

Or, if the Maven wrapper is available:

```bash
./mvnw spring-boot:run
```

The application will start at:

```text
http://localhost:8080
```

## API Endpoints

Base URL:

```text
http://localhost:8080/api/students
```

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/students` | Create a student |
| GET | `/api/students` | Get all students |
| GET | `/api/students/{id}` | Get student by ID |
| PUT | `/api/students/{id}` | Update student |
| DELETE | `/api/students/{id}` | Delete student |

## API Testing

You can test all endpoints using Postman.

### 1. Create Student

**Method:** POST

```http
http://localhost:8080/api/students
```

**Body → raw → JSON**

```json
{
  "name": "Demo",
  "age": 21,
  "email": "demoi@gmail.com",
  "rollNo": 1,
  "subject": "Computer Science"
}
```

### 2. Get All Students

**Method:** GET

```http
http://localhost:8080/api/students
```

Returns all student records.

### 3. Get Student By ID

**Method:** GET

```http
http://localhost:8080/api/students/1
```

Replace `1` with the actual student ID.

### 4. Update Student

**Method:** PUT

```http
http://localhost:8080/api/students/1
```

**Body → raw → JSON**

```json
{
  "name": "Demo",
  "age": 22,
  "email": "Demo@gmail.com",
  "rollNo": 1,
  "subject": "Artificial Intelligence"
}
```

Replace `1` with the actual student ID.

### 5. Delete Student

**Method:** DELETE

```http
http://localhost:8080/api/students/1
```

Replace `1` with the actual student ID.

## Student Fields

| Field | Data Type | Validation |
|---|---|---|
| id | Long | Auto-generated primary key |
| name | String | Required |
| age | Integer | Required, minimum 1 |
| email | String | Required, valid email, unique |
| rollNo | Integer | Required |
| subject | String | Student subject |

## HTTP Response Codes

| Status Code | Meaning |
|---|---|
| 200 OK | Request successful |
| 201 Created | Student created successfully |
| 204 No Content | Student deleted successfully |
| 400 Bad Request | Invalid input |
| 404 Not Found | Student not found |
| 409 Conflict | Duplicate email or data conflict |

## Database

This project uses PostgreSQL through Neon.

Hibernate automatically creates or updates the database table using:

```properties
spring.jpa.hibernate.ddl-auto=update
```

You do not need to manually create the student table.

## Author

**Ravi Sharma**

GitHub: [Your GitHub Profile](https://github.com/)

---

If you find this project useful, feel free to fork it, clone it, and use it for learning Spring Boot CRUD operations.
