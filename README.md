# 🎓 College Admission Management System


## 📌 Project Overview
The **College Admission Management System** is a **Java + MySQL** console application designed to automate student admissions.  
It allows student registration, course management, and merit-based admission processing. The system reduces manual errors and streamlines administrative workflows.

---

## 📝 Features
- Student registration with details: Name, Email, Marks, Course Applied.  
- Add and manage courses with defined cutoff marks.  
- Automatic merit calculation for admissions.  
- Generate admission results as a CSV file.  
- Console-based admin panel to view applications and statuses.

---

## 🛠️ Tools Used
- **Programming Language:** Java  
- **Database:** MySQL  
- **Connectivity:** JDBC (Java Database Connectivity)  
- **IDE:** Visual Studio Code / Eclipse / IntelliJ IDEA  
- **Libraries:** MySQL Connector/J  

---

## ⚡ Setup Instructions

### 1️⃣ Database Setup
1. Open MySQL Workbench or CLI.  
2. Create database and tables:
```sql
CREATE DATABASE college_admission;
USE college_admission;

CREATE TABLE Students (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100),
    marks FLOAT,
    course_applied VARCHAR(100)
);

CREATE TABLE Courses (
    course_id INT AUTO_INCREMENT PRIMARY KEY,
    course_name VARCHAR(100),
    cutoff FLOAT
);

CREATE TABLE Applications (
    app_id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT,
    status VARCHAR(50),
    FOREIGN KEY (student_id) REFERENCES Students(student_id)
);
