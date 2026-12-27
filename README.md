# Student Attendance Tracker

A Java Servlet, JSP and MySQL web application for managing students, marking daily attendance and viewing attendance reports. Students below 75% attendance are flagged.

The application is in the `StudentAttendanceTracker/` directory.

## Requirements

- Java 11 or later
- Maven 3.6 or later
- MySQL 8
- Apache Tomcat 9 (optional; the Maven Jetty plugin can also run the application)

## Run

Create the database and tables by running `StudentAttendanceTracker/sql/schema.sql` in MySQL.

Set `DB_PASS` to your MySQL password in the environment. Optionally set `DB_URL` and `DB_USER`; these default to the local `attendance_db` database and the `root` user.

```sh
cd StudentAttendanceTracker
mvn clean verify
mvn jetty:run
```

Open http://localhost:9090. To use another port, run `mvn -Djetty.http.port=19090 jetty:run`.

Alternatively, deploy `target/StudentAttendanceTracker.war` to Tomcat 9 and open http://localhost:8080/StudentAttendanceTracker/.

Tests connect to the configured MySQL database and create and delete their own test students.

Author: Shivaleela Sajjan
