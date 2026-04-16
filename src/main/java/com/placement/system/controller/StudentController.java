package com.placement.system.controller;

import com.placement.system.entity.Student;
import com.placement.system.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentRepository repo;

    @PostMapping
    public Student addStudent(@RequestBody Student s) {
        return repo.save(s);
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return repo.findAll();
    }
}