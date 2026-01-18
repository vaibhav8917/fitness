# 🏋️ Fitness Tracker REST API

A **Spring Boot–based RESTful Fitness Application** designed to manage user fitness activities and provide personalized recommendations.  
This project focuses on **secure backend development**, **scalable architecture**, and **cloud deployment**, with no frontend UI.

🔗 **Live API (Swagger UI):**  
https://fitness-dk1i.onrender.com/swagger-ui.html

---

## 🚀 Features

- ✅ User Registration
- 🔐 User Login with **JWT Authentication**
- 🏃 Manage User Fitness Activities
- 🎯 Personalized Fitness Recommendations
- 📄 Interactive API documentation using **Swagger UI**
- 🐳 Dockerized for easy deployment
- ☁️ Cloud-hosted with PostgreSQL database

---

## 🛠️ Tech Stack

### Backend
- **Java**
- **Spring Boot**
- **Spring Security**
- **Spring Data JPA**

### Database
- **PostgreSQL**
- **NeonDB (Cloud PostgreSQL)**

### Security
- **JWT (JSON Web Token) Authentication**

### DevOps & Deployment
- **Docker**
- **Render (Cloud Hosting)**

### API Documentation
- **Swagger UI (OpenAPI)**

---

## 📂 Project Architecture

- **Controller Layer** – REST endpoints
- **Service Layer** – Business logic
- **Repository Layer** – Database interaction using JPA
- **Security Layer** – JWT authentication & authorization
- **DTOs** – Request/Response data transfer
- **Exception Handling** – Global error handling

---

## 🔑 Authentication Flow (JWT)

1. User registers using `/api/auth/register`
2. User logs in using `/api/auth/login`
3. Server returns a **JWT token**
4. JWT token must be passed in the `Authorization` header for protected APIs



---

## 📘 API Documentation

All APIs are documented using **Swagger UI**.

👉 Access Swagger here:  
https://fitness-dk1i.onrender.com/swagger-ui.html

You can:
- Test APIs directly from the browser
- View request/response formats
- Check authentication requirements

---

## 🐳 Docker Support

The application is fully Dockerized.

### Build Docker Image
```bash
docker build -t fitness .

### Run Docker Container
```bash
docker run -p 8080:8080 fitness
