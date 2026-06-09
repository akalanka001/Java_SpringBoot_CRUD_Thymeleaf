package com.akalanka.demo.service;

import com.akalanka.demo.model.Student;
import com.akalanka.demo.repo.StudentRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class StudentService {

    private final StudentRepo studentRepo;

    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    public void save(Student student) {
        studentRepo.save(student);
    }

    public void deleteStudentById(int id) {
        studentRepo.deleteById(id);
    }

    public Student getStudentById(int id) {
        Optional<Student> student = studentRepo.findById(id);

        return student.orElseThrow(() ->
                new RuntimeException("Student not found with id: " + id));
    }
}