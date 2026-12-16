package org.dean.heapeck.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.dean.heapeck.entities.Project;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Setter
@Getter
public class EntryRequest {
    @NotNull
    private Long project; //name
    private String title;
    private String description;
    private String photo_url;
    //still unsure if this is conventional
    private LocalDateTime created_at;
    private LocalDateTime updated_at;
}
