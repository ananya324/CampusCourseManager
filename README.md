# 🎓 CourseRegistrationCCRM

## Overview

**Campus Course & Records Manager (CCRM)** is a **Java console application** that helps manage academic operations on campus.
Think of it as your mini university portal—managing students, instructors, courses, enrollments, and grades, all through a clean **OOP-driven design**.

This project showcases:

* Object-Oriented Programming (Abstraction, Inheritance, Polymorphism)
* Design Patterns (Singleton, Builder)
* Custom Exceptions
* Java Streams & Lambdas
* Console-based Menu-driven Interface

---

## 🚀 Features

* **Student Management:** Add, list, and manage students
* **Instructor Management:** Add and list instructors
* **Course Management:** Create courses and assign instructors
* **Enrollment:** Enroll or unenroll students in courses
* **Grades:** Assign grades and calculate GPA
* **Reports:** Generate transcripts and course summaries
* **Future-ready:** Backup & persistence using CSV/JSON (planned)

---

## 📂 Project Structure

```
CourseRegistrationCCRM/
├── src/
│   └── edu/ccrm/
│       ├── cli/          # Console menu (Main / RegistrationSystem)
│       ├── domain/       # Core classes: Student, Instructor, Course, etc.
│       ├── exceptions/   # Custom exceptions
│       └── service/      # Business logic (CRUD & enrollment management)
├── Course.java
├── Student.java
├── RegistrationSystem.java
├── CourseRegistrationCCRM.iml
└── README.md
```

---

## ⚡ Installation & Setup

1. **Clone this repo:**

git clone https://github.com/<your-username>/CourseRegistrationCCRM.git


2. **Open in IntelliJ IDEA:**
   `File → Open → select the project folder`

3. **Build the project:**
   `Build → Build Project` (or Ctrl+F9)

4. **Run the application:**
   Run `edu.ccrm.cli.Main` to launch the console menu

---

## 🎮 How to Use

The console menu guides you through:

1. **Add students or instructors**
2. **Create courses** and assign instructors
3. **Enroll students in courses**
4. **Assign grades** after course completion
5. **Generate reports** like transcripts or course summaries

**Tips:**

* Enter correct IDs for students and courses
* Use `9` or `0` to go back or exit menus

---

## 🧩 Classes & Responsibilities

### Domain (`edu.ccrm.domain`)

* `Student` – Student info + enrolled courses
* `Instructor` – Instructor info
* `Course` – Course details, credits, assigned instructor
* `Enrollment` – Links Student & Course + stores grade
* `Grade` – Enum with grade points
* `Semester` – Enum with semester values
* `Person` – Abstract base class

### Service (`edu.ccrm.service`)

* `StudentService` – CRUD for students
* `CourseService` – CRUD for courses
* `EnrollmentService` – Handles enrollments, grades, and credit rules

### CLI (`edu.ccrm.cli`)

* `Main` / `RegistrationSystem` – Menu and user interaction

### Exceptions (`edu.ccrm.exceptions`)

* `DuplicateEnrollmentException`
* `MaxCreditLimitExceededException`

---

## 🛠️ Design Patterns

* **Singleton:** Central registry (planned)
* **Builder:** Build courses and transcripts
* **Custom Exceptions:** Handle business rules
* **Streams & Lambdas:** Filter, list, compute GPA

---

## 🌟 Future Enhancements

* Persistent CSV/JSON storage
* Backup & Restore functionality
* User authentication (Student / Instructor / Admin roles)
* GUI with JavaFX or Swing
* Analytics reports and GPA summaries

---

## 🤝 Contributing

1. Fork this repo
2. Create a branch: `git checkout -b feature/YourFeature`
3. Commit changes: `git commit -m "Add feature"`
4. Push: `git push origin feature/YourFeature`
5. Open a Pull Request

