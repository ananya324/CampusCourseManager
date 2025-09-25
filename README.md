# 🎓 CourseRegistrationCCRM

## Overview

**Campus Course & Records Manager (CCRM)** is a **Java console application** for managing academic operations on campus.
It’s like a mini university portal, letting you manage **students, instructors, courses, enrollments, and grades**, all with a clean **OOP-driven design**.

This project demonstrates:

* Object-Oriented Programming (Abstraction, Inheritance, Polymorphism)
* Design Patterns (Singleton, Builder)
* Custom Exceptions
* Java Streams & Lambdas
* Console-based Menu-driven Interface

---

## 🚀 Features

* **Student Management:** Add, list, and manage student data
* **Instructor Management:** Add and list instructors
* **Course Management:** Create courses and assign instructors
* **Enrollment:** Enroll or unenroll students in courses
* **Grades:** Assign grades and calculate GPA
* **Reports:** Generate transcripts and course summaries
* **Future-ready:** Backup & persistence via CSV/JSON (planned)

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

1. **Clone this repository:**

```bash
git clone https://github.com/ananya324/CampusCourseManager.git
```

2. **Open in IntelliJ IDEA:**
   `File → Open → select the project folder`

3. **Build the project:**
   `Build → Build Project` (or Ctrl+F9)

4. **Run the application:**
   Launch `edu.ccrm.cli.Main` to start the console menu

---

## 🎮 How to Use

The console menu guides you through:

1. Adding **students** or **instructors**
2. Creating **courses** and assigning instructors
3. Enrolling students in courses
4. Assigning **grades** after course completion
5. Generating reports like **transcripts** or course summaries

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

* `StudentService` – CRUD operations for students
* `CourseService` – CRUD operations for courses
* `EnrollmentService` – Handles enrollments, grades, and credit rules

### CLI (`edu.ccrm.cli`)

* `Main` / `RegistrationSystem` – Menu and user interaction

### Exceptions (`edu.ccrm.exceptions`)

* `DuplicateEnrollmentException`
* `MaxCreditLimitExceededException`

---

## 🛠️ Design Patterns & Techniques

* **Singleton:** Central registry (planned extension)
* **Builder:** For constructing courses and transcripts
* **Custom Exceptions:** Handle business rule violations
* **Streams & Lambdas:** Filter, list, and compute GPA

---

## 🌟 Future Enhancements

* Persistent CSV/JSON storage
* Backup & restore functionality
* User authentication (Student / Instructor / Admin roles)
* GUI with JavaFX or Swing
* Analytics reports and GPA summaries

