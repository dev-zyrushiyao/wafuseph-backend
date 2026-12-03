package com.vtuber.wafuseph_backend.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vtuber.wafuseph_backend.DTO.ContactResponse;
import com.vtuber.wafuseph_backend.model.Announcement;
import com.vtuber.wafuseph_backend.service.AnnouncementService;
import com.vtuber.wafuseph_backend.service.ContactService;


@RestController 
@RequestMapping ("/api/auth/view")
public class AuthController {

    private final AnnouncementService announcementService;
    private final ContactService contactService;

    public AuthController(AnnouncementService announcementService, ContactService contactService){
        this.announcementService = announcementService;
        this.contactService = contactService;
    }

    @GetMapping("/announcements")
    public ResponseEntity<List<Announcement>> getAnnouncement() {
        //return [] or [...]
        List<Announcement> announcement = announcementService.getAnnouncements();
        return ResponseEntity.status(HttpStatus.OK).body(announcement);   
    }

    @GetMapping("/announcements/{id}")
    public ResponseEntity<Announcement> getAnnouncementByUUID(@PathVariable UUID id) {
        
        // Optional<Announcement> announcement = announcementService.getAnnouncementById(id);
        return announcementService.getAnnouncementById(id).map(ResponseEntity:: ok).orElseGet(()-> ResponseEntity.notFound().build());
    }

    @GetMapping("/contacts")
    public ResponseEntity<List<ContactResponse>> getContacts() {
        List<ContactResponse> contacts = contactService.getContacts();
        
        return ResponseEntity.status(HttpStatus.OK).body(contacts);
    }
    

    
}
