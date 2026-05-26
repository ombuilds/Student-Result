# StudentResult — Student Result Management System

A console-based student result management system built with Core Java, JDBC, and MySQL.

## Features
- Register students and assign them a unique ID
- Enter subject-wise marks for any student
- View a full result card with total, percentage, grade, and pass/fail status
- Subject-wise average marks (SQL AVG + GROUP BY)
- Top scorer per subject (SQL MAX + GROUP BY + JOIN)
- Students who failed in one or more subjects (SQL HAVING)
- Grade calculated automatically in Java (A+, A, B, C, D, F)

## Tech Stack
- Java (Core Java, OOP, Exception Handling, Collections)
- JDBC
- MySQL

## Project Structure
```
src/studentresult/
├── Main.java                              ← Entry point / console menu
├── model/
│   ├── Student.java                       ← Student data class
│   ├── Subject.java                       ← Subject data class
│   └── Result.java                        ← Result with grade logic
├── dao/
│   ├── DBConnection.java                  ← JDBC connection
│   ├── StudentDAO.java                    ← SQL for students and subjects
│   └── ResultDAO.java                     ← SQL for results, AVG, MAX, GROUP BY
├── service/
│   └── ResultService.java                 ← Business logic, ArrayList/HashMap usage
└── exception/
    ├── StudentNotFoundException.java
    └── InvalidMarksException.java
```

## Setup & Run

### 1. Set up the database
Open MySQL and run:
```sql
source schema.sql
```
This creates the database, tables, and 5 default subjects.

### 2. Update DB credentials
In `src/studentresult/dao/DBConnection.java`:
```java
private static final String PASSWORD = "your_password";
```

### 3. Add MySQL JDBC Driver
Place `mysql-connector-j-x.x.x.jar` inside the `lib/` folder.

Create `.vscode/settings.json` with:
```json
{
    "java.project.referencedLibraries": [
        "lib/**/*.jar"
    ]
}
```

### 4. Compile and run
Open `Main.java` in VS Code and click **Run**.

## Sample Output
```
--- Result Card — Rahul Sharma ---
Department : Information Technology
Subject              | Marks | Grade | Status
-----------------------------------------------------
Computer Science     |    88 |   A   | PASS
English              |    35 |   F   | FAIL
Mathematics          |    74 |   B   | PASS

Total Marks : 197 / 300
Percentage  : 65.67%
Overall     : FAIL — Failed in: [English]
```
