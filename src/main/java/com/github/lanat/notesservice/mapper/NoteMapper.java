package com.github.lanat.notesservice.mapper;

import com.github.lanat.notesservice.dto.CreateNoteDto;
import com.github.lanat.notesservice.dto.ResponseNoteDto;
import com.github.lanat.notesservice.dto.UpdateNoteDto;
import com.github.lanat.notesservice.entity.Note;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface NoteMapper {

    ResponseNoteDto toResponse(Note note);

    Note toEntity(CreateNoteDto createNoteDto);

    Note toEntity(UpdateNoteDto updateNoteDto);

}
