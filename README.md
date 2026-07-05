# Student Result Analyzer

This is a Core Java project that I created to practice Java programming concepts like Object-Oriented Programming, File Handling, Collections, and Exception Handling.

The program reads student result data from a CSV file and allows the user to perform different operations through a menu-driven interface.

---

## Features

- Read student data from a CSV file
- Display all student records
- Search a student by name
- Search a student by registration number
- Display the class topper
- Display the student with the lowest SGPA
- Calculate the average SGPA and CGPA of the class

---

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- ArrayList
- File Handling
- Exception Handling

---

## Project Structure

```
Student-Result-Analyzer
│
├── src
│   ├── Main.java
│   ├── Student.java
│   ├── CSVReader.java
│   └── StudentService.java
│
├── student_results_subject_names.csv
├── README.md
└── .gitignore
```

---

## How It Works

1. The program reads student records from the CSV file.
2. Each record is stored as a `Student` object.
3. All student objects are stored in an `ArrayList`.
4. The user selects an option from the menu.
5. The program performs the requested operation and displays the result.

---

## Sample Menu

```
====== WELCOME TO STUDENT RESULT ANALYZER ======

1. Display Student List
2. Search Student by Name
3. Search Student by Registration Number
4. Display Topper
5. Display Lowest SGPA
6. Average SGPA and CGPA
7. Exit
```

---

## What I Learned

While building this project, I learned how to:

- Read data from a CSV file using `BufferedReader`
- Store objects in an `ArrayList`
- Apply Object-Oriented Programming concepts
- Organize code using multiple classes
- Handle exceptions while reading files
- Work with loops, methods, and conditional statements
- Perform searching and basic data analysis in Java

---

## Future Improvements

Some features that can be added in the future are:

- Sort students by SGPA
- Grade statistics for each subject
- Export reports to a text file
- Store data in a MySQL database
- Build a GUI version using Java Swing or JavaFX

---

## Author

**Sujal Jaiswal**

GitHub: https://github.com/sujalj628-design
