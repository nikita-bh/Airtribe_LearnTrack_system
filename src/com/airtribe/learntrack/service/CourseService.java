package com.airtribe.learntrack.service;
import com.airtribe.learntrack.entity.Course;
import java.util.ArrayList;

public class CourseService {
    private ArrayList<Course> courses = new ArrayList<>();

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void addCourse(int id, String courseName, String description, int durationInWeeks, boolean active) {

        // duplicate check
        for (Course c : courses) {
            if (c.getId() == id) {
                System.out.println("Course with id " + id + " already exists.");
                return;
            }
        }

        Course course = new Course(courseName, description, durationInWeeks, active);
        courses.add(course);
    }



    public void removeCourse(int id) {
        for (Course c : courses) {
            if (c.getId() == id) {
                c.setActive(false);
                break;
            }
        }
    }



    public void updateCourse(int id, String name) {
        for (Course c : courses) {
            if (c.getId() == id && c.isActive()) {
                c.setCourseName(name);
                break;
            }
        }
    }

    public void updateCourse(int id, String name, int duration) {
        for (Course c : courses) {
            if (c.getId() == id && c.isActive()) {
                c.setCourseName(name);
                c.setDurationInWeeks(duration);
                break;
            }
        }
    }



    public ArrayList<Course> getAllCourses() {
        return courses;
    }

}
