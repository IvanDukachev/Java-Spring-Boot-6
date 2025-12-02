package com.example.SpringBoot2Database.service;

import com.example.SpringBoot2Database.entity.Course;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CourseService {
    List<Course> getAllCourses();

    Course saveCourse(Course course);

    Course getCourse(int id);

    boolean deleteCourse(int id);
}
