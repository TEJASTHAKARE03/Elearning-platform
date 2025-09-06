# E-Learning Platform

A Java-based e-learning platform built with Spring Boot, JPA, and PostgreSQL.

## Technology Stack

- Java 21
- Spring Boot 3.2.4
- Spring Data JPA
- PostgreSQL
- Lombok
- Jakarta EE

## Project Structure

The application follows a typical Spring Boot architecture with the following components:

- **Model**: JPA entities representing the domain model
- **Repository**: Spring Data JPA repositories for data access
- **Service**: Business logic layer
- **Controller**: REST API endpoints

## Database Schema

The application uses the following main entities:

- Course
- Section
- Lecture
- Resource
- Author

## Setup Instructions

### Prerequisites

- Java 21
- PostgreSQL
- Maven

### Configuration

1. Clone this repository
2. Configure your PostgreSQL connection in `application.properties`
3. Run the application using Maven: `mvn spring-boot:run`

## API Documentation

API documentation is available through Swagger UI at `/swagger-ui.html` when the application is running.

## License

This project is licensed under the MIT License - see the LICENSE file for details.
