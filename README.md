# Pathology Lab Management System

A full-stack Pathology Lab Management System built with **Spring Boot 3** (Java 17) and **Angular 21** (standalone components) backed by **MySQL**. It supports managing the lab's test catalogue, creating daily patient test orders, and recording/viewing test results.

---

## Tech Stack

- **Backend:** Java 17, Spring Boot 3.2.5 (Web, Data JPA, Validation), Hibernate, Maven
- **Database:** MySQL (`mysql-connector-j`)
- **Frontend:** Angular 21 (Standalone Components, Reactive Forms, Signals, `HttpClient`), Plain CSS

---

## Prerequisites

- **JDK 17+**
- **Maven 3.9+**
- **MySQL 8+**
- **Node.js** & **npm**
- **Angular CLI** (`npm i -g @angular/cli`)

---

## MySQL Setup

Start your MySQL server and create the database:

```sql
CREATE DATABASE pathology_db;
```

Tables (`pathology_tests`, `test_orders`, `test_results`) are automatically created/updated by Hibernate (`spring.jpa.hibernate.ddl-auto=update`).

---

## Configure `application.properties`

Edit `pathology-backend/src/main/resources/application.properties` and set your MySQL password:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/pathology_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=CHANGE_ME
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect

server.port=8080
```

---

## Running the Backend

```bash
cd pathology-backend
mvn spring-boot:run
```

The backend API will start at `http://localhost:8080`. CORS is configured in `CorsConfig.java` to allow `http://localhost:4200`.

---

## Running the Frontend

```bash
cd pathology-frontend
npm install
ng serve
```

Open `http://localhost:4200` in your browser.

---

## API Endpoints

| Method | Endpoint | Description | Success Status |
|--------|----------|-------------|----------------|
| `POST` | `/api/tests` | Add a new pathology test (rejects duplicate `code` with `409`) | `201 Created` |
| `GET` | `/api/tests` | List all tests, or filter by `?name=` (case-insensitive) | `200 OK` |
| `POST` | `/api/orders` | Create a new test order (`ORD-yyyyMMdd-NNNN`, status `PENDING`) | `201 Created` |
| `GET` | `/api/orders/today` | List all orders placed today | `200 OK` |
| `POST` | `/api/orders/{id}/result` | Save result for an order and mark order `COMPLETED` | `201 Created` |
| `GET` | `/api/orders/{id}/result` | Get the saved result for an order | `200 OK` |

Validation errors return `400 Bad Request`, missing resources return `404 Not Found`, and duplicates return `409 Conflict` with JSON `{ "timestamp", "status", "message" }`.

---

## Project Structure

```text
Pathology-Development/
├── README.md
├── pathology-backend/
│   ├── pom.xml
│   ├── mvnw.cmd
│   └── src/main/
│       ├── resources/application.properties
│       └── java/com/pathology/lab/
│           ├── PathologyBackendApplication.java
│           ├── config/CorsConfig.java
│           ├── controller/
│           │   ├── PathologyTestController.java
│           │   └── TestOrderController.java
│           ├── dto/
│           │   ├── OrderRequest.java
│           │   ├── OrderResponse.java
│           │   ├── ResultRequest.java
│           │   ├── ResultResponse.java
│           │   └── TestRequest.java
│           ├── entity/
│           │   ├── OrderStatus.java
│           │   ├── PathologyTest.java
│           │   ├── TestOrder.java
│           │   └── TestResult.java
│           ├── exception/
│           │   ├── DuplicateResourceException.java
│           │   ├── GlobalExceptionHandler.java
│           │   └── ResourceNotFoundException.java
│           ├── repository/
│           │   ├── PathologyTestRepository.java
│           │   ├── TestOrderRepository.java
│           │   └── TestResultRepository.java
│           └── service/
│               ├── PathologyTestService.java
│               ├── TestOrderService.java
│               └── TestResultService.java
└── pathology-frontend/
    ├── package.json
    ├── angular.json
    └── src/
        ├── styles.css
        └── app/
            ├── app.ts / app.html / app.css
            ├── app.config.ts
            ├── app.routes.ts
            ├── models/
            │   ├── test.model.ts
            │   ├── order.model.ts
            │   └── result.model.ts
            ├── services/
            │   └── pathology-api.service.ts
            └── components/
                ├── test-master/
                ├── test-order/
                └── result-entry/
```
