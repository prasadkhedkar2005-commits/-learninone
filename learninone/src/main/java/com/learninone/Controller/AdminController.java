package com.learninone.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.learninone.entity.Admin;
import com.learninone.repository.FeedbackRepository;
import com.learninone.repository.NotesRepository;
import com.learninone.repository.StudentRepository;
import com.learninone.repository.TeacherRepository;
import com.learninone.service.AdminService;

@Controller
public class AdminController {

    @Autowired
    private AdminService adminService;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private NotesRepository notesRepository;

    @Autowired
    private FeedbackRepository feedbackRepository;


    // =========================
    // ADMIN LOGIN PAGE
    // =========================

    @GetMapping("/admin/login")
    public String adminLoginPage() {
        return "admin-login";
    }


    // =========================
    // ADMIN LOGIN
    // =========================

    @PostMapping("/admin/login")
    public String adminLogin(
            @RequestParam("username") String username,
            @RequestParam("password") String password,
            Model model) {

        Admin admin = adminService.login(username, password);

        if (admin != null) {

            model.addAttribute("admin", admin);

            return "admin-dashboard";
        }

        model.addAttribute(
                "error",
                "Invalid Username or Password!"
        );

        return "admin-login";
    }


    // =========================
    // ADMIN DASHBOARD
    // =========================

    @GetMapping("/admin/dashboard")
    public String adminDashboard() {
        return "admin-dashboard";
    }


    // =========================
    // MANAGE STUDENTS
    // =========================

    @GetMapping("/admin/students")
    public String manageStudents(Model model) {

        model.addAttribute(
                "students",
                studentRepository.findAll()
        );

        return "student-management";
    }


    // =========================
    // DELETE STUDENT
    // =========================

    @GetMapping("/admin/student/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {

        studentRepository.deleteById(id);

        return "redirect:/admin/students";
    }


    // =========================
    // MANAGE TEACHERS
    // =========================

    @GetMapping("/admin/teachers")
    public String manageTeachers(Model model) {

        model.addAttribute(
                "teachers",
                teacherRepository.findAll()
        );

        return "teacher-management";
    }


    // =========================
    // DELETE TEACHER
    // =========================

    @GetMapping("/admin/teacher/delete/{id}")
    public String deleteTeacher(@PathVariable Long id) {

        teacherRepository.deleteById(id);

        return "redirect:/admin/teachers";
    }


    // =========================
    // MANAGE NOTES
    // =========================

    @GetMapping("/admin/notes")
    public String manageNotes(Model model) {

        model.addAttribute(
                "notesList",
                notesRepository.findAll()
        );

        return "admin-notes";
    }


    // =========================
    // DELETE NOTE
    // =========================

    @GetMapping("/admin/note/delete/{id}")
    public String deleteNote(@PathVariable Long id) {

        notesRepository.deleteById(id);

        return "redirect:/admin/notes";
    }


    // =========================
    // MANAGE FEEDBACK
    // =========================

    @GetMapping("/admin/feedback")
    public String manageFeedback(Model model) {

        model.addAttribute(
                "feedbackList",
                feedbackRepository.findAll()
        );

        return "admin-feedback";
    }


    // =========================
    // DELETE FEEDBACK
    // =========================

    @GetMapping("/admin/feedback/delete/{id}")
    public String deleteFeedback(@PathVariable Long id) {

        feedbackRepository.deleteById(id);

        return "redirect:/admin/feedback";
    }

}