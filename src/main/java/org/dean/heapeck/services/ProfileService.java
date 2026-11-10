package org.dean.heapeck.services;


import org.dean.heapeck.dto.ProfileRequest;
import org.dean.heapeck.dto.ProfileResponse;
import org.dean.heapeck.entities.Profile;
import org.dean.heapeck.entities.User;
import org.dean.heapeck.repositories.ProfileRepository;
import org.dean.heapeck.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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
        Profile profile = profileRepository.findById(id).orElse(null);

        if(profile==null){
            return null;
        }

        return toResponse(profile);
    }

    public ProfileResponse createProfile(ProfileRequest request) {
        User user = userRepository.findById(request.getUserId()).orElse(null);

        if(profileRepository.existsByUser(user)){
            return null;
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
    public ProfileResponse updateProfile(Long id, ProfileRequest request) {
        User user = userRepository.findById(request.getUserId()).orElse(null);

        if(profileRepository.existsByUser(user)){
            return null;
        }

        Profile profile = new Profile();

        profile.setUser(user);
        profile.setDisplayName(request.getDisplayName());
        profile.setBio(request.getBio());
        profile.setAvatarUrl(request.getAvatarUrl());

        Profile savedProfile = profileRepository.save(profile);
        return toResponse(savedProfile);
    }
    //deleteProfile
}
