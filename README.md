# springboot-habbitflow-svc


# HabitFlow Backend

## Overview

habbitflow-svc is a Spring Boot web service that powers the HabbitFlow application, enabling users to signup, login, create habits, track daily progress, maintain streaks, and monitor habit completion trends, record daily completions, track progress, and gain insights into their habit-building journey. 

The service provides secure, scalable, and extensible APIs for habit management and analytics, it follows modern software engineering practices with a layered architecture, RESTful APIs, data persistence, validation, exception handling, and extensibility for future features such as reminders, analytics, and social challenges.

---

## Features

* User registration and authentication
* Create, update, delete, and manage habits
* Daily habit completion tracking
* Habit streak calculation
* Progress monitoring and statistics
* Habit categories and organization
* Dashboard summary APIs
* RESTful API design
* Input validation and error handling
* Scalable and maintainable architecture

---

## Technology Stack

* Java 21
* Spring Boot
* Spring Data JPA
* Hibernate
* MySQL
* Maven
* Lombok
* Jakarta Validation
* Swagger / OpenAPI
* JUnit & Mockito

---

## Project Structure

```text
src/main/java/com/habitflow
├── controller
├── service
├── repository
├── entity
├── dto
├── mapper
├── exception
├── security
├── config
└── util
```

---

## Core Domain Models

### User

Represents an application user.

### Habit

Represents a habit created by a user.

### HabitLog

Stores daily completion records for habits.

### HabitStreak

Tracks current and longest streak information.

### HabitCategory

Organizes habits into categories.

---

## API Modules

### Authentication APIs

* Register User
* Login User
* Refresh Token

### Habit APIs

* Create Habit
* Update Habit
* Delete Habit
* Get Habit Details
* Get User Habits

### Tracking APIs

* Mark Habit Complete
* Mark Habit Incomplete
* Get Daily Progress

### Analytics APIs

* Current Streak
* Longest Streak
* Completion Rate
* Habit Summary Dashboard

---

## Running the Application

### Clone Repository

```bash
git clone https://github.com/<username>/habitflow-backend.git
cd habitflow-backend
```

### Configure Database

Update `application.yml` or `application.properties`.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/habitflow
spring.datasource.username=root
spring.datasource.password=password
```

### Run Application

```bash
mvn spring-boot:run
```

Application will start on:

```text
http://localhost:8080
```

---

## API Documentation

Swagger UI:

```text
http://localhost:8080/swagger-ui.html
```

OpenAPI Specification:

```text
http://localhost:8080/v3/api-docs
```

---

## Future Enhancements

* Habit reminders and notifications
* Weekly and monthly reports
* Goal tracking
* Social accountability groups
* Achievement badges
* AI-powered habit recommendations
* Calendar integration
* Mobile application support

---

## Design Goals

* Clean Architecture
* RESTful API Standards
* Scalability
* Maintainability
* Testability
* Production Readiness

---

## License

No License.

