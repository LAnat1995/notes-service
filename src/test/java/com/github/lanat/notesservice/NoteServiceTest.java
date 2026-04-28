package com.github.lanat.notesservice;

import com.github.lanat.notesservice.entity.Note;
import com.github.lanat.notesservice.repository.NoteRepository;
import com.github.lanat.notesservice.service.NoteService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class NoteServiceTest {
    @Mock private NoteRepository repository;
    @InjectMocks private NoteService service;

    @Test
    void create_savesNote() {
        Note note = new Note();
        note.setTitle("NoteTitle");
        service.create(note);
        verify(repository).save(note);
    }

    @Test
    void read_returnsNote() {
        Note note = new Note();
        note.setTitle("NoteTitle");
        when(repository.findById(1L)).thenReturn(Optional.of(note));
        assertEquals("NoteTitle", service.read(1L).orElseThrow().getTitle());
    }

    @Test
    void delete_callsDelete() {
        service.delete(1L);
        verify(repository).deleteById(1L);
    }
}
