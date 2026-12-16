package org.dean.heapeck.Auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.web.bind.annotation.GetMapping;

@Getter
@AllArgsConstructor
//todo: remove username from login request
public class LoginRequest {
    @NotNull
    @Email
    private String email;

    @NotBlank
    private String username;

    @NotBlank
    private String password;

}
