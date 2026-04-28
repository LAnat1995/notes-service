package com.github.lanat.notesservice.exception;

public class NoteNotFoundException extends RuntimeException {
    public NoteNotFoundException(Long id) {
        super("Note with id %d not found".formatted(id));
    }
}
