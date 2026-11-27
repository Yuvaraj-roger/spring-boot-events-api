# Events and Incidents API (Spring Boot)

## Endpoints
- GET /health
- POST /events (optional Idempotency-Key header)
- GET /events
- POST /incidents (creates incident + INCIDENT_CREATED audit log in one transaction)

## Database
- MySQL (InnoDB, utf8mb4), database: incident_db
- Tables: incidents, incident_audit_logs (foreign key + indexes)

## Run
Set DB_PASSWORD environment variable before running.

PowerShell:
    $env:DB_PASSWORD="your_password"
    ./mvnw spring-boot:run
