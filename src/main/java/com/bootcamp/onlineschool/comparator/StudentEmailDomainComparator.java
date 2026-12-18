package com.bootcamp.onlineschool.comparator;

import java.util.Comparator;

import com.bootcamp.onlineschool.model.Student;

public class StudentEmailDomainComparator implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        if(s1 == null && s2 == null) return 0;
        if(s1 == null) return 1; // Nulls are considered greater
        if(s2 == null) return -1; // Nulls are considered greater
        String domain1 = getEmailDomain(s1.getEmail());
        String domain2 = getEmailDomain(s2.getEmail());
        return domain1.compareToIgnoreCase(domain2);
    }

    private String getEmailDomain(String email) {
        if (email == null) {
            return ""; // Return empty string for null or empty emails
        }
        int atIndex = email.lastIndexOf('@');
        if (atIndex != -1 && atIndex < email.length() - 1) {
            return email.substring(atIndex + 1);
        }
        return ""; // Return empty string if no domain found
    }
    
}
