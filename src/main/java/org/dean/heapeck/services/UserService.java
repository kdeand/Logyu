package org.dean.heapeck.services;

import org.dean.heapeck.dto.UserRequest;
import org.dean.heapeck.dto.UserResponse;
import org.dean.heapeck.entities.User;
import org.dean.heapeck.exceptions.UserNotFoundException;
import org.dean.heapeck.repositories.UserRepository;
import org.springframework.stereotype.Service;
// import org.dean.heapeck.dto.UserRequest;
import java.util.List;


@Service

public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    //getAllUser
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream().map(this::toResponse).toList();
    }

    public UserResponse toResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getEmail(),
                user.getUsername()
        );
    }

    //create user
    public UserResponse createUser(UserRequest request) {
        User user = new User();

        user.setEmail(request.getEmail());
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());

        User savedUser = userRepository.save(user);

        return toResponse(savedUser);

    }

    //getUserById
    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found with this ID: " + id));
        return toResponse(user);
    }

    //updateUser
    public UserResponse updateUser(Long id, UserRequest request){
        User existingUser = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found with this ID: " + id));

        existingUser.setUsername(request.getUsername());
        existingUser.setPassword(request.getPassword());
        existingUser.setEmail(request.getEmail());

        User updatedUser = userRepository.save(existingUser);

        return toResponse(updatedUser);
    }

    //deleteUser
    public boolean deleteUser(Long id) {
        if(!userRepository.existsById(id)){
            return false;
        }
        userRepository.deleteById(id);
        return true;
    }
}
