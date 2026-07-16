# 📚 BrainBridge

**BrainBridge** is a console-based Academic Resource Sharing and Doubt Discussion System developed using **Core Java, OOP, JDBC, and MySQL**. It provides a platform for students to share study materials, ask academic doubts, answer questions, and enables administrators to manage the entire system.

---

# 🚀 Features

## 👨‍🎓 Student Module

- User Registration
- User Login
- Upload Study Resources
- View All Resources
- Search Resources by Subject
- Delete Resources
- Ask Academic Doubts
- View Doubts
- Delete Doubts
- Answer Questions
- View Answers
- Delete Answers

---

## 👨‍💼 Admin Module

- Admin Login
- View All Users
- Delete Users
- View Resources
- Delete Resources
- View Questions
- Delete Questions
- View Answers
- Delete Answers

---

# 💻 Technologies Used

- Core Java
- Object-Oriented Programming (OOP)
- JDBC
- MySQL
- IntelliJ IDEA
- MySQL Connector/J

---

# 📂 Project Structure

```
BrainBridgeProject
│
├── src
│   └── brainbridge
│       ├── dao
│       ├── model
│       ├── service
│       ├── menu
│       ├── util
│       ├── exception
│       └── main
│
├── resources
│   ├── notes
│   ├── assignments
│   ├── previous_papers
│   ├── pdfs
│   ├── ppts
│   └── lab_manuals
│
├── sql
│   └── brainbridge.sql
│
└── README.md
```

---

# 🗄 Database Tables

- users
- resources
- questions
- answers

---

# 🏗 Architecture

```
Presentation Layer
        │
        ▼
 Menu (Student/Admin)
        │
        ▼
 Service Layer
        │
        ▼
 DAO Layer
        │
        ▼
 JDBC
        │
        ▼
 MySQL Database
```

---

# 🔐 User Roles

## Student

- Register
- Login
- Upload Study Materials
- Search Resources
- Ask Doubts
- Answer Questions

## Admin

- Login
- Manage Users
- Manage Resources
- Manage Questions
- Manage Answers

---

# 📸 Sample Console Output

## Main Menu

```
========== BrainBridge ==========
1. Register
2. Login
3. Exit
```

## Student Menu

```
========== STUDENT MENU ==========
1. Upload Resource
2. View Resources
3. Search Resources
4. Delete Resource
5. Ask Doubt
6. View Doubts
7. Delete Doubt
8. Answer Doubt
9. View Answers
10. Delete Answer
11. Logout
```

## Admin Menu

```
========== ADMIN MENU ==========
1. View Users
2. View Resources
3. View Questions
4. View Answers
5. Delete User
6. Delete Resource
7. Delete Question
8. Delete Answer
9. Logout
```

---

# ▶️ How to Run

1. Clone the repository.

```
git clone https://github.com/Hemalatha267/BrainBridgeJavaProject.git
```

2. Open the project in IntelliJ IDEA.

3. Import the MySQL database.

```
brainbridge.sql
```

4. Add the MySQL Connector JAR to the project.

5. Update the database credentials in:

```
DBConnection.java
```

6. Run

```
Main.java
```

---

# 📊 Modules

### User Module

- Registration
- Login

### Resource Module

- Upload
- View
- Search
- Delete

### Discussion Module

- Ask Doubts
- View Doubts
- Delete Doubts

### Answer Module

- Answer Questions
- View Answers
- Delete Answers

### Admin Module

- User Management
- Resource Management
- Question Management
- Answer Management

---

# 🎯 Future Enhancements

- Java Swing GUI
- Spring Boot REST API
- React Frontend
- File Upload Support
- Download Counter
- Like Resources
- Accept Best Answer
- Email Notifications
- Search by Multiple Filters

---

# 👩‍💻 Developed By

**Bandari Hemalatha**

B.Tech Computer Science and Engineering

---

# ⭐ Project Highlights

- Layered Architecture
- DAO Design Pattern
- Object-Oriented Programming
- JDBC CRUD Operations
- Role-Based Authentication
- Exception Handling
- MySQL Database Integration

---

# 📄 License

This project is developed for educational and learning purposes.