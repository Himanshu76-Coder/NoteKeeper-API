package com.notesapp.notekeeperapi.service;

import com.notesapp.notekeeperapi.dto.NoteRequestDTO;
import com.notesapp.notekeeperapi.dto.NoteResponseDTO;
import com.notesapp.notekeeperapi.entity.Note;
import com.notesapp.notekeeperapi.exception.NoteNotFoundException;
import com.notesapp.notekeeperapi.repository.NoteRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

// Contains all the business logic for note operations
@Service
public class NoteServiceImpl implements NoteService {

    private final NoteRepository noteRepository;

    // Spring automatically injects NoteRepository here
    public NoteServiceImpl(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }


    @Override
    public NoteResponseDTO createNote(NoteRequestDTO noteRequestDTO) {

        Note note = new Note();
        note.setTitle(noteRequestDTO.getTitle());
        note.setContent(noteRequestDTO.getContent());

        // Set both timestamps to now when creating a new note
        note.setCreatedAt(LocalDateTime.now());
        note.setUpdatedAt(LocalDateTime.now());

        Note savedNote = noteRepository.save(note);

        return convertToResponseDTO(savedNote);
    }


    @Override
    public List<NoteResponseDTO> getAllNotes() {

        List<Note> allNotes = noteRepository.findAll();

        List<NoteResponseDTO> responseList = new ArrayList<>();

        for (Note note : allNotes) {
            responseList.add(convertToResponseDTO(note));
        }

        return responseList;
    }


    @Override
    public NoteResponseDTO getNoteById(Long id) {

        // Throw NoteNotFoundException if the note doesn't exist
        Note note = noteRepository.findById(id)
                .orElseThrow(() -> new NoteNotFoundException("No note found with id: " + id));

        return convertToResponseDTO(note);
    }


    @Override
    public NoteResponseDTO updateNote(Long id, NoteRequestDTO noteRequestDTO) {

        Note existingNote = noteRepository.findById(id)
                .orElseThrow(() -> new NoteNotFoundException("No note found with id: " + id));

        existingNote.setTitle(noteRequestDTO.getTitle());
        existingNote.setContent(noteRequestDTO.getContent());

        // Only update updatedAt — createdAt should never change
        existingNote.setUpdatedAt(LocalDateTime.now());

        Note updatedNote = noteRepository.save(existingNote);

        return convertToResponseDTO(updatedNote);
    }


    @Override
    public void deleteNote(Long id) {

        // Check first so we can return a proper 404 if not found
        if (!noteRepository.existsById(id)) {
            throw new NoteNotFoundException("No note found with id: " + id);
        }

        noteRepository.deleteById(id);
    }


    @Override
    public List<NoteResponseDTO> searchNotesByTitle(String keyword) {

        List<Note> matchingNotes = noteRepository.findByTitleContainingIgnoreCase(keyword);

        List<NoteResponseDTO> responseList = new ArrayList<>();

        for (Note note : matchingNotes) {
            responseList.add(convertToResponseDTO(note));
        }

        return responseList;
    }


    // Helper method to convert a Note entity into a NoteResponseDTO
    private NoteResponseDTO convertToResponseDTO(Note note) {
        NoteResponseDTO responseDTO = new NoteResponseDTO();
        responseDTO.setId(note.getId());
        responseDTO.setTitle(note.getTitle());
        responseDTO.setContent(note.getContent());
        responseDTO.setCreatedAt(note.getCreatedAt());
        responseDTO.setUpdatedAt(note.getUpdatedAt());
        return responseDTO;
    }

}
