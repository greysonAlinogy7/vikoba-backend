package com.vikoba.vikoba_backend.controller;


import com.vikoba.vikoba_backend.entity.Profile;
import com.vikoba.vikoba_backend.repository.ProfileRepository;
import com.vikoba.vikoba_backend.service.impl.ProfileService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/profile")
public class ProfileController {
    private  final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }


    @PostMapping("/upload/{id}")
    public ResponseEntity<?> saveProfile(@PathVariable UUID id, @RequestBody Profile profile){
        Profile savedProfile = profileService.saveProfile(id, profile);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedProfile);
    }

    @GetMapping("/all")
    public  ResponseEntity<List<Profile>> getAllProfile(){
       List<Profile> myProfile = profileService.getAll();
        return ResponseEntity.status(HttpStatus.OK).body(myProfile);
    }
}
