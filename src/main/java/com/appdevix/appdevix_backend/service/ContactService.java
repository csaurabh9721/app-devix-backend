package com.appdevix.appdevix_backend.service;

import com.appdevix.appdevix_backend.entity.ContactMessage;
import com.appdevix.appdevix_backend.repository.ContactRepository;
import org.springframework.stereotype.Service;

@Service
public class ContactService {

    private final ContactRepository repository;
    private final EmailService emailService;

    public ContactService(ContactRepository repository, EmailService emailService) {
        this.repository = repository;
        this.emailService = emailService;
    }

    public void saveContact(ContactMessage request) {
        ContactMessage message = new ContactMessage();
        message.setName(request.getName());
        message.setEmail(request.getEmail());
        message.setPhone(request.getPhone());
        message.setSubject(request.getSubject());
        message.setMessage(request.getMessage());
        repository.save(message);
        emailService.notifyAdmin(request);

    }
}

