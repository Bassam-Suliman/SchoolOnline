package com.bootcamp.onlineschool.model;

import java.util.ArrayList;
import java.util.List;

public class Teacher {
    private String id;
    private String name;
    private String email;
    private String department;
    private int yearsOfExperience;
    private List<Course> courses;

    public Teacher(String id, String name, String email, String department, int yearsOfExperience){
        if(email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid email address");
        }
        if(yearsOfExperience < 0) {
            throw new IllegalArgumentException("Years of experience cannot be negative");
        }
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.yearsOfExperience = yearsOfExperience;
        this.courses = new ArrayList<>();
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        if(email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid email address");
        }
        this.email = email;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setYearsOfExperience(int yearsOfExperience) {
        if(yearsOfExperience < 0) {
            throw new IllegalArgumentException("Years of experience cannot be negative");
        }
        this.yearsOfExperience = yearsOfExperience;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getDepartment() {
        return department;
    }

    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void addCourse(Course course) {
        if(course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }
        if(this.courses.contains(course)) {
            throw new IllegalArgumentException("Course already assigned to this teacher");
        }
        this.courses.add(course);
    }

    public void removeCourse(Course course) {
        if(course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }
        if(!this.courses.contains(course)) {
            throw new IllegalArgumentException("Course not assigned to this teacher");
        }
        this.courses.remove(course);
    }

    public int getCourseCount() {
        return this.courses.size();
    }

    public List<Course> getCourses() {
        return new ArrayList<>(this.courses);
    }

    public boolean isExperienced() {
        return this.yearsOfExperience >= 5;
    }
    
    @Override
    public String toString() {
        return "Teacher{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", department='" + department + '\'' +
                ", yearsOfExperience=" + yearsOfExperience +
                ", courses=" + courses +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Teacher teacher = (Teacher) o;
        return id.equals(teacher.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
