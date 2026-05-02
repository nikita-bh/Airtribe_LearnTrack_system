package com.airtribe.learntrack.util;

public class IdGenerator {

    private static int studentIdCounter = 1;
    private static int courseIdCounter = 1;
    private static int enrollmentIdCounter = 1;

    // Generate Student ID
    public static int generateStudentId() {
        return studentIdCounter++;
    }

    // Generate Course ID
    public static int generateCourseId() {
        return courseIdCounter++;
    }

    public static int generateEnrollmentId() {
        return enrollmentIdCounter++;
    }

}
