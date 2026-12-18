package com.bootcamp.onlineschool.model;

import java.util.List;

public class Teacher extends User {
    private String department;
    private List<Course> coursesTaught;

    public Teacher(String teacherId, String name, String email, String deprtment) {
        super(teacherId, name, email); // Call to superclass constructor
        this.department = deprtment;
        this.coursesTaught = new java.util.ArrayList<>();
    }

    @Override
    public String getRole() {
        return "Teacher";
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public List<Course> getCoursesTaught() {
        return List.copyOf(coursesTaught);
    }
    
    public void assignCourse(Course course) {
        if (course != null && !coursesTaught.contains(course)) {
            coursesTaught.add(course);
        }
    }

    public void removeCourse(Course course) {
        coursesTaught.remove(course);
    }

    @Override
    public String toString() {
        return String.format("Teacher{department='%s', coursesTaught=%s}", 
                department, coursesTaught);
    }
}
