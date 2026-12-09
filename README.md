# ShopSphere — Multi-Tier E-Commerce & Inventory Hub

A Java-based e-commerce and inventory management application developed incrementally, starting with core Java and progressing to Spring Boot REST APIs and database integration.

## Project Overview

ShopSphere is being developed as part of a four-week Java internship project. It currently includes a console-based application built using core Java and a Spring Boot REST API backed by an H2 in-memory database.

The project focuses on product and inventory management, shopping carts, order processing, stock validation, persistence, and REST API development.

## Technologies Used

### Core Java Application (Weeks 1–2)
- Java 21
- Object-Oriented Programming
- Java Collections Framework
- Java File I/O
- Exception Handling

### Spring Boot REST API (Week 3)
- Java 21
- Spring Boot
- Spring Web MVC
- Spring Data JPA
- Hibernate
- H2 Database
- Maven
- REST APIs
- Postman

## Features

### Product and Inventory Management
- Add new products.
- View available products.
- Increase and decrease stock quantities.
- Prevent duplicate product IDs.
- Validate product details and stock operations.

### Shopping Cart
- Add products to the cart.
- Update product quantities.
- Remove products from the cart.
- View cart contents and calculate subtotals and the grand total.
- Prevent invalid product IDs and non-positive quantities.

### Order Management
- Place orders using cart contents.
- Automatically reduce inventory after successful order placement.
- Validate the availability of all products before modifying stock.
- Reject orders when stock is insufficient without partially changing inventory.
- Maintain order statuses using an enum:
  - PENDING
  - COMPLETED
  - CANCELLED
- View order history, including individual items, quantities, purchase prices, subtotals, and order totals.

### File-Based Persistence
- Save product information to `product.txt`.
- Save order information to `order.txt`.
- Load previously saved products and orders when the application starts.
- Preserve order history and order IDs across application restarts.
- Handle missing and malformed data files using exception handling.

### Spring Boot REST API
- Create and retrieve products through REST endpoints.
- Place orders using product IDs and quantities.
- Retrieve individual orders and list all orders.
- Automatically update product stock after successful order placement.
- Capture product prices at the time of purchase.
- Validate product availability and order quantities.
- Return appropriate HTTP error responses for missing resources and insufficient stock.
- Retrieve products with stock below a specified threshold.

## Project Structure

```text
ShopSphere/
│
├── src/                         # Week 1 & 2: Core Java application
│   ├── Main.java
│   ├── Product.java
│   ├── Inventory.java
│   ├── Cart.java
│   ├── OrderItem.java
│   ├── Order.java
│   ├── OrderService.java
│   └── FileStorage.java
│
├── spring-api/                  # Week 3: Spring Boot REST API
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/shopsphere/
│   │   │   │   ├── controller/
│   │   │   │   ├── entity/
│   │   │   │   ├── exception/
│   │   │   │   ├── repository/
│   │   │   │   ├── service/
│   │   │   │   └── SpringApiApplication.java
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/
│   ├── pom.xml
│   ├── mvnw
│   └── mvnw.cmd
│
├── out/                         # Compiled Java classes (ignored by Git)
├── product.txt                  # Saved product data (ignored by Git)
├── order.txt                    # Saved order data (ignored by Git)
├── .gitignore
└── README.md
```

## How to Run

### Core Java Application (Weeks 1–2)

**Requirements:** Java 21 or later.

From the project root, compile the source files:

```bash
javac -d out src/*.java
```

Run the application:

```bash
java -cp out Main
```

The application creates the data files when saving data for the first time.

### Spring Boot REST API (Week 3)

**Requirements:** Java 21 or later.

Navigate to the Spring Boot project:

```bash
cd spring-api
```

Start the application using the Maven wrapper:

```bash
./mvnw spring-boot:run
```

The API starts at:

```text
http://localhost:8080
```

## REST API Documentation

All endpoints below are available through the Spring Boot application.

### Product Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/products` | Create a product |
| GET | `/products` | Retrieve all products |
| GET | `/products/{id}` | Retrieve a product by ID |
| GET | `/products/low-stock?threshold=5` | Retrieve products below a stock threshold |

**1. Create a product**

`POST /products`

Example request:

```json
{
  "name": "Laptop",
  "stockQuantity": 20,
  "price": 55000.00
}
```

**2. Retrieve all products**

`GET /products`

**3. Retrieve a product by ID**

`GET /products/1`

**4. Retrieve low-stock products**

`GET /products/low-stock?threshold=5`

Returns products whose stock quantity is strictly less than the specified threshold. The default threshold is `5`.

### Order Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/orders` | Place a new order |
| GET | `/orders` | Retrieve all orders |
| GET | `/orders/{id}` | Retrieve an order by ID |

**1. Place an order**

`POST /orders`

The request body contains product IDs as keys and requested quantities as values.

Example request:

```json
{
  "1": 2,
  "2": 1
}
```

This places an order for two units of product ID `1` and one unit of product ID `2`.

The application validates product availability before deducting stock. If the order is successful, inventory is updated and the order is saved.

**2. Retrieve all orders**

`GET /orders`

**3. Retrieve an order by ID**

`GET /orders/1`

### HTTP Error Handling

| Status Code | Description |
|---|---|
| 400 Bad Request | Invalid input or insufficient stock |
| 404 Not Found | Requested product or order does not exist |

Example insufficient-stock response:

```text
Insufficient Stock for Product: Laptop
```

## H2 Database Configuration

ShopSphere uses an H2 in-memory database with Spring Data JPA and Hibernate.

The H2 console is available at:

```text
http://localhost:8080/h2-console
```

Connection details:

| Setting | Value |
|---|---|
| JDBC URL | `jdbc:h2:mem:shopsphere` |
| Username | `sa` |
| Password | Leave empty |

Hibernate automatically creates and updates the database tables for the entities:

- `PRODUCTS`
- `ORDERS`
- `ORDER_ITEMS`

**Note:** The current database is in-memory. Its data is lost whenever the Spring Boot application stops or restarts.

## Current Limitations

- No graphical frontend.
- No customer authentication or role-based authorization.
- No payment processing or delivery management.
- Cart contents are not persisted between application runs.
- No concurrent order processing.
- The Spring Boot API currently uses an in-memory database rather than permanent database storage.
- No production deployment or external database configuration yet.

These limitations are part of the current project scope and may be addressed in subsequent development phases.

## Development Progress

| Week | Focus | Status |
|---|---|---|
| Week 1 | Product and Inventory Management | Completed |
| Week 2 | Orders and File-Based Persistence | Completed |
| Week 3 | Spring Boot REST API and H2 Database | Completed |
| Week 4 | Validation, Testing and Documentation | Upcoming |

## Learning Outcomes

Through this project, I have practised:

- Object-oriented programming and encapsulation.
- Composition and relationships between Java classes.
- Collections such as `List` and `Map`.
- Enums and object relationships.
- Input validation and exception handling.
- File reading and writing using `BufferedReader` and `BufferedWriter`.
- Separating application responsibilities across classes.
- Building REST APIs using Spring Boot.
- Mapping Java entities to database tables using JPA and Hibernate.
- Implementing one-to-many and many-to-one relationships.
- Using Spring Data JPA repositories.
- Managing transactions and inventory updates.
- Handling HTTP status codes and exceptions.
- Testing APIs using Postman and inspecting database records through the H2 console.
- Managing source code using Git and GitHub.

---

**Project:** ShopSphere  
**Language:** Java  
**Current Phase:** Week 3 — Completed