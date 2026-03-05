# Student Management System (Java + MySQL)

A console-based **Student Management System** built using **Core Java, JDBC, and MySQL**.
The application allows users to manage student records by performing basic **CRUD operations** (Create, Read, Delete) through a simple menu-driven interface.

This project demonstrates **database connectivity using JDBC**, **clean project architecture**, and **separation of concerns using DAO and Controller layers**.

---

# Features

* Add new student records
* View all students stored in the database
* Delete student records using student ID
* Persistent storage using MySQL database
* Modular architecture using packages
* Secure SQL execution using PreparedStatement

---

# Tech Stack

* **Language:** Java
* **Database:** MySQL
* **Database Connectivity:** JDBC
* **IDE:** Eclipse
* **Architecture:** MVC-inspired layered structure

---

# Project Structure

```
StudentManagementSystem
│
├── src
│   └── com.studentmanagementsystem
│       ├── Main.java
│       │
│       ├── controller
│       │   └── StudentController.java
│       │
│       ├── dao
│       │   └── StudentDAO.java
│       │
│       ├── model
│       │   └── Student.java
│       │
│       └── util
│           └── DatabaseManager.java
│
├── lib
│   └── mysql-connector-j.jar
│
└── README.md
```

---

# Database Setup

Create the database and table before running the application.

```sql
CREATE DATABASE student_db;

USE student_db;

CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50),
    email VARCHAR(50),
    course VARCHAR(50)
);
```

---

# JDBC Configuration

Update database credentials in:

```
DatabaseManager.java
```

Example:

```java
private static final String URL = "jdbc:mysql://localhost:3306/student_db";
private static final String USER = "root";
private static final String PASSWORD = "your_mysql_password";
```

---

# How to Run the Project

1. Clone the repository

```
git clone https://github.com/yourusername/student-management-system.git
```

2. Open the project in **Eclipse IDE**

3. Add **MySQL Connector/J** to the project build path

4. Configure the database connection in `DatabaseManager.java`

5. Run:

```
Main.java
```

---

# Sample Console Menu

```
===== STUDENT MANAGEMENT SYSTEM =====

1. Add Student
2. View All Students
3. Delete Student
4. Exit
```

---

# Example Output

```
Enter Name: John
Enter Email: john@email.com
Enter Course: Computer Science

Student added successfully.
```

---

# Concepts Used

* JDBC Database Connectivity
* PreparedStatement for SQL execution
* MVC-inspired architecture
* DAO (Data Access Object) pattern
* Object-Oriented Programming (Encapsulation)

---

# Future Improvements

* Update student records
* Search students by ID or name
* Graphical user interface (Java Swing / JavaFX)
* Input validation and exception handling
* Authentication system

---

# Author

Developed by **Om Behuria**

If you found this project useful, feel free to ⭐ the repository.
