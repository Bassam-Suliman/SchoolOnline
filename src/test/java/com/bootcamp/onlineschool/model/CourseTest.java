package com.bootcamp.onlineschool.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Course Class Tests")
public class CourseTest {
    
    private Course course;

    @BeforeEach
    public void setUp() {
        course = new Course("CSE101", "Introduction to Computer Science", 3);
    }

    @Test
    @DisplayName("Should create course with valid data")
    public void testCourseCreation() {
        assertNotNull(course);
        assertEquals("CSE101", course.getCourseId());
        assertEquals("Introduction to Computer Science", course.getCourseName());
        assertEquals(3, course.getCredits());
    }

    @Test
    @DisplayName("Should set and get course name correctly")
    public void testCourseNameSetterGetter() {
        course.setCourseName("Data Structures");
        assertEquals("Data Structures", course.getCourseName());
    }

    @Test
    @DisplayName("Should set and get credits correctly")
    public void testCreditsSetterGetter() {
        course.setCredits(4);
        assertEquals(4, course.getCredits());
    }

    @Test
    @DisplayName("Should compare courses by ID")
    public void testEqualsAndHashCode() {
        Course course2 = new Course("CSE101", "Different Course Name", 4);
        Course course3 = new Course("CSE102", "Introduction to Computer Science", 3);
        
        assertEquals(course, course2);
        assertNotEquals(course, course3);
    }

    @Test
    @DisplayName("Should return correct string representation")
    public void testToString() {
        String expected = "Course{courseId='CSE101', courseName='Introduction to Computer Science', credits=3}";
        assertEquals(expected, course.toString());
    }
}
