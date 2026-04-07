package com.notesapp.notekeeperapi.repository;

import com.notesapp.notekeeperapi.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

// Handles all database operations for the Note entity
@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {

    // Spring generates the SQL automatically based on this method name
    // searches for notes where title contains the keyword (case-insensitive)
    List<Note> findByTitleContainingIgnoreCase(String keyword);

}
