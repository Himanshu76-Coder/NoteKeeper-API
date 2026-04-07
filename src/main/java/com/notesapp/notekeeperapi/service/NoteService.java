package com.notesapp.notekeeperapi.service;

import com.notesapp.notekeeperapi.dto.NoteRequestDTO;
import com.notesapp.notekeeperapi.dto.NoteResponseDTO;

import java.util.List;

// Defines what operations the service must support
// The actual logic is in NoteServiceImpl
public interface NoteService {

    NoteResponseDTO createNote(NoteRequestDTO noteRequestDTO);

    List<NoteResponseDTO> getAllNotes();

    NoteResponseDTO getNoteById(Long id);

    NoteResponseDTO updateNote(Long id, NoteRequestDTO noteRequestDTO);

    void deleteNote(Long id);

    List<NoteResponseDTO> searchNotesByTitle(String keyword);

}
