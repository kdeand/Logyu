package org.dean.heapeck.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.dean.heapeck.entities.User;

@Getter
@Setter
@AllArgsConstructor
public class ProfileResponse {
    private Long id;
    private User userId;
    private String display_name;
    private String bio;
    private String avatarUrl;
}