package org.dean.heapeck.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import org.dean.heapeck.entities.User;

@Getter
@Setter
public class ProjectRequest {

    @NotBlank
    private User user;

    @NotBlank
    private String name;

    private String description;
}
