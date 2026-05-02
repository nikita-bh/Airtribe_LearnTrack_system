package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.Exceptions.StudentNotFoundException;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.service.EnrollmentService;

import java.util.ArrayList;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService();

        boolean running = true;

        while (running) {
            try {
                System.out.println("\n===== Menu =====");
                System.out.println("1. Student Management");
                System.out.println("2. Course Management");
                System.out.println("3. Enrollment Management");
                System.out.print("Select Serial number from above : ");

                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    // ================= STUDENT =================
                    case 1:
                        System.out.println("\n--- Student Menu ---");
                        System.out.println("1. Add Student");
                        System.out.println("2. View All Students");
                        System.out.println("3. Search Student by ID");
                        System.out.println("4. Deactivate Student");

                        int sChoice = Integer.parseInt(sc.nextLine());

                        switch (sChoice) {
                            case 1:
                                System.out.print("First Name: ");
                                String fName = sc.nextLine();
                                System.out.print("Last Name: ");
                                String lName = sc.nextLine();
                                System.out.print("Email: ");
                                String email = sc.nextLine();
                                System.out.print("Batch: ");
                                String batch = sc.nextLine();


                                Student s = new Student(fName, lName, email, batch);
                                studentService.addStudent(s);
                                System.out.println("Student added successfully!");
                                break;

                            case 2:
                                ArrayList<Student> students = studentService.getAllStudents();
                                for (Student st : students) {
                                    System.out.println("ID: " + st.getId() +
                                            " | Name: " + st.getfName() + " " + st.getlName() +
                                            " | Active: " + st.isActive());
                                }
                                break;

                            case 3:
                                System.out.print("Enter ID: ");
                                int searchId = Integer.parseInt(sc.nextLine());  // ✅ DECLARED HERE

                                Student foundStudent = null;

                                for (Student st : studentService.getAllStudents()) {
                                    if (st.getId() == searchId) {
                                        foundStudent = st;
                                        break;
                                    }
                                }

                                if (foundStudent == null) {
                                    throw new StudentNotFoundException("Student with ID " + searchId + " not found!");
                                } else {
                                    System.out.println("Found: " + foundStudent.getfName() + " " + foundStudent.getlName());
                                }

                            case 4:
                                System.out.print("Enter ID to deactivate: ");
                                int delId = Integer.parseInt(sc.nextLine());
                                studentService.removeStudent(delId);
                                System.out.println("Student deactivated (if exists).");
                                break;

                            default:
                                System.out.println("Invalid option!");
                        }
                        break;

                    // ================= COURSE =================
                    case 2:
                        System.out.println("\n--- Course Menu ---");
                        System.out.println("1. Add Course");
                        System.out.println("2. View All Courses");
                        System.out.println("3. Activate/Deactivate Course");

                        int cChoice = Integer.parseInt(sc.nextLine());

                        switch (cChoice) {
                            case 1:
                                System.out.print("Course Name: ");
                                String cname = sc.nextLine();
                                System.out.print("Description: ");
                                String desc = sc.nextLine();
                                System.out.print("Duration (weeks): ");
                                int dur = Integer.parseInt(sc.nextLine());

                                Course course = new Course(cname, desc, dur, true);
                                courseService.addCourse(course);
                                System.out.println("Course added!");
                                break;

                            case 2:
                                for (Course c : courseService.getAllCourses()) {
                                    System.out.println("ID: " + c.getId() +
                                            " | Name: " + c.getCourseName() +
                                            " | Active: " + c.isActive());
                                }
                                break;

                            case 3:
                                System.out.print("Enter Course ID: ");
                                int cid = Integer.parseInt(sc.nextLine());

                                for (Course c : courseService.getAllCourses()) {
                                    if (c.getId() == cid) {
                                        c.setActive(!c.isActive());
                                        System.out.println("Course status toggled!");
                                        break;
                                    }
                                }
                                break;

                            default:
                                System.out.println("Invalid option!");
                        }
                        break;

                    // ================= ENROLLMENT =================
                    case 3:
                        System.out.println("\n--- Enrollment Menu ---");
                        System.out.println("1. Enroll Student");
                        System.out.println("2. View All Enrollments");
                        System.out.println("3. Update Enrollment Status");

                        int eChoice = Integer.parseInt(sc.nextLine());

                        switch (eChoice) {
                            case 1:
                                System.out.print("Student ID: ");
                                Long sid = Long.parseLong(sc.nextLine());
                                System.out.print("Course ID: ");
                                Long coid = Long.parseLong(sc.nextLine());

                                enrollmentService.addEnrollment(sid, coid, "TODAY", "ACTIVE");
                                break;

                            case 2:
                                ArrayList<Enrollment> list = enrollmentService.getActiveEnrollments();
                                for (Enrollment e : list) {
                                    System.out.println("ID: " + e.getId() +
                                            " | Student: " + e.getStudentId() +
                                            " | Course: " + e.getCourseId() +
                                            " | Status: " + e.getStatus());
                                }
                                break;

                            case 3:
                                System.out.print("Enrollment ID: ");
                                Long eid = Long.parseLong(sc.nextLine());
                                System.out.print("New Status (ACTIVE/COMPLETED/CANCELLED): ");
                                String status = sc.nextLine();

                                enrollmentService.updateEnrollmentStatus(eid, status);
                                break;

                            default:
                                System.out.println("Invalid option!");
                        }
                        break;

                    case 0:
                        running = false;
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter numbers only.");
            } catch (Exception e) {
                System.out.println("Something went wrong: " + e.getMessage());
            }
        }

        sc.close();
    }
}