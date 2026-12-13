package org.dean.heapeck.controllers;

import jakarta.validation.Valid;
import org.dean.heapeck.dto.ProfileRequest;
import org.dean.heapeck.dto.ProfileResponse;
import org.dean.heapeck.services.ProfileService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.AccessDeniedException;
import java.util.List;

@RestController
@RequestMapping("/api/profiles")
public class ProfileController {
    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @GetMapping
    public ResponseEntity<List<ProfileResponse>> Profiles() {
        List<ProfileResponse> profiles = profileService.getAllProfiles();
        return ResponseEntity.ok(profiles);
    }

    @GetMapping("/api/{id}")
    public ResponseEntity<ProfileResponse> getProfileById(@PathVariable Long id){
        ProfileResponse profile = profileService.getProfileById(id);

        if(profile == null) {
            ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(profile);
    }

    @PostMapping
    public ResponseEntity<ProfileResponse> createProfile(@RequestBody @Valid ProfileRequest profile){
        ProfileResponse createdProfile = profileService.createProfile(profile);

        return ResponseEntity.status(201).body(createdProfile);

    }

    @PutMapping("/{id}")
    public ResponseEntity<ProfileResponse> updateProfile(@PathVariable Long id, ProfileRequest profile) throws AccessDeniedException {
        ProfileResponse updatedProfile = profileService.updateProfile(id, profile);

        if (updatedProfile == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedProfile);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProfile(@PathVariable Long id, ProfileRequest profile) throws AccessDeniedException {
        boolean deleted = profileService.deleteProfile(id);

        if(!deleted) {
            ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
