# 🎓 University Course Enrollment System

A Java console application built for the **CCS6200 Object-Oriented Programming** module (MSc in Software Development, AthTech Athens). The system simulates a university enrollment platform where students can search and enroll in courses, and professors can manage their courses and generate performance reports.

---

## 📁 Project Structure

```
├── Main.java                       # Entry point — login loop and menus
├── UniversitySystem.java           # Central controller — manages all data
│
├── model/users
│   ├── User.java                   # Abstract base class for all users
│   ├── Student.java                # Student role — enrolls in courses
│   └── Professor.java              # Professor role — manages and reports
│
├── model/courses
│   ├── Course.java                 # Abstract base class for all courses
│   ├── LectureCourse.java          # Lecture-type course subclass
│   └── LabCourse.java              # Lab-type course subclass
│
├── model/
│   ├── Enrollment.java             # Links a Student to a Course
│   └── TimeSlot.java               # Weekly session time using LocalTime
│
├── interfaces/
│   ├── Gradable.java               # Enforces grade tracking on courses
│   └── Reportable.java             # Enforces report generation on professors
│
├── engine/
│   └── RecommendationEngine.java   # Suggests courses based on student history
│
└── exceptions/
    ├── CourseFullException.java
    ├── InvalidGradeException.java
    ├── InvalidLoginException.java
    └── EnrollmentNotFoundException.java
```

> **Note:** All files are in the default package (same folder) for simplicity. The structure above reflects logical grouping only.

---

## ▶️ How to Run

### Requirements
- Java 11 or higher (uses `LocalTime`, `LocalDate` from `java.time`)

### Compile
```bash
javac *.java
```

### Run
```bash
java Main
```

---

## 🔐 Sample Login Credentials

| Username   | Password  | Role      |
|------------|-----------|-----------|
| `dr.smith` | `pass123` | Professor |
| `dr.jones` | `pass456` | Professor |
| `alice`    | `pass789` | Student   |
| `bob`      | `passabc` | Student   |
| `charlie`  | `passdef` | Student   |

---

## ✅ Features

### Student
- Browse all available courses
- Search courses by department and credit range
- Enroll in a course (throws exception if full)
- View active enrollments
- Cancel an enrollment
- Leave feedback and a grade on a course
- Get personalised course recommendations

### Professor
- View assigned courses
- Add grades to courses
- Generate a full performance report (occupancy, average grade, feedback count, time slots)

---

## 🧱 OOP Concepts Demonstrated

| Concept | Where Applied |
|---|---|
| **Inheritance** | `Student`, `Professor` extend `User`; `LectureCourse`, `LabCourse` extend `Course` |
| **Abstract Classes** | `User`, `Course` |
| **Interfaces** | `Gradable` (Course), `Reportable` (Professor) |
| **Polymorphism** | `getRole()`, `getCourseType()`, `toString()` overridden in all subclasses |
| **Encapsulation** | All fields `private`, accessed via getters/setters |
| **Composition** | `Course` owns `TimeSlot[]`; `Student` owns `List<Enrollment>` |
| **Association** | `Enrollment` links `Student` ↔ `Course` |
| **Collections** | `ArrayList` used throughout for dynamic lists |
| **Arrays** | `TimeSlot[]` used inside `Course` as per requirements |
| **Exception Handling** | 4 custom exceptions covering login, grading, booking, and cancellation |
| **java.time API** | `LocalTime` in `TimeSlot`, `LocalDate.now()` in `Main` |

---

## 🔍 Exception Handling

| Exception | Triggered When |
|---|---|
| `InvalidLoginException` | Wrong username or password at login |
| `CourseFullException` | Student tries to enroll in a full course |
| `InvalidGradeException` | Grade submitted outside the 0–100 range |
| `EnrollmentNotFoundException` | Cancellation attempted on unknown/inactive enrollment |

---

## 💡 Recommendation Engine

The `RecommendationEngine` analyses a student's past enrollments to suggest new courses:

1. **History-based:** Matches on departments and credit values from previous enrollments.
2. **Fallback (no history):** Returns all available courses sorted by average grade descending.

Courses the student is already enrolled in and fully-booked courses are always excluded.

---

## 📌 Notes

- The system runs entirely in-memory — no database or file I/O is used.
- Sample data is pre-loaded automatically on startup via `UniversitySystem.loadSampleData()`.
- `TimeSlot.conflictsWith()` uses `LocalTime.isBefore()` / `isAfter()` for accurate overlap detection.

Creator: Georgios Foteinopoulos 2026.