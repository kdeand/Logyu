package org.dean.heapeck.Auth;

import org.dean.heapeck.Auth.dto.LoginRequest;
import org.dean.heapeck.Auth.dto.LoginResponse;
import org.dean.heapeck.Auth.dto.SignupRequest;
import org.dean.heapeck.dto.UserResponse;
import org.dean.heapeck.entities.User;
import org.dean.heapeck.enums.Role;
import org.dean.heapeck.repositories.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }


    //toResponse
    UserResponse toResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail()
        );
    }

    //hashpassword
    public UserResponse signUp(SignupRequest request){
        if(userRepository.findByEmail(request.getEmail()).isPresent()) {
            return null;
        }

        User newUser = new User();

        newUser.setUsername(request.getUsername());
        newUser.setEmail(request.getEmail());
        String hashedPassword = passwordEncoder.encode(request.getPassword());
        newUser.setPassword(hashedPassword);
        User user = userRepository.save(newUser);

        return toResponse(user);
    }

    //todo: fix null
    public LoginResponse login(LoginRequest request) {
        if(userRepository.findByEmail(request.getEmail()).isEmpty()){
            return null;
        }

        User user = userRepository.findByEmail(request.getEmail()).orElse(null);

        if(user == null) {
            return null;
        }

        boolean passwordMatches = passwordEncoder.matches(request.getPassword(), user.getPassword());
        if(!passwordMatches) {
            return null;
        }

        String token = jwtService.generateToken(user);

        return new LoginResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                token
        );
    }
}
