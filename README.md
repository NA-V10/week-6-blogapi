# Blog Management REST API

A comprehensive RESTful API for a blog management system built with Spring Boot. This project demonstrates the fundamentals of Spring Boot, including Dependency Injection, Spring Data JPA, RESTful services, and Exception Handling.

## 🚀 Features

- **User & Content Management**:
  - Create, Read, Update, Delete (CRUD) for **Posts**.
  - CRUD operations for **Categories**.
  - Commenting system for posts.
- **Advanced Data Retrieval**:
  - Pagination and Sorting for posts.
  - Filtering posts by Category.
- **Robust Error Handling**:
  - Global Exception Handling.
  - Validation for all incoming requests.
  - Standardized error responses.
- **Documentation**:
  - Integrated OpenAPI / Swagger UI for interactive API testing.

## 🛠️ Tech Stack

- **Java 17**
- **Spring Boot 3.2.1**
  - Spring Web
  - Spring Data JPA
  - Spring Validation
- **Database**: H2 (In-Memory) for development
- **Tools**: Lombok, Maven
- **Documentation**: SpringDoc OpenAPI (Swagger 3)

## ⚙️ Project Structure

```
src/main/java/com/blogapi/
├── controller/       # REST Controllers
├── service/          # Business Logic
├── repository/       # Data Access Layer
├── model/
│   ├── entity/       # JPA Entities
│   └── dto/          # Data Transfer Objects
├── exception/        # Global Exception Handling
└── config/           # Configuration classes
```

## 🏃‍♂️ How to Run

1. **Clone the repository** (if applicable) or download the source.
2. **Build the project**:
   ```bash
   mvn clean install
   ```
3. **Run the application**:
   ```bash
   mvn spring-boot:run
   ```
   The application will start on `http://localhost:8080`.

## 📚 API Documentation

Once the application is running, you can access the Swagger UI to view and test all endpoints:

👉 **[http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)**

### Key Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/posts` | Get all posts (supports pagination, e.g., `?page=0&size=10`) |
| POST | `/api/posts` | Create a new post |
| GET | `/api/posts/{id}` | Get a single post |
| GET | `/api/categories` | Get all categories |
| POST | `/api/comments/post/{postId}` | Add a comment to a post |

## 💾 H2 Database Console

For debugging the database:
- **URL**: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
- **JDBC URL**: `jdbc:h2:mem:blogdb`
- **Username**: `sa`
- **Password**: `password`
