package com.example.prototypeapp.controller;

import com.example.prototypeapp.model.UserProfile;
import com.example.prototypeapp.repository.UserProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller; // Use @Controller for web pages (HTML/Thymeleaf)
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.prototypeapp.exception.ResourceNotFoundException;
@Controller
public class ProfileController {

    // Spring injects the repository instance for database operations
    @Autowired
    private UserProfileRepository repository;

    /**
     * GET /profile/create
     * Displays the empty form to the user.
     */
    @GetMapping("/profile/create")
    public String showCreateForm(Model model) {
        // Adds an empty UserProfile object to the Model, which Thymeleaf binds to the form.
        model.addAttribute("profile", new UserProfile());
        return "profile-form"; // Renders src/main/resources/templates/profile-form.html
    }

    /**
     * POST /profile/save
     * Handles the submitted form data and saves it to the database.
     */
    @PostMapping("/profile/save")
    public String saveProfile(@ModelAttribute UserProfile profile) {
        // The @ModelAttribute annotation automatically populates the UserProfile object
        // with data from the submitted form fields (name, email, bio).

        // 1. Save the profile to the MySQL database
        UserProfile savedProfile = repository.save(profile);

        // 2. Redirect to the dedicated welcome/thank-you page, passing the name as a query parameter
        return "redirect:/profile/welcome?name=" + savedProfile.getName();
    }

    /**
     * GET /profile/welcome
     * Handles the redirect from /profile/save and renders the welcome page.
     * It extracts the 'name' from the URL query parameter.
     */
    @GetMapping("/profile/welcome") // <-- LINE 1: New mapping
    public String welcomePage(@RequestParam(required = false) String name, Model model) { // <-- LINE 2: New method signature
        model.addAttribute("name", name);
        return "profile-welcome"; // Renders src/main/resources/templates/profile-welcome.html
    }

    /**
     * GET /profile/view?id={id}
     * Retrieves and displays a saved profile.
     */
    @GetMapping("/profile/view")
    public String viewProfile(@RequestParam Long id, Model model) {
        // Find the profile by ID, or throw the new, clean custom exception.
        UserProfile profile = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Profile not found with ID: " + id));

        model.addAttribute("profile", profile);
        return "profile-view"; // Renders src/main/resources/templates/profile-view.html

    }

}