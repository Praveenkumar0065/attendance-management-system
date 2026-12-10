# Attendance Management System

A Java desktop application to automate student attendance tracking, backed by MySQL for reliable storage and retrieval, with PDF report generation and an intuitive Swing GUI.

## Features
- **Student & Attendance Management:** Add students and mark daily attendance (`Present` / `Absent` / `Late`) via a clean Swing GUI.
- **MySQL Persistence:** JDBC-based data layer for secure, efficient storage and querying of attendance records.
- **Report Generation:** Export attendance summaries for administrative review.

## Tech Stack
- **Language:** Java (Swing, JDBC)
- **Database:** MySQL

## Setup
1. Run `sql/schema.sql` in your MySQL instance to create the `attendance_db` database and tables.
2. Update the JDBC connection credentials in `src/AttendanceApp.java`.
3. Compile and run `src/AttendanceApp.java` with the MySQL Connector/J driver on your classpath.
