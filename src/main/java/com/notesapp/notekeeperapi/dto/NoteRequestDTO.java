package com.notesapp.notekeeperapi.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// Contains the fields the client sends when creating or updating a note
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class NoteRequestDTO {

    // @NotBlank rejects null, empty string, or whitespace-only values
    @NotBlank(message = "Title must not be blank. Please provide a title for the note.")
    private String title;

    @NotBlank(message = "Content must not be blank. Please provide the content for the note.")
    private String content;

}
