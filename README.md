# 🛒 Spring Boot + Hibernate Product CRUD API

This project is a simple **Spring Boot REST API** built using **Hibernate (JPA)** for performing CRUD operations on `Product` entities.  
It demonstrates how to integrate **Spring Boot**, **Hibernate ORM**, and **RESTful endpoints** in a clean 3-layer architecture.

---

## 🚀 Features

- Create, Read, Delete operations for `Product` entity  
- Uses **Hibernate ORM** with `EntityManager`  
- Transaction management using `@Transactional`  
- REST API built with `@RestController` and `ResponseEntity`  
- Lightweight and easy to extend

---

## 🧱 Project Structure
src/main/java/com/training/hibernate/
│
├── controller/
│ └── ProductController.java → Handles REST endpoints
│
├── dao/
│ └── ProductDao.java → Data Access Layer using Hibernate
│
└── model/
└── Product.java → Entity class mapped to "product" table
## ⚙️ Technologies Used

| Layer | Technology |
|-------|-------------|
| Language | Java 17+ |
| Framework | Spring Boot 3.x |
| ORM | Hibernate (JPA) |
| Database | MySQL / H2 (configurable) |
| Dependency Manager | Maven |
| Build Tool | Spring Boot Maven Plugin |
| REST | Spring Web (Spring MVC) |

---

## 🧩 API Endpoints

| Method | Endpoint | Description |
|--------|-----------|-------------|
| `GET` | `/api/products` | Get all products |
| `GET` | `/api/product/{id}` | Get a specific product by ID |
| `POST` | `/api/product` | Save a new product (JSON body) |
| `DELETE` | `/api/product/{id}` | Delete a product by ID |

### 🧠 Example Request (POST)
```bash
POST /api/product
Content-Type: application/json

{
  "name": "Laptop",
  "quantity": 10
}
