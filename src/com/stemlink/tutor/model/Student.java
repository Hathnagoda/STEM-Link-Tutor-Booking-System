package com.stemlink.tutor.model;

import com.stemlink.tutor.util.IdGenerator;

public final class Student {

    private final String studentId;
    private final String name;
    private final String email;

    public Student(String name, String email) {
        this.studentId = IdGenerator.generateStudentId();
        this.name = name;
        this.email = email;
    }

    public String getStudentId() { return studentId; }
    public String getName() { return name; }
    public String getEmail() { return email; }

    @Override
    public String toString() {
        return studentId + " - " + name;
    }
}
