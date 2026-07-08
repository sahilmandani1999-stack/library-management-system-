# Library Management System

A full-featured Library Management System built with **Java** and **Spring Boot**, using a layered architecture (Controller → Service → Repository → Entity) and a **MySQL** database with proper relational schema design.

Built as a university project to practice backend development, REST API design, and database modeling — with a focus on writing clean, well-structured Java code.

---

## Features

- **Book Management** — add, update, delete, and search books in the catalogue
- **Member Registration** — register and manage library members
- **Borrowing & Return Operations** — issue books to members and process returns, including validation for overdue returns and unavailable copies
- **Relational Data Model** — proper foreign-key relationships between `Book`, `Member`, and `Loan` entities

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java |
| Framework | Spring Boot |
| Data Access | Spring Data JPA |
| Database | MySQL |
| API Testing | Postman |
| Build Tool | Maven |

---

## Project Structure

```
src/main/java/.../librarysystem/
├── controller/     # REST endpoints — handles HTTP requests
├── service/        # Business logic
├── repository/     # Data access layer (Spring Data JPA)
├── entity/         # Book, Member, Loan entities (with relationships)
└── LibrarySystemApplication.java
```

The project follows a standard layered architecture: controllers handle incoming requests and delegate to services, services contain the business logic, and repositories handle persistence — keeping each layer's responsibility separate and the code easy to maintain.

---

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/books` | Get all books |
| POST | `/api/books` | Add a new book |
| PUT | `/api/books/{id}` | Update book details |
| DELETE | `/api/books/{id}` | Remove a book |
| POST | `/api/members` | Register a new member |
| POST | `/api/loans/borrow` | Borrow a book |
| POST | `/api/loans/return` | Return a book |

> Update this table with your actual endpoint paths and methods.

All endpoints were manually tested using **Postman**, covering standard CRUD flows as well as error cases (e.g. borrowing an unavailable book, returning an overdue book).

---

## Database Schema

The MySQL schema is designed around three core entities:

- **Book** — title, author, ISBN, available copies
- **Member** — name, contact details, membership status
- **Loan** — links a Book and a Member, tracks borrow date, due date, and return status

Foreign keys enforce the relationships between `Loan` → `Book` and `Loan` → `Member`.

---

## Getting Started

### Prerequisites
- Java 17+ (or the version you used)
- Maven
- MySQL

### Setup

1. Clone the repository
   ```bash
   git clone https://github.com/sahilmandani1999-stack/library-management-system.git
   cd library-management-system
   ```

2. Create a MySQL database
   ```sql
   CREATE DATABASE library_db;
   ```

3. Configure your database credentials in `src/main/resources/application.properties`
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/library_db
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

4. Run the application
   ```bash
   mvn spring-boot:run
   ```

5. The API will be available at `http://localhost:8080`

---

## Screenshots

<!-- Add screenshots here once available, e.g.: -->
<!-- ![Postman test](screenshots/postman-get-books.png) -->

*(Screenshots of Postman API tests and/or a database diagram to be added.)*

---

## What I Learned

- Structuring a Spring Boot application using a layered (Controller–Service–Repository) architecture
- Designing a relational database schema with proper foreign-key relationships
- Building and testing REST APIs end-to-end with Postman
- Applying core OOP principles (inheritance, encapsulation, polymorphism) in a real project

---

## Author

**Sahil Mandani**
[GitHub](https://github.com/sahilmandani1999-stack) · [Email](mailto:sahilmandani6@gmail.com)
