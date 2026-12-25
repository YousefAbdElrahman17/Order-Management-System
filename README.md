# ShopEase – Order Management System

A console-based Order Management System developed using Java as part of an Object-Oriented Programming assignment.

## Overview

ShopEase is a small shop management application designed to manage customer orders, product pricing, simulated payments, and order status tracking.

## Features

- View the product catalog.
- Create and manage customer orders.
- Add and remove products from orders.
- Support regular, bulk-discount, and fragile products.
- Calculate order totals and payment fees.
- Support three payment methods:
  - Cash on Delivery
  - Card
  - Wallet
- Track order statuses: PENDING, PAID, SHIPPED, DELIVERED, and CANCELLED.
- Validate user input and handle invalid operations.

## OOP Concepts

- Encapsulation
- Inheritance
- Abstraction
- Interfaces
- Runtime Polymorphism
- Enums
- Exception Handling
- Collections

## Technologies

- Java 25
- OpenJDK 25.0.5.1
- IntelliJ IDEA Community Edition
- Ubuntu Linux

## Project Structure

```text
OrderManagementSystem/
│
├── src/
│   ├── Main.java
│   │
│   └── main/java/com/shop/
│       ├── control/
│       │   ├── Order.java
│       │   ├── OrderItem.java
│       │   └── Store.java
│       │
│       ├── enums/
│       │   └── OrderStatus.java
│       │
│       ├── helper/
│       │   └── HelperMethods.java
│       │
│       ├── payment/
│       │   ├── CardPayment.java
│       │   ├── CashOnDelivery.java
│       │   ├── PaymentMethod.java
│       │   └── WalletPayment.java
│       │
│       └── product/
│           ├── BulkProduct.java
│           ├── FragileProduct.java
│           ├── Product.java
│           └── RegularProduct.java
│
├── .gitignore
└── README.md
```

## How to Run

### Requirements
- JDK 25 or later.

### Using IntelliJ IDEA
1. Open the project in IntelliJ IDEA.
2. Set the Project SDK to JDK 25.
3. Open `src/Main.java`.
4. Run the `main()` method.

## Limitations

- Payments are simulated; no real payment gateway is integrated.
- Data is stored in memory and is lost when the application terminates.
- No database or persistent storage is used.

## Author

Yousef Abdulrahman
