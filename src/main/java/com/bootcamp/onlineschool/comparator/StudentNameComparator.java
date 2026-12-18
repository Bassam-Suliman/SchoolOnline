package com.bootcamp.onlineschool.comparator;

import java.util.Comparator;

import com.bootcamp.onlineschool.model.Student;

public class StudentNameComparator implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        if(s1 == null && s2 == null) return 0;
        if(s1 == null) return 1; // Nulls are considered greater
        if(s2 == null) return -1; // Nulls are considered greater
        return s1.getName().compareToIgnoreCase(s2.getName());
    }
}
