# Employee Payroll System

## About the Project

The Employee Payroll System is a full-stack web application built with Spring Boot (Java) that allows organizations to manage employee payroll information. The system provides RESTful APIs for CRUD operations (Create, Read, Update, Delete) on employee records including salary components like Basic, HRA, DA, and Deductions.

### Key Features

- **Employee Management**: Add, view, update, and delete employee records
- **Salary Components**: Manage Basic Salary, HRA (House Rent Allowance), DA (Dearness Allowance), and Deductions
- **RESTful API**: Full CRUD operations via REST endpoints
- **MySQL Database**: Persistent storage using MySQL
- **Responsive UI**: Clean and modern web interface built with HTML/CSS

---

## JDBC Connectivity

The application uses JDBC (Java Database Connectivity) through Spring Data JPA to connect to the MySQL database.

### Database Configuration

The JDBC connectivity is configured in `src/main/resources/application.properties`:

```
properties
# JDBC Database Connection
spring.datasource.url=jdbc:mysql://localhost:3306/payroll_db
spring.datasource.username=root
spring.datasource.password=aneesh@2005
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA/Hibernate Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect

# Server Port
server.port=8081
```

### Where is the Database Connectivity Code?

In this Spring Boot project, JDBC connectivity is configured in two main files:

1. **`pom.xml`** - Maven Dependencies:
   - `spring-boot-starter-data-jpa` - Provides automatic JDBC configuration
   - `mysql-connector-j` - MySQL JDBC driver

2. **`application.properties`** - JDBC Configuration:
   - Contains database URL, username, password, and driver class name

**How it works:**
- Spring Boot auto-configures the DataSource using the properties in application.properties
- MySQL Connector/J driver enables Java to connect to MySQL database
- Hibernate (JPA implementation) uses JDBC under the hood for all database operations
- EmployeeRepository uses JDBC via Spring Data JPA for CRUD operations

### Key Files for Database Connectivity

| File | Purpose |
|------|---------|
| `pom.xml` | Declares MySQL driver dependency |
| `application.properties` | Contains JDBC URL, username, password |
| `EmployeePayrollApplication.java` | Main app that triggers auto-configuration |
| `EmployeeRepository.java` | Repository interface for DB operations |
| `Employee.java` | Entity class mapped to database table |

### JDBC Details

| Property | Value |
|----------|-------|
| **JDBC Driver** | com.mysql.cj.jdbc.Driver (MySQL Connector/J) |
| **Database URL** | jdbc:mysql://localhost:3306/payroll_db |
| **Database Name** | payroll_db |
| **Username** | root |
| **Password** | aneesh@2005 |

### How JDBC Works in This Project

1. **Spring Boot Starter Data JPA** provides automatic JDBC configuration
2. **MySQL Connector/J** driver (added via pom.xml) enables Java to connect to MySQL
3. **Hibernate** (as JPA implementation) handles ORM mapping
4. **Entity Class** (`Employee.java`) maps Java objects to database tables

### Maven Dependencies (from pom.xml)

```xml
<!-- Spring Data JPA -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>

<!-- MySQL Driver -->
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <scope>runtime</scope>
</dependency>
```

---

## Project Structure

```
employee-payroll/
├── pom.xml                              # Maven configuration
├── mvnw, mvnw.cmd                       # Maven wrapper scripts
├── README.md                            # This file
│
├── src/
│   ├── main/
│   │   ├── java/com/payroll/employeepayroll/
│   │   │   │
│   │   │   ├── EmployeePayrollApplication.java    # Main Spring Boot Application
│   │   │   │
│   │   │   ├── controller/
│   │   │   │   └── EmployeeController.java        # REST API Controller
│   │   │   │
│   │   │   ├── model/
│   │   │   │   └── Employee.java                   # Entity/Model Class
│   │   │   │
│   │   │   └── repository/
│   │   │       └── EmployeeRepository.java         # JPA Repository
│   │   │
│   │   └── resources/
│   │       ├── application.properties              # App configuration (JDBC settings)
│   │       │
│   │       ├── static/                              # Static Web Resources
│   │       │   ├── index.html                       # Login Page
│   │       │   ├── register.html                    # Registration Page
│   │       │   ├── dashboard.html                   # Dashboard
│   │       │   ├── add.html                         # Add Employee Page
│   │       │   ├── employees.html                   # Employee List Page
│   │       │   ├── delete.html                       # Delete Employee Page
│   │       │   └── style.css                        # CSS Styles
│   │       │
│   │       └── templates/                           # Thymeleaf templates (if any)
│   │
│   └── test/
│       └── java/com/payroll/employeepayroll/
│           └── EmployeePayrollApplicationTests.java  # Unit Tests
│
└── target/                                          # Compiled output
```

---

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/employees` | Add a new employee |
| GET | `/api/employees` | Get all employees |
| GET | `/api/employees/{id}` | Get employee by ID |
| PUT | `/api/employees/{id}` | Update employee |
| DELETE | `/api/employees/{id}` | Delete employee |

---

## Employee Model

| Field | Type | Description |
|-------|------|-------------|
| id | Long | Primary Key (Auto-generated) |
| name | String | Employee name |
| basic | double | Basic Salary |
| hra | double | House Rent Allowance |
| da | double | Dearness Allowance |
| deductions | double | Total Deductions |

---

## Getting Started

### Prerequisites

- Java 17 or higher
- MySQL 8.0 or higher
- Maven 3.6+

### Setup Instructions

1. **Create MySQL Database**
   
```
sql
   CREATE DATABASE payroll_db;
   
```

2. **Configure Database**
   Update `src/main/resources/application.properties` with your MySQL credentials if different.

3. **Build the Project**
   
```
bash
   mvn clean install
   
```

4. **Run the Application**
   
```
bash
   mvn spring-boot:run
   
```

5. **Access the Application**
   Open browser: http://localhost:8081

---

## Technology Stack

- **Backend**: Spring Boot 3.5.11
- **Database**: MySQL
- **ORM**: Spring Data JPA / Hibernate
- **Frontend**: HTML5, CSS3, JavaScript
- **Build Tool**: Maven
- **Java Version**: 17

---

## License

This project is for educational purposes.
