# Attendance Management System

A Java Swing desktop application for registering students and marking/tracking attendance with undo support.

## Features

- **Student Registration**: Add students with roll number and name (prevents duplicate roll numbers).
- **Mark Attendance**: Toggle between **PRESENT** and **ABSENT**, then click a student row to record attendance.
- **Undo Support**: Undo the most recent attendance action using a stack-based history.
- **Attendance Summary**: Automatically tracks present count, absent count, and attendance percentage.

## Demo

[Watch Demo Video (`Demovid.mp4`)](./Demovid.mp4)

## How to Run

```bash
javac AttendanceManagementSystem.java
java AttendanceManagementSystem
```
