# CPF Validation API

A RESTful API built with Java and Spring Boot to validate Brazilian Individual Taxpayer Registry numbers (CPF).

## Overview

**CPF Validation** is a backend project designed to validate Brazilian CPF numbers using the official check-digit calculation algorithm based on Modulo 11.

The application exposes an HTTP endpoint that receives a CPF and determines whether its structure and verification digits are valid.

The project focuses on backend development concepts, including layered architecture, dependency injection, separation of concerns, and business logic implementation.

## Features

- CPF validation using the Modulo 11 algorithm.
- Check-digit verification.
- Rejection of repeated-digit sequences.
- Input validation for null values, incorrect lengths, and non-numeric characters.
- REST API endpoint for CPF validation.
- Layered application architecture.
- Dependency injection with Spring.

## Technologies

| Technology | Purpose |
|---|---|
| Java 25 | Programming language |
| Spring Boot 4.2.0 | Backend framework |
| Spring Web MVC | HTTP endpoint handling |
| Lombok | Boilerplate code reduction |
| Maven | Dependency and build management |

## Project Structure

```text
cpf-validation/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/study/cpf_validation/
│   │   │       ├── controller/
│   │   │       │   └── CpfController.java
│   │   │       ├── model/
│   │   │       │   └── Cpf.java
│   │   │       ├── service/
│   │   │       │   └── CpfService.java
│   │   │       └── CpfValidationApplication.java
│   │   └── resources/
│   └── test/
│       └── java/
│           └── com/study/cpf_validation/
│               └── CpfValidationApplicationTests.java
│
├── .mvn/
├── mvnw
├── mvnw.cmd
└── pom.xml
```

## Architecture

The application follows a layered architecture, separating HTTP communication, application logic, and CPF validation.

### Controller Layer

**CpfController**

Responsible for handling incoming HTTP requests.

- Exposes the CPF validation endpoint.
- Receives the CPF through a request parameter.
- Delegates the validation process to `CpfService`.
- Returns the validation result.

### Service Layer

**CpfService**

Responsible for coordinating the validation operation.

- Receives the CPF from the controller.
- Delegates the validation to the `Cpf` component.
- Returns the validation result.

### Validation Layer

**Cpf**

Contains the core CPF validation algorithm.

- Checks the input length.
- Ensures that all characters are numeric.
- Rejects sequences containing only repeated digits.
- Calculates and verifies both check digits using Modulo 11.

## CPF Validation Algorithm

The Brazilian CPF consists of 11 numeric digits:

```text
XXX.XXX.XXX-XX
```

The last two digits are verification digits calculated using a Modulo 11 algorithm.

### First Check Digit

The first nine digits are multiplied by descending weights from 10 to 2.

The resulting values are summed and divided by 11.

The remainder determines the first verification digit:

- If the remainder is less than 2, the digit is 0.
- Otherwise, the digit is 11 minus the remainder.

### Second Check Digit

The first ten digits, including the previously calculated verification digit, are multiplied by descending weights from 11 to 2.

The same Modulo 11 rule is applied to determine the second verification digit.

The CPF is considered valid only when both calculated digits match the digits provided in the input.

## API Reference

### Validate CPF

**Endpoint**

```http
GET /api/cpf/validate?cpf={cpf}
```

**Request parameter**

| Parameter | Type | Description |
|---|---|---|
| cpf | String | CPF number containing 11 numeric digits |

**Example request**

```http
GET /api/cpf/validate?cpf=52998224725
```

**Successful validation response**

```text
CPF válido!
```

**Invalid CPF response**

```text
CPF inválido
```

> The current implementation returns plain text and uses HTTP 200 for both valid and invalid CPF results.

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 25.
- Maven (optional when using the Maven Wrapper).
- An IDE such as IntelliJ IDEA or Visual Studio Code.

### Clone the Repository

```bash
git clone https://github.com/vitordsbarros/cpf-validation.git
```

### Navigate to the Project

```bash
cd cpf-validation
```

### Run the Application

On Windows:

```bash
mvnw.cmd spring-boot:run
```

On Linux or macOS:

```bash
./mvnw spring-boot:run
```

The application will start using the default Spring Boot configuration.

### Test the Endpoint

Once the application is running, access:

```text
http://localhost:8080/api/cpf/validate?cpf=52998224725
```

## Future Improvements

- Support for formatted CPF inputs.
- Standardized JSON responses.
- Appropriate HTTP status codes.
- Custom exception handling.
- Automated unit tests for the validation algorithm.
- Integration tests for the REST endpoints.
- Input validation using Jakarta Bean Validation.
- Improved API documentation using OpenAPI and Swagger.

## Author

**Vitor S. Barros**

GitHub: [@vitordsbarros](https://github.com/vitordsbarros)

---

This project is part of my journey in backend development, focusing on Java, Spring Boot, software architecture, and the implementation of business rules.
