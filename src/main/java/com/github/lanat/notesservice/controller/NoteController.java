package com.github.lanat.notesservice.controller;

import com.github.lanat.notesservice.dto.CreateNoteDto;
import com.github.lanat.notesservice.dto.ResponseNoteDto;
import com.github.lanat.notesservice.dto.UpdateNoteDto;
import com.github.lanat.notesservice.entity.Note;
import com.github.lanat.notesservice.mapper.NoteMapper;
import com.github.lanat.notesservice.service.NoteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RequiredArgsConstructor
@RestController
@RequestMapping(path = "notes")
public class NoteController {
    private final NoteMapper noteMapper;
    private final NoteService noteService;

    @PostMapping(path = "/create")
    public ResponseEntity<ResponseNoteDto> create(
            @Valid @RequestBody CreateNoteDto createNoteDto) {
        Note saved = noteService.create(noteMapper.toEntity(createNoteDto));
        ResponseNoteDto responseNoteDto = noteMapper.toResponse(saved);
        return ResponseEntity.created(URI.create(saved.getId().toString()))
                .body(responseNoteDto);
    }

    @GetMapping(path = "/read/{id}")
    public ResponseEntity<ResponseNoteDto> read(@PathVariable long id) {
        return noteService.read(id)
                .map(note -> ResponseEntity.ok(noteMapper.toResponse(note)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping(path = "/update/{id}")
    public ResponseEntity<ResponseNoteDto> update(
            @PathVariable long id,
            @Valid @RequestBody UpdateNoteDto updateNoteDto) {
        Note updated = noteService.update(id, noteMapper.toEntity(updateNoteDto));
        return ResponseEntity.ok(noteMapper.toResponse(updated));
    }

    @DeleteMapping(path = "/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        noteService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
