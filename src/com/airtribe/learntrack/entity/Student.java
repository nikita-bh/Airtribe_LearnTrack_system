package com.airtribe.learntrack.entity;

import com.airtribe.learntrack.util.IdGenerator;

public class Student {
    private int id;
    private String fName;
    private String lName;
    private String email;
    private String batch;
    private boolean isActive;


//    Default constructor
    Student(){}

//    Parameterized Constructor
    public Student(String fName, String lName, String email, String batch) {
        this.lName = lName;
        this.id = IdGenerator.generateStudentId();
        this.fName = fName;
        this.email = email;
        this.batch = batch;
        this.isActive = true;

    }

//    Constructor without email
    public Student(String fName, String lName) {
        this.id = IdGenerator.generateStudentId();
        this.fName = fName;
        this.lName = lName;
        this.isActive = true;

    }

//    Getters and setters


    public int getId() {
        return id;
    }



    public String getfName() {
        return fName;
    }

    public void setfName(String fName) {
        this.fName = fName;
    }

    public String getlName() {
        return lName;
    }

    public void setlName(String lName) {
        this.lName = lName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }
}
