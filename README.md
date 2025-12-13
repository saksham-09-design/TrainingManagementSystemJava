# 🎓 Training Management System 🎓

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Python](https://img.shields.io/badge/Python-3776AB?style=for-the-badge&logo=python&logoColor=white)

A simple, command-line based Training Management System built with Java. This application allows for the management of courses, trainers, students, and enrollments in a training program.

---

## ✨ Features

*   **👨‍🏫 Course Management:** Add, view, search, and delete courses. Courses can be either online or in-person.
*   **👩‍🏫 Trainer Management:** Add, display, search, and delete trainers.
*   **👨‍🎓 Student Management:** Add, display, search, and delete students.
*   **📝 Enrollment Management:** Enroll students in courses, view enrollments, and manage grades.
*   **🤖 Automated Testing:** Includes a Python script to automate testing of the application's features.
*   **💥 Exception Handling:** Custom exceptions for a robust user experience.

---

## 🚀 Getting Started

### Prerequisites

*   Java Development Kit (JDK) 8 or higher.
*   Python 3.x
*   `pyautogui` Python library (`pip install pyautogui`)

### Running the Application

1.  **Compile the Java code:**
    Open your terminal in the `src/main/java` directory and run the following command to compile all the Java files:

    ```bash
    javac org/example/main/Main.java org/example/course/*.java org/example/entities/*.java org/example/Exception/*.java org/example/interfaces/*.java org/example/main/Enrollments.java
    ```

2.  **Run the application:**
    From the `src/main/java` directory, run the `Main` class:

    ```bash
    java org.example.main.Main
    ```

    You should now see the main menu of the Training Management System in your console.

### 🤖 Running the Automation Script

The `automate_input.py` script is provided to test the application's functionalities automatically.

1.  Make sure you have `pyautogui` installed:
    ```bash
    pip install pyautogui
    ```
2.  Run the Java application as described above.
3.  In a separate terminal, run the Python script from the `src/main/java/org/example` directory:
    ```bash
    python automate_input.py
    ```
4.  Quickly switch your focus to the terminal where the Java application is running. The script will start typing and entering commands after a 5-second delay.

---

## 📂 Project Structure

```
.
├── course/
│   ├── Course.java
│   ├── InPersonCourse.java
│   ├── Modules.java
│   ├── OnlineCourse.java
│   └── Sessions.java
├── entities/
│   ├── Person.java
│   ├── Student.java
│   └── Trainer.java
├── Exception/
│   ├── EnrollmentAlreadyExistsException.java
│   ├── InvalidCourseCode.java
│   ├── InvalidGradeException.java
│   ├── StudentExceedException.java
│   └── StudentNotFound.java
├── interfaces/
│   ├── Identifiable.java
│   └── Nameable.java
├── main/
│   ├── Enrollments.java
│   └── Main.java
└── automate_input.py
```

---

## 🛠️ Technologies Used

*   **Java:** Core application logic.
*   **Python:** For the automation script.
*   **PyAutoGUI:** For simulating keyboard input in the automation script.
---
