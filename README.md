# 🛒 Ecommerce REST API

A robust **Ecommerce REST API** built using **Java 21** and **Spring Boot 3**. The application provides secure authentication using JWT, product management, shopping cart functionality, and order processing with MySQL as the database.

This project was migrated from a Python Flask implementation to a scalable Spring Boot architecture following RESTful API principles.

---

## 🚀 Tech Stack

| Technology | Version |
|------------|---------|
| Java | 17 |
| Spring Boot | 4.0.7 |
| Spring Security | Latest |
| JWT | JSON Web Tokens |
| MySQL | 8+ |
| Maven | Build Tool |

---

## ✨ Features

- 🔐 JWT-based User Authentication
- 👤 User Registration & Login
- 🛍️ Product Management (CRUD)
- 🛒 Shopping Cart Management
- 📦 Order Placement
- 📜 Order History
- 🔒 Spring Security Integration
- 💾 MySQL Database Integration
- ⚡ RESTful API Architecture

---

# 📂 Project Structure

```
src
├── main
│   ├── java
│   │   ├── config
│   │   ├── controller
│   │   ├── dto
│   │   ├── entity
│   │   ├── repository
│   │   ├── security
│   │   ├── service
│   │   └── EcommerceApplication.java
│   └── resources
│       └── application.properties
└── test
```

---

# 🛠 Prerequisites

Before running the project, make sure you have installed:

- Java JDK 21+
- Maven
- MySQL Server
- Git (optional)

---

# ⚙️ Database Setup

Create a MySQL database.

```sql
CREATE DATABASE ecommerce;
```

Open

```
src/main/resources/application.properties
```

Update your database credentials.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

---

# ▶️ Running the Project

## Clone Repository

```bash
git clone https://github.com/your-username/ecommerce-api.git

cd ecommerce-api
```

---

## Run using Maven

```bash
mvn spring-boot:run
```

---

## Build JAR

```bash
mvn clean package
```

Run the generated JAR.

```bash
java -jar target/ecommerce-api-0.0.1-SNAPSHOT.jar
```

The application will start at

```
http://localhost:8080
```

---

# 🔑 Authentication

The API uses **JWT (JSON Web Token)** authentication.

1. Register a new account.
2. Login.
3. Copy the returned JWT token.
4. Add it to every protected request.

Header

```
Authorization: Bearer YOUR_JWT_TOKEN
```

---

# 📌 API Endpoints

## Authentication

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | `/api/signup` | Register a new user |
| POST | `/api/signin` | Login and receive JWT token |

---

## Products

| Method | Endpoint | Authentication |
|---------|----------|---------------|
| GET | `/api/products` | ❌ Public |
| POST | `/api/addproduct` | ✅ Required |
| PUT | `/api/updateproduct/{id}` | ✅ Required |
| DELETE | `/api/deleteproduct/{id}` | ✅ Required |

---

## Shopping Cart

| Method | Endpoint | Authentication |
|---------|----------|---------------|
| GET | `/api/cart` | ✅ Required |
| POST | `/api/cart/add` | ✅ Required |
| DELETE | `/api/cart/delete` | ✅ Required |

---

## Orders

| Method | Endpoint | Authentication |
|---------|----------|---------------|
| POST | `/api/placeorder` | ✅ Required |
| GET | `/api/getorders` | ✅ Required |

---

# 📄 Sample Requests

## Register User

```http
POST /api/signup
```

```json
{
  "username": "john",
  "email": "john@example.com",
  "password": "password123"
}
```

---

## Login

```http
POST /api/signin
```

```json
{
  "username": "john",
  "password": "password123"
}
```

Example Response

```json
{
  "access_token": "eyJhbGciOiJIUzI1NiJ9..."
}
```

---

## Add Product

```http
POST /api/addproduct
```

Headers

```
Authorization: Bearer YOUR_JWT_TOKEN
Content-Type: application/json
```

Body

```json
{
  "name": "Smartphone",
  "description": "Latest model",
  "price": 999.99,
  "category": "Electronics"
}
```

---

## Get Products

```http
GET /api/products
```

---

## Place Order

```http
POST /api/placeorder
```

Headers

```
Authorization: Bearer YOUR_JWT_TOKEN
```

---

# 🧪 Testing

You can test the REST APIs using:

- Postman
- Insomnia
- cURL

---

# 🔒 Security

- JWT Authentication
- Password Encryption
- Spring Security
- Protected Routes
- Stateless Session Management

---

# 🚧 Future Improvements

- Payment Gateway Integration
- Product Image Upload
- Product Search & Filtering
- Wishlist
- Email Notifications
- Admin Dashboard
- Docker Support
- Swagger/OpenAPI Documentation
- Unit & Integration Testing

---

# 👨‍💻 Author

**Swapnil Andev**

If you found this project useful, feel free to ⭐ the repository.
