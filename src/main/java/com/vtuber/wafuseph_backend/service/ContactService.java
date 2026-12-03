package com.vtuber.wafuseph_backend.service;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import static org.springframework.util.StringUtils.hasText;

import com.vtuber.wafuseph_backend.DTO.ContactRequest;
import com.vtuber.wafuseph_backend.DTO.ContactResponse;
import com.vtuber.wafuseph_backend.model.Contact;
import com.vtuber.wafuseph_backend.repository.ContactRepo;

@Service 
public class ContactService {
    
    private final ContactRepo contactRepo;

    public ContactService(ContactRepo contactRepo){
        this.contactRepo = contactRepo;
    }

    public List<ContactResponse> getContacts() {
        Sort sort = Sort.by(Sort.Direction.DESC, "createdAt");
        List<Contact> contacts = contactRepo.findAll(sort);


        return contacts.stream()
                .map(contact -> new ContactResponse(
                        contact.getId(),
                        contact.getEmail(),
                        contact.getSenderName(),
                        contact.getMessage(),
                        contact.getCreatedAt()
                ))
                .toList();
    }

    public boolean saveContact(ContactRequest contactRequest){
        if(contactRequest == null || !hasText(contactRequest.email()) || !hasText(contactRequest.senderName()) || !hasText(contactRequest.message())) {
            return false;
        }

        Contact contact = new Contact();
        contact.setEmail(contactRequest.email().trim());
        contact.setMessage(contactRequest.message().trim());
        contact.setSenderName(contactRequest.senderName().trim());
        
        contactRepo.save(contact);

        return true;
    }
}
