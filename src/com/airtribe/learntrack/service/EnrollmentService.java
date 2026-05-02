package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.util.IdGenerator;
import java.util.ArrayList;

public class EnrollmentService {
    private ArrayList<Enrollment> enrollments = new ArrayList<>();


    public void addEnrollment(Long studentId, Long courseId, String date, String status) {
        Long id = (long) IdGenerator.generateEnrollmentId(); //
        Enrollment e = new Enrollment(id, studentId, courseId, date, status);
        enrollments.add(e);
        System.out.println("Enrollment added successfully with ID: " + id);
    }


    public ArrayList<Enrollment> getActiveEnrollments() {
        ArrayList<Enrollment> activeList = new ArrayList<>();

        for (Enrollment e : enrollments) {
            if (e.getStatus().equalsIgnoreCase("ACTIVE")) {
                activeList.add(e);
            }
        }
        return activeList;
    }


    public Enrollment findEnrollmentById(Long id) {
        for (Enrollment e : enrollments) {
            if (e.getId().equals(id)) {
                return e;
            }
        }
        return null;
    }

    public void updateEnrollmentStatus(Long id, String newStatus) {
        Enrollment e = findEnrollmentById(id);

        if (e != null) {
            e.setStatus(newStatus); //
            System.out.println("Enrollment status updated.");
        } else {
            System.out.println("Enrollment not found.");
        }
    }


    public void cancelEnrollment(Long id) {
        Enrollment e = findEnrollmentById(id);

        if (e != null) {
            e.setStatus("CANCELLED");
            System.out.println("Enrollment cancelled successfully.");
        } else {
            System.out.println("Enrollment not found.");
        }
    }


}
