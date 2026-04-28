package com.github.lanat.notesservice.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Data
@Entity
@NoArgsConstructor
public class Note {
    @Id @GeneratedValue
    private Long id;

    @NotBlank
    private String title;

    private String content;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @ElementCollection
    @CollectionTable(name = "note_tags")
    @Column(name = "tag")
    private Set<String> tags = new HashSet<>();
}
