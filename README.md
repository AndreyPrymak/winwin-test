# WinWin Test Task

Microservice application with:

- auth-api
- data-api
- PostgreSQL
- JWT authentication
- Docker Compose

## Technologies

- Java 21
- Spring Boot
- Spring Security
- PostgreSQL
- Flyway
- Docker
- Docker Compose

## Services


- auth-api
Runs on:
http://localhost:8080

- data-api
Runs on:
http://localhost:8081

## Register

curl -X POST http://localhost:8080/api/auth/register \
-H "Content-Type: application/json" \
-d '{"email":"test@test.com","password":"123456"}'

## Login

curl -X POST http://localhost:8080/api/auth/login \
-H "Content-Type: application/json" \
-d '{"email":"test@test.com","password":"123456"}'

## Process request

curl -X POST http://localhost:8080/api/process \
-H "Authorization: Bearer YOUR_TOKEN" \
-H "Content-Type: application/json" \
-d '{"text":"hello"}'

**Expected process response**
{
"result": "HELLO"
}

## Check processing logs

docker exec -it winwin_postgres psql -U postgres -d winwin_db
`SELECT * FROM processing_log;`

### Stop project

docker compose down


## Project structure

winwin-test/
├── auth-api/
├── data-api/
├── docker-compose.yml
└── README.md

## Run project

```bash
docker compose up -d --build
