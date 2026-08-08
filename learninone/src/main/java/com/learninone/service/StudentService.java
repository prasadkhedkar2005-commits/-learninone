package com.learninone.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learninone.entity.Student;
import com.learninone.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // Register Student
    public Student registerStudent(Student student) {
        return studentRepository.save(student);
    }

    // Check Email Exists
    public boolean emailExists(String email) {
        return studentRepository.existsByEmail(email);
    }

    // Login Student
    public Student login(String email, String password) {

        Student student = studentRepository.findByEmail(email).orElse(null);

        if (student != null && student.getPassword().equals(password)) {
            return student;
        }

        return null;
    }

    // Get All Students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Get Student By Id
    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    // Delete Student
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    // Update Student
    public Student updateStudent(Student student) {
        return studentRepository.save(student);
    }
}