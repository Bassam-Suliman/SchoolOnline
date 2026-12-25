package com.bootcamp.onlineschool;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import com.bootcamp.onlineschool.model.Student;

public class StudentRegistryParameterizedTest {
    
    @Nested
    @DisplayName("Email Validation Tests")
    class EmailValidationTests {

        @ParameterizedTest
        @ValueSource(strings = {"a@a.a", "b@a.a", "bob.johnson@example.com"})
        void testEmailValidation(String email) {
            Student student = new Student("1", "Test Student", email);
            assertTrue(student.isValidEmail(), "Expected valid email format for: " + email);
        }

        @ParameterizedTest
        @ValueSource(strings = {"invalid-email", "another@invalid", "testinvalid."})
        void testInvalidEmails(String email) {
            Student student = new Student("1", "Test Student", email);
            assertTrue(!student.isValidEmail(), "Expected invalid email format for: " + email);
        }
    }

    @ParameterizedTest
    @DisplayName("GPA Boundary Tests")
    @CsvSource({
        "0.0, true",
        "4.0, true",
        "-1.0, false",
        "4.1, false"
    })
    void testGPABoundary(double gpa, boolean expected) {
        Student student = new Student("1", "Test Student", "test@example.com");
        if(expected) {
            student.setGpa(gpa);
            assertTrue(expected == (student.getGpa() >= 0 && student.getGpa() <= 4.0), "GPA boundary test failed for GPA: " + gpa);
        } else {
            assertThrows(IllegalArgumentException.class, () -> student.setGpa(gpa));
        }
    }

    @Nested
    @DisplayName("Student Bulk Tests")
    class StudentBulkTests {

        static StudentRegistry registry = new StudentRegistry();
        
        @MethodSource("provideStudentNames")
        @ParameterizedTest
        @DisplayName("Test adding all students and verify registry state")
        void testAddingStudents(String name) {
            Student student = new Student(Integer.toString(registry.getStudentCount() + 1), name, "test@example.com");
            registry.addStudent(student);
            assertEquals(registry.findStudentsByName(name).size(), 1);
        }

        static String[] provideStudentNames() {
            return new String[] {"Alice", "Bob", "Charlie", "David", "Eve"};
        }
    }
}
