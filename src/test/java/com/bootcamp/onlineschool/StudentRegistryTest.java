package com.bootcamp.onlineschool;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.bootcamp.onlineschool.model.Student;

/**
 * JUnit tests for StudentRegistry class
 * Demonstrates:
 * - Testing collections
 * - Testing search and filter operations
 * - Testing sorting
 * - Testing edge cases
 */
@DisplayName("StudentRegistry Class Tests")
public class StudentRegistryTest {
    
    private StudentRegistry registry;
    private Student student1;
    private Student student2;
    private Student student3;
    private Student student4;
    private Student student5;
    private Student student6;
    private Student student7;
    
    @BeforeEach
    public void setUp() {
        registry = new StudentRegistry();
        student1 = new Student("STU001", "Alice Johnson", "alice@school.edu", 3.8, 20);
        student2 = new Student("STU002", "Bob Smith", "bob@school.edu", 3.5, 22);
        student3 = new Student("STU003", "Charlie Brown", "charlie@school.edu", 3.9, 25);
        student4 = new Student("STU004", "David Lee", "david.lee@school.edu", 1.5, 22);
        student5 = new Student("STU005", "Eva Green", "eva.green@school.edu", 0.5, 19);
        student6 = new Student("STU006", "Frank White", "frank.white@school.edu", 2.5, 17);
        student7 = new Student("STU007", "Grace Black", "grace.black@school.edu", 2.69, 18);
    }
    
    @Test
    @DisplayName("Should add students to registry")
    public void testAddStudent() {
        registry.addStudent(student1);
        assertEquals(1, registry.getStudentCount());
        
        registry.addStudent(student2);
        assertEquals(2, registry.getStudentCount());
    }
    
    @Test
    @DisplayName("Should throw exception when adding null student")
    public void testAddNullStudent() {
        assertThrows(IllegalArgumentException.class, () -> registry.addStudent(null));
    }
    
    @Test
    @DisplayName("Should throw exception when adding student with invalid email")
    public void testAddStudentWithInvalidEmail() {
        Student invalidStudent = new Student("STU004", "Invalid", "invalid-email", 18);
        assertThrows(IllegalArgumentException.class, () -> registry.addStudent(invalidStudent));
    }
    
    @Test
    @DisplayName("Should find student by ID")
    public void testFindStudentById() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        
        Student found = registry.findStudentById("STU001");
        assertNotNull(found);
        assertEquals("Alice Johnson", found.getName());
        
