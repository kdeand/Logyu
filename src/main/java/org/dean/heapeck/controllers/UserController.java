package org.dean.heapeck.controllers;

import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.dean.heapeck.dto.UserRequest;
import org.dean.heapeck.dto.UserResponse;
import org.dean.heapeck.repositories.UserRepository;
import org.dean.heapeck.services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        List<UserResponse> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/api/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id){
        UserResponse user = userService.getUserById(id);

        if(user == null) {
            ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(user);
    }

    @PostMapping
    public ResponseEntity<UserResponse> createUser(@RequestBody @Valid UserRequest user){
        UserResponse createdUser = userService.createUser(user);

        return ResponseEntity.status(201).body(createdUser);

    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(@PathVariable Long id, UserRequest user) {
        UserResponse updatedUser = userService.updateUser(id, user);

        if (updatedUser == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedUser);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id, UserRequest user) {
        boolean deleted = userService.deleteUser(id);

        if(!deleted) {
            ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
