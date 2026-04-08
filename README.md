# Employee Management System (Console - Java)

A simple Java console application to manage employees using clean OOP design and CRUD operations.

## Project Overview

This system allows the user to manage employee records from a menu-driven console interface.  
Each employee has:

- `id`
- `name`
- `salary`

The application stores data in memory using an `ArrayList`.

## Features (CRUD)

- Add employee
- View all employees
- Update employee
- Delete employee

## OOP Design

The project is organized into clear classes:

- `Employee`: model class that represents employee data.
- `EmployeeManager`: business logic class that handles CRUD operations using `ArrayList<Employee>`.
- `EmployeeConsoleApp`: presentation/controller class that handles user interaction, menu, and input validation.
- `Main`: entry point that starts the console app.

## Input Validation

The system includes basic validation to avoid runtime issues:

- Prevents duplicate employee IDs.
- Ensures ID input is an integer.
- Ensures salary input is numeric and non-negative.
- Prevents empty names.
- Handles invalid menu choices safely.

## Project Structure

```text
src/
 ├── Main.java
 ├── Employee.java
 ├── EmployeeManager.java
 └── EmployeeConsoleApp.java
```

## How to Run

### Option 1: IntelliJ IDEA

1. Open the project.
2. Run `Main.java`.
3. Use the menu in the console.

### Option 2: Terminal (PowerShell/CMD)

```bash
javac src/*.java
java -cp src Main
```

## Menu Example

```text
===== Employee Management System =====
1. Add Employee
2. View All Employees
3. Update Employee
4. Delete Employee
5. Exit
```

## Notes

- Data is stored in memory only (no database), so records are lost when the program stops.
- This project is designed as a clean starter for learning OOP and CRUD in Java.

## Author

- Boody Korany