        Student notFound = registry.findStudentById("STU999");
        assertNull(notFound);
    }
    
    @Test
    @DisplayName("Should find students by name")
    public void testFindStudentsByName() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        List<Student> results = registry.findStudentsByName("Charlie");
        assertEquals(1, results.size());
        assertEquals("Charlie Brown", results.get(0).getName());
        
        List<Student> allResults = registry.findStudentsByName("a");
        assertEquals(2, allResults.size()); // Alice and Charlie
    }
    
    @Test
    @DisplayName("Should remove student from registry")
    public void testRemoveStudent() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        assertEquals(2, registry.getStudentCount());
        
        boolean removed = registry.removeStudent("STU001");
        assertTrue(removed);
        assertEquals(1, registry.getStudentCount());
        
        boolean notRemoved = registry.removeStudent("STU999");
        assertFalse(notRemoved);
    }
    
    @Test
    @DisplayName("Should sort students by name")
    public void testSortByName() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        List<Student> sorted = registry.getAllStudentsSortedByName();
        assertEquals(3, sorted.size());
        assertEquals("Alice Johnson", sorted.get(0).getName());
        assertEquals("Bob Smith", sorted.get(1).getName());
        assertEquals("Charlie Brown", sorted.get(2).getName());
    }
    
    @Test
    @DisplayName("Should sort students by GPA descending")
    public void testSortByGpa() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        List<Student> sorted = registry.getAllStudentsSortedByGpa();
        assertEquals(3, sorted.size());
        assertEquals(3.9, sorted.get(0).getGpa());
        assertEquals(3.8, sorted.get(1).getGpa());
        assertEquals(3.5, sorted.get(2).getGpa());
    }
    
    @Test
    @DisplayName("Should filter students by GPA threshold")
    public void testGetStudentsWithHighGpa() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        List<Student> highGpa = registry.getStudentsWithHighGpa(3.7);
        assertEquals(2, highGpa.size());
        
        List<Student> veryHighGpa = registry.getStudentsWithHighGpa(3.9);
        assertEquals(1, veryHighGpa.size());
    }
    
    @Test
    @DisplayName("Should calculate average GPA")
    public void testGetAverageGpa() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        double average = registry.getAverageGpa();
        assertEquals((3.8 + 3.5 + 3.9) / 3, average, 0.01);
    }
    
    @Test
    @DisplayName("Should return 0 average GPA for empty registry")
    public void testGetAverageGpaEmpty() {
        assertEquals(0.0, registry.getAverageGpa());
    }
    
    @Test
    @DisplayName("Should clear all students")
    public void testClear() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        assertEquals(2, registry.getStudentCount());
        
        registry.clear();
        assertEquals(0, registry.getStudentCount());
    }

    @Test
    @DisplayName("Should find student by email")
    public void testFindStudentByEmail() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        
        Student found = registry.findStudentByEmail("alice@school.edu");
        assertNotNull(found);
        assertEquals("STU001", found.getStudentId());

        Student notFound = registry.findStudentByEmail("nonexistent@school.edu");
        assertNull(notFound);
    }

    @Test
    @DisplayName("Should return a list of students with GPA above threshold")
    public void testFindStudentByGpaRange() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);

        List<Student> students = registry.findStudentByGpaRange(3.6, 3.9);
        assertEquals(2, students.size());
        assertTrue(students.contains(student1));
        assertTrue(students.contains(student3));
    }

    @Test
    @DisplayName("Should return a list of students with a specific email domain")
    public void testFindStudentByEmailDomain() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);

        List<Student> students = registry.findStudentByEmailDomain("school.edu");
        assertEquals(3, students.size());
        assertTrue(students.contains(student1));
        assertTrue(students.contains(student2));
        assertTrue(students.contains(student3));

        students = registry.findStudentByEmailDomain("nonexistent.edu");
        assertEquals(0, students.size());
    }

    @Test
    @DisplayName("Should return GPA Distribution")
    public void testGetGpaDistribution() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        registry.addStudent(student4);
        registry.addStudent(student5);
        registry.addStudent(student6);
        registry.addStudent(student7);

        Map<String, Integer> distribution = registry.getGpaDistribution();
        assertEquals(5, distribution.size());
        assertEquals(2, distribution.get("A"));
        assertEquals(1, distribution.get("B"));
        assertEquals(2, distribution.get("C"));
        assertEquals(1, distribution.get("D"));
        assertEquals(1, distribution.get("F"));
    }

    @Test
    @DisplayName("Should return top N students by GPA")
    public void testGetTopNStudentsByGpa() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        registry.addStudent(student4);
        registry.addStudent(student5);
        registry.addStudent(student6);
        registry.addStudent(student7);

        List<Student> topStudents = registry.getTopStudents(3);
        assertEquals(3, topStudents.size());
        assertEquals("STU003", topStudents.get(0).getStudentId());
        assertEquals("STU001", topStudents.get(1).getStudentId());
        assertEquals("STU002", topStudents.get(2).getStudentId());
    }

    @Test
    @DisplayName("Should return top students by gpa percentile")
    public void testGetStudentsByGpaPercentile() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        registry.addStudent(student4);
        registry.addStudent(student5);
        registry.addStudent(student6);
        registry.addStudent(student7);

        List<Student> topPercentileStudents = registry.getStudentsByGpaPercentile(90.0);
        assertEquals(1, topPercentileStudents.size());
        assertEquals("STU003", topPercentileStudents.get(0).getStudentId());

        topPercentileStudents = registry.getStudentsByGpaPercentile(50.0);
        assertEquals(4, topPercentileStudents.size());

        topPercentileStudents = registry.getStudentsByGpaPercentile(10.0);
        assertEquals(7, topPercentileStudents.size());
    }
}