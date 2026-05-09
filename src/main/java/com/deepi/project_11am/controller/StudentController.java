package com.deepi.project_11am.controller;

import com.deepi.project_11am.model.Student;
import com.deepi.project_11am.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
public class StudentController {

    @Autowired
    private StudentService studentService;


    @PostMapping("/students")
    public void saveStudents(@RequestBody Student student) {

        studentService.saveStudent(student);
    }


    @GetMapping("/students")
    public List<Student> getStudents() {

        return studentService.getAllStudents();
    }
    @DeleteMapping("/students/{id}")
    public String deleteData(@PathVariable int id) {

        return studentService.deleteData(id);
    }


    @PutMapping("/students/{id}")
    public Student updateStudent(@PathVariable int id,
                                 @RequestBody Student student) {

        return studentService.updateStudent(id, student);
    }
}