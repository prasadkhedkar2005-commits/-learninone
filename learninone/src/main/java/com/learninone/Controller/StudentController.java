package com.learninone.Controller;

import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.learninone.entity.Student;
import com.learninone.service.NotesService;
import com.learninone.service.StudentService;

@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private NotesService notesService;


    // ================= REGISTER =================

    @GetMapping("/register")
    public String showRegisterPage(Model model) {

        model.addAttribute("student", new Student());

        return "register";
    }


    @PostMapping("/register")
    public String registerStudent(
            @ModelAttribute Student student,
            Model model) {

        if (studentService.emailExists(student.getEmail())) {

            model.addAttribute(
                    "error",
                    "Email already exists!"
            );

            return "register";
        }

        studentService.registerStudent(student);

        model.addAttribute(
                "success",
                "Registration Successful!"
        );

        return "login";
    }


    // ================= LOGIN =================

    @GetMapping("/login")
    public String showLoginPage() {

        return "login";
    }


    @PostMapping("/login")
    public String login(
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            Model model) {

        Student student =
                studentService.login(email, password);

        if (student != null) {

            model.addAttribute(
                    "student",
                    student
            );

            return "student-dashboard";
        }

        model.addAttribute(
                "error",
                "Invalid Email or Password"
        );

        return "login";
    }


    // ================= STUDENT DASHBOARD =================

    @GetMapping("/student/dashboard")
    public String dashboard() {

        return "student-dashboard";
    }


    // ================= VIEW NOTES =================

    @GetMapping("/student/notes")
    public String viewNotes(Model model) {

        model.addAttribute(
                "notesList",
                notesService.getAllNotes()
        );

        return "student-notes";
    }@GetMapping("/student/test")
    @ResponseBody
    public String studentTest() {
        return "Student Controller Working";
    }


    // ================= STUDENT DOWNLOAD =================

    // ================= STUDENT DOWNLOAD / VIEW =================

    @GetMapping("/student/download/{fileName:.+}")
    public ResponseEntity<Resource> downloadFile(
            @PathVariable String fileName) throws Exception {

        String uploadDir =
                System.getProperty("user.dir")
                        + "/uploads";

        Path filePath =
                Paths.get(uploadDir)
                        .resolve(fileName)
                        .normalize();

        Resource resource =
                new UrlResource(filePath.toUri());

        if (!resource.exists() || !resource.isReadable()) {

            System.out.println(
                    "FILE NOT FOUND: " + filePath
            );

            return ResponseEntity.notFound().build();
        }

        System.out.println(
                "FILE FOUND: " + filePath
        );

        String contentType;

        String lowerFileName =
                fileName.toLowerCase();

        if (lowerFileName.endsWith(".pdf")) {

            contentType = "application/pdf";

        } else if (lowerFileName.endsWith(".jpg")
                || lowerFileName.endsWith(".jpeg")) {

            contentType = "image/jpeg";

        } else if (lowerFileName.endsWith(".png")) {

            contentType = "image/png";

        } else {

            contentType = "application/octet-stream";
        }

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_TYPE,
                        contentType
                )
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=\""
                                + resource.getFilename()
                                + "\""
                )
                .body(resource);
    }

}