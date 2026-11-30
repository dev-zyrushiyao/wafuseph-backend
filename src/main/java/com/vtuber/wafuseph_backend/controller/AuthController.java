package com.vtuber.wafuseph_backend.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vtuber.wafuseph_backend.model.Announcement;
import com.vtuber.wafuseph_backend.service.AnnouncementService;

@RestController 
@RequestMapping ("/api/auth/view")
public class AuthController {

    private final AnnouncementService announcementService;

    public AuthController(AnnouncementService announcementService){
        this.announcementService = announcementService;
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

    
}
