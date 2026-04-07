# NoteKeeper-API

A simple REST API for managing notes, built with Java and Spring Boot.
Supports full CRUD operations and search by title.

---

## Project Description

NoteKeeper-API is a backend REST API that lets you create, read, update, delete, and search notes.
It was built as a beginner-level project to learn how REST APIs work, how Spring Boot is structured,
and how to connect a Java application to a database using JPA and Hibernate.

There is no frontend — the API is tested directly using Postman.

---

## Features

- Create a new note
- Get all notes
- Get a single note by ID
- Update an existing note
- Delete a note
- Search notes by title keyword (case-insensitive, partial match)
- Input validation (title and content cannot be blank)
- Clean success and error JSON responses
- Auto-generated timestamps (createdAt, updatedAt)
- H2 in-memory database for development
- MySQL support (ready to switch)

---

## Technologies Used

| Technology          | Purpose                              |
|---------------------|--------------------------------------|
| Java 17             | Programming language                 |
| Spring Boot 3.x     | Backend framework                    |
| Spring Web          | Building REST API endpoints          |
| Spring Data JPA     | Database access without writing SQL  |
| Hibernate           | ORM — maps Java classes to DB tables |
| H2 Database         | In-memory database for development   |
| MySQL               | Production database (optional)       |
| Lombok              | Reduces boilerplate code             |
| Maven               | Build and dependency management      |
| Postman             | API testing                          |

---

## Project Structure

```
NoteKeeper-API/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── notesapp/
│   │   │           └── notekeeperapi/
│   │   │               │
│   │   │               ├── controller/
│   │   │               │   └── NoteController.java           # REST endpoints
│   │   │               ├── dto/
│   │   │               │   ├── NoteRequestDTO.java           # Input DTO
│   │   │               │   └── NoteResponseDTO.java          # Output DTO
│   │   │               ├── entity/
│   │   │               │   └── Note.java                     # JPA entity
│   │   │               ├── exception/
│   │   │               │   ├── GlobalExceptionHandler.java   # Global exception handler
│   │   │               │   └── NoteNotFoundException.java    # Custom exception
│   │   │               ├── repository/
│   │   │               │   └── NoteRepository.java           # JPA repository
│   │   │               ├── service/
│   │   │               │   ├── NoteService.java              # Service interface
│   │   │               │   └── NoteServiceImpl.java          # Implementation
│   │   │               │
│   │   │               └── NotekeeperApiApplication.java     # Main class
│   │   │
│   │   └── resources/
│   │       └── application.properties                        # Configuration
│   │
│   └── test/
│       └── java/
│           └── com/
│               └── notesapp/
│                   └── notekeeperapi/
│                       └── NotekeeperApiApplicationTests.java    # Integration tests
│
├── .gitattributes                                                # Git attributes
├── .gitignore                                                    # Git ignore rules
├── mvnw                                                          # Maven wrapper (Unix)
├── mvnw.cmd                                                      # Maven wrapper (Windows)
├── pom.xml                                                       # Maven dependencies
└── Readme.md                                                     # Readme File
```

**Layer breakdown:**

- **Controller** — receives the HTTP request and calls the service
- **Service** — contains the business logic
- **Repository** — talks to the database
- **Entity** — represents the database table
- **DTO** — controls what data comes in and goes out
- **Exception** — handles errors and returns proper responses

---

## API Endpoints

Base URL: `http://localhost:8080`

| Method | Endpoint                        | Description              | Status Code |
|--------|---------------------------------|--------------------------|-------------|
| POST   | /api/notes                      | Create a new note        | 201         |
| GET    | /api/notes                      | Get all notes            | 200         |
| GET    | /api/notes/{id}                 | Get a note by ID         | 200         |
| PUT    | /api/notes/{id}                 | Update a note            | 200         |
| DELETE | /api/notes/{id}                 | Delete a note            | 204         |
| GET    | /api/notes/search?keyword={key} | Search notes by title    | 200         |

---

## Sample API Responses

**Success Response — Create Note (201 Created)**

