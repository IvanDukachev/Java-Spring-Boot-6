package com.example.SpringBoot2Database.dao;

import com.example.SpringBoot2Database.entity.Student;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface StudentDAO {
    List<Student> getAllStudents();
    Student saveStudent(Student student);
    Student getStudent(int id);
    void deleteStudent(int id);
}
