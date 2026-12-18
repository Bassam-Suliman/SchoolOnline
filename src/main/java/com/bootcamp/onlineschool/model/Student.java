package com.bootcamp.onlineschool.model;

import java.util.List;
import java.util.Map;

/**
 * Student class demonstrating:
 * - Encapsulation (private fields, public getters/setters)
 * - Constructor overloading
 * - toString() method
 * - equals() and hashCode() methods
 */
public class Student extends User {
    private double gpa;
    private int age;
    private List<Course> courses;

    @Override
    public String getRole() {
        return "Student";
    }
    
    // Constructor with required fields
    public Student(String studentId, String name, String email, int age) {
        super(studentId, name, email); // Call to superclass constructor
        this.gpa = 0.0;
        this.age = age;
        this.courses = new java.util.ArrayList<>();
    }

    public final int checkAge(int age) {
        if(age < 16 || age > 100){
            throw new IllegalArgumentException("Age must be between 16 and 100");
        }
        return age;
    }
    
    // Constructor with all fields
    public Student(String studentId, String name, String email, double gpa, int age) {
        super(studentId, name, email);
        this.gpa = gpa;
        this.age = checkAge(age);
        this.courses = new java.util.ArrayList<>();
    }
    
    // Getters and Setters
    
    public double getGpa() {
        return gpa;
    }
    
    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0");
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = checkAge(age);
    }

    public String getStudentId() {
        return id;
    }

    public void enrollInCourse(Course course) {
        if (course != null && !courses.contains(course)) {
            courses.add(course);
        }
    }

    public void dropCourse(Course course) {
        courses.remove(course);
    }

    public List<Course> getEnrolledCourses() {
        return List.copyOf(courses);
    }

    public int getTotalCredits() {
        return courses.stream().mapToInt(Course::getCredits).sum();
    }

    public double calculateGpa(Map<Course, String> grades) {
        double totalPoints = 0.0;

        for (Course course : courses) {
            String grade = grades.get(course);
            if (grade != null) {
                totalPoints += convertGradeToPoints(grade) * course.getCredits();
            }
        }
        setGpa(totalPoints / getTotalCredits());
        return this.gpa;
    }
    
    public final double convertGradeToPoints(String grade) {
        switch (grade.toUpperCase()) {
            case "A" -> {return 4.0;}
            case "B" -> {return 3.0;}
            case "C" -> {return 2.0;}
            case "D" -> {return 1.0;}
            case "F" -> {return 0.0;}
            default -> {return 0.0;}
        }
    }

    @Override
    public String toString() {
        return String.format("Student{id='%s', name='%s', email='%s', gpa=%.2f, age=%d}", 
                id, name, email, gpa, age);
    }
}
