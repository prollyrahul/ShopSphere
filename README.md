
# ShopSphere

A Java-based console application for managing products and inventory. It allows users to add products, view available products, and manage stock quantities.

## Features

- Add new products with ID, name, price, and initial stock quantity.
- View all products in the inventory.
- Search for products using their ID.
- Increase stock quantities.
- Decrease stock quantities.
- Prevent negative stock quantities.
- Validate product IDs and stock adjustment amounts.

## Technologies Used

- Java 21
- Java Collections Framework (`List`, `ArrayList`)
- Object-Oriented Programming (OOP)

## Project Structure

```text
ShopSphere/
├── src/
│   ├── Main.java
│   ├── Product.java
│   └── Inventory.java
└── README.md
```

## Requirements

- Java Development Kit (JDK) 21 or later.

## How to Run

Open a terminal in the project root directory.

Compile the application:

```bash
javac -d out src/*.java
```

Run the application:

```bash
java -cp out Main
```

## Console Menu

```text
1. Add Product
2. List Products
3. Increase Stock
4. Decrease Stock
5. Exit
```

## Sample Session

```text
1. Add product
2. List product
3. Increase stock
4. Decerease stock
5. Exit

Enter  your choice: 1
Enter product ID: 101
Enter product name: Detergent
Enter price: 99.09
Enter stock quantity: 100
Product added successfully

1. Add product
2. List product
3. Increase stock
4. Decerease stock
5. Exit

Enter  your choice: 1
Enter product ID: 102
Enter product name: Soap
Enter price: 48.99
Enter stock quantity: 200
Product added successfully

1. Add product
2. List product
3. Increase stock
4. Decerease stock
5. Exit

Enter  your choice: 2

List of products in inventory: 

101 Detergent 99.09 100 
102 Soap 48.99 200 

End of the List!


1. Add product
2. List product
3. Increase stock
4. Decerease stock
5. Exit

Enter  your choice: 3
Enter product ID: 100

Invalid Product ID!

1. Add product
2. List product
3. Increase stock
4. Decerease stock
5. Exit

Enter  your choice: 3
Enter product ID: 101
Enter Quantity Amount: 300

1. Add product
2. List product
3. Increase stock
4. Decerease stock
5. Exit

Enter  your choice: 2

List of products in inventory: 

101 Detergent 99.09 400 
102 Soap 48.99 200 

End of the List!


1. Add product
2. List product
3. Increase stock
4. Decerease stock
5. Exit

Enter  your choice: 4
Enter product ID: 101
Enter Quantity Amount: 500
Insufficient Stock.

1. Add product
2. List product
3. Increase stock
4. Decerease stock
5. Exit

Enter  your choice: 5
Exiting...!
```



## Known Limitations

- Duplicate product IDs are not currently prevented.
- Product names are not required to be unique.
- Product data is stored in memory and is lost when the application terminates.
- Input validation for non-numeric values is limited.
- The application currently supports console-based interaction only.
- Negative and zero product prices are not currently prevented.
