package edu.ccrm.domain;

import java.util.ArrayList;
import java.util.List;

public class Student extends Person {
    private String regNo;
    private boolean active;
    private List<Enrollment> enrollments;

    public Student(String id, String fullName, String email, String regNo) {
        super(id, fullName, email);
        this.regNo = regNo;
        this.active = true;
        this.enrollments = new ArrayList<>();
    }

    @Override
    public String getRole() { return "Student"; }

    public String getRegNo() { return regNo; }
    public boolean isActive() { return active; }
    public void deactivate() { this.active = false; }

    public List<Enrollment> getEnrollments() { return enrollments; }

    public void addEnrollment(Enrollment e) { enrollments.add(e); }
    public void removeEnrollment(Enrollment e) { enrollments.remove(e); }
}
