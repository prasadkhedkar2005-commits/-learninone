package com.learninone.Controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.learninone.entity.Notes;
import com.learninone.entity.Teacher;
import com.learninone.repository.FeedbackRepository;
import com.learninone.repository.NotesRepository;
import com.learninone.repository.StudentRepository;
import com.learninone.repository.TeacherRepository;
import com.learninone.service.NotesService;
import com.learninone.service.TeacherService;

@Controller
public class TeacherController {

    @Autowired
    private TeacherService teacherService;

    @Autowired
    private NotesService notesService;

    @Autowired
    private NotesRepository notesRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private FeedbackRepository feedbackRepository;


    // =========================
    // TEACHER REGISTRATION
    // =========================

    @GetMapping("/teacher/register")
    public String teacherRegisterPage(Model model) {

        model.addAttribute("teacher", new Teacher());

        return "teacher-register";
    }


    @PostMapping("/teacher/register")
    public String registerTeacher(
            Teacher teacher,
            Model model) {

        if (teacherService.emailExists(teacher.getEmail())) {

            model.addAttribute(
                    "error",
                    "Email already exists!"
            );

            return "teacher-register";
        }

        teacherService.registerTeacher(teacher);

        model.addAttribute(
                "success",
                "Teacher Registration Successful!"
        );

        return "teacher-login";
    }


    // =========================
    // TEACHER LOGIN
    // =========================

    @GetMapping("/teacher/login")
    public String teacherLoginPage() {

        return "teacher-login";
    }


    @PostMapping("/teacher/login")
    public String teacherLogin(
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            Model model) {

        Teacher teacher =
                teacherService.login(email, password);

        if (teacher == null) {

            model.addAttribute(
                    "error",
                    "Invalid Email or Password!"
            );

            return "teacher-login";
        }

        model.addAttribute("teacher", teacher);

        return "teacher-dashboard";
    }


    // =========================
    // TEACHER DASHBOARD
    // =========================

    @GetMapping("/teacher/dashboard")
    public String teacherDashboard(Model model) {

        return "teacher-dashboard";
    }


    // =========================
    // UPLOAD NOTES PAGE
    // =========================

    @GetMapping("/teacher/upload")
    public String uploadPage() {

        return "upload-notes";
    }


    // =========================
    // UPLOAD NOTES
    // =========================

    @PostMapping("/teacher/upload")
    public String uploadNotes(
            @RequestParam("title") String title,
            @RequestParam("subject") String subject,
            @RequestParam("file") MultipartFile file,
            Model model) throws IOException {

        // Check file empty
        if (file.isEmpty()) {
            model.addAttribute("error", "Please select a file!");
            return "upload-notes";
        }

        // Get original filename
        String fileName = file.getOriginalFilename();

        if (fileName == null) {
            model.addAttribute("error", "Invalid file!");
            return "upload-notes";
        }

        // Check allowed file types
        String lowerFileName = fileName.toLowerCase();

        if (!(lowerFileName.endsWith(".pdf")
                || lowerFileName.endsWith(".jpg")
                || lowerFileName.endsWith(".jpeg")
                || lowerFileName.endsWith(".png"))) {

            model.addAttribute(
                    "error",
                    "Only PDF, JPG, JPEG and PNG files are allowed!"
            );

            return "upload-notes";
        }

        // Upload directory
        String uploadDir =
                System.getProperty("user.dir")
                        + File.separator
                        + "uploads";

        File dir = new File(uploadDir);

        if (!dir.exists()) {
            dir.mkdirs();
        }

        // Save file
        File destination = new File(dir, fileName);

        file.transferTo(destination);

        // Save details in database
        Notes notes = new Notes();

        notes.setTitle(title);
        notes.setSubject(subject);
        notes.setFileName(fileName);

        notesService.saveNotes(notes);

        return "redirect:/teacher/dashboard";
    }


    // =========================
    // VIEW NOTES
    // =========================

    @GetMapping("/teacher/notes")
    public String viewNotes(Model model) {

        model.addAttribute(
                "notesList",
                notesService.getAllNotes()
        );

        return "view-notes";
    }


    // =========================
    // DOWNLOAD NOTES
    // =========================

    @GetMapping("/teacher/download/{fileName:.+}")
    public ResponseEntity<Resource> downloadFile(
            @PathVariable String fileName)
            throws Exception {

        Path path = Paths.get(
                System.getProperty("user.dir"),
                "uploads",
                fileName
        );

        Resource resource =
                new UrlResource(path.toUri());

        if (!resource.exists()) {

            return ResponseEntity
                    .notFound()
                    .build();
        }

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\""
                                + resource.getFilename()
                                + "\""
                )
                .body(resource);
    }


    // =========================
    // TEACHER REPORTS
    // =========================

    @GetMapping("/teacher/reports")
    public String reports(Model model) {

        // Total Students
        long totalStudents =
                studentRepository.count();

        // Total Teachers
        long totalTeachers =
                teacherRepository.count();

        // Total Notes
        long totalNotes =
                notesRepository.count();

        // Total Feedback
        long totalFeedback =
                feedbackRepository.count();


        model.addAttribute(
                "totalStudents",
                totalStudents
        );

        model.addAttribute(
                "totalTeachers",
                totalTeachers
        );

        model.addAttribute(
                "totalNotes",
                totalNotes
        );

        model.addAttribute(
                "totalFeedback",
                totalFeedback
        );


        // Notes List
        model.addAttribute(
                "notesList",
                notesRepository.findAll()
        );


        return "teacher-reports";
    }


    // =========================
    // DELETE NOTES
    // =========================

    @GetMapping("/teacher/delete/{id}")
    public String deleteNote(
            @PathVariable Long id)
            throws IOException {

        Notes notes =
                notesService.getNoteById(id);

        if (notes != null) {

            String uploadDir =
                    System.getProperty("user.dir")
                            + File.separator
                            + "uploads";

            File file =
                    new File(
                            uploadDir,
                            notes.getFileName()
                    );

            if (file.exists()) {
                file.delete();
            }

            notesService.deleteNote(id);
        }

        return "redirect:/teacher/notes";
    }

}