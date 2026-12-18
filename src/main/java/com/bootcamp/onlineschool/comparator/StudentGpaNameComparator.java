package com.bootcamp.onlineschool.comparator;

import java.util.Comparator;

import com.bootcamp.onlineschool.model.Student;

public class StudentGpaNameComparator implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        if(s1 == null && s2 == null) return 0;
        if(s1 == null) return 1; // Nulls are considered greater
        if(s2 == null) return -1; // Nulls are considered greater
        // Compare by GPA in descending order
        int gpaComparison = Double.compare(s2.getGpa(), s1.getGpa());
        if (gpaComparison != 0) {
            return gpaComparison;
        }
        // If GPA is the same, compare by name in ascending order
        return s1.getName().compareToIgnoreCase(s2.getName());
    }
}
