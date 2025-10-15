package com.example.Portfolio.Controller;


import com.example.Portfolio.Model.ContactForm;
import com.example.Portfolio.Service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*") // allows your frontend to call this API
@RestController
@RequestMapping("/api/contact")
public class ContactController {
    @Autowired
    private EmailService emailService;

    @PostMapping
    public String sendContactForm(@RequestBody ContactForm form) {
        try {
            emailService.sendMail(form);
            return "Message sent successfully!";
        } catch (Exception e) {
            e.printStackTrace();
            return "Failed to send message!";
        }
    }
}
