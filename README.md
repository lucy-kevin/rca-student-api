# RCA Student API

A REST API for managing Research Code Academy students, cohorts, and progress tracking.

Built with Java, Spring Boot, and PostgreSQL.

## Tech Stack
- Java 21
- Spring Boot 4.0.5
- PostgreSQL
- Spring Data JPA
- Lombok
- Validation

## Getting Started

### Prerequisites
- Java 21
- PostgreSQL
- Maven

### Setup
1. Clone the repository
2. Create a PostgreSQL database called `rcadb`
3. Update `application.properties` with your database credentials
4. Run the application

## API Endpoints

### Students
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /students | Get all students |
| GET | /students/{id} | Get student by id |
| POST | /students | Register a student |
| PUT | /students/{id}/status | Update student status |
| DELETE | /students/{id} | Delete a student |

## Author
Kevin Ziyada Aseru
Research Code Academy — Cohort 2026
