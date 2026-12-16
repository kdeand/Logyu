package org.dean.heapeck.services;


import jakarta.transaction.Transactional;
import org.dean.heapeck.dto.ProfileRequest;
import org.dean.heapeck.dto.ProfileResponse;
import org.dean.heapeck.entities.Profile;
import org.dean.heapeck.entities.User;
import org.dean.heapeck.exceptions.ProfileNotFoundException;
import org.dean.heapeck.exceptions.UserNotFoundException;
import org.dean.heapeck.repositories.ProfileRepository;
import org.dean.heapeck.repositories.UserRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.nio.file.AccessDeniedException;
import java.util.List;

@Service
public class ProfileService {

    private final ProfileRepository profileRepository;
    private final UserRepository userRepository;

    public ProfileService(ProfileRepository profileRepository, UserRepository userRepository) {
        this.profileRepository = profileRepository;
        this.userRepository = userRepository;
    }

    public ProfileResponse toResponse (Profile profile) {
        return new ProfileResponse(
                profile.getId(),
                profile.getUser(),
                profile.getDisplayName(),
                profile.getBio(),
                profile.getAvatarUrl()
        );
    }

    private User getCurrentUser() {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();
        return (User) authentication.getPrincipal();
    }

    //get all
    public List<ProfileResponse> getAllProfiles(){
        return profileRepository.findAll().stream().map(this::toResponse).toList();
    }

    //getbyid
    @PreAuthorize("hasRole('ADMIN')")
    public ProfileResponse getProfileById(Long id) {
        Profile profile = profileRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found with ID: " + id));
        return toResponse(profile);
    }

    //createProfile
    @Transactional
    public ProfileResponse createProfile(ProfileRequest request) {
        User user = userRepository.findById(request.getUserId().getId()).orElseThrow(() -> new UserNotFoundException("User not found with ID: " + request.getUserId()));

        if(profileRepository.existsByUser(user)) {
            throw new IllegalStateException("Profile already exists for this user");
        }

        Profile profile = new Profile();

        profile.setUser(user);
        profile.setDisplayName(request.getDisplayName());
        profile.setBio(request.getBio());
        profile.setAvatarUrl(request.getAvatarUrl());

        Profile savedProfile = profileRepository.save(profile);
        return toResponse(savedProfile);
    }

    //updateProfile
    public ProfileResponse updateProfile(Long id, ProfileRequest request) throws AccessDeniedException {
        Profile existingProfile = profileRepository.findById(id).orElseThrow(() -> new ProfileNotFoundException("Profile not found with this id: "));

        User currentUser = getCurrentUser();

        if(!existingProfile.getUser().getId().equals(currentUser.getId())){
            throw new AccessDeniedException(
                    "You cannot edit another user's profile");
        }

        existingProfile.setDisplayName(request.getDisplayName());
        existingProfile.setBio(request.getBio());
        existingProfile.setAvatarUrl(request.getAvatarUrl());

        Profile savedProfile = profileRepository.save(existingProfile);
        return toResponse(savedProfile);
    }
    //deleteProfile

    public boolean deleteProfile(Long id) throws AccessDeniedException {

        Profile existingProfile = profileRepository.findById(id).orElseThrow(() -> new ProfileNotFoundException("Profile not found with this id: " + id));
        User currentUser = getCurrentUser();
        if(!profileRepository.existsByUserId(id)) {
            return false;
        }

        if(!existingProfile.getUser().getId().equals(currentUser.getId())){
            throw new AccessDeniedException(
                    "You cannot edit another user's profile");
        }

        profileRepository.deleteById(id);
        return true;
    }
}
