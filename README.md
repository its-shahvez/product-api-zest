# Product API – Java Backend Assignment

## 📌 Overview

This project is a RESTful Product Management API built using **Java 17+ and Spring Boot** as part of the technical evaluation assignment for Zest India IT Pvt Ltd.

The system provides secure CRUD operations for Products with JWT-based authentication and refresh token support.

---

## 🏗️ Tech Stack

- Java 17+
- Spring Boot 3.x
- Spring Data JPA (Hibernate)
- MySQL
- Spring Security (JWT + Refresh Token)
- Swagger / OpenAPI
- Docker & Docker Compose
- Maven

---

## 🔐 Security Implementation

- JWT Authentication
- Refresh Token Rotation
- Role-based Authorization (USER / ADMIN)
- Password encryption using BCrypt
- Stateless session management

Authentication Flow:
1. User registers
2. User logs in
3. Access Token + Refresh Token generated
4. Access token used for API calls
5. Refresh token used to generate new access token

---

## 📂 Project Architecture
com.zest.product_api
│
├── config → Security & App configuration
├── controller → REST Controllers
├── dto → Request & Response DTOs
├── entity → JPA Entities (Product, User, RefreshToken)
├── repository → Spring Data JPA Repositories
├── service → Business Logic Interfaces
├── impl → Service Implementations
├── security → JWT, Filters, Auth Service
├── exception → Global Exception Handling


Clean layered architecture is followed:
Controller → Service → Repository → Database

---

## 🌐 API Base URL
http://localhost:8080/api/v1/


---

## 📌 Implemented Endpoints

### 🔐 Authentication

| Method | Endpoint |
|--------|----------|
| POST | /api/v1/auth/register |
| POST | /api/v1/auth/login |
| POST | /api/v1/auth/refresh |

---

### 📦 Product CRUD

| Method | Endpoint |
|--------|----------|
| GET | /api/v1/products |
| GET | /api/v1/products/{id} |
| POST | /api/v1/products |
| PUT | /api/v1/products/{id} |
| DELETE | /api/v1/products/{id} |

---

## 📊 Pagination & Sorting

Supported via query parameters:
GET /api/v1/products?page=0&size=5&sortBy=id

Response contains:
- content
- totalElements
- totalPages
- currentPage

---

## 🗄️ Database Design

### Product Table
- id (Primary Key)
- product_name
- created_by
- created_on
- modified_by
- modified_on

### User Table
- id
- username
- password
- role

### Refresh Token Table
- id
- token
- expiry_date
- user_id (FK)

---

## 🛠️ Swagger Documentation

Swagger UI available at:
http://localhost:8080/swagger-ui/index.html


---

## 🐳 Docker Setup

### Build Image
docker build -t product-api

### Run with Docker Compose
docker-compose up --build

MySQL runs on port 3307  
Application runs on port 8080

---

## 🚀 How To Run Locally

1. Clone repository
2. Configure MySQL in `application.properties`
3. Run:

mvn clean install
mvn spring-boot:run

---

## ⚡ Key Features Implemented

- RESTful API Design
- API Versioning (/api/v1)
- DTO Pattern
- Global Exception Handling
- Input Validation
- JWT Security
- Refresh Token System
- Pagination & Sorting
- Swagger Documentation
- Docker Support

---

## 📈 Assignment Coverage Status

| Requirement | Status |
|-------------|--------|
| CRUD APIs | ✅ Done |
| JWT + Refresh | ✅ Done |
| Role Security | ✅ Done |
| Pagination | ✅ Done |
| Swagger | ✅ Done |
| Docker | ✅ Done |
| Clean Architecture | ✅ Done |
| Testing | Partial |
| Async | Optional |

---

## 👤 Candidate Details

Name: Mohd Shahvez  
Experience: Backend Developer (Java + Spring Boot)

---

## 📌 Time Taken

Approximately 4-6 hours.

---

## 🏁 Conclusion

This project demonstrates:

- Strong understanding of Spring Boot architecture
- Secure API development using JWT
- Clean code and separation of concerns
- Production-ready API design


