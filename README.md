# Student Record Management System

A CLI-based CRUD (Create, Read, Update, Delete) system for managing student records built in Java.

## Features

- **Add Student**: Add new student records with ID, name, and marks
- **View All Students**: Display all student records in a formatted list
- **Update Student**: Modify existing student information (name and marks)
- **Delete Student**: Remove student records with confirmation
- **Input Validation**: Robust input validation for all user inputs
- **Duplicate ID Prevention**: Prevents adding students with duplicate IDs

## Project Structure

```
JavaT2/
├── Student.java                    # Student class with fields and methods
├── StudentManagementSystem.java    # Main program with CRUD operations
└── README.md                      # This file
```

## How to Compile and Run

### Prerequisites
- Java JDK 8 or higher
- Any text editor or IDE (VS Code, IntelliJ IDEA, etc.)

### Compilation
Open your terminal/command prompt in the project directory and run:

```bash
javac *.java
```

### Running the Program
After successful compilation, run:

```bash
java StudentManagementSystem
```

## Usage

1. **Add Student (Option 1)**
   - Enter unique Student ID
   - Enter Student Name
   - Enter Student Marks

2. **View All Students (Option 2)**
   - Displays all student records with formatted output

3. **Update Student (Option 3)**
   - Enter existing Student ID
   - Update name and/or marks (press Enter to keep current values)

4. **Delete Student (Option 4)**
   - Enter Student ID to delete
   - Confirm deletion with 'y' or 'n'

5. **Exit (Option 5)**
   - Safely exit the program

## Sample Output

```
=== Student Record Management System ===

==================================================
            MENU OPTIONS
==================================================
1. Add Student
2. View All Students
3. Update Student
4. Delete Student
5. Exit
==================================================
Enter your choice (1-5): 1

--- Add New Student ---
Enter Student ID: 101
Enter Student Name: John Doe
Enter Student Marks: 85.5
Student added successfully!
```

## Technical Details

- Uses `ArrayList<Student>` for data storage
- Implements proper input validation
- Includes error handling for invalid inputs
- Uses Scanner class for user input
- Follows object-oriented programming principles

## Class Structure

### Student Class
- Private fields: `id`, `name`, `marks`
- Constructors: default and parameterized
- Getters and setters for all fields
- `toString()` method for formatted output

### StudentManagementSystem Class
- Main method with menu-driven interface
- Static methods for each CRUD operation
- Input validation methods
- Helper methods for finding students by ID 