package com.attendance;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Map;
import java.util.UUID;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.attendance.dao.AttendanceDAO;
import com.attendance.dao.StudentDAO;
import com.attendance.model.AttendanceReport;
import com.attendance.model.Student;

class AttendanceDatabaseTest {
    private final StudentDAO students = new StudentDAO();
    private final AttendanceDAO attendance = new AttendanceDAO();
    private String id;

    @BeforeEach
    void createStudent() {
        id = "T" + UUID.randomUUID().toString().substring(0, 12);
        assertTrue(students.addStudent(new Student(id, "Test Student", "Computer Science")));
    }

    @AfterEach
    void deleteStudent() {
        if (students.studentExists(id)) students.deleteStudent(id);
    }

    private AttendanceReport report() {
        return attendance.getAttendanceReport().stream()
                .filter(r -> id.equals(r.getStudentId())).findFirst().orElseThrow();
    }

    @Test
    void createsUpdatesAndDeletesStudents() {
        assertFalse(students.addStudent(new Student(id, "Duplicate", "Science")));
        assertTrue(students.updateStudent(new Student(id, "Updated Student", "Electronics")));
        assertEquals("Updated Student", students.getStudentById(id).getStudentName());
        assertEquals("Electronics", students.getStudentById(id).getDepartment());
        assertTrue(students.getAllStudents().stream().anyMatch(s -> id.equals(s.getStudentId())));
        assertTrue(students.deleteStudent(id));
        assertNull(students.getStudentById(id));
    }

    @Test
    void recordsAndUpdatesAttendanceAndCalculatesReport() {
        assertEquals(0, report().getPresentCount());
        assertEquals(0.0, report().getPercentage());
        assertTrue(attendance.markAttendance(Map.of(id, "Absent"), "2026-01-01"));
        assertTrue(attendance.isAttendanceMarked("2026-01-01"));
        assertTrue(report().isLowAttendance());
        assertTrue(attendance.markAttendance(Map.of(id, "Present"), "2026-01-01"));
        assertTrue(attendance.markAttendance(Map.of(id, "Absent"), "2026-01-02"));
        assertEquals(1, report().getPresentCount());
        assertEquals(1, report().getAbsentCount());
        assertEquals(50.0, report().getPercentage());
        assertTrue(students.deleteStudent(id));
        assertFalse(attendance.getAttendanceReport().stream().anyMatch(r -> id.equals(r.getStudentId())));
    }
}
