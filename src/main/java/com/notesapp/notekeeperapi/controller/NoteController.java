package com.notesapp.notekeeperapi.controller;

import com.notesapp.notekeeperapi.dto.NoteRequestDTO;
import com.notesapp.notekeeperapi.dto.NoteResponseDTO;
import com.notesapp.notekeeperapi.service.NoteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// Handles all incoming HTTP requests for notes
@RestController
@RequestMapping("/api/notes")
public class NoteController {

    private final NoteService noteService;

    // Spring injects the NoteService automatically
    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }


    // POST /api/notes — create a new note
    @PostMapping
    public ResponseEntity<NoteResponseDTO> createNote(@Valid @RequestBody NoteRequestDTO noteRequestDTO) {

        NoteResponseDTO createdNote = noteService.createNote(noteRequestDTO);

        // 201 Created is the correct status when a new resource is created
        return ResponseEntity.status(HttpStatus.CREATED).body(createdNote);
    }


    // GET /api/notes — get all notes
    @GetMapping
    public ResponseEntity<List<NoteResponseDTO>> getAllNotes() {

        List<NoteResponseDTO> notes = noteService.getAllNotes();

        return ResponseEntity.ok(notes);
    }


    // GET /api/notes/{id} — get a single note by id
    @GetMapping("/{id}")
    public ResponseEntity<NoteResponseDTO> getNoteById(@PathVariable Long id) {

        NoteResponseDTO note = noteService.getNoteById(id);

        return ResponseEntity.ok(note);
    }


    // PUT /api/notes/{id} — update an existing note
    @PutMapping("/{id}")
    public ResponseEntity<NoteResponseDTO> updateNote(
            @PathVariable Long id,
            @Valid @RequestBody NoteRequestDTO noteRequestDTO) {

        NoteResponseDTO updatedNote = noteService.updateNote(id, noteRequestDTO);

        return ResponseEntity.ok(updatedNote);
    }


    // DELETE /api/notes/{id} — delete a note
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNote(@PathVariable Long id) {

        noteService.deleteNote(id);

        // 204 No Content — success but nothing to return
        return ResponseEntity.noContent().build();
    }


    // GET /api/notes/search?keyword=... — search notes by title
    @GetMapping("/search")
    public ResponseEntity<List<NoteResponseDTO>> searchNotesByTitle(@RequestParam String keyword) {

        List<NoteResponseDTO> matchingNotes = noteService.searchNotesByTitle(keyword);

        return ResponseEntity.ok(matchingNotes);
    }

}
