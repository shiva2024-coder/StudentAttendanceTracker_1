package com.attendance.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DBConnection – central place for JDBC connection setup.
 *
 * Set DB_URL, DB_USER and DB_PASS environment variables to match your MySQL setup.
 */
public class DBConnection {

    private static final String DB_URL  = optional("DB_URL", "jdbc:mysql://localhost:3306/attendance_db?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC");
    private static final String DB_USER = optional("DB_USER", "root");
    private static final String DB_PASS = System.getenv("DB_PASS");   // set DB_PASS before starting the server

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new ExceptionInInitializerError("MySQL Driver not found: " + e.getMessage());
        }
    }

    private static String optional(String name, String fallback) {
        String value = System.getenv(name);
        return value == null || value.isEmpty() ? fallback : value;
    }

    /** Returns a new JDBC connection. Caller is responsible for closing it. */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
    }
}
