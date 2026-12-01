# Employee Payroll Management System

A console-based **Employee Payroll Management System** developed using Java, Object-Oriented Programming (OOP), JDBC, and MySQL. The application manages employee records, performs salary calculations, generates salary slips, and maintains employee information through database operations.

## Overview

The Employee Payroll Management System is designed to simplify employee record management and payroll processing. It provides separate handling for full-time and part-time employees, calculates salary components, and stores employee information in a MySQL database using JDBC.

The project demonstrates practical implementation of Java OOP concepts, database connectivity, SQL operations, and modular application design.

## Features

- **Employee Management:** Add, display, search, update, and delete employee records.
- **Employee Types:** Supports Full-Time and Part-Time employees.
- **Salary Calculation:** Calculates HRA, DA, PF, tax, gross salary, and net salary.
- **Salary Slip Generation:** Generates a detailed salary breakdown for employees.
- **MySQL Integration:** Stores and retrieves employee records using JDBC.
- **Database CRUD Operations:** Implements Create, Read, Update, and Delete operations.
- **Input Validation:** Validates employee names, IDs, salaries, working hours, and hourly rates.
- **Exception Handling:** Handles invalid input and database-related errors.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core application development |
| Object-Oriented Programming | Abstraction, inheritance, encapsulation, polymorphism |
| JDBC | Java–database connectivity |
| MySQL | Employee data storage |
| Maven | Dependency management |
| IntelliJ IDEA | Development environment |
| Git & GitHub | Version control and project hosting |

## Project Architecture

The application follows a modular structure to separate employee models, payroll calculations, database operations, and application execution.

```text
EmployeePayrollSystem/
│
├── src/
│   └── main/
│       └── java/
│           └── org/
│               └── example/
│                   ├── Employee.java
│                   ├── Main.java
│                   ├── DBConnection.java
│                   ├── EmployeeDAO.java
│                   ├── PayrollCalculator.java
│                   ├── SalaryBreakdown.java
│                   └── SalarySlip.java
│
├── pom.xml
├── .gitignore
└── README.md
```

## OOP Concepts Implemented

- **Abstraction:** An abstract Employee class defines common employee properties and abstract methods.
- **Inheritance:** FullTimeEmployee and PartTimeEmployee extend the Employee class.
- **Encapsulation:** Private fields and getter/setter methods control access to employee data.
- **Polymorphism:** Overridden methods provide employee-specific salary calculations.

## Payroll Calculation

The application calculates salary using the following components:

| Component | Calculation |
|---|---|
| HRA | 20% of Basic Salary |
| DA | 10% of Basic Salary |
| PF | 12% of Basic Salary |
| Tax | 5% of Gross Salary |
| Gross Salary | Basic Salary + HRA + DA |
| Net Salary | Gross Salary - PF - Tax |

**Note:** These percentages are illustrative assumptions used for this academic project and are not official statutory payroll rates.

## Database Design

**Database Name:** `employee_payroll`

**Table Name:** `employees`

| Column | Data Type | Description |
|---|---|---|
| id | INT | Employee ID (Primary Key) |
| name | VARCHAR(100) | Employee name |
| employee_type | VARCHAR(30) | Full-Time / Part-Time |
| basic_salary | DECIMAL(10,2) | Salary or calculated earnings |
| hours_worked | INT | Working hours for Part-Time employees |
| hourly_rate | DECIMAL(10,2) | Hourly rate for Part-Time employees |

### Database Setup

Create the database and table in MySQL:

```sql
CREATE DATABASE employee_payroll;

USE employee_payroll;

CREATE TABLE employees (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    employee_type VARCHAR(30) NOT NULL,
    basic_salary DECIMAL(10,2) NOT NULL,
    hours_worked INT NULL,
    hourly_rate DECIMAL(10,2) NULL
);
```

## Installation and Setup

### Prerequisites

- Java JDK 23 or compatible version
- IntelliJ IDEA
- MySQL Server and MySQL Workbench
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/anshukumarshaw2607-sys/Employee-Payroll-Management-System.git
```

### 2. Open the Project

Open the cloned project folder in IntelliJ IDEA and allow Maven to download the required dependencies.

### 3. Configure MySQL

Create the `employee_payroll` database and `employees` table using the SQL commands provided above.

### 4. Configure Database Credentials

Update the database connection settings in `DBConnection.java`.

Use environment variables for credentials rather than committing passwords to GitHub.

Example:

```java
private static final String URL =
        "jdbc:mysql://localhost:3306/employee_payroll";

private static final String USER =
        System.getenv("DB_USER");

private static final String PASSWORD =
        System.getenv("DB_PASSWORD");
```

Set the `DB_USER` and `DB_PASSWORD` environment variables on your computer before running the application.

### 5. Run the Application

Run the `Main.java` file from IntelliJ IDEA.

## Application Menu

The application provides the following operations:

1. Add Employee
2. Display All Employees
3. Search Employee
4. Update Employee
5. Remove Employee
6. Calculate Salary
7. Exit

## Learning Outcomes

Through this project, I gained practical experience in:

- Designing Java applications using OOP principles.
- Implementing inheritance and abstraction.
- Working with JDBC and MySQL.
- Performing database CRUD operations.
- Using PreparedStatement for parameterized SQL queries.
- Implementing payroll calculations using BigDecimal.
- Organizing Java code into separate classes.
- Managing project dependencies using Maven.

## Future Enhancements

- Develop a graphical user interface using Java Swing or JavaFX.
- Introduce role-based authentication for administrators and employees.
- Add monthly payroll reports and downloadable salary slips.
- Implement automated payroll processing.
- Migrate the backend to Spring Boot.

## Author

**Anshu Kumar Shaw**

B.Tech Computer Science and Engineering

GitHub: [@anshukumarshaw2607-sys](https://github.com/anshukumarshaw2607-sys)

---

If you find this project useful, feel free to explore the repository and share your feedback.

**Built with Java, JDBC, and MySQL.**
