package com.learninone.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learninone.entity.Teacher;
import com.learninone.repository.TeacherRepository;

@Service
public class TeacherService {

    @Autowired
    private TeacherRepository teacherRepository;

    // Teacher Registration
    public Teacher registerTeacher(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    // Get All Teachers
    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }

    // Check Email Exists
    public boolean emailExists(String email) {
        return teacherRepository.existsByEmail(email);
    }

    // Teacher Login
    public Teacher login(String email, String password) {

        Teacher teacher = teacherRepository.findByEmail(email).orElse(null);

        if (teacher != null && teacher.getPassword().equals(password)) {
            return teacher;
        }

        return null;
    }
}