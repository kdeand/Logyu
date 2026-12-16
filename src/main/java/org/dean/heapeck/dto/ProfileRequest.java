package org.dean.heapeck.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.dean.heapeck.entities.User;

@Getter
@Setter
public class ProfileRequest {

    @NotBlank
    private User userId;

    @NotBlank
    private String displayName;

    @NotNull
    private String bio;

    @NotBlank
    private String avatarUrl;


}