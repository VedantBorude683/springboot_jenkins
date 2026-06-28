package com.vedant.springsecurity.model;

public class Student {
    private int  id;
    private String firstName;
    private int marks;

    public Student(int id, String firstName, int marks) {
        this.id = id;
        this.firstName = firstName;
        this.marks = marks;
    }
    public int getId() {
        return id;

    }
    public String getFirstName() {
        return firstName;
    }
    public int getMarks() {
        return marks;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public void setMarks(int marks) {
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", marks=" + marks +
                '}';
    }

}
