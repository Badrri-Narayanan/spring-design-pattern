# Spring Boot REST API using Design Patterns

[![CI](https://github.com/Badrri-Narayanan/spring-design-pattern/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/Badrri-Narayanan/spring-design-pattern/actions/workflows/ci.yml)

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

### Class diagram

```mermaid
classDiagram
    direction TB

    class PeopleController {
        -PeopleService peopleService
        +healthCheck() String
        +getPeople(String personType, String searchTerm) PeopleResponse
    }
    class PeopleResponse {
        <<record>>
        +List~Person~ data
    }
    class PeopleControllerAdvice {
        +handleUnknownPersonType(UnknownPersonTypeException ex) ResponseEntity
    }
    class UnknownPersonTypeException

    class PeopleService {
        <<interface>>
        +findPeople(String personType, String searchTerm) List~Person~
    }
    class DefaultPeopleService {
        -PeopleRepositoryFactory repositoryFactory
        +findPeople(String personType, String searchTerm) List~Person~
        -requireSupported(String personType)
    }

    class PeopleRepositoryFactory {
        <<interface>>
        +getRepository(String personType) PeopleRepository
        +supports(String personType) boolean
    }
    class DefaultPeopleRepositoryFactory {
        -Map~String,PeopleRepository~ repositories
        +DefaultPeopleRepositoryFactory(List~PeopleRepository~ repositories)
    }

    class PeopleRepository {
        <<interface>>
        +personType() String
        +findByName(String searchTerm) List~Person~
    }
    class StudentRepository {
        +personType() String
        +findByName(String searchTerm) List~Student~
    }
    class TeacherRepository {
        +personType() String
        +findByName(String searchTerm) List~Teacher~
    }

    class Person {
        <<interface>>
        +getName() String
        +getEmail() String
    }
    class Student {
        -int rollNumber
        -String name
        -LocalDate dateOfBirth
        -String email
        -String currentGrade
    }
    class Teacher {
        -String name
        -String educationalQualification
        -String email
        -int yearsOfExperience
        -int employeeNumber
    }

    PeopleController --> PeopleService : depends on
    PeopleController ..> PeopleResponse : wraps results in
    PeopleService <|.. DefaultPeopleService
    DefaultPeopleService --> PeopleRepositoryFactory : depends on
    DefaultPeopleService ..> UnknownPersonTypeException : throws
    PeopleControllerAdvice ..> UnknownPersonTypeException : maps to 404
    PeopleRepositoryFactory <|.. DefaultPeopleRepositoryFactory
    DefaultPeopleRepositoryFactory o-- "*" PeopleRepository : registry keyed by personType
    PeopleRepository <|.. StudentRepository
    PeopleRepository <|.. TeacherRepository
    StudentRepository ..> Student : returns
    TeacherRepository ..> Teacher : returns
    Person <|.. Student
    Person <|.. Teacher
    PeopleResponse o-- "*" Person

    note for DefaultPeopleRepositoryFactory "Factory / registry: Spring injects every\nPeopleRepository bean, keyed by personType()"
    note for PeopleRepository "Add a person type by adding an implementation;\nthe factory does not change (open/closed)"
```

How to read it:

- **Factory / registry**: `DefaultPeopleRepositoryFactory` aggregates (`o--`) every `PeopleRepository`
  and hands out the one that matches the person type in the URL.
- **Programming to interfaces**: every `-->` dependency points at an `<<interface>>`
  (`PeopleService`, `PeopleRepositoryFactory`, `PeopleRepository`), never at an implementation.
  Implementations realise (`<|..`) those interfaces.
- **Polymorphic domain model**: `Student` and `Teacher` both realise `Person`, which lets one
  `PeopleResponse` and one service method serve both types.
- **Centralised error handling**: `DefaultPeopleService` throws `UnknownPersonTypeException`, and
  `PeopleControllerAdvice` turns it into a 404 for every endpoint.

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

### Running with Testcontainers instead

To skip docker-compose and the `.env` file, run the app against a throwaway MySQL container
seeded with the same `seedData.sql`:

```sh
./mvnw spring-boot:test-run
```

## Tests

```sh
./mvnw test     # unit and @WebMvcTest slice tests, no Docker needed
./mvnw verify   # also runs the *IT integration tests against MySQL via Testcontainers
```

The integration tests start `mysql:8` through Testcontainers, seed it with
`DB_info/seedData.sql`, and connect Spring to it with `@ServiceConnection`:

- `StudentRepositoryIT` / `TeacherRepositoryIT` (`@JdbcTest`) test the real SQL
- `SchoolManagementApplicationIT` boots the whole app and calls the API over HTTP

GitHub Actions (`.github/workflows/ci.yml`) runs `./mvnw verify` on Java 17 and 21 for every pull
request and every push to `main`.

They need a running Docker engine. With Colima, point Testcontainers at its socket first:

```sh
export DOCKER_HOST="unix://$HOME/.colima/default/docker.sock"
export TESTCONTAINERS_DOCKER_SOCKET_OVERRIDE=/var/run/docker.sock
```
