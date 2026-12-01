# Spring Boot REST API using Design Patterns

A small school-management REST API that lists students and teachers from MySQL.
It exists to demonstrate a few design patterns in a Spring Boot application.

## Design patterns

- **Factory / registry**: `DefaultPeopleRepositoryFactory` maps a person type from the URL
  (`student`, `teacher`) to the `PeopleRepository` that serves it. Each repository declares its
  own `personType()`, and the factory collects every `PeopleRepository` bean. Adding an entity means
  adding a repository class, without editing the factory.
- **Programming to interfaces**: the controller depends on `PeopleService`, the service on
  `PeopleRepositoryFactory`, and the factory on `PeopleRepository`.
- **Layered responses**: repositories return domain objects (`List<Student>`, `List<Teacher>`),
  and only the controller wraps them in the `PeopleResponse` JSON envelope.

Request flow: `PeopleController` → `DefaultPeopleService` → `DefaultPeopleRepositoryFactory` → `StudentRepository` / `TeacherRepository` → MySQL.

## Requirements

- Java 17+
- Docker with Docker Compose (for MySQL)

Maven is provided by the wrapper (`./mvnw`).

## Running locally

1. Create the database credentials file:

   ```sh
   cp DB_info/mysql_docker/.env.example DB_info/mysql_docker/.env
   # edit DB_info/mysql_docker/.env and set your own passwords
   ```

2. Start MySQL. On first start, while the `my-db` volume is empty, it creates the tables and
   loads `DB_info/seedData.sql`:

   ```sh
   docker compose -f DB_info/mysql_docker/docker-compose.yml up -d
   ```

   To re-seed from scratch, run `docker compose -f DB_info/mysql_docker/docker-compose.yml down -v`
   and start it again.

3. Run the application with the same credentials:

   ```sh
   export DB_USERNAME=school_app DB_PASSWORD=change-me   # values from your .env
   ./mvnw spring-boot:run
   ```

   `DB_URL` defaults to `jdbc:mysql://localhost:3306/test_db` and can be overridden.

## API

| Method | Path | Description |
| --- | --- | --- |
| GET | `/api` | Health check, returns `server online` |
| GET | `/api/student/all` | All students |
| GET | `/api/teacher/all` | All teachers |

Both list endpoints accept an optional `searchTerm` query parameter, which filters by name
(case-insensitive, contains match):

```sh
curl 'localhost:8080/api/teacher/all?searchTerm=underwood'
```

```json
{"data":[{"name":"Susie Underwood","educational_qualification":"Physics","email":"wuduje@ikunar.na","years_of_experience":6,"employee_number":1}, ...]}
```

An unknown person type returns `404`:

```json
{"timestamp":"2026-12-01T21:25:36.051455","message":"Unknown person type: parent"}
```

## Tests

```sh
./mvnw test
```

The tests are unit and `@WebMvcTest` slice tests, so they don't need a running database.
