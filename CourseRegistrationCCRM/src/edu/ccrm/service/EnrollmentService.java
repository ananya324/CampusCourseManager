package edu.ccrm.service;

import edu.ccrm.domain.Student;
import edu.ccrm.domain.Course;
import edu.ccrm.domain.Enrollment;
import edu.ccrm.domain.Grade;
import edu.ccrm.exceptions.DuplicateEnrollmentException;
import edu.ccrm.exceptions.MaxCreditLimitExceededException;

import java.util.*;

public class EnrollmentService {

    private Map<String, List<Enrollment>> enrollmentsByStudent = new HashMap<>();
    private int maxCredits = 24; // default max credits per student

    public void enroll(Student student, Course course) throws DuplicateEnrollmentException, MaxCreditLimitExceededException {
        List<Enrollment> list = enrollmentsByStudent.computeIfAbsent(student.getId(), k -> new ArrayList<>());

        // check for duplicate
        boolean exists = list.stream().anyMatch(e -> e.getCourse().getCode().equals(course.getCode()));
        if (exists) throw new DuplicateEnrollmentException("Student already enrolled in " + course.getCode());

        // compute total credits
        int currentCredits = list.stream().mapToInt(e -> e.getCourse().getCredits()).sum();
        if (currentCredits + course.getCredits() > maxCredits)
            throw new MaxCreditLimitExceededException("Exceeding max credits");

        Enrollment e = new Enrollment(student, course);
        list.add(e);
        student.addEnrollment(e);
    }

    public void unenroll(Student student, Course course) {
        List<Enrollment> list = enrollmentsByStudent.getOrDefault(student.getId(), new ArrayList<>());
        list.removeIf(e -> e.getCourse().getCode().equals(course.getCode()));
        student.getEnrollments().removeIf(e -> e.getCourse().getCode().equals(course.getCode()));
    }

    public void assignGrade(Student student, Course course, Grade grade) {
        List<Enrollment> list = enrollmentsByStudent.getOrDefault(student.getId(), new ArrayList<>());
        list.stream().filter(e -> e.getCourse().getCode().equals(course.getCode()))
                .findFirst().ifPresent(e -> e.setGrade(grade));
    }

    public List<Enrollment> getEnrollments(Student student) {
        return enrollmentsByStudent.getOrDefault(student.getId(), Collections.emptyList());
    }
}
