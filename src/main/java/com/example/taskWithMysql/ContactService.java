package com.example.taskWithMysql;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ContactService {

    @Autowired
    private ContactRepository repository;

    public Page<Contact> getContacts(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Contact createContact(Contact contact) {
        return repository.save(contact);
    }

    public Contact getContactById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contact not found"));
    }

    public Contact updateContact(Long id, Contact updated) {
        Contact contact = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contact not found"));

        contact.setName(updated.getName());
        contact.setEmail(updated.getEmail());
        contact.setMessage(updated.getMessage());

        return repository.save(contact);
    }

    public void deleteContact(Long id) {
        repository.deleteById(id);
    }
}