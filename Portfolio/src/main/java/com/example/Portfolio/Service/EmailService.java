package com.example.Portfolio.Service;

import com.example.Portfolio.Model.ContactForm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service

public class EmailService {
    @Autowired
    private JavaMailSender mailSender;

    public void sendMail(ContactForm form) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo("surajguptha03@gmail.com"); // Where you want to receive the form details
        message.setSubject("New Message from Portfolio: " + form.getSubject());
        message.setText("Name: " + form.getName() + "\n"
                + "Email: " + form.getEmail() + "\n\n"
                + "Message:\n" + form.getMessage());

        mailSender.send(message);
    }
}
