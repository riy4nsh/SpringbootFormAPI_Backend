package com.example.onlinecontactform.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.onlinecontactform.model.Contact;
import com.example.onlinecontactform.repository.ContactRepository;

@CrossOrigin(origins = "*") // ye allow krega online plateform ke frontend ko
@RestController
@RequestMapping("/api/contact")
public class ContactController {

    @Autowired
    private ContactRepository contactRepository;

    @PostMapping
    public Contact saveContact(@RequestBody Contact contact) {
        return contactRepository.save(contact);
    }

    @GetMapping
    public java.util.List<Contact> getAllContacts() {
        return contactRepository.findAll();
    }
}
