package com.bootcamp.onlineschool.comparator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.bootcamp.onlineschool.model.Student;

@DisplayName("StudentGpaNameComparator Class Tests")
public class StudentGpaNameComparatorTest {
    private StudentGpaNameComparator comparator;

    @BeforeEach
    public void setUp() {
        comparator = new StudentGpaNameComparator();
    }

    @Test
    @DisplayName("Should compare students by GPA and name correctly")
    public void testCompareByGpaAndName() {
        Student student1 = new Student("STU001", "John Doe", "john.doe@university.edu", 3.4, 22);
        Student student2 = new Student("STU002", "Jane Smith", "jane.smith@university.edu", 3.8, 22);
        Student student3 = new Student("STU003", "Bob Johnson", "bob.johnson@university.edu", 3.5, 22);

        assertEquals(1, comparator.compare(student1, student2));
        assertEquals(-1, comparator.compare(student2, student1));
        assertEquals(1, comparator.compare(student1, student3));

        //tie-breaker by name when GPA is the same
        Student student4 = new Student("STU004", "Alice Brown", "alice.brown@university.edu", 3.5, 22);
        assertEquals(1, comparator.compare(student3, student4));
        assertEquals(-1, comparator.compare(student4, student3));
    }
}
