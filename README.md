# E-Commerce Backend REST API

A RESTful backend system for managing products and customer orders, 
built with Java, Spring Boot, JPA/Hibernate and MySQL.

## Features
- Product listing and management (Add, Update, Delete, Search)
- Order management with order items and total amount calculation
- Customer can view products and place orders
- Admin can manage product inventory
- Layered architecture (Controller, Service, Repository)
- DTO pattern for structured data transfer

## Technologies Used
- Java
- Spring Boot
- Spring Data JPA / Hibernate
- MySQL
- REST APIs
- Postman (for API testing)


## Database Configuration
- Database: MySQL
- Database Name: firstdb
- Port: 8080

## How to Run Locally
1. Clone this repository
2. Create MySQL database named `firstdb`
3. Update `src/main/resources/application.properties`with your MySQL username and password
4. Run the project as Spring Boot Application
5. Access APIs at `http://localhost:8080`

## Author
Yash Bafna
GitHub: github.com/YashBafna1234