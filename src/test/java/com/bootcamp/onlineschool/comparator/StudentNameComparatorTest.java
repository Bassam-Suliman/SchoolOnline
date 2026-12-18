package com.bootcamp.onlineschool.comparator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.bootcamp.onlineschool.model.Student;

@DisplayName("StudentNameComparator Class Tests")
public class StudentNameComparatorTest {
    private StudentNameComparator comparator;

    @BeforeEach
    public void setUp() {
        comparator = new StudentNameComparator();
    }

    @Test
    @DisplayName("Should compare students by name correctly")
    public void testCompareByName() {
        Student student1 = new Student("STU001", "John Doe", "john.doe@university.edu", 20);
        Student student2 = new Student("STU002", "Jane Smith", "jane.smith@university.edu", 22);
        Student student3 = new Student("STU003", "Bob Johnson", "bob.johnson@university.edu", 21);
        Student student4 = new Student("STU004", "John Doe", "johnMomo.doe@university.edu", 23);

        assertEquals(0, comparator.compare(student1, student4));
        assertTrue(comparator.compare(student1, student3) > 0);
        assertTrue(comparator.compare(student3, student1) < 0);
        assertTrue(comparator.compare(student2, student3) > 0);
        assertTrue(comparator.compare(student3, student2) < 0);
    }
}