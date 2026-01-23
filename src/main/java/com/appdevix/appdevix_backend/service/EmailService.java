package com.appdevix.appdevix_backend.service;

import com.appdevix.appdevix_backend.entity.ContactMessage;
import com.resend.Resend;
import com.resend.services.emails.model.SendEmailRequest;
import org.springframework.beans.factory.annotation.Value;

import org.springframework.stereotype.Service;

@Service
public class EmailService {
    private final Resend resendClient;

    public EmailService(@Value("${RESEND_API_KEY}") String apiKey) {
        this.resendClient = new Resend(apiKey);
    }

    public void notifyAdmin(ContactMessage req) {
        try {
            SendEmailRequest request = SendEmailRequest.builder()
                    .from("onboarding@resend.dev")
                    .to("appdevix.solution@gmail.com")
                    .subject("📩 New Client Inquiry – AppDevix")
                    .text("""
                                    New contact received:
                                    
                                    Name: %s
                                    Email: %s
                                    Phone: %s
                                    Subject: %s
                                    
                                    Message:
                                    %s
                                    """.formatted(
                                    req.getName(),
                                    req.getEmail(),
                                    req.getPhone(),
                                    req.getSubject(),
                                    req.getMessage()
                            )
                    )

                    .build();

            resendClient.emails().send(request);
           // sendUserConfirmation(req);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // 🔹 AUTO CONFIRMATION MAIL TO USER
    private void sendUserConfirmation(ContactMessage req) {

        SendEmailRequest userMail = SendEmailRequest.builder()
                .from("onboarding@resend.dev")
                .to(req.getEmail()) // USER EMAIL
                .subject("✅ We received your message – AppDevix")
                .text("""
                        Hi %s,
                        
                        Thanks for contacting AppDevix 🙌
                        We have received your message and our team
                        will get back to you shortly.
                        
                        Regards,
                        AppDevix Team
                        """.formatted(req.getName()))
                .build();

        resendClient.emails().send(userMail);
    }

//    private final JavaMailSender mailSender;
//
//    public EmailService(JavaMailSender mailSender) {
//        this.mailSender = mailSender;
//    }
//
//    @Async
//    public void notifyAdmin(ContactMessage request) {
//
//        SimpleMailMessage mail = new SimpleMailMessage();
//        mail.setTo("appdevix.solution@gmail.com");
//        mail.setSubject("📩 New Client Inquiry – AppDevix");
//        mail.setText("""
//                New contact received:
//
//                Name: %s
//                Email: %s
//                Phone: %s
//                Subject: %s
//
//                Message:
//                %s
//                """.formatted(
//                request.getName(),
//                request.getEmail(),
//                request.getPhone(),
//                request.getSubject(),
//                request.getMessage()
//        ));
//
//        mailSender.send(mail);
//    }
}
