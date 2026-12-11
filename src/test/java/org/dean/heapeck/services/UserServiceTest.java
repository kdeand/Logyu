package org.dean.heapeck.services;

import org.dean.heapeck.dto.UserResponse;
import org.dean.heapeck.entities.User;
import org.dean.heapeck.repositories.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void getAllUsers_returnsUserResponses() {
        // Arrange
        User user = new User();
        user.setUsername("Dean");

        when(userRepository.findAll()).thenReturn(List.of(user));

        // Act
        List<UserResponse> result = userService.getAllUsers();

        // Assert
        assertEquals(1, result.size());
        assertEquals("Dean", result.get(0).getUsername());
    }

    @Test
    void getAllUsers_returnsEmptyList_whenNoUsersExist() {
        when(userRepository.findAll()).thenReturn(List.of());
        List<UserResponse> result = userService.getAllUsers();
        assertTrue(result.isEmpty());
    }


}

