package com.appdevix.appdevix_backend.service;

import com.appdevix.appdevix_backend.entity.ContactMessage;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Async
    public void notifyAdmin(ContactMessage request) {

        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo("appdevix.solution@gmail.com");
        mail.setSubject("📩 New Client Inquiry – AppDevix");
        mail.setText("""
                New contact received:
                
                Name: %s
                Email: %s
                Phone: %s
                Subject: %s
                
                Message:
                %s
                """.formatted(
                request.getName(),
                request.getEmail(),
                request.getPhone(),
                request.getSubject(),
                request.getMessage()
        ));

        mailSender.send(mail);
    }
}
