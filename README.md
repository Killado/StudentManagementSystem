       # 🎓 Student Management System

A JavaFX desktop application that performs full **CRUD operations** on a PostgreSQL database. Built as an academic activity to demonstrate the integration of a graphical user interface with a relational database using JDBC.

---

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 26 | Core programming language |
| JavaFX 26 | GUI framework |
| FXML + SceneBuilder | UI design |
| JDBC | Database connectivity |
| PostgreSQL | Relational database |
| Maven | Dependency management |

---

## 📋 Features

- ➕ **Add** new student records
- 📋 **View** all students in a TableView
- ✏️ **Update** selected student records
- 🗑️ **Delete** selected student records
- 🔄 **Clear** input fields
- 🖱️ Click a row to auto-fill the input fields

---

## 🗄️ Database Setup

Open pgAdmin or any PostgreSQL client and run the following:

```sql
CREATE DATABASE studentdb;

\c studentdb

CREATE TABLE students (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100),
    course VARCHAR(50),
    year_level VARCHAR(20)
);
```

---

## ⚙️ Project Setup

### Prerequisites
- Java 21+
- Maven
- PostgreSQL
- IntelliJ IDEA (recommended)

### Steps

1. **Clone the repository**
```bash
git clone https://github.com/Killado/StudentManagementSystem.git
cd StudentManagementSystem
```

2. **Configure the database connection**

Open `src/main/java/com/example/DBConnection.java` and update your credentials:

```java
return DriverManager.getConnection(
    "jdbc:postgresql://localhost:5432/studentdb",
    "postgres",
    "your_password"  // ← change this
);
```

3. **Run the application**

Open the project in IntelliJ IDEA and run `HelloApplication.java`.

---

## 📁 Project Structure

```
StudentManagementSystem/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/
│       │       ├── HelloApplication.java   # Main entry point
│       │       ├── Controller.java         # CRUD logic
│       │       ├── Student.java            # Model class
│       │       ├── DBConnection.java       # Database connection
│       │       └── YearLevel.java          # Enum for year levels
│       └── resources/
│           └── com/example/
│               └── hello-view.fxml         # GUI layout
├── pom.xml
└── README.md
```

---

## 📸 Screenshot

> A working JavaFX window with input fields, CRUD buttons, and a TableView displaying student records connected to a live PostgreSQL database.

---

## 👤 Author

**Killado** — [@Killado](https://github.com/Killado)

---

## 📚 Activity

This project was developed as part of a Java programming course activity on:
> *JavaFX + JDBC + PostgreSQL CRUD Application — Student Record Management System*
