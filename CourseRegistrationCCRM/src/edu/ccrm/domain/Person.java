package edu.ccrm.domain;

import java.time.LocalDate;

public abstract class Person {
    private String id;
    private String fullName;
    private String email;
    private LocalDate createdDate;

    public Person(String id, String fullName, String email) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.createdDate = LocalDate.now();
    }

    public String getId() { return id; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public LocalDate getCreatedDate() { return createdDate; }

    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setEmail(String email) { this.email = email; }

    public abstract String getRole();

    @Override
    public String toString() {
        return getRole() + " [id=" + id + ", name=" + fullName + ", email=" + email + "]";
    }
}
