package com.notesapp.notekeeperapi.exception;

// Custom exception thrown when a note with the given ID is not found
public class NoteNotFoundException extends RuntimeException {

    public NoteNotFoundException(String message) {
        super(message);
    }

}