```json
{
    "id": 1,
    "title": "Shopping List",
    "content": "Milk, Eggs, Bread",
    "createdAt": "2025-01-15T10:30:00",
    "updatedAt": "2025-01-15T10:30:00"
}
```

**Error Response — Note Not Found (404)**

```json
{
    "status": 404,
    "error": "Not Found",
    "message": "No note found with id: 99"
}
```

**Error Response — Validation Failed (400)**

```json
{
    "status": 400,
    "error": "Bad Request",
    "message": "Title must not be blank. Please provide a title for the note."
}
```

---

## Database Schema

**Table: notes**

| Column     | Data Type     | Description                        |
|------------|---------------|------------------------------------|
| id         | BIGINT (PK)   | Auto-incremented primary key       |
| title      | VARCHAR       | Title of the note (required)       |
| content    | TEXT          | Content of the note (required)     |
| created_at | DATETIME      | Timestamp when the note was created|
| updated_at | DATETIME      | Timestamp when the note was updated|

**SQL (for reference):**

```sql
CREATE TABLE notes (
    id BIGINT NOT NULL AUTO_INCREMENT,
    title VARCHAR(255) NOT NULL,
    content TEXT NOT NULL,
    created_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL,
    PRIMARY KEY (id)
);
```

> Hibernate generates this table automatically — no need to run this manually.

---

## How to Run the Project

**1. Clone the repository**
```bash
git clone https://github.com/Himanshu76-Coder/NoteKeeper-API.git
cd NoteKeeper-API
```

**2. Open in your IDE**

Open the `NoteKeeper-API` folder directly in VS Code or IntelliJ IDEA.

**3. Database setup**

By default the project uses **H2 in-memory database** — no setup needed.

To switch to MySQL:
- Open `src/main/resources/application.properties`
- Comment out the H2 section
- Uncomment the MySQL section
- Update your MySQL username and password
- Create a database named `notekeeper_db` in MySQL Workbench

**4. Run the project**
```bash
mvn spring-boot:run
```
The app starts at: `http://localhost:8080`

**5. Verify it's running**

Open your browser and go to:
```
http://localhost:8080/h2-console
```
- JDBC URL: `jdbc:h2:mem:notekeeperdb`
- Username: `root`
- Password: *(leave empty)*

You should see the `NOTES` table in the left panel.

---

## Testing the API

Use **Postman** to test all endpoints.

**Base URL:** `http://localhost:8080/api/notes`

**Create a note:**
- Method: `POST`
- URL: `http://localhost:8080/api/notes`
- Header: `Content-Type: application/json`
- Body:
```json
{
    "title": "My Note",
    "content": "Note content goes here"
}
```

**Get all notes:**
- Method: `GET`
- URL: `http://localhost:8080/api/notes`

**Get note by ID:**
- Method: `GET`
- URL: `http://localhost:8080/api/notes/1`

**Update a note:**
- Method: `PUT`
- URL: `http://localhost:8080/api/notes/1`
- Body:
```json
{
    "title": "Updated Title",
    "content": "Updated content"
}
```

**Delete a note:**
- Method: `DELETE`
- URL: `http://localhost:8080/api/notes/1`

**Search notes by title:**
- Method: `GET`
- URL: `http://localhost:8080/api/notes/search?keyword=shopping`
- Returns all notes where the title contains the keyword
- Case-insensitive — `SHOPPING` and `shopping` return the same results
- Partial match — `shop` will match `Shopping List`
- No match — returns an empty array `[]`, not an error

---

## Learning Objectives

This project demonstrates the following backend skills:

- Building a REST API with Spring Boot
- Structuring a project using layered architecture (Controller → Service → Repository)
- Using Spring Data JPA to interact with a database
- Creating and using DTOs to separate request and response data
- Writing custom repository query methods
- Handling exceptions globally with `@RestControllerAdvice`
- Validating request input using `@NotBlank`
- Returning proper HTTP status codes (200, 201, 204, 400, 404)
- Using H2 for development and configuring MySQL for production
- Testing a REST API using Postman

---

## Author

**Himanshu Kumavat**

GitHub: https://github.com/Himanshu76-Coder
