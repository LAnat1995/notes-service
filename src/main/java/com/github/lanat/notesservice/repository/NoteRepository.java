package com.github.lanat.notesservice.repository;


import com.github.lanat.notesservice.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {
    List<Note> findByTagsContaining(String tag);
}
