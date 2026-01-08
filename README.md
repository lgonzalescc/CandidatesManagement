# 📌 Candidates Management Service

Backend microservice for managing candidates during a recruitment and hiring process.  
The service allows registering candidates, retrieving analytical metrics, and listing candidates with derived information.

## 🚀 Tech Stack

- **Java 21**
- **Spring Boot 3**
- **Spring Data JPA**
- **Spring Security (Basic Auth)**
- **Flyway** (database migrations)
- **AWS - EC2 (Docker)**
- **MySQL (AWS RDS)**
- **Docker**
- **Swagger / OpenAPI**
- **Spring Boot Actuator + Prometheus**

## 🧱 Architecture & Design

The service follows **Clean Architecture / Hexagonal Architecture** principles:

- **Domain layer**: Business models and rules
- **Application layer**: Use cases and services
- **Infrastructure layer**: Persistence (JPA), Web (REST controllers), Security
- **Ports & Adapters**: Clear separation between business logic and external concerns

This design ensures:
- High testability
- Easy scalability
- Low coupling between layers

---

## 📦 Features

### ✅ Candidate Management
- Register new candidates
- List all registered candidates with derived data

### 📊 Metrics
- Average age
- Standard deviation of ages
- Estimated life expectancy (based on business rules)

### 🔐 Security
- API protected with **Basic Authentication**
- In-memory users for demo purposes

### 📈 Observability
- Health checks
- Application metrics exposed in **Prometheus-compatible format**

---

## 🔗 Public API

Base URL:http://18.119.14.49:8080


---

## 📖 API Documentation (Swagger)

Swagger UI:http://18.119.14.49:8080/swagger-ui.html


---

## Health Check

Swagger UI:http://18.119.14.49:8080/actuator/health


---

## Prometheus Metrics

Swagger UI:http://18.119.14.49:8080/actuator/prometheus


---

---

## 🔐 Authentication

The API uses **Basic Authentication**.

### Demo Users

| Username   | Password       | Role        |
|------------|----------------|-------------|
| admin      | admin123       | ADMIN       |


Use this credential in Swagger or Postman.

---

## 📌 Endpoints

### ➕ Create Candidate

POST /candidates

Request body:
```json
{
  "name": "Luis",
  "lastName": "Gonzales",
  "age": 30,
  "birthDate": "1995-03-12"
}

```
GET /candidates
- Returns all candidates including an estimated death date.

GET /metrics
- Returns analytical metrics about candidates.
```json
{
  "averageAge": 32.5,
  "standardDeviation": 5.59,
  "estimatedLifeExpectancy": 48
}
```

---

## Desplegar localmente con Docker



docker build -t candidates-api .


docker run -d \
--name mysql-candidates \
-p 3306:3306 \
-e MYSQL_ROOT_PASSWORD=root123 \
-e MYSQL_DATABASE=candidate_db \
-e MYSQL_USER=root \
-e MYSQL_PASSWORD=root \
mysql:8.0

docker run -p 8080:8080 \
-e DB_USERNAME=root \
-e DB_PASSWORD=root \
candidates-api

---
## 📬 Postman Collection

A Postman collection is provided to facilitate testing and evaluation of the API.

📁 Location: -> postman/Candidate Collection.postman_collection.json

---

## 👨‍💻 Autor

**Luis Miguel Gonzales Ccallohuanca**  
FullStack Java Developer

📧 Email: [luisgonzacc@yahoo.com](mailto:luisgonzacc@yahoo.com)  
📱 Teléfono: +51 991238618






