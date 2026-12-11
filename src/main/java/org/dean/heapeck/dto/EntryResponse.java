package org.dean.heapeck.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class EntryResponse {
    private Long id;
    private Long project_id;
    private Integer entryNumber;
    private String title;
    private String description;
    private String photo_url;
    private LocalDateTime created_at; //maybe a different type of date? Will edit na lang, im just doing functionalities for the moment being
}
