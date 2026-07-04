# StockForge

> A monolithic Warehouse & Inventory Management System built using Jakarta Servlets, JSP, Hibernate ORM and PostgreSQL.

![Java](https://img.shields.io/badge/Java-21+-orange)
![Jakarta EE](https://img.shields.io/badge/Jakarta%20Servlet-6.0-blue)
![Hibernate](https://img.shields.io/badge/Hibernate-7.x-green)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-17-blue)
![License](https://img.shields.io/badge/License-MIT-yellow)

---

# Table of Contents

- [What is StockForge?](#what-is-stockforge)
- [Why was it built?](#why-was-it-built)
- [Design Philosophy](#design-philosophy)
- [Project Goals](#project-goals)
- [Current Project Status](#current-project-status)
- [Implemented Features](#implemented-features)
- [Technology Stack](#technology-stack)
- [Third-Party Libraries](#third-party-libraries)
- [Architecture](#architecture)
- [Project Structure](#project-structure)

---

# What is StockForge?

StockForge is a **monolithic Warehouse & Inventory Management System** developed using traditional Java EE technologies.

The project demonstrates how enterprise backend applications are built **without relying on Spring Framework or Spring Boot**.

Instead of using framework automation, every major backend component is implemented manually, including:

- Request routing using Servlets
- MVC architecture using JSP
- Hibernate ORM configuration
- Session management
- Authentication
- Layered architecture
- Logging
- Exception handling

The project focuses primarily on **backend engineering** rather than frontend development.

JSP pages are intentionally kept simple so the focus remains on backend architecture and request processing.

---

# Why was it built?

The primary objective of StockForge was **learning**, not building a production-ready warehouse system.

Many developers begin directly with Spring Boot and use annotations such as:

- `@RestController`
- `@Service`
- `@Repository`
- `@Transactional`

without understanding the problems these abstractions solve.

StockForge was built to understand the underlying implementation before introducing Spring Framework.

By manually implementing these concepts, it becomes easier to understand:

- MVC
- Dependency separation
- Persistence layer
- Request lifecycle
- Session management
- Authentication
- Hibernate configuration
- Layered architecture

The next version of StockForge will migrate this architecture to **Spring Framework and Spring Boot**.

---

# Design Philosophy

This project intentionally follows several engineering principles.

## Design Before Implementation

Before writing code, the complete system was designed first.

This included:

- Functional Requirements
- Non-Functional Requirements
- Business Rules
- Dependency Rules
- Package Responsibilities
- Request Flow
- Database Design
- Entity Relationships
- Java Domain Model

This mirrors how enterprise software projects are typically planned.

---

## Backend First

The project intentionally avoids spending significant effort on frontend development.

The JSP pages are intentionally minimal because the goal is understanding:

- Servlets
- Hibernate
- Request Flow
- MVC
- Database Interaction

rather than HTML/CSS design.

---

## Layered Architecture

The application follows a traditional layered architecture.

```
Browser
    │
    ▼
JSP
    │
    ▼
Servlet (Controller)
    │
    ▼
Service
    │
    ▼
DAO
    │
    ▼
Hibernate ORM
    │
    ▼
PostgreSQL
```

Each layer has a single responsibility.

---

## SOLID Principles

Where appropriate, the project follows SOLID principles.

Examples include:

- Separation between Controller, Service and DAO
- Business logic isolated inside Service classes
- Persistence logic isolated inside DAO classes
- Custom exception hierarchy
- Reusable configuration classes

---

## Simplicity Over Frameworks

The project intentionally avoids:

- Spring Framework
- Spring Boot
- Spring Security
- REST APIs
- Docker
- Redis
- Microservices

These technologies will be introduced later after understanding the underlying concepts.

---

# Project Goals

The project aims to understand:

- Traditional Java Web Development
- Servlet lifecycle
- JSP request flow
- Session management
- Cookie handling
- Authentication
- Hibernate ORM
- JPQL
- Entity Relationships
- Logging using Log4j2
- Exception handling
- PostgreSQL integration
- Layered Architecture
- MVC Design Pattern

---

# Current Project Status

Current Version

```
v1.0
```

Project Status

```
✔ Authentication
✔ User Registration
✔ Supplier Management
✔ Product Management

The project intentionally stops here.

Remaining modules will be implemented in the
Spring Framework / Spring Boot version of StockForge.
```

---

# Implemented Features

## Authentication

- User Login
- Session Management
- Cookie Support
- Protected Pages Filter
- Logout

---

## User Management

- User Registration
- Password Hashing
- Role Assignment
- Active User Status

---

## Supplier Management

- Register Supplier
- Supplier Validation
- Duplicate Supplier Prevention

---

## Product Management

- Register Product
- Supplier Association
- Duplicate Product Validation
- Dynamic Supplier Dropdown

---

## Infrastructure

- Hibernate ORM
- Log4j2 Logging
- PostgreSQL Integration
- Configuration Loader
- Exception Hierarchy

---

# Technology Stack

Here is the technology stack used in this project:

<table style="width: 100%; border-collapse: collapse; margin: 15px 0; font-family: sans-serif;">
  <thead>
    <tr style="background-color: #f2f2f2; border-bottom: 2px solid #ddd;">
      <th style="padding: 10px; text-align: left; font-weight: bold; width: 30%;">Layer</th>
      <th style="padding: 10px; text-align: left; font-weight: bold;">Technology</th>
    </tr>
  </thead>
  <tbody>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px;">Language</td>
      <td style="padding: 10px; font-weight: bold;">Java</td>
    </tr>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px;">Build Tool</td>
      <td style="padding: 10px;">Maven</td>
    </tr>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px;">Web</td>
      <td style="padding: 10px;">Jakarta Servlet 6</td>
    </tr>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px;">View</td>
      <td style="padding: 10px;">JSP</td>
    </tr>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px;">ORM</td>
      <td style="padding: 10px;">Hibernate ORM</td>
    </tr>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px;">Database</td>
      <td style="padding: 10px;">PostgreSQL</td>
    </tr>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px;">Logging</td>
      <td style="padding: 10px;">Log4j2</td>
    </tr>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px;">Password Hashing</td>
      <td style="padding: 10px; color: #d9534f; font-weight: bold;">Password4j</td>
    </tr>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px;">Server</td>
      <td style="padding: 10px;">Apache Tomcat</td>
    </tr>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px;">IDE</td>
      <td style="padding: 10px;">Eclipse IDE</td>
    </tr>
  </tbody>
</table>

---

# Third-Party Libraries

## Hibernate ORM

Used for Object Relational Mapping between Java entities and PostgreSQL tables.

Features used:

- Entity Mapping
- Relationships
- JPQL
- SessionFactory
- Transactions

---

## Log4j2

Used for centralized logging.

Logging levels:

- INFO
- DEBUG
- WARN
- ERROR

Separate loggers are configured for:

- Services
- DAO Layer
- Hibernate SQL

---

## Password4j

Passwords are **never stored in plain text**.

Password4j is used together with BCrypt to securely hash user passwords before storing them in the database.

Features:

- BCrypt hashing
- Password verification
- Secure password storage

---

# Architecture

The application follows a layered MVC architecture.

```
                 Browser
                     │
                     ▼
                  JSP View
                     │
                     ▼
           Servlet (Controller)
                     │
                     ▼
               Service Layer
                     │
                     ▼
                 DAO Layer
                     │
                     ▼
              Hibernate ORM
                     │
                     ▼
                PostgreSQL
```

Each layer has a clearly defined responsibility and communicates only with the layer immediately below it.

---

# Project Structure

```
src/main/java
│
├── config
├── controller
├── dao
├── entity
├── exception
├── filter
├── listener
├── service
└── util

src/main/resources

├── application.properties
├── hibernate.cfg.xml
└── log4j2.properties

src/main/webapp

├── jsp pages
├── WEB-INF
└── static resources
```

---

# Database Design

The database was designed before implementation following a **design-first** approach.

The schema is normalized and models a simplified warehouse and inventory management system.

## Core Tables

<table style="width: 100%; border-collapse: collapse; margin: 15px 0; font-family: sans-serif;">
  <thead>
    <tr style="background-color: #f2f2f2; border-bottom: 2px solid #ddd;">
      <th style="padding: 10px; text-align: left; font-weight: bold; width: 30%;">Table</th>
      <th style="padding: 10px; text-align: left; font-weight: bold;">Purpose</th>
    </tr>
  </thead>
  <tbody>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px; font-family: monospace;">Role</td>
      <td style="padding: 10px;">Stores application roles</td>
    </tr>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px; font-family: monospace;">AppUser</td>
      <td style="padding: 10px;">Stores system users</td>
    </tr>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px; font-family: monospace;">Supplier</td>
      <td style="padding: 10px;">Stores supplier information</td>
    </tr>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px; font-family: monospace;">Product</td>
      <td style="padding: 10px;">Stores products supplied by vendors</td>
    </tr>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px; font-family: monospace;">Warehouse</td>
      <td style="padding: 10px;">Stores warehouse information</td>
    </tr>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px; font-family: monospace;">StorageLocation</td>
      <td style="padding: 10px;">Represents shelves/bins inside a warehouse</td>
    </tr>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px; font-family: monospace;">Inventory</td>
      <td style="padding: 10px;">Current stock stored at a location</td>
    </tr>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px; font-family: monospace;">InventoryAdjustment</td>
      <td style="padding: 10px;">Manual stock adjustments</td>
    </tr>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px; font-family: monospace;">PurchaseOrder</td>
      <td style="padding: 10px;">Purchase orders sent to suppliers</td>
    </tr>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px; font-family: monospace;">PurchaseOrderItem</td>
      <td style="padding: 10px;">Line items belonging to a purchase order</td>
    </tr>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px; font-family: monospace;">AuditLog</td>
      <td style="padding: 10px;">Important application events</td>
    </tr>
  </tbody>
</table>

---

## Entity Relationships

```
Role
 │
 └───────────────< AppUser


Supplier
 │
 └───────────────< Product


Warehouse
 │
 └───────────────< StorageLocation


Product
 │
 └───────────────< Inventory >────────────── StorageLocation


Inventory
 │
 └───────────────< InventoryAdjustment


Supplier
 │
 └───────────────< PurchaseOrder


PurchaseOrder
 │
 └───────────────< PurchaseOrderItem


Product
 │
 └───────────────< PurchaseOrderItem


AppUser
 │
 └───────────────< AuditLog
```

---

# Business Rules

Some important business rules implemented during development:

* Every user belongs to exactly one role.
* Usernames are unique.
* Email addresses are unique.
* Supplier codes are unique.
* Product SKU is unique.
* A supplier may supply many products.
* Products are linked to suppliers through foreign keys.
* Passwords are never stored in plain text.
* Important application events are logged.
* Soft delete is used where appropriate using `is_active`.

---

# Request Flow

A typical request follows the path below.

```
Browser

↓

Servlet Container (Tomcat)

↓

Authentication Filter

↓

Servlet (Controller)

↓

Service

↓

DAO

↓

Hibernate

↓

PostgreSQL

↓

DAO

↓

Service

↓

Servlet

↓

JSP

↓

Browser
```

This separation keeps presentation, business logic and persistence independent.

---

# Authentication Flow

```
User

↓

login.jsp

↓

LoginServlet

↓

AuthenticationService

↓

UserDao

↓

Hibernate

↓

PostgreSQL

↓

Authenticated?

      │
      ├──────── NO
      │
      ▼
 Error Message

      │
      └──────── YES
               │
               ▼

HttpSession

↓

Protected Resources

↓

PrivatePagesFilter

↓

Application
```

Protected pages can only be accessed after successful authentication.

---

# Product Registration Flow

Product registration demonstrates how entity relationships are handled.

```
GET /product

↓

ProductServlet

↓

SupplierService

↓

SupplierDao

↓

Database

↓

List<Supplier>

↓

request.setAttribute("suppliers")

↓

product.jsp

↓

User selects Supplier

↓

POST /product

↓

ProductServlet

↓

ProductService

↓

SupplierDao.findById()

↓

ProductDao.persist()

↓

Hibernate

↓

PostgreSQL
```

This module demonstrates how one business entity depends on another without violating MVC.

---

# Package Responsibilities

<table style="width: 100%; border-collapse: collapse; margin: 15px 0; font-family: sans-serif;">
  <thead>
    <tr style="background-color: #f2f2f2; border-bottom: 2px solid #ddd;">
      <th style="padding: 10px; text-align: left; font-weight: bold; width: 30%;">Package</th>
      <th style="padding: 10px; text-align: left; font-weight: bold;">Responsibility</th>
    </tr>
  </thead>
  <tbody>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px; font-family: monospace;">config</td>
      <td style="padding: 10px;">Application and Hibernate configuration</td>
    </tr>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px; font-family: monospace;">controller</td>
      <td style="padding: 10px;">Servlet controllers</td>
    </tr>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px; font-family: monospace;">dao</td>
      <td style="padding: 10px;">Database access</td>
    </tr>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px; font-family: monospace;">entity</td>
      <td style="padding: 10px;">JPA entities</td>
    </tr>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px; font-family: monospace;">exception</td>
      <td style="padding: 10px;">Custom exception hierarchy</td>
    </tr>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px; font-family: monospace;">filter</td>
      <td style="padding: 10px;">Authentication filters</td>
    </tr>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px; font-family: monospace;">listener</td>
      <td style="padding: 10px;">Application startup listeners</td>
    </tr>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px; font-family: monospace;">service</td>
      <td style="padding: 10px;">Business logic</td>
    </tr>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px; font-family: monospace;">util</td>
      <td style="padding: 10px;">Utility classes</td>
    </tr>
  </tbody>
</table>

Each package has a single, well-defined responsibility.

---

# Logging Strategy

Logging is implemented using **Log4j2**.

Different loggers are configured for different responsibilities.

<table style="width: 100%; border-collapse: collapse; margin: 15px 0; font-family: sans-serif;">
  <thead>
    <tr style="background-color: #f2f2f2; border-bottom: 2px solid #ddd;">
      <th style="padding: 10px; text-align: left; font-weight: bold; width: 30%;">Logger</th>
      <th style="padding: 10px; text-align: left; font-weight: bold;">Purpose</th>
    </tr>
  </thead>
  <tbody>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px; font-family: monospace;">Controller</td>
      <td style="padding: 10px;">Request processing</td>
    </tr>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px; font-family: monospace;">Service</td>
      <td style="padding: 10px;">Business operations</td>
    </tr>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px; font-family: monospace;">DAO</td>
      <td style="padding: 10px;">Database interaction</td>
    </tr>
    <tr style="border-bottom: 1px solid #ddd;">
      <td style="padding: 10px; font-family: monospace;">Hibernate</td>
      <td style="padding: 10px;">Generated SQL</td>
    </tr>
  </tbody>
</table>

Logging Levels

* DEBUG
* INFO
* WARN
* ERROR

Hibernate SQL logging is integrated with Log4j2 instead of using `hibernate.show_sql`.

---

# Exception Hierarchy

The project uses a custom exception hierarchy.

```
RuntimeException

│

├── BusinessException

├── DatabaseException

├── ConfigurationException

└── AuthenticationException
```

Each layer throws exceptions appropriate to its responsibility.

* Business validation → `BusinessException`
* Database failures → `DatabaseException`
* Configuration problems → `ConfigurationException`
* Authentication failures → `AuthenticationException`

---

# Security

The application includes several security practices.

## Password Hashing

Passwords are hashed using **Password4j** with BCrypt before being stored.

Plain-text passwords are never persisted.

---

## Session Management

Authenticated users are stored inside an `HttpSession`.

Protected pages verify the session using a Servlet Filter.

---

## Authorization

Application pages are protected using a `PrivatePagesFilter`.

Unauthenticated users are redirected to the login page.

---

# Running the Project

## Prerequisites

* Java 21 or later
* Maven
* PostgreSQL
* Apache Tomcat 10+
* Eclipse IDE (recommended)

---

## Clone Repository

```bash
git clone https://github.com/souravdas142/stockforge.git
```

---

## Configure PostgreSQL

Create a database.

```sql
CREATE DATABASE stockforge_db;
```

Update the database credentials inside:

```
hibernate.cfg.xml
```

---

## Build

```bash
mvn clean install
```

---

## Deploy

Deploy the generated WAR file to Apache Tomcat.

---

## Open

```
http://localhost:8080/stockforge/
```

---

# Configuration Files

The project uses the following configuration files.

```
hibernate.cfg.xml
```

Hibernate ORM configuration.

```
application.properties
```

Application-level configuration.

```
log4j2.properties
```

Logging configuration.

---

# Screenshots

Screenshots will be added later.

Suggested screenshots:

* Login Page
* User Registration
* Supplier Registration
* Product Registration
* Hibernate SQL Logs
* PostgreSQL Tables
* Project Structure
* Log4j2 Output

These screenshots will help demonstrate the complete request flow from the browser to the database.


# Engineering Decisions

Several design decisions were made intentionally during development.

## Why Traditional Java EE Instead of Spring Boot?

Most modern Java backend applications use Spring Boot. However, Spring Boot abstracts many important concepts such as:

* Dependency Injection
* Transaction Management
* Request Mapping
* Bean Lifecycle
* ORM Configuration

This project intentionally avoids those abstractions so the underlying implementation can be understood first.

After completing this project, the next step is rebuilding the same architecture using Spring Framework and Spring Boot.

---

## Why JSP Instead of Modern Frontend Frameworks?

The objective of StockForge is backend engineering.

The JSP pages are intentionally simple.

They exist only to demonstrate:

* Request Flow
* MVC Architecture
* Form Handling
* Session Management

Frontend design is intentionally kept out of scope.

---

## Why Hibernate Instead of JDBC?

Hibernate was selected to learn Object Relational Mapping (ORM).

The project demonstrates:

* Entity Mapping
* Relationships
* JPQL
* Transactions
* SessionFactory
* Lazy/Eager Loading Concepts

instead of writing raw SQL for every operation.

---

## Why Layered Architecture?

Business logic should not be mixed with database code or presentation logic.

Therefore the project follows:

```text
Controller
      │
      ▼
Service
      │
      ▼
DAO
      │
      ▼
Database
```

This improves:

* Maintainability
* Testability
* Readability
* Separation of Concerns

---

# Learning Outcomes

This project helped reinforce the following backend concepts.

## Java

* Object-Oriented Programming
* Exception Handling
* Collections
* Generics
* File Organization
* Logging

---

## Database

* PostgreSQL
* Database Normalization
* Primary Keys
* Foreign Keys
* Constraints
* Relationships

---

## Hibernate

* Entity Mapping
* JPQL
* SessionFactory
* Transactions
* Fetch Strategies
* Cascade Strategies
* Object Relationships

---

## Java Web

* Servlet Lifecycle
* JSP
* MVC
* Filters
* Sessions
* Cookies

---

## Software Engineering

* Layered Architecture
* SOLID Principles
* Logging Strategy
* Custom Exception Hierarchy
* Design Before Implementation
* Business Rules
* Package Responsibilities

---

# Interview Topics Covered

The project demonstrates practical experience with:

* Java Backend Development
* Jakarta Servlet API
* JSP
* Hibernate ORM
* PostgreSQL
* MVC Architecture
* Layered Architecture
* JPQL
* Authentication
* Authorization
* Session Management
* Cookie Management
* Log4j2
* Password Hashing
* BCrypt
* Exception Handling
* Maven
* Git
* Software Design

---

# Current Limitations

The project intentionally omits several production features.

Examples include:

* REST APIs
* Spring Framework
* Spring Boot
* Spring Security
* Pagination
* Search
* Sorting
* File Upload
* Docker
* Redis
* Unit Testing
* Integration Testing
* CI/CD Pipeline
* Role-Based Authorization
* Responsive UI
* AJAX
* Bootstrap

These are intentionally left for future versions.

---

# Future Enhancements

The planned roadmap includes:

## Spring Framework

* Dependency Injection
* Bean Lifecycle
* Spring MVC

---

## Spring Boot

* Auto Configuration
* Spring Data JPA
* Spring Validation
* Configuration Properties

---

## Spring Security

* Role Based Authorization
* Password Policies
* Session Security
* CSRF Protection

---

## Business Modules

The following modules were intentionally postponed:

* Warehouse Management
* Storage Location Management
* Inventory Management
* Inventory Adjustment
* Purchase Orders
* Reports
* Audit Logs

These modules will be implemented in the Spring Boot version of StockForge.

---

## DevOps

Future improvements may also include:

* Docker
* Docker Compose
* GitHub Actions
* JUnit
* Mockito
* Testcontainers

---

# Project Roadmap

```text
Version 1.0
────────────
✔ Authentication
✔ User Registration
✔ Supplier Management
✔ Product Management

↓

Version 2.0
────────────
Spring Framework
Spring MVC
Spring Boot

↓

Version 3.0
────────────
Warehouse
Inventory
Purchase Orders
Reports
Audit Logs

↓

Version 4.0
────────────
REST APIs
Spring Security
Docker
Testing
CI/CD
```

---

# Contributing

This project is primarily a personal learning project.

Suggestions, improvements and constructive feedback are always welcome.

If you find an issue or have an idea for improvement, feel free to open an issue or submit a pull request.

---

# License

This project is licensed under the **MIT License**.

See the `LICENSE` file for details.

---

# Author

**Sourav Das**

GitHub:

https://github.com/souravdas142

---

# Acknowledgements

This project was inspired by the desire to understand enterprise Java backend development from first principles rather than relying immediately on framework abstractions.

Special thanks to the Java community and the maintainers of the following open-source projects:

* Jakarta EE
* Hibernate ORM
* PostgreSQL
* Apache Tomcat
* Log4j2
* Password4j
* Maven

---

# Final Note

StockForge is not intended to be a production-ready warehouse management system.

Its primary purpose is educational: to build a strong understanding of traditional Java backend development, software architecture, and ORM concepts before transitioning to Spring Framework and Spring Boot.

The project intentionally emphasizes **design before implementation**, **clear separation of responsibilities**, and **clean layered architecture**. The lessons learned here provide a solid foundation for building larger, production-grade backend applications with modern Java frameworks.
