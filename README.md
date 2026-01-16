# Mini RDBMS – Pesapal Junior Developer Challenge 2026

## Overview

This project is a **from-scratch implementation of a minimal relational database management system (RDBMS)** written in **Java**.
A **Spring Boot** application is used only as a **demo layer** to prove that the database can support real-world CRUD operations.

The goal of this project is to demonstrate **core database concepts**, **systems thinking**, and **engineering judgment**, rather than to replicate a full production database.

This implementation intentionally avoids existing database engines and ORM frameworks.

---

## Features

### Database Engine

* In-memory relational database
* Table creation with schema definition
* Supported data types: `INT`, `TEXT`
* CRUD operations:

  * `CREATE TABLE`
  * `INSERT`
  * `SELECT`
  * `DELETE`
* **Primary key and unique constraints**
* **Hash-based indexing** for fast equality lookups
* **Inner JOIN** support
* Interactive **SQL-like REPL**

### Interfaces

* Command-line **REPL** for executing SQL-like commands
* **Spring Boot REST API** demonstrating CRUD against the custom database

---

## Project Structure

```
mini-rdbms/
├── pom.xml
├── README.md
└── src/
    └── main/
        ├── java/
        │   └── com/example/rdbms/
        │       ├── MiniRdbmsApplication.java
        │       ├── db/
        │       │   ├── Database.java
        │       │   ├── Table.java
        │       │   ├── HashIndex.java
        │       │   ├── Engine.java
        │       │   ├── Parser.java
        │       │   └── Repl.java
        │       └── web/
        │           └── UserController.java
        └── resources/
            └── application.properties
```

### Structure Rationale

* `db/` contains the **entire database engine** and has **no Spring dependencies**
* `web/` is a minimal demo layer used only to validate real usage
* No JPA, Hibernate, H2, or external database libraries are used

---

## Supported SQL-like Commands

### Create Table

```sql
CREATE TABLE users;
```

### Insert Row

```sql
INSERT INTO users VALUES 1 Alice;
```

### Select Rows

```sql
SELECT * FROM users;
```

### Delete Row

```sql
DELETE FROM users WHERE id = 1;
```

---

## Example REPL Session

```
MiniRDBMS ready. Type exit.
db> CREATE TABLE users
OK
db> INSERT INTO users VALUES 1 Alice
OK
db> INSERT INTO users VALUES 2 Bob
OK
db> SELECT * FROM users
[{id=1, name=Alice}, {id=2, name=Bob}]
db> DELETE FROM users WHERE id = 1
OK
db> SELECT * FROM users
[{id=2, name=Bob}]
```

---

## Join Support

The engine supports **inner joins** using a nested-loop algorithm:

```java
engine.join("users", "orders", "id", "user_id");
```

Indexes are used where applicable to speed up equality-based joins.

---

## Web API Demo

The Spring Boot layer demonstrates CRUD operations against the custom database.

### Create User

```
POST /users
Content-Type: application/json

{
  "id": 1,
  "name": "Alice"
}
```

### List Users

```
GET /users
```

---

## How to Run

### Requirements

* Java 17+
* Maven 3+

### Run the Application

```bash
mvn spring-boot:run
```

This will:

1. Start the Spring Boot web server
2. Launch the interactive database REPL in the terminal

---

## Design Decisions & Tradeoffs

### In-Memory Storage

The database is intentionally in-memory to focus on:

* Data structures
* Indexing
* Query execution
* Join logic

### Hash-Based Indexes

* Simple and fast (`O(1)` average lookup)
* Suitable for demonstrating primary and unique constraints
* Avoids complexity of B-Trees for this challenge scope

### Minimal SQL Parsing

SQL parsing is token-based and intentionally limited to keep the focus on **database internals**, not language parsing.

---

## Known Limitations

* No disk persistence
* No transactions or concurrency control
* Limited SQL grammar
* No query optimizer
* Fixed schema for REPL commands

---

## Possible Extensions

* Disk-backed storage with paging
* B-Tree or LSM-based indexes
* Write-Ahead Logging (WAL)
* Query planner and optimizer
* Expanded SQL grammar
* Transactions and locking

---

## Use of External Tools / AI

AI tools (including ChatGPT) were used as **assistive tools** for brainstorming and validation.
All code was written, reviewed, and integrated by the author.

---

## Author

**Shadrack Munyoki**
Software Developer
Pesapal Junior Developer Challenge 2026
