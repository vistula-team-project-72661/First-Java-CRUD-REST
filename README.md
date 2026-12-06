# First-Java-CRUD-REST

Vistula University – Team Project – IT
Assignment: **First Java CRUD – REST API Extension**

- **Student ID:** 72661
- **Based on:** [vistula-java-crud-72661](https://github.com/na0ri/vistula-java-crud-72661) (original repository not modified)

## Description

A Student Management System built with Java 21 and Spring Boot.
It has two ways of working with the same data:

- **Graphical interface (Vaadin)** – `http://localhost:8080/`
- **REST API (JSON)** – `http://localhost:8080/api/students`

The GUI and the REST API use the same `StudentRepository`, so a student created through the API
is visible in the GUI (after refreshing the page) and vice versa.

## Technologies

- Java 21, Spring Boot
- Spring Web (REST controllers), Spring Data JPA
- Vaadin (GUI)
- H2 in-memory database
- Maven

## Project structure

| File | Purpose |
|------|---------|
| `Student.java` | JPA entity (table `student`: id, name, email, course) |
| `StudentRepository.java` | Database access (Spring Data JPA), includes `findByNameContainingIgnoreCase` |
| `StudentRequest.java` | JSON body for POST/PUT and its validation |
| `StudentRestController.java` | REST endpoints `/api/students` |
| `InfoController.java` | `GET /api/info` |
| `DataLoader.java` | Inserts 3 example students at startup |
| `MainView.java` | Vaadin GUI (CRUD) |

## Running the application

Requirements: JDK 21.

```bash
./mvnw spring-boot:run        # macOS / Linux
mvnw.cmd spring-boot:run      # Windows
```

Or open the project in IntelliJ IDEA and run `StudentcrudApplication`.

The application starts at `http://localhost:8080`.
The database is in memory, so it is reset on every restart (3 example students are added automatically).

## API endpoints

| Method | Endpoint | Description | Status codes |
|--------|----------|-------------|--------------|
| GET | `/api/students` | Return all students | 200 |
| GET | `/api/students/{id}` | Return a student by ID | 200, 404 |
| POST | `/api/students` | Create a student | 201, 400 |
| PUT | `/api/students/{id}` | Update a student | 200, 400, 404 |
| DELETE | `/api/students/{id}` | Delete a student | 204, 404 |
| GET | `/api/students?name=John` | Filter students by name (contains, case-insensitive) | 200 |
| GET | `/api/info` | Application information | 200 |
| GET | `/api/students/statistics` | Statistics (implemented by partner via Pull Request) | 200 |

Student JSON:

```json
{
  "id": 1,
  "name": "John Smith",
  "email": "john.smith@example.com",
  "course": "Computer Engineering"
}
```

Validation (400 Bad Request): `name`, `email` and `course` are required, `email` must contain `@`.
Errors are returned as JSON, e.g. `{"error": "Student with id 999 not found"}`.

## Example requests (curl)

```bash
# all students
curl -i http://localhost:8080/api/students

# one student
curl -i http://localhost:8080/api/students/1

# filter by name
curl -i "http://localhost:8080/api/students?name=john"

# create
curl -i -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{"name":"Maria Nowak","email":"maria@example.com","course":"Cybersecurity"}'

# update
curl -i -X PUT http://localhost:8080/api/students/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"John Smith","email":"john.new@example.com","course":"Data Science"}'

# delete
curl -i -X DELETE http://localhost:8080/api/students/2

# error: not found (404)
curl -i http://localhost:8080/api/students/999

# error: missing field (400)
curl -i -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{"name":"","email":"x@example.com","course":"IT"}'

# application info
curl -i http://localhost:8080/api/info

# statistics
curl -i http://localhost:8080/api/students/statistics
```

The same requests are in `requests.http` (IntelliJ IDEA HTTP Client).

## Screenshots

See the [`doc`](doc) directory: application running locally, GET/POST/PUT/DELETE, filtering,
error response and the statistics endpoint.

## Pull Requests

- Partner's PR to this repository (statistics endpoint): https://github.com/vistula-team-project-72661/First-Java-CRUD-REST/pull/1
- My PR to partner's repository: https://github.com/vistula-team-project-71604/First-Java-CRUD-REST/pull/1
