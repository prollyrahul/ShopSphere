# ShopSphere — Multi-Tier E-Commerce & Inventory Hub

A Java-based e-commerce and inventory management application developed incrementally, starting with core Java and progressing to Spring Boot REST APIs, database integration, request validation, automated testing, and API documentation.

## Project Overview

ShopSphere is being developed as part of a four-week Java internship project. It includes a console-based application built using core Java and a Spring Boot REST API backed by an H2 in-memory database.

The project focuses on product and inventory management, shopping carts, order processing, stock validation, persistence, REST API development, exception handling, and automated testing.

## Technologies Used

### Core Java Application (Weeks 1–2)
- Java 21
- Object-Oriented Programming
- Java Collections Framework
- Java File I/O
- Exception Handling

### Spring Boot REST API (Weeks 3–4)
- Java 21
- Spring Boot
- Spring Web MVC
- Spring Data JPA
- Hibernate
- H2 Database
- Maven
- Jakarta Bean Validation
- JUnit 5
- Mockito
- springdoc-openapi
- Swagger UI
- Postman

## Features

### Product and Inventory Management
- Add new products.
- View available products.
- Increase and decrease stock quantities.
- Prevent duplicate product IDs.
- Validate product details and stock operations.
- Retrieve products with stock below a specified threshold.
- Retrieve the stock quantity of an individual product.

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
- Preserve product prices at the time of purchase.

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
- Use Spring Data JPA and Hibernate for database persistence.
- Map product, order, and order-item relationships.
- Manage order placement and inventory updates using transactions.
- Retrieve low-stock products and individual product stock quantities.

### Request Validation and Error Handling (Week 4)
- Use request DTOs to separate API input from JPA entities.
- Validate incoming requests using Jakarta Bean Validation.
- Apply validation annotations such as `@NotBlank`, `@NotNull`, `@Positive`, `@PositiveOrZero`, and `@NotEmpty`.
- Use `@Valid` in controllers to trigger request validation.
- Handle validation failures through a global exception handler.
- Return structured JSON error responses with appropriate HTTP status codes.
- Handle missing products, missing orders, insufficient stock, and invalid input.

### Automated Testing (Week 4)
- Write service-layer unit tests using JUnit 5 and Mockito.
- Mock repositories to test business logic independently of the database.
- Test successful order placement.
- Test insufficient-stock rejection.
- Test orders involving missing products.
- Verify that inventory is correctly reduced after successful orders.

### API Documentation (Week 4)
- Generate OpenAPI documentation using springdoc-openapi.
- Explore and execute API endpoints through Swagger UI.

## Project Structure

```text
ShopSphere/
│
├── src/                         # Weeks 1–2: Core Java application
│   ├── Main.java
│   ├── Product.java
│   ├── Inventory.java
│   ├── Cart.java
│   ├── OrderItem.java
│   ├── Order.java
│   ├── OrderService.java
│   └── FileStorage.java
│
├── spring-api/                  # Weeks 3–4: Spring Boot REST API
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/shopsphere/
│   │   │   │   ├── controller/
│   │   │   │   ├── dto/
│   │   │   │   ├── entity/
│   │   │   │   ├── exception/
│   │   │   │   ├── repository/
│   │   │   │   ├── service/
│   │   │   │   └── SpringApiApplication.java
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   │
│   │   └── test/
│   │       └── java/com/shopsphere/service/
│   │           └── OrderServiceTest.java
│   │
│   ├── pom.xml
│   ├── mvnw
│   └── mvnw.cmd
│
├── .gitignore
└── README.md
```

## Prerequisites

- Java Development Kit (JDK) 21 or later.
- Git.
- Maven Wrapper (included in the repository).

## How to Run

### Core Java Application (Weeks 1–2)

From the project root, compile the source files:

```bash
javac -d out src/*.java
```

Run the application:

```bash
java -cp out Main
```

The application creates the data files when saving data for the first time.

### Spring Boot REST API (Weeks 3–4)

Navigate to the Spring Boot project:

```bash
cd spring-api
```

Start the application using the Maven Wrapper:

```bash
./mvnw spring-boot:run
```

On Windows, use:

```bash
mvnw.cmd spring-boot:run
```

The API starts at:

```text
http://localhost:8080
```

## Running Automated Tests

Navigate to the `spring-api` directory and execute:

```bash
./mvnw test
```

On Windows:

```bash
mvnw.cmd test
```

The project includes four `OrderService` unit tests using JUnit 5 and Mockito.

These tests cover:
- Successful order creation.
- Rejection of orders when stock is insufficient.
- Rejection of orders involving missing products.
- Correct inventory reduction after successful order placement.

## REST API Documentation

### Swagger UI

Once the Spring Boot application is running, open:

```text
http://localhost:8080/swagger-ui.html
```

Swagger UI provides interactive API documentation and allows you to explore and execute the available endpoints.

The generated OpenAPI specification is available at:

```text
http://localhost:8080/v3/api-docs
```

### Product Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/products` | Create a product |
| GET | `/products` | Retrieve all products |
| GET | `/products/{id}` | Retrieve a product by ID |
| GET | `/products/{id}/stock` | Retrieve a product's stock quantity |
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

The request is validated before the product is created.

**2. Retrieve all products**

`GET /products`

**3. Retrieve a product by ID**

`GET /products/1`

**4. Retrieve product stock**

`GET /products/1/stock`

Returns the product's current stock quantity.

**5. Retrieve low-stock products**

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

The request contains a cart with product IDs as keys and requested quantities as values.

Example request:

```json
{
  "cart": {
    "1": 2,
    "2": 1
  }
}
```

This places an order for two units of product ID `1` and one unit of product ID `2`.

The application validates the cart and product availability before deducting stock. If the order is successful, inventory is updated and the order is saved.

**2. Retrieve all orders**

`GET /orders`

**3. Retrieve an order by ID**

`GET /orders/1`

### HTTP Error Handling

The API uses a global exception handler to return structured JSON error responses.

| Status Code | Description |
|---|---|
| 400 Bad Request | Invalid input, validation failure, or insufficient stock |
| 404 Not Found | Requested product or order does not exist |

Example error response:

```json
{
  "timestamp": "2026-12-11T16:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Stock quantity cannot be negative."
}
```

The timestamp and message depend on the error encountered.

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
| Week 4 | Validation, Testing and API Documentation | Implementation completed; final verification pending |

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
- Using DTOs and Bean Validation for API requests.
- Centralising exception handling with `@RestControllerAdvice`.
- Writing unit tests using JUnit 5 and Mockito.
- Documenting REST APIs using OpenAPI and Swagger UI.
- Testing APIs using Postman and inspecting database records through the H2 console.
- Managing source code using Git and GitHub.

---

**Project:** ShopSphere  
**Language:** Java  
**Current Phase:** Week 4 — Implementation completed; final verification pending