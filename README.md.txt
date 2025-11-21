Employee Management System – Spring Boot + Thymeleaf + Docker

A complete Employee Management System built using Spring Boot, Thymeleaf, REST API, MySQL, and Docker.
This project includes both UI (Thymeleaf) and a full REST API layer with pagination, search, validation, exception handling, DTO, and service layers.

📌 Project Features
✅ Employee CRUD Operations

Add Employee

Edit Employee

Delete Employee

View Employee List

View Employee Details

✅ Additional Features

Pagination

Keyword Search (Name / Email)

REST API with DTO

Global Exception Handling

Validation (Hibernate Validator)

Docker support

UI + API Integration using RestTemplate

Clean layered architecture

🏗 Tech Stack Used
Layer	Technology
Backend	Spring Boot 3, Spring MVC
Frontend	Thymeleaf, Bootstrap 5
Database	MySQL
ORM	JPA / Hibernate
Build Tool	Maven
API Testing	Postman
Deployment	Docker
Design Pattern	DTO + Service Layer
📁 Project Structure
employee-management
 ├── src
 │   ├── main
 │   │   ├── java/com/mycompany/employee_management
 │   │   │   ├── controller
 │   │   │   ├── dto
 │   │   │   ├── exception
 │   │   │   ├── model
 │   │   │   ├── repository
 │   │   │   ├── response
 │   │   │   ├── service
 │   │   │   └── EmployeeManagementApplication.java
 │   │   └── resources
 │   │       ├── templates (Thymeleaf)
 │   │       ├── static
 │   │       └── application.properties
 ├── Dockerfile
 ├── pom.xml
 └── README.md

🛠 How to Run Locally (without Docker)
Step 1: Configure MySQL

Create database:

CREATE DATABASE employee_db;

Step 2: Update application.properties
spring.datasource.url=jdbc:mysql://localhost:3306/employee_db
spring.datasource.username=YOUR_USER
spring.datasource.password=YOUR_PASSWORD
spring.jpa.hibernate.ddl-auto=update

Step 3: Run Application
mvn spring-boot:run


Then open in browser:

http://localhost:8080/employees

🐳 Run Using Docker
Step 1: Build JAR
mvn clean package

Step 2: Build Docker Image
docker build -t employee-app .

Step 3: Run Container
docker run -p 9090:8080 employee-app


Backend API runs at:

http://localhost:9090/api/employees


UI runs at:

http://localhost:8080/employees

🔗 API Endpoints
Employee CRUD
Method	Endpoint	Description
POST	/api/employees	Create employee
GET	/api/employees/{id}	Get employee by ID
GET	/api/employees	Get all employees
PUT	/api/employees/{id}	Update employee
DELETE	/api/employees/{id}	Delete employee
Pagination + Search
GET /api/employees/page?page=0&size=5&keyword=nandini

🧪 UI Pages (Thymeleaf)
Page	URL
Employee List	/employees
Add Employee	/employees/add
Edit Employee	/employees/edit/{id}
⚙️ Dockerfile Used
FROM openjdk:17-jdk-slim  
WORKDIR /app  
COPY target/*.jar app.jar  
EXPOSE 8080  
ENTRYPOINT ["java", "-jar", "app.jar"]

🎯 What You Learned from This Project

Designing REST APIs

Implementing CRUD using Spring Boot

Pagination & search

DTO pattern

Exception handling

Connecting Spring Boot with MySQL

Writing Thymeleaf UI pages

Using Docker to containerize a Spring application

Consuming APIs using RestTemplate

👩‍💻 Author

Nandini Ellapu