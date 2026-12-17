# 🎓 STUDENTHUB
### A Smart Student Registration & Database Management System

<div align="center">

![Typing SVG](https://readme-typing-svg.demolab.com?font=JetBrains+Mono&weight=700&size=25&duration=2500&pause=800&color=00D9FF&center=true&vCenter=true&width=850&lines=Register.+Connect.+Retrieve.;Powered+by+Java+Swing+%26+JDBC.;Every+Student.+One+Database.;Welcome+to+STUDENTHUB.)

<br/>

![Java](https://img.shields.io/badge/JAVA-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/GUI-JAVA_SWING-6366F1?style=for-the-badge)
![JDBC](https://img.shields.io/badge/DATABASE-JDBC-00B8D9?style=for-the-badge)
![MySQL](https://img.shields.io/badge/MYSQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Status](https://img.shields.io/badge/STATUS-LEARNING-22C55E?style=for-the-badge)

**A desktop-based student registration application built with Java Swing and MySQL database connectivity using JDBC.**

</div>

---

## ◈ 01 — THE VISION

What if student registration could be handled through one simple desktop application?

**STUDENTHUB** is a Java GUI and database connectivity project that allows users to register student information, retrieve all stored student records, and reset the registration form.

It combines graphical user interface design with database operations to demonstrate how Java applications communicate with relational databases.

> One interface. One database. Complete student records.

---

## ⚡ 02 — APPLICATION MODULES

<details>
<summary><b>01. STUDENT REGISTRATION INTERFACE</b></summary>

A graphical form built using Java Swing components.

- Student name and roll number
- Email and contact details
- Address using a text area
- Department selection using a combo box
- Gender selection using radio buttons
- Multiple selections using a list

</details>

<details>
<summary><b>02. DATABASE INSERT ENGINE</b></summary>

Stores student information in MySQL.

- JDBC connection
- PreparedStatement
- SQL INSERT operation
- Execution status feedback

</details>

<details>
<summary><b>03. COMPLETE RECORD RETRIEVAL</b></summary>

Retrieves the entire student table, not an individual search result.

- SQL SELECT operation
- ResultSet processing
- Retrieve all available records
- Display records in a JTable

</details>

<details>
<summary><b>04. FORM RESET ENGINE</b></summary>

Resets the registration interface.

- Clear text fields
- Clear address area
- Reset list and combo box
- Reset radio button selection

</details>

---

## 🖥️ 03 — GUI COMPONENT ARCHITECTURE

| Swing Component | Application |
|---|---|
| `JFrame` | Main application window |
| `JLabel` | Field descriptions |
| `JTextField` | Name, roll number, email |
| `JTextArea` | Student address |
| `JList` | Multiple skill selection |
| `JComboBox` | Department selection |
| `JRadioButton` | Gender selection |
| `ButtonGroup` | Exclusive radio selection |
| `JButton` | Insert, Select, Clear |
| `JTable` | Display all student records |

---

## 🧬 04 — SYSTEM CLASS DIAGRAM

The conceptual architecture connecting the GUI, database operations, student data, and MySQL.

```mermaid
classDiagram
    direction TB

    class StudentRegistrationForm {
        -JTextField rollNumber
        -JTextField studentName
        -JTextField email
        -JTextArea address
        -JList skills
        -JComboBox department
        -JRadioButton gender
        +insertStudent()
        +selectAllStudents()
        +clearForm()
    }

    class Student {
        -String rollNumber
        -String studentName
        -String email
        -String address
        -String department
        -String gender
        -String skills
        +getDetails()
    }

    class DBConnection {
        +getConnection() Connection
    }

    class StudentDAO {
        +insertStudent(Student) boolean
        +selectAllStudents() ResultSet
    }

    class MySQLDatabase {
        <<database>>
        +students table
    }

    StudentRegistrationForm --> Student : creates
    StudentRegistrationForm --> StudentDAO : invokes
    StudentDAO --> DBConnection : obtains connection
    StudentDAO --> MySQLDatabase : executes SQL
    StudentDAO --> Student : handles student data
```

---

## 🔌 05 — JDBC CONNECTION ARCHITECTURE

How does the application communicate with MySQL?

```mermaid
flowchart TD
    A([START APPLICATION]) --> B[Launch Java Swing GUI]
    B --> C[Load JDBC Driver]
    C --> D[Establish MySQL Connection]
    D --> E{Connection Successful?}
    E -->|Yes| F[Display Registration Form]
    E -->|No| G[Display Connection Error]
    F --> H{User Action}
    H -->|Insert| I[Execute INSERT Query]
    H -->|Select| J[Execute SELECT Query]
    H -->|Clear| K[Reset Form]
    I --> L[MySQL Database]
    J --> L
    L --> M[Process ResultSet]
    M --> N[Display All Student Records]
    K --> F
    N --> F
    G --> O([END])
```

---

## ➕ 06 — INSERT OPERATION FLOW

```mermaid
flowchart TD
    A([START]) --> B[/Enter Student Details/]
    B --> C[Click INSERT]
    C --> D[Validate Form Inputs]
    D --> E{Valid Data?}
    E -->|No| F[Display Validation Message]
    E -->|Yes| G[Establish JDBC Connection]
    G --> H[Prepare INSERT SQL]
    H --> I[Set PreparedStatement Parameters]
    I --> J[Execute Update]
    J --> K{Rows Inserted?}
    K -->|Yes| L[Display Success Message]
    K -->|No| M[Display Failure Message]
    L --> N([END])
    M --> N
    F --> B
```

### SQL command

```sql
INSERT INTO students
(roll_number, student_name, email, address, department, gender, skills)
VALUES (?, ?, ?, ?, ?, ?, ?);
```

---

## 📋 07 — SELECT ALL RECORDS FLOW

**Important:** The SELECT button retrieves every registered student from the database.

```mermaid
flowchart TD
    A([START]) --> B[Click SELECT]
    B --> C[Establish JDBC Connection]
    C --> D[Execute SELECT Query]
    D --> E[SELECT * FROM students]
    E --> F[Receive ResultSet]
    F --> G{Records Available?}
    G -->|No| H[Display No Records Message]
    G -->|Yes| I[Read Each Student Record]
    I --> J[Add Rows to JTable]
    J --> K{More Records?}
    K -->|Yes| I
    K -->|No| L[Display Complete Student Table]
    H --> M([END])
    L --> M
```

### SQL command

```sql
SELECT * FROM students;
```

No roll number condition. No individual search. The complete table is retrieved.

---

## 🗄️ 08 — DATABASE STRUCTURE

### Database: `student_db`

### Table: `students`

| Column | Data Type | Description |
|---|---|---|
| roll_number | VARCHAR(20) | Student identifier |
| student_name | VARCHAR(100) | Full name |
| email | VARCHAR(100) | Email address |
| address | TEXT | Residential address |
| department | VARCHAR(50) | Department |
| gender | VARCHAR(20) | Gender |
| skills | TEXT | Selected skills |

### Database creation

```sql
CREATE DATABASE student_db;

USE student_db;

CREATE TABLE students (
    roll_number VARCHAR(20) PRIMARY KEY,
    student_name VARCHAR(100),
    email VARCHAR(100),
    address TEXT,
    department VARCHAR(50),
    gender VARCHAR(20),
    skills TEXT
);
```

---

## 🔄 09 — THREE CORE OPERATIONS

| Operation | SQL / Action | Result |
|---|---|---|
| INSERT | `INSERT INTO` | Save a new student |
| SELECT | `SELECT * FROM` | Retrieve all students |
| CLEAR | Swing component reset | Reset the form |

---

## 📂 10 — PROJECT STRUCTURE

```text
STUDENTHUB/
│
├── src/
│   └── StudentRegistrationForm.java
│
├── database/
│   └── database.sql
│
├── lib/
│   └── mysql-connector-j.jar
│
└── README.md
```

---

## ▶️ 11 — HOW TO RUN

### Requirements

- Java JDK 8 or later
- MySQL Server
- MySQL Connector/J
- Java IDE or terminal

### Step 1 — Create the database

Run the SQL commands from `database.sql` in MySQL.

### Step 2 — Configure JDBC

Update the connection settings in your Java source file.

```java
String url = "jdbc:mysql://localhost:3306/student_db";
String username = "root";
String password = "your_password";
```

### Step 3 — Add MySQL Connector/J

Add the MySQL Connector/J JAR file to the project's classpath.

### Step 4 — Compile and execute

```bash
javac StudentRegistrationForm.java
java StudentRegistrationForm
```

---

## 🧠 12 — WHAT THIS PROJECT DEMONSTRATES

- Java Swing GUI development
- Event handling using ActionListener
- Text fields, text areas and selection components
- Radio button grouping
- JDBC connection establishment
- PreparedStatement and SQL INSERT
- ResultSet and SQL SELECT
- Retrieving all database records
- Form validation and reset operations

---

## 🌐 13 — THE DATA JOURNEY

```mermaid
flowchart LR
    A["Student"] --> B["Swing Interface"]
    B --> C["Java Event Handling"]
    C --> D["JDBC"]
    D --> E[("MySQL")]
    E --> D
    D --> F["ResultSet"]
    F --> G["Student Records Table"]
```

---

<div align="center">

## ✦ EVERY RECORD HAS A STORY. EVERY DATABASE HAS A STRUCTURE. ✦

![Typing SVG](https://readme-typing-svg.demolab.com?font=JetBrains+Mono&weight=600&size=20&duration=2800&pause=900&color=00D9FF&center=true&vCenter=true&width=750&lines=Design+the+Interface.;Connect+the+Database.;Retrieve+Every+Record.;Build+with+Java.)

### DEVELOPED BY HANSIKA B. M

[GitHub Profile](https://github.com/Hansikamanikandan)

*Learning Java. Building practical solutions.*

</div>
