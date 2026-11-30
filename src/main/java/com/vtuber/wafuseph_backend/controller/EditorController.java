package com.vtuber.wafuseph_backend.controller;

import java.util.Map;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vtuber.wafuseph_backend.DTO.AnnouncementRequest;
import com.vtuber.wafuseph_backend.service.AnnouncementService;

import jakarta.validation.Valid;
@RestController 
@RequestMapping("/api/editor")
public class EditorController {

    private final AnnouncementService announcementService;

    public EditorController(AnnouncementService announcementService){
        this.announcementService = announcementService;
    }

    @PutMapping("/announcement/update/{id}")
    public ResponseEntity<?> postAnnouncement(@Valid @RequestBody AnnouncementRequest announcementRequest , @PathVariable UUID id) {

        boolean updated = announcementService.updateAnnouncement(announcementRequest, id);


        if(updated){
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("message" , "Announcement updated successfully"));
        }
        
          return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("message" , "Announcement post failed" ));
    }




}
