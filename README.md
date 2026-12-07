# ShopSphere — Multi-Tier E-Commerce & Inventory Hub

A console-based e-commerce and inventory management application built using Java. ShopSphere allows users to manage products, maintain inventory, add products to a shopping cart, and place orders.

## Project Overview

ShopSphere is being developed as part of a four-week Java internship project. The application is being built incrementally, starting with core Java concepts before transitioning to Spring Boot and REST APIs.

## Technologies Used

- Java 21
- Object-Oriented Programming
- Java Collections Framework
- Java File I/O
- Exception Handling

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

### Console Display
- Organized customer and admin/seller menus.
- Column headers for product listings, cart contents, and order details.
- Formatted tables for quantities, prices, subtotals, and totals.
- Clear feedback for successful and unsuccessful operations.

## Project Structure

```text
ShopSphere/
│
├── src/
│   ├── Main.java
│   ├── Product.java
│   ├── Inventory.java
│   ├── Cart.java
│   ├── OrderItem.java
│   ├── Order.java
│   ├── OrderService.java
│   └── FileStorage.java
│
├── out/              # Compiled class files (ignored by Git)
├── product.txt       # Saved product data
├── order.txt         # Saved order data
├── .gitignore
└── README.md
```

## How to Run

**Requirements:** Java 21 or later.

Compile the source files:

```bash
javac -d out src/*.java
```

Run the application:

```bash
java -cp out Main
```

The application creates the data files when saving data for the first time.

## Application Workflow

1. Start the application.
2. Choose Customer or Admin/Seller.
3. Admin/Seller can add products and manage inventory.
4. Customers can browse products and manage their shopping cart.
5. Customers can place orders.
6. Successful orders automatically update available stock.
7. View order history to inspect previously placed orders.
8. Exit the application to save products and orders.

## Current Limitations

- Console-based interface; no graphical frontend.
- File-based persistence instead of a database.
- No customer authentication or role-based authorization.
- No payment processing or delivery management.
- Cart contents are not persisted between application runs.
- No concurrent order processing.

These limitations are part of the current project scope and may be addressed in subsequent development phases.

## Development Progress

| Week | Focus | Status |
|---|---|---|
| Week 1 | Product and Inventory Management | Completed |
| Week 2 | Orders and File-Based Persistence | Completed |
| Week 3 | Spring Boot REST API and H2 Database | Upcoming |
| Week 4 | Validation, Testing and Documentation | Upcoming |

## Learning Outcomes

Through this project, I have practised:

- Object-oriented programming and encapsulation.
- Composition between Java classes.
- Collections such as `List` and `Map`.
- Enums and object relationships.
- Input validation and exception handling.
- File reading and writing using `BufferedReader` and `BufferedWriter`.
- Separating application responsibilities across classes.
- Managing source code using Git and GitHub.

---

**Project:** ShopSphere
**Language:** Java
**Current Phase:** Week 2 — Completed
**Current Phase:** Week 2 — Completed