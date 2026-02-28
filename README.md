# Java POS System with MySQL Integration

A robust, terminal-based Point of Sale (POS) system designed to manage retail operations. This project focuses on backend logic, secure role-based access, and persistent data storage using a relational database.

## Key Features
* **Role-Based Access Control**: Separate functionalities for Admin and Staff users to ensure system security.
* **Inventory Management**: Full CRUD operations for products, including stock updates and category tracking.
* **Sales Processing**: Real-time cart management and order generation linked to customer data.
* **Database Persistence**: Integrated with MySQL via JDBC for reliable data management.

## Technical Stack
* **Language**: Java
* **Database**: MySQL
* **Connector**: MySQL Connector/J 9.5.0

## Getting Started

### Prerequisites
1. Install [Java JDK](https://www.oracle.com/java/technologies/downloads/).
2. Install [MySQL Server](https://dev.mysql.com/downloads/mysql/).

### Setup
1. Create a database named `pos_system` in your MySQL server.
2. Update the credentials in `DatabaseManager.java` with your local DB username and password.
3. Add the `mysql-connector-j-9.5.0.jar` from the `/libs` folder to your project's build path.
4. Run `Main.java` to start the application.

## Project Structure
* `/code`: Contains all Java source files.
* `/libs`: Includes the necessary database drivers.
