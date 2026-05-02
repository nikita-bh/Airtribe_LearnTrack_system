package com.airtribe.learntrack.service;
import com.airtribe.learntrack.entity.Student;
import java.util.ArrayList;

public class StudentService {
    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);

    }
    public void addStudent(int id, String fName, String lName) {
        Student student = new Student(fName, lName);
        students.add(student);

    }
    public void addStudent(int id, String fName, String lName, String email, String batch, boolean isActive) {

        // simple duplicate check (based on id)
        for (Student s : students) {
            if (s.getId() == id) {
                System.out.println("Student with id " + id + " already exists.");
                return;
            }
        }

        Student student = new Student(lName, fName, email, batch);
        students.add(student);
    }

    public void removeStudent(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                s.setActive(false);
                break;
            }
        }
    }

    public void updateStudent(int id, String email, String batch) {
        for (Student s : students) {
            if (s.getId() == id && s.isActive()) {
                s.setEmail(email);
                s.setBatch(batch);
                break;
            }
        }
    }



    public ArrayList<Student> getAllStudents() {
        return students;
    }

}
