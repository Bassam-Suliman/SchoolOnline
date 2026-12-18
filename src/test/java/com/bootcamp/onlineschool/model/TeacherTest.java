package com.bootcamp.onlineschool.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Teacher Class Tests")
public class TeacherTest {
    
    private Teacher teacher;
    
    @BeforeEach
    public void setUp() {
        teacher = new Teacher("TCH001", "Alice Smith", "alice.smith@school.edu", "Mathematics");
    }

    @Test
    @DisplayName("Should create teacher with valid data")
    public void testTeacherCreation() {
        assertNotNull(teacher);
        assertEquals("TCH001", teacher.getId());
        assertEquals("Alice Smith", teacher.getName());
        assertEquals("alice.smith@school.edu", teacher.getEmail());
        assertEquals("Mathematics", teacher.getDepartment());
    }

    @Test
    @DisplayName("Should update teacher's department")
    public void testUpdateDepartment() {
        teacher.setDepartment("Physics");
        assertEquals("Physics", teacher.getDepartment());
    }

    @Test
    @DisplayName("Should assign new course to teacher")
    public void testAssignCourse() {
        Course course = new Course("MATH101", "Calculus", 3);
        teacher.assignCourse(course);
        assertEquals(1, teacher.getCoursesTaught().size());

        teacher.assignCourse(course);
        assertEquals(1, teacher.getCoursesTaught().size());

        course = new Course("MATH102", "Linear Algebra", 3);
        teacher.assignCourse(course);
    }

    @Test
    @DisplayName("Should remove course from teacher")
    public void testRemoveCourse() {
        Course course = new Course("MATH101", "Calculus", 3);
        teacher.assignCourse(course);
        assertEquals(1, teacher.getCoursesTaught().size());

        teacher.removeCourse(course);
        assertEquals(0, teacher.getCoursesTaught().size());
    }

    @Test
    @DisplayName("Should return list of courses taught by teacher")
    public void testGetCoursesTaught() {
        Course course1 = new Course("MATH101", "Calculus", 3);
        Course course2 = new Course("MATH102", "Linear Algebra", 3);
        teacher.assignCourse(course1);
        teacher.assignCourse(course2);
        assertEquals(2, teacher.getCoursesTaught().size());
    }

    @Test
    @DisplayName("Should return correct role for teacher")
    public void testGetRole() {
        assertEquals("Teacher", teacher.getRole());
    }
}
