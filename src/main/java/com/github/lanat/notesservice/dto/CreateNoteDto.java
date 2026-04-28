package com.github.lanat.notesservice.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateNoteDto {
    @NotBlank(message = "Required field!")
    private String title;
    private String content;
    private Set<String> tags = new HashSet<>();
}
