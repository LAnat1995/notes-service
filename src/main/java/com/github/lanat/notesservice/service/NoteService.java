package com.github.lanat.notesservice.service;

import com.github.lanat.notesservice.entity.Note;
import com.github.lanat.notesservice.exception.NoteNotFoundException;
import com.github.lanat.notesservice.repository.NoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class NoteService {
    private final NoteRepository noteRepository;

    @Transactional
    public Note create(Note note) {
        return noteRepository.save(note);
    }

    @Transactional(readOnly = true)
    public Optional<Note> read(long id) {
        return noteRepository.findById(id);

    }

    @Transactional(readOnly = true)
    public List<Note> readAllByTag(String tag) {
        return tag != null ? noteRepository.findByTagsContaining(tag) : noteRepository.findAll();
    }

    @Transactional
    public Note update(long id, Note updatedNote) {
        Note note = noteRepository.findById(id)
                .orElseThrow(() -> new NoteNotFoundException(id));

        note.setTitle(updatedNote.getTitle());
        note.setContent(updatedNote.getContent());
        note.setTags(updatedNote.getTags());

        return noteRepository.save(note);
    }

    @Transactional
    public void delete(long id) {
        noteRepository.deleteById(id);
    }
}
