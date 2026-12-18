package com.bootcamp.onlineschool.comparator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.bootcamp.onlineschool.model.Student;

@DisplayName("StudentEmailDomainComparator Class Tests")
public class StudentEmailDomainComparatorTest {
    private StudentEmailDomainComparator comparator;

    @BeforeEach
    public void setUp() {
        comparator = new StudentEmailDomainComparator();
    }

    @Test
    @DisplayName("Should compare students by email domain correctly")
    public void testCompareByEmailDomain() {
        Student student1 = new Student("STU001", "John Doe", "john.doe@university.edu", 20);
        Student student2 = new Student("STU002", "Jane Smith", "jane.smith@university.edu", 22);
        Student student3 = new Student("STU003", "Bob Johnson", "bob.johnson@college.edu", 21);

        assertEquals(0, comparator.compare(student1, student2));
        assertTrue(comparator.compare(student1, student3) > 0);
        assertTrue(comparator.compare(student3, student1) < 0);
    }

    @Test
    @DisplayName("Should handle null email domains gracefully")
    public void testCompareByNullEmailDomain() {
        Student student1 = new Student("STU001", "John Doe", null, 20);
        Student student2 = new Student("STU002", "Jane Smith", null, 22);

        Student student3 = new Student("STU003", "Bob Johnson", "v@university.edu", 21);

        assertEquals(0, comparator.compare(student1, student2));
        assertTrue(comparator.compare(student1, student3) < 0);
        assertTrue(comparator.compare(student3, student1) > 0);
    }
}