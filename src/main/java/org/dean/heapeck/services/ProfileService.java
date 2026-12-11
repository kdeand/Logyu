package org.dean.heapeck.services;


import org.dean.heapeck.dto.ProfileRequest;
import org.dean.heapeck.dto.ProfileResponse;
import org.dean.heapeck.entities.Profile;
import org.dean.heapeck.entities.User;
import org.dean.heapeck.exceptions.UserNotFoundException;
import org.dean.heapeck.repositories.ProfileRepository;
import org.dean.heapeck.repositories.UserRepository;
import org.springframework.stereotype.Service;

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

    //get all
    public List<ProfileResponse> getAllProfiles(){
        return profileRepository.findAll().stream().map(this::toResponse).toList();
    }

    //getbyid

    public ProfileResponse getProfileById(Long id) {
        Profile profile = profileRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found with ID: " + id));
        return toResponse(profile);
    }

    //createProfile
    public ProfileResponse createProfile(ProfileRequest request) {
        User user = userRepository.findById(request.getUserId()).orElseThrow(() -> new UserNotFoundException("User not found with ID: " + request.getUserId()));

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
    //todo: change the logic here, it needs to be existing
    public ProfileResponse updateProfile(Long id, ProfileRequest request) {
        User user = userRepository.findById(request.getUserId()).orElseThrow(() -> new UserNotFoundException("User not found with ID: " + request.getUserId()));

        Profile profile = new Profile();

        profile.setUser(user);
        profile.setDisplayName(request.getDisplayName());
        profile.setBio(request.getBio());
        profile.setAvatarUrl(request.getAvatarUrl());

        Profile savedProfile = profileRepository.save(profile);
        return toResponse(savedProfile);
    }
    //deleteProfile

    public boolean deleteProfile(Long id) {
        if(!profileRepository.existsByUserId(id)) {
            return false;
        }

        profileRepository.deleteById(id);
        return true;
    }
}
