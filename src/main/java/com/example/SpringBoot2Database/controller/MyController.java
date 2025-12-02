package com.example.SpringBoot2Database.controller;

import com.example.SpringBoot2Database.entity.Course;
import com.example.SpringBoot2Database.entity.Student;
import com.example.SpringBoot2Database.service.CourseService;
import com.example.SpringBoot2Database.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class MyController {
    @Autowired
    private StudentService studentService;
    @Autowired
    private CourseService courseService;

    @GetMapping("/students")
    public ResponseEntity<Map<String, Object>> allStudents() {
        try {
            List<Student> allStudents = studentService.getAllStudents();
            return ResponseEntity.status(HttpStatus.OK).body(Map.of(
                    "success", true,
                    "message", "Students have been successfully found",
                    "data", allStudents
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                    "success", false,
                    "message", "Students not found: " + e.getMessage()
            ));
        }
    }

    @GetMapping("/students/{id}")
    public ResponseEntity<Map<String, Object>> getStudent(@PathVariable("id") int id) {
        try {
            Student foundStudent = studentService.getStudent(id);
            return ResponseEntity.status(HttpStatus.OK).body(Map.of(
                    "success", true,
                    "message", "Student successfully found",
                    "data", foundStudent
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                    "success", false,
                    "message", "Student not found: " + e.getMessage()
            ));
        }
    }

    @PostMapping("/students")
    public ResponseEntity<Map<String, Object>> saveStudent(@RequestBody Student student) {
        try {
            Student savedStudent = studentService.saveStudent(student);
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "success", true,
                    "message", "Student created",
                    "data", savedStudent
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
                    "success", false,
                    "message", "Failed to create student: " + e.getMessage()
            ));
        }
    }

    @PutMapping("/students")
    public ResponseEntity<Map<String, Object>> updateStudent(@RequestBody Student student) {
        try {
            Student updatedStudent = studentService.saveStudent(student);
            return ResponseEntity.status(HttpStatus.OK).body(Map.of(
                    "success", true,
                    "message", "Student successfully updated",
                    "data", updatedStudent
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
                    "success", false,
                    "message", "Error updating student: " + e.getMessage()
            ));
        }
    }

    @DeleteMapping("/students/{id}")
    public ResponseEntity<Map<String, Object>> deleteStudent(@PathVariable("id") int id) {
        try {
            studentService.deleteStudent(id);
            return ResponseEntity.status(HttpStatus.OK).body(Map.of(
                    "success", true,
                    "message", "Student successfully deleted"
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                    "success", false,
                    "message", "Student with ID " + id + " not found"
            ));
        }
    }

    @GetMapping("/courses")
    public ResponseEntity<Map<String, Object>> allCourses() {
        try {
            List<Course> allCourses = courseService.getAllCourses();
            return ResponseEntity.status(HttpStatus.OK).body(Map.of(
                    "success", true,
                    "message", "Courses have been successfully found",
                    "data", allCourses
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                    "success", false,
                    "message", "Courses not found: " + e.getMessage()
            ));
        }
    }


    @GetMapping("/courses/{id}")
    public ResponseEntity<Map<String, Object>> getCourse(@PathVariable("id") int id) {
        try {
            Course foundCourse = courseService.getCourse(id);
            return ResponseEntity.status(HttpStatus.OK).body(Map.of(
                    "success", true,
                    "message", "Courses successfully found",
                    "data", foundCourse
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                    "success", false,
                    "message", "Courses not found: " + e.getMessage()
            ));
        }
    }

    @PostMapping("/courses")
    public ResponseEntity<Map<String, Object>> saveCourse(@RequestBody Course course) {
        try {
            Course savedCourse = courseService.saveCourse(course);
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "success", true,
                    "message", "Course created",
                    "data", savedCourse
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
                    "success", false,
                    "message", "Failed to create course: " + e.getMessage()
            ));
        }
    }

    @PutMapping("/courses")
    public ResponseEntity<Map<String, Object>> updateCourse(@RequestBody Course course) {
        try {
            Course updatedCourse = courseService.saveCourse(course);
            return ResponseEntity.status(HttpStatus.OK).body(Map.of(
                    "success", true,
                    "message", "Course successfully updated",
                    "data", updatedCourse
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
                    "success", false,
                    "message", "Error updating course: " + e.getMessage()
            ));
        }
    }

    @DeleteMapping("/courses/{id}")
    public ResponseEntity<Map<String, Object>> deleteCourse(@PathVariable("id") int id) {
        try {
            courseService.deleteCourse(id);
            return ResponseEntity.status(HttpStatus.OK).body(Map.of(
                    "success", true,
                    "message", "Course successfully deleted"
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                    "success", false,
                    "message", "Course with ID " + id + " not found"
            ));
        }
    }
}
