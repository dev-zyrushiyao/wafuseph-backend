package com.vtuber.wafuseph_backend.controller;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.vtuber.wafuseph_backend.DTO.AnnouncementRequest;
import com.vtuber.wafuseph_backend.model.Announcement;
import com.vtuber.wafuseph_backend.model.UserAccount;
import com.vtuber.wafuseph_backend.model.constants.Role;
import com.vtuber.wafuseph_backend.service.AnnouncementService;
import com.vtuber.wafuseph_backend.service.UserAccountService;

import jakarta.validation.Valid;






@RestController 
@RequestMapping("/api/admin")
public class AdminController {
    
    private final AnnouncementService announcementService;
    private final UserAccountService userAccountService;

    public AdminController(AnnouncementService announcementService, UserAccountService userAccountService){
        this.announcementService = announcementService;
        this.userAccountService = userAccountService;
    }

    @PostMapping(value="/announcement/post" , consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> postAnnouncement(@Valid @RequestPart("announcementData") AnnouncementRequest announcementRequest , @RequestPart(value = "file", required = false) Optional<MultipartFile> file ) throws IOException{

        boolean posted = announcementService.createAnnouncement(announcementRequest , file);

        if(posted){
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("message" , "Announcement posted successfully"));
        }
        
          return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("message" , "Announcement post failed" ));
    }

    @DeleteMapping("/announcement/delete/{id}")
    public ResponseEntity<Void> deleteAnnouncement(@PathVariable UUID id) {
        
        Optional<Announcement> searchedAnnouncement = announcementService.getAnnouncementById(id);
        if (searchedAnnouncement.isEmpty()) {
        return ResponseEntity.notFound().build();
        }

    announcementService.deleteAnnouncement(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/view/users")
    public ResponseEntity<List<UserAccount>> getAllUsers() {
        List<UserAccount> users = userAccountService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @PutMapping("/update/role/user/{id}")
    public ResponseEntity<Void> updateUserRole(@PathVariable UUID id, @RequestBody Role role) {
        userAccountService.updateRole(id, role);
        return ResponseEntity.noContent().build();
    }
    
}
