package com.bootcamp.onlineschool.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@DisplayName("Teacher Class Tests")
public class TeacherTest {
    
    @Nested
    @DisplayName("Constructor Tests")
    class ConstructorTests {
        @Test
        @DisplayName("Should create Teacher object with valid parameters")
        void testConstructorWithValidParameters() {
            Teacher teacher = new Teacher("1", "John Doe", "john.doe@example.com", "Mathematics", 5);
            assertEquals("1", teacher.getId());
            assertEquals("John Doe", teacher.getName());
            assertEquals("john.doe@example.com", teacher.getEmail());
            assertEquals("Mathematics", teacher.getDepartment());
            assertEquals(5, teacher.getYearsOfExperience());
        }

        @Test
        @DisplayName("Should throw IllegalArgumentException for invalid email")
        void testConstructorWithInvalidEmail() {
            assertThrows(IllegalArgumentException.class, () -> {
                new Teacher("1", "John Doe", "invalid-email", "Mathematics", 5);
            });
        }
        
        @Test
        @DisplayName("Should throw IllegalArgumentException for negative years of experience")
        void testConstructorWithNegativeYearsOfExperience() {
            assertThrows(IllegalArgumentException.class, () -> {
                new Teacher("1", "John Doe", "john.doe@example.com", "Mathematics", -5);
            });
        }
    }

    @Nested
    @DisplayName("Course Management Tests")
    class CourseManagementTests {
        private Teacher teacher;

        @BeforeEach
        void setUp() {
            teacher = new Teacher("1", "John Doe", "john.doe@example.com", "Mathematics", 5);
        }

        @Test
        @DisplayName("Should add course to teacher's course list")
        void testAddCourse() {
            Course course = new Course("C1", "Algebra", 3, "John Doe", 30);
            teacher.addCourse(course);
            assertEquals(1, teacher.getCourseCount());
            assertTrue(teacher.getCourses().contains(course));

            course = new Course("C2", "Geometry", 3, "John Moe", 30);
            teacher.addCourse(course);
            assertEquals(2, teacher.getCourseCount());
            assertTrue(teacher.getCourses().contains(course));
        }

        @Test
        @DisplayName("Should throw IllegalArgumentException when adding null course")
        void testAddNullCourse() {
            assertThrows(IllegalArgumentException.class, () -> {
                teacher.addCourse(null);
            });
        }

        @Test
        @DisplayName("Should throw IllegalArgumentException when adding duplicate course")
        void testAddDuplicateCourse() {
            Course course = new Course("C1", "Algebra", 3, "John Doe", 30);
            teacher.addCourse(course);
            assertThrows(IllegalArgumentException.class, () -> {
                teacher.addCourse(course);
            });
        }

        @Test
        @DisplayName("Should remove course from teacher's course list")
        void testRemoveCourse() {
            Course course = new Course("C1", "Algebra", 3, "John Doe", 30);
            teacher.addCourse(course);
            assertEquals(1, teacher.getCourseCount());

            teacher.removeCourse(course);
            assertEquals(0, teacher.getCourseCount());
            assertFalse(teacher.getCourses().contains(course));
        }

        @Test
        @DisplayName("Should throw IllegalArgumentException when removing null course")
        void testRemoveNullCourse() {
            assertThrows(IllegalArgumentException.class, () -> {
                teacher.removeCourse(null);
            });
        }

        @Test
        @DisplayName("Should throw IllegalArgumentException when removing non-existent course")
        void testRemoveNonExistentCourse() {
            Course course = new Course("C1", "Algebra", 3, "John Doe", 30);
            assertThrows(IllegalArgumentException.class, () -> {
                teacher.removeCourse(course);
            });
        }
    }

    @Nested
    @DisplayName("Experience Tests")
    class ExperienceTests {
        private Teacher teacher;

        @BeforeEach
        void setUp() {
            teacher = new Teacher("1", "John Doe", "john.doe@example.com", "Mathematics", 5);
        }

        @Test
        @DisplayName("Should return true for experienced teacher")
        void testIsExperienced() {
            assertTrue(teacher.isExperienced());
        }

        @Test
        @DisplayName("Should return false for inexperienced teacher")
        void testIsInexperienced() {
            teacher.setYearsOfExperience(3);
            assertFalse(teacher.isExperienced());
            teacher.setYearsOfExperience(0);
            assertFalse(teacher.isExperienced());
        }

        @Test
        @DisplayName("Should throw IllegalArgumentException for negative years of experience")
        void testSetNegativeYearsOfExperience() {
            assertThrows(IllegalArgumentException.class, () -> {
                teacher.setYearsOfExperience(-5);
            });
        }
    }
}
