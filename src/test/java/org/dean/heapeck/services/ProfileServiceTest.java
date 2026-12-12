package org.dean.heapeck.services;

import org.dean.heapeck.dto.ProfileResponse;
import org.dean.heapeck.entities.Profile;
import org.dean.heapeck.repositories.ProfileRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.mock.MockType;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProfileServiceTest {

    @Mock
    private ProfileRepository profileRepository;

    @InjectMocks
    private ProfileService profileService;

    @Test
    void getAllProfiles_returnProfileResponses() {
        Profile profile = new Profile();
        profile.setDisplayName("kdeand");

        when(profileRepository.findAll()).thenReturn(List.of(profile));

        List<ProfileResponse> result = profileService.getAllProfiles();

        assertEquals(1, result.size());
        assertEquals("kdeand", result.get(0).getDisplay_name());
    }

    @Test
    void getAllProfiles_returnEmptyList_whenNoUsersExist() {
        when(profileRepository.findAll()).thenReturn(List.of());
        List<ProfileResponse> result = profileService.getAllProfiles();
        assertTrue(result.isEmpty());
    }
}
