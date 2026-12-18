package com.bootcamp.onlineschool.model;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * JUnit tests for Student class
 * Demonstrates:
 * - Test setup with @BeforeEach
 * - Assertions (assertEquals, assertTrue, assertThrows, etc.)
 * - Test naming conventions
 * - Test organization
 */
@DisplayName("Student Class Tests")
public class StudentTest {
    
    private Student student;
    
    @BeforeEach
    public void setUp() {
        student = new Student("STU001", "John Doe", "john@school.edu", 20);
    }
    
    @Test
    @DisplayName("Should create student with valid data")
    public void testStudentCreation() {
        assertNotNull(student);
        assertEquals("STU001", student.getStudentId());
        assertEquals("John Doe", student.getName());
        assertEquals("john@school.edu", student.getEmail());
        assertEquals(0.0, student.getGpa());
    }
    
    @Test
    @DisplayName("Should validate email format")
    public void testEmailValidation() {
        assertTrue(student.isValidEmail());
        
        Student invalidStudent = new Student("STU002", "Jane Doe", "invalid-email", 20);
        assertFalse(invalidStudent.isValidEmail());

        invalidStudent.setEmail("jane@schowl.edu");
        assertFalse(invalidStudent.isValidEmail());
    }
    
    @Test
    @DisplayName("Should set and get GPA correctly")
    public void testGpaSetterGetter() {
        student.setGpa(3.5);
        assertEquals(3.5, student.getGpa());
        
        student.setGpa(4.0);
        assertEquals(4.0, student.getGpa());
        
        student.setGpa(0.0);
        assertEquals(0.0, student.getGpa());
    }
    
    @Test
    @DisplayName("Should throw exception for invalid GPA")
    public void testInvalidGpa() {
        assertThrows(IllegalArgumentException.class, () -> student.setGpa(4.5));
        assertThrows(IllegalArgumentException.class, () -> student.setGpa(-1.0));
    }
    
    @Test
    @DisplayName("Should update student information")
    public void testUpdateStudentInfo() {
        student.setName("Jane Doe");
        student.setEmail("jane@school.edu");
        
        assertEquals("Jane Doe", student.getName());
        assertEquals("jane@school.edu", student.getEmail());
    }
    
    @Test
    @DisplayName("Should generate correct toString representation")
    public void testToString() {
        student.setGpa(3.8);
        String result = student.toString();
        
        assertTrue(result.contains("STU001"));
        assertTrue(result.contains("John Doe"));
        assertTrue(result.contains("john@school.edu"));
        assertTrue(result.contains("3.80"));
    }
    
    @Test
    @DisplayName("Should compare students by ID")
    public void testEqualsAndHashCode() {
        Student student2 = new Student("STU001", "Different Name", "different@school.edu", 20);
        Student student3 = new Student("STU002", "John Doe", "john@school.edu", 19);
        
        assertEquals(student, student2);
        assertNotEquals(student, student3);
        assertEquals(student.hashCode(), student2.hashCode());
    }

    @Test
    @DisplayName("Should validate age correctly")
    public void testAgeValidation() {
        assertEquals(20, student.getAge());

        // Valid age
        student.setAge(25);
        assertEquals(25, student.getAge());

        // Invalid ages
        assertThrows(IllegalArgumentException.class, () -> student.setAge(15));
        assertThrows(IllegalArgumentException.class, () -> student.setAge(101));
    }

    @Test
    @DisplayName("Should enroll student in courses and retrieve them")
    public void testEnrollInCourses() {
        Course course1 = new Course("CSE101", "Introduction to Computer Science", 3);
        Course course2 = new Course("CSE102", "Data Structures", 3);

        student.enrollInCourse(course1);
        student.enrollInCourse(course2);

        assertTrue(student.getEnrolledCourses().contains(course1));
        assertTrue(student.getEnrolledCourses().contains(course2));
    }

    @Test
    @DisplayName("Should drop courses correctly")
    public void testDropCourses() {
        Course course1 = new Course("CSE101", "Introduction to Computer Science", 3);
        Course course2 = new Course("CSE102", "Data Structures", 3);

        student.enrollInCourse(course1);
        student.enrollInCourse(course2);

        student.dropCourse(course1);

        assertFalse(student.getEnrolledCourses().contains(course1));
        assertTrue(student.getEnrolledCourses().contains(course2));
    }

    @Test
    @DisplayName("Should calculate total credits correctly")
    public void testTotalCredits() {
        Course course1 = new Course("CSE101", "Introduction to Computer Science", 3);
        Course course2 = new Course("CSE102", "Data Structures", 4);

        student.enrollInCourse(course1);
        student.enrollInCourse(course2);

        assertEquals(7, student.getTotalCredits());
    }

    @Test
    @DisplayName("Should not enroll in the same course twice")
    public void testEnrollInSameCourseTwice() {
        Course course1 = new Course("CSE101", "Introduction to Computer Science", 3);

        student.enrollInCourse(course1);
        assertEquals(1, student.getEnrolledCourses().size());

        // Attempt to enroll in the same course again
        student.enrollInCourse(course1);
        assertEquals(1, student.getEnrolledCourses().size());
    }

    @Test
    @DisplayName("Should handle dropping a course not enrolled in gracefully")
    public void testDropCourseNotEnrolled() {
        Course course1 = new Course("CSE101", "Introduction to Computer Science", 3);
        Course course2 = new Course("CSE102", "Data Structures", 4);

        student.enrollInCourse(course1);
        // Dropping a course not enrolled in should not throw an exception
        student.dropCourse(course2);

        assertTrue(student.getEnrolledCourses().contains(course1));
        assertFalse(student.getEnrolledCourses().contains(course2));
    }

    @Test
    @DisplayName("Should calculate GPA correctly based on enrolled courses and grades")
    public void testCalculateGpa() {
        Course course1 = new Course("CSE101", "Introduction to Computer Science", 3);
        Course course2 = new Course("CSE102", "Data Structures", 4);

        student.enrollInCourse(course1);
        student.enrollInCourse(course2);

        Map<Course, String> grades = new HashMap<>();
        grades.put(course1, "A");
        grades.put(course2, "B");

        double calculatedGpa = student.calculateGpa(grades);
        assertEquals(3.43, calculatedGpa, 0.01); // GPA should be approximately 3.43

        grades. put(course2, "A"); // Change grade for course2 to A
        calculatedGpa = student.calculateGpa(grades);
        assertEquals(4.0, calculatedGpa, 0.01); // GPA should now be 4.0

        grades.put(course1, "X"); // Change grade for course1 to X
        calculatedGpa = student.calculateGpa(grades);
        assertNotEquals(4.0, calculatedGpa, 0.01); // GPA

        grades.clear(); // No grades provided
        calculatedGpa = student.calculateGpa(grades);
        assertEquals(0.0, calculatedGpa, 0.01); // GPA should be 0.0 when no grades are provided
    }

    @Test
    @DisplayName("Should return correct role for student")
    public void testGetRole() {
        assertEquals("Student", student.getRole());
    }
}
