# layered-dto-lab

A **Spring Boot** backend lab demonstrating a clean **3-tier Layered Architecture** (`Controller -> Service -> Repository`) with strict **Entity vs. DTO separation** using Java `record` types, explicit HTTP status semantics, and thread-safe in-memory storage.

Built to practice production-style separation of concerns where HTTP contracts, business rules, and persistence models evolve independently without leaking internal domain fields.

## Architectural Highlights

```text
HTTP Client (JSON)
       │
       ▼
┌─────────────────────┐
│  AccountController  │  Handles HTTP routing, request validation, and ResponseEntity codes
└──────────┬──────────┘
           │ DTOs (CreateAccountRequest, UpdateAccountRequest, AccountResponse)
           ▼
┌─────────────────────┐
│   AccountService    │  Applies business rules, normalization, and Entity <-> DTO mapping
└──────────┬──────────┘
           │ Domain Model (AccountEntity)
           ▼
┌─────────────────────┐
│  AccountRepository  │  Manages thread-safe storage (ConcurrentHashMap + AtomicLong)
└─────────────────────┘
```

- **Entity vs. DTO Separation:**
  - `AccountEntity` (`model`) encapsulates internal persistence state (`balancePaise`, `active`, `createdAt`).

  - Request/Response DTOs (`CreateAccountRequest`, `UpdateAccountRequest`, `AccountResponse` in `dto`) define clean API contracts in rupees (`initialDepositRupees`, `balanceRupees`) without exposing internal audit or status flags.

- **Monetary Precision Scaling:** Converts incoming rupee amounts into integer paise (`* 100L`) inside `AccountService` to avoid floating-point rounding inaccuracies.

- **Explicit REST Semantics:** Returns `201 Created` with a `Location` header on creation, `200 OK` on reads/updates, `204 No Content` on deletion, `400 Bad Request` on invalid payloads, and `404 Not Found` for missing resources.

- **Thread-Safe In-Memory Store:** Uses `ConcurrentHashMap` and `AtomicLong` in `AccountRepository` for concurrent request safety during local testing.

## Tech Stack
- **Language:** Java 21

- **Framework:** Spring Boot (Spring Web / Spring MVC)

- **Build Tool:** Maven (`./mvnw`)

## Project Structure
```text
layered-dto-lab/
├── mvnw
├── mvnw.cmd
├── pom.xml
└── src/
    ├── main/
    │   ├── java/
    │   │   └── com/
    │   │       └── swapnil/
    │   │           └── layeredlab/
    │   │               ├── LayeredDtoLabApplication.java
    │   │               ├── controller/
    │   │               │   └── AccountController.java
    │   │               ├── dto/
    │   │               │   ├── AccountResponse.java
    │   │               │   ├── CreateAccountRequest.java
    │   │               │   └── UpdateAccountRequest.java
    │   │               ├── model/
    │   │               │   └── AccountEntity.java
    │   │               ├── repository/
    │   │               │   └── AccountRepository.java
    │   │               └── service/
    │   │                   └── AccountService.java
    │   └── resources/
    │       └── application.properties
    └── test/
        └── java/
            └── com/
                └── swapnil/
                    └── layeredlab/
                        └── layered_dto_lab/
                            └── LayeredDtoLabApplicationTests.java
```

## API Endpoints (`/api/accounts`)

| Method | Endpoint | Description | Request Body | Success Response |
|--------|----------|-------------|--------------|------------------|
| `POST` | `/api/accounts` | Create a new account | `CreateAccountRequest` | `201 Created` (`AccountResponse` + `Location` header) |
| `GET` | `/api/accounts` | Retrieve all accounts | —  | `200 OK` (`List<AccountResponse>`) |
| `GET` | `/api/accounts/{id}` | Retrieve an account by ID | — | `200 OK` / `404 Not Found` |
| `PUT` | `/api/accounts/{id}` | Update an existing account | `UpdateAccountRequest` | `200 OK` / `400 Bad Request` / `404 Not Found` |
| `DELETE` | `/api/accounts/{id}` | Delete an account by ID | — | `204 No Content` / `404 Not Found` |

## Getting Started & Testing

### 1. Run the Application
```bash
./mvnw spring-boot:run
```

### 2. Test Endpoints with `curl`

Create an account (`201 Created`):
```bash
curl -i -X POST http://localhost:8080/api/accounts \
  -H "Content-Type: application/json" \
  -d '{"holderName":"John Doe","email":"john@example.com","initialDepositRupees":1000}'
```

List all accounts (`200 OK`):
```bash
curl -i http://localhost:8080/api/accounts
```

Get account by ID (`200 OK`):
```bash
curl -i http://localhost:8080/api/accounts/1
```

Update an account (`200 OK`):
```bash
curl -i -X PUT http://localhost:8080/api/accounts/1 \
  -H "Content-Type: application/json" \
  -d '{"holderName":"John Doe","email":"john.dev@example.com","balanceRupees":2500}'
```

Delete an account (`204 No Content`):
```bash
curl -i -X DELETE http://localhost:8080/api/accounts/1
```

## Planned Enhancements
- Add declarative request validation using Jakarta Bean Validation (`@Valid`, `@NotBlank`, `@Email`, `@PositiveOrZero`).

- Implement centralized exception handling with `@RestControllerAdvice` for standardized error payloads.

- Replace the in-memory repository with Spring Data JPA and PostgreSQL/MariaDB.

- Add unit tests for `AccountService` and slice/integration tests (`@WebMvcTest`) for `AccountController`.

## License
This project is licensed under the [MIT License](LICENSE).
