# Logyu API

A RESTful backend API for project tracking and progress documentation.

Logyu is designed for creatives, engineers, developers, and anyone who wants to document their work and track the progress of their projects.

Users can create projects, maintain individual entries under each project, and build a record of their progress over time. Rather than functioning as a social media platform, Logyu focuses on project organization, documentation, and ownership.

## Features

- **User Authentication** – User registration and login.
- **JWT Authorization** – Secure authentication using JSON Web Tokens.
- **Project Management** – Create, retrieve, update, and delete projects.
- **Entry Management** – Create and manage progress entries associated with projects.
- **Profile Management** – Create and manage user profiles.
- **Relational Data Management** – Entity relationships and cascading operations between related records.
- **Protected Endpoints** – Restrict access to authorized users.

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Spring Boot | Backend framework |
| Spring Data JPA | Database interaction |
| Hibernate | ORM |
| PostgreSQL | Relational database |
| Maven | Dependency management and build automation |
| JWT | Authentication and authorization |
| Swagger / OpenAPI | API documentation |
| Postman | API testing |

## Project Architecture

Logyu follows a RESTful API architecture, separating application logic from database operations.

### Entities

The application currently consists of four primary entities:

- **User** – Represents registered users and their authentication information.
- **Profile** – Stores user profile information.
- **Project** – Represents projects created by users.
- **Entry** – Represents individual progress records associated with projects.

## API Endpoints

All endpoints are prefixed with `/api`.

### Authentication

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/signup` | Register a new user |
| POST | `/api/auth/login` | Authenticate a user |

### Projects

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/projects` | Retrieve all projects |
| GET | `/api/projects/{id}` | Retrieve a project |
| POST | `/api/projects` | Create a project |
| PUT | `/api/projects/{id}` | Update a project |
| DELETE | `/api/projects/{id}` | Delete a project |

### Profiles

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/profiles` | Retrieve all profiles |
| GET | `/api/profiles/{id}` | Retrieve a profile |
| POST | `/api/profiles` | Create a profile |
| PUT | `/api/profiles/{id}` | Update a profile |
| DELETE | `/api/profiles/{id}` | Delete a profile |

### Entries

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/entries` | Retrieve all entries |
| GET | `/api/entries/{id}` | Retrieve an entry |
| POST | `/api/entries` | Create an entry |
| PUT | `/api/entries/{id}` | Update an entry |
| DELETE | `/api/entries/{id}` | Delete an entry |

## Prerequisites

Before running the application, make sure you have:

- Java Development Kit (JDK) 17
- PostgreSQL
- Maven (or use the included Maven Wrapper)

## Installation and Setup

1. Clone the repository.

   ```bash
   git clone <repository-url>
   ```

2. Navigate to the project directory.

   ```bash
   cd logyu
   ```

3. Configure your PostgreSQL database connection.

4. Run the application.

   ```bash
   ./mvnw spring-boot:run
   ```

## API Documentation

Logyu uses Swagger UI for interactive API documentation.

Once the application is running, access:

```text
http://localhost:8080/swagger-ui/index.html
```

## Testing

API endpoints can be tested using Postman or Swagger UI.

Integration testing is not yet implemented.

## Development Status

Logyu is currently under development. Some features and testing implementations are still in progress.
