package com.learninone.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.learninone.entity.Feedback;
import com.learninone.service.FeedbackService;

@Controller
public class FeedbackController {

    @Autowired
    private FeedbackService feedbackService;

    // Show Feedback Page
    @GetMapping("/student/feedback")
    public String feedbackPage(Model model) {

        model.addAttribute("feedback", new Feedback());

        return "feedback";
    }

    // Submit Feedback
    @PostMapping("/student/feedback")
    public String submitFeedback(
            @ModelAttribute Feedback feedback,
            Model model) {

        feedbackService.saveFeedback(feedback);

        model.addAttribute(
                "success",
                "Feedback submitted successfully!"
        );

        model.addAttribute(
                "feedback",
                new Feedback()
        );

        return "feedback";
    }

    // View All Feedback
    @GetMapping("/feedback/all")
    public String viewAllFeedback(Model model) {

        model.addAttribute(
                "feedbackList",
                feedbackService.getAllFeedback()
        );

        return "feedback-list";
    }
}