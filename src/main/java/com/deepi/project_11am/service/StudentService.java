package com.deepi.project_11am.service;

import com.deepi.project_11am.model.Student;
import com.deepi.project_11am.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    StudentRepo repo;

    public void saveStudent(Student student) {

        repo.save(student);
    }

    public List<Student> getAllStudents() {

        return repo.findAll();

    }
    public String deleteData(int id) {

        repo.deleteById(id);

        return "Deleted Successfully";
    }
    public Student updateStudent(int id, Student student) {

        Optional<Student> optionalStudent = repo.findById(id);

        if (optionalStudent.isPresent()) {

            Student existingStudent = optionalStudent.get();

            existingStudent.setName(student.getName());
            existingStudent.setEmail(student.getEmail());
            existingStudent.setDepartment(student.getDepartment());
            existingStudent.setGrade(student.getGrade());

            return repo.save(existingStudent);
        }

        return null;
    }
}