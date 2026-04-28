package com.github.lanat.notesservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateNoteDto {
    private Long id;
    private String title;
    private String content;
}
