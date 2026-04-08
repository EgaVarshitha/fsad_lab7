package com.example.lab7.service;


import java.util.*;
import org.springframework.stereotype.Service;
import com.example.lab7.model.Course;

@Service
public class CourseServiceImpl implements CourseService {

    private List<Course> courses = new ArrayList<>();

    public Course addCourse(Course course) {
        courses.add(course);
        return course;
    }

    public List<Course> getAllCourses() {
        return courses;
    }

    public Course getCourseById(int id) {
        return courses.stream()
                .filter(c -> c.getCourseId() == id)
                .findFirst()
                .orElse(null);
    }

    public Course updateCourse(int id, Course course) {
        Course existing = getCourseById(id);
        if (existing != null) {
            existing.setTitle(course.getTitle());
            existing.setDuration(course.getDuration());
            existing.setFee(course.getFee());
            return existing;
        }
        return null;
    }

    public String deleteCourse(int id) {
        Course c = getCourseById(id);
        if (c != null) {
            courses.remove(c);
            return "Course deleted successfully";
        }
        return "Course not found";
    }

    public List<Course> searchByTitle(String title) {
        List<Course> list = new ArrayList<>();
        for (Course c : courses) {
            if (c.getTitle().equalsIgnoreCase(title)) {
                list.add(c);
            }
        }
        return list;
    }
}