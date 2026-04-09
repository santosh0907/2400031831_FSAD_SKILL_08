package com.example.studentapi.controller;

import com.example.studentapi.exception.InvalidInputException;
import com.example.studentapi.exception.StudentNotFoundException;
import com.example.studentapi.model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/student")
public class StudentController {

    Map<Integer, Student> students = new HashMap<>();

    public StudentController() {
        students.put(1, new Student(1,"Ram","CSE"));
        students.put(2, new Student(2,"Sita","ECE"));
    }

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable int id) {

        if(id <= 0) {
            throw new InvalidInputException("Student ID must be positive");
        }

        Student student = students.get(id);

        if(student == null) {
            throw new StudentNotFoundException("Student with ID " + id + " not found");
        }

        return student;
    }
}