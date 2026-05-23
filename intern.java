package com.example.contactform;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:3000") // restrict to your frontend origin
public class ContactController {

    // DTO class for form data
    public static class ContactForm {
        private String name;
        private String email;
        private String message;

        // Getters and setters
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }

        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
    }

    @PostMapping("/contact")
    public ResponseEntity<String> getFormData(@RequestBody ContactForm form) {
        // Use logging in real apps
        System.out.println("===== FORM DATA =====");
        System.out.println("Name : " + form.getName());
        System.out.println("Email : " + form.getEmail());
        System.out.println("Message : " + form.getMessage());

        return ResponseEntity.ok("Message Sent Successfully!");
    }
}
