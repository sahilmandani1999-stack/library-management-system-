# 📚 Library Management System

![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.2.0-brightgreen?style=for-the-badge&logo=springboot)
![MySQL](https://img.shields.io/badge/MySQL-9.x-blue?style=for-the-badge&logo=mysql)
![Maven](https://img.shields.io/badge/Maven-3.x-red?style=for-the-badge&logo=apachemaven)
![REST API](https://img.shields.io/badge/REST-API-yellow?style=for-the-badge)

> A full-featured **Library Management System** built with **Java**, **Spring Boot**, and **MySQL** as a university project at **IU International University of Applied Sciences, Germany**.

-----

## 🎯 Project Overview

This system provides a complete **REST API backend** for managing a library — including books, members, and borrow/return operations — with automatic fine calculation for overdue books.

-----

## ✨ Features

### 📖 Book Management

- Add, update, delete books
- Search books by title, author, or category
- Track available copies vs total copies in real-time
- Filter books by availability status

### 👤 Member Management

- Register new library members
- Three membership types with different borrow limits:
  - 🎓 **Student** — borrow up to 2 books
  - 📋 **Standard** — borrow up to 3 books
  - ⭐ **Premium** — borrow up to 5 books
- Member status tracking: Active, Inactive, Suspended, Expired

### 🔄 Borrow & Return Operations

- Borrow books with automatic 14-day due date
- Return books with automatic fine calculation (₹5/day overdue)
- Track overdue books across all members
- Complete borrowing history per member

### 📊 Dashboard & Statistics

- Real-time library statistics API
- Total books, members, borrows count
- Currently borrowed and overdue book counts

-----

## 🛠️ Tech Stack

|Technology     |Version|Purpose                      |
|---------------|-------|-----------------------------|
|Java           |21     |Core programming language    |
|Spring Boot    |3.2.0  |Backend framework            |
|Spring Data JPA|3.2.0  |ORM & database layer         |
|MySQL          |9.x    |Relational database          |
|Maven          |3.x    |Dependency management & build|

-----

## 🏗️ Project Architecture

```
src/
├── main/java/com/library/
│   ├── LibraryManagementSystemApplication.java  # Main entry point
│   ├── model/
│   │   ├── Book.java                # Book entity
│   │   ├── Member.java              # Member entity
│   │   └── BorrowRecord.java        # Borrow record entity
│   ├── repository/
│   │   ├── BookRepository.java      # Book DB operations
│   │   ├── MemberRepository.java    # Member DB operations
│   │   └── BorrowRecordRepository.java
│   ├── service/
│   │   ├── BookService.java         # Book business logic
│   │   ├── MemberService.java       # Member business logic
│   │   └── BorrowService.java       # Borrow/return logic
│   ├── controller/
│   │   ├── BookController.java      # Book REST APIs
│   │   ├── MemberController.java    # Member REST APIs
│   │   ├── BorrowController.java    # Borrow REST APIs
│   │   └── DashboardController.java # Statistics API
│   ├── exception/
│   │   ├── ResourceNotFoundException.java
│   │   ├── LibraryException.java
│   │   └── GlobalExceptionHandler.java
│   └── config/
│       └── DataInitializer.java     # Sample data loader
└── resources/
    └── application.properties
```

-----

## 🧩 OOP Concepts Applied

|Concept          |Implementation                                                              |
|-----------------|----------------------------------------------------------------------------|
|**Encapsulation**|Private fields with getters/setters in all entity classes                   |
|**Inheritance**  |`LibraryException` and `ResourceNotFoundException` extend `RuntimeException`|
|**Polymorphism** |Spring repository pattern — multiple implementations via interfaces         |
|**Abstraction**  |`JpaRepository` abstracts all database CRUD operations                      |

-----

## 🚀 Getting Started

### Prerequisites

- Java 21+
- Maven 3.x
- MySQL 8.x or 9.x

### Setup & Run

**1. Clone the repository**

```bash
git clone https://github.com/sahilmandani1999-stack/library-management-system-.git
cd library-management-system-
```

**2. Configure database**

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

**3. Run the application**

```bash
mvn spring-boot:run
```

**4. API is live at:** `http://localhost:8080`

> ✅ Sample data (4 books + 2 members) loads automatically on first startup!

-----

## 🔌 REST API Endpoints

### 📖 Books — `/api/books`

|Method  |Endpoint                        |Description             |
|--------|--------------------------------|------------------------|
|`POST`  |`/api/books`                    |Add new book            |
|`GET`   |`/api/books`                    |Get all books           |
|`GET`   |`/api/books/{id}`               |Get book by ID          |
|`GET`   |`/api/books/isbn/{isbn}`        |Get book by ISBN        |
|`GET`   |`/api/books/available`          |Get available books only|
|`GET`   |`/api/books/search?keyword=java`|Search books            |
|`GET`   |`/api/books/category/{category}`|Filter by category      |
|`PUT`   |`/api/books/{id}`               |Update book details     |
|`DELETE`|`/api/books/{id}`               |Delete a book           |

### 👤 Members — `/api/members`

|Method  |Endpoint                           |Description          |
|--------|-----------------------------------|---------------------|
|`POST`  |`/api/members`                     |Register new member  |
|`GET`   |`/api/members`                     |Get all members      |
|`GET`   |`/api/members/{id}`                |Get member by ID     |
|`GET`   |`/api/members/membership/{id}`     |Get by membership ID |
|`GET`   |`/api/members/active`              |Get active members   |
|`GET`   |`/api/members/search?keyword=sahil`|Search members       |
|`PUT`   |`/api/members/{id}`                |Update member details|
|`PATCH` |`/api/members/{id}/status`         |Update member status |
|`DELETE`|`/api/members/{id}`                |Delete member        |

### 🔄 Borrow/Return — `/api/borrows`

|Method|Endpoint                          |Description            |
|------|----------------------------------|-----------------------|
|`POST`|`/api/borrows`                    |Borrow a book          |
|`PUT` |`/api/borrows/return`             |Return a book          |
|`GET` |`/api/borrows`                    |All borrow records     |
|`GET` |`/api/borrows/{id}`               |Get record by ID       |
|`GET` |`/api/borrows/member/{id}`        |Member’s borrow history|
|`GET` |`/api/borrows/member/{id}/current`|Current active borrows |
|`GET` |`/api/borrows/overdue`            |All overdue books      |
|`GET` |`/api/borrows/book/{id}`          |Book’s borrow history  |

### 📊 Dashboard — `/api/dashboard`

|Method|Endpoint              |Description       |
|------|----------------------|------------------|
|`GET` |`/api/dashboard/stats`|Library statistics|

-----

## 📋 Sample API Requests

**Add a Book**

```json
POST /api/books
{
  "title": "Effective Java",
  "author": "Joshua Bloch",
  "isbn": "978-0134685991",
  "category": "Programming",
  "publisher": "Addison-Wesley",
  "publishedYear": 2018,
  "totalCopies": 3
}
```

**Register a Member**

```json
POST /api/members
{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john@email.com",
  "phone": "9876543210",
  "dateOfBirth": "1998-05-20",
  "membershipType": "STUDENT"
}
```

**Borrow a Book**

```json
POST /api/borrows
{
  "memberId": 1,
  "bookId": 1
}
```

**Return a Book**

```json
PUT /api/borrows/return
{
  "borrowRecordId": 1
}
```

**Dashboard Stats Response**

```json
GET /api/dashboard/stats
{
  "date": "2026-06-17",
  "totalBooks": 4,
  "availableBooks": 4,
  "totalMembers": 2,
  "activeMembers": 2,
  "totalBorrows": 0,
  "currentlyBorrowed": 0,
  "overdueBooks": 0
}
```

-----

## 👨‍💻 Author

**Sahil Mandani**
MSc Computer Science — IU International University of Applied Sciences, Germany

[![LinkedIn](https://img.shields.io/badge/LinkedIn-Connect-blue?style=flat&logo=linkedin)](https://linkedin.com/in/sahilmandani)
[![GitHub](https://img.shields.io/badge/GitHub-Follow-black?style=flat&logo=github)](https://github.com/sahilmandani1999-stack)

-----

## 📄 License

This project is for educational purposes — IU International University of Applied Sciences.