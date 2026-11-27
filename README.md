# Digital Banking & Payment Processing System

Java 21 + Spring Boot REST backend portfolio project.

## Features currently scaffolded
- Customer registration/login, BCrypt password hashing and JWT.
- Customer-owned bank account creation and listing.
- Fund transfer with `@Transactional` and pessimistic account locking.
- Debit/credit ledger entries.
- Idempotency key persistence and payload-hash comparison.
- Admin-only read endpoints.
- PostgreSQL schema via Flyway; Swagger UI.

> Educational portfolio project only. Not production banking software. Do not use real funds.

## Run
Requirements: JDK 21, Maven 3.9+, Docker.
1. Copy `.env.example` to `.env`; replace the JWT secret and DB credentials.
2. Start PostgreSQL: `docker compose up -d postgres`
3. Run app: `mvn spring-boot:run`
4. Swagger: http://localhost:8080/swagger-ui/index.html

## API
- POST `/api/v1/auth/register`
- POST `/api/v1/auth/login`
- POST `/api/v1/accounts`
- GET `/api/v1/accounts`
- GET `/api/v1/accounts/{id}`
- POST `/api/v1/transfers` (requires `Idempotency-Key`)
- GET `/api/v1/admin/users` (ADMIN)
- GET `/api/v1/admin/accounts` (ADMIN)
- GET `/api/v1/admin/transactions` (ADMIN)

Transfer JSON: `{"fromAccountId":1,"toAccountId":2,"amount":125.50}`

## Architecture
Controllers -> Services -> Repositories/JPA -> PostgreSQL.
Transfer service updates both account balances and writes DEBIT/CREDIT ledger rows in one transaction.

## Before calling this production-ready
Add automated PostgreSQL integration tests for rollback/concurrency/idempotency, CSV statements,
pagination/filtering, admin provisioning, account status controls, rate limiting, refresh-token
rotation, robust duplicate-key race handling, audit controls, and a security review.
