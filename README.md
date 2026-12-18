## Overview

The project follows a layered architecture (Controller → Service → Repository) to keep the code clean, maintainable, and easy for a team to work on together. It is the third iteration of the Sparsh project, with improvements in structure, API design, and configuration management.

## Key Features

- User management with user-specific endpoints (e.g. `/users/{userId}/...`)
- Booking creation, retrieval, update, and cancellation
- RESTful API design with proper HTTP methods and status codes
- Input validation and error handling
- Database integration using Spring Data JPA
- Environment-based configuration (`application.properties` and a local override file for secrets)

## Tech Stack

| Area | Technology |
|------|-----------|
| Language | Java |
| Framework | Spring Boot |
| Build Tool | Maven (with Maven Wrapper) |
| Persistence | Spring Data JPA / Hibernate |
| Database | MySQL / PostgreSQL (update as needed) |
| IDE | IntelliJ IDEA |

## Project Structure

src/main/java        -> application source code (controllers, services, repositories, models)
src/main/resources   -> configuration files (application.properties)
src/test             -> unit and integration tests
pom.xml              -> Maven dependencies and build configuration

## API Endpoints (examples)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/bookings` | Create a new booking |
| GET | `/api/users/{userId}/bookings` | Get all bookings of a user |
| GET | `/api/bookings/{bookingId}` | Get a booking by ID |
| PUT | `/api/bookings/{bookingId}` | Update a booking |
| DELETE | `/api/bookings/{bookingId}` | Cancel a booking |

> Replace these with your actual endpoints.

## Purpose

This project is developed collaboratively by a team of students/developers to practice building production-style backend systems, working with Git branching and pull requests, and following good practices in API design and team collaboration.
