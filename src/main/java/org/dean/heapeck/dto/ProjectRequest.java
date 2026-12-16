package org.dean.heapeck.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.dean.heapeck.entities.User;

@Getter
@Setter
public class ProjectRequest {

    @NotBlank
    private String name;

    private String description;
}
