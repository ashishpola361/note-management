package com.example.notemanagement.controller;  // Package for controllers

import org.springframework.http.HttpHeaders;     // For setting response headers
import org.springframework.http.ResponseEntity;  // For building HTTP responses
import org.springframework.web.bind.annotation.*; // For REST annotations

import com.example.notemanagement.model.Note;    // Import Note entity
import com.example.notemanagement.service.NoteService; // Import service class

import org.springframework.beans.factory.annotation.Autowired; // For constructor injection
import org.slf4j.Logger;                      // Logger interface
import org.slf4j.LoggerFactory;               // Logger factory

import java.util.List;                        // For returning multiple notes

@RestController                               // Marks this class as REST controller
@RequestMapping("/api/notes")                 // Base path for all APIs
public class NoteController {

    private static final Logger logger = LoggerFactory.getLogger(NoteController.class);
    // Logger instance for this class

    private final NoteService noteService;    // Dependency: service layer

    @Autowired                                // Constructor injection
    public NoteController(NoteService noteService) {
        this.noteService = noteService;       // Assign service
    }

    // GET /api/notes -> fetch all notes
    @GetMapping
    public List<Note> getAllNotes() {
        logger.info("Received GET request: /api/notes");
        return noteService.getAllNotes();
    }

    // POST /api/notes/create -> create new note
    @PostMapping("/create")
    public Note createNote(@RequestBody Note note) {
        logger.info("Received POST request: create new note with createdBy={}", note.getCreatedBy());
        return noteService.saveOrUpdate(note);
    }

    // GET /api/notes/{id} -> fetch note by ID
    @GetMapping("/{id}")
    public ResponseEntity<Note> getNoteById(@PathVariable Long id) {
        logger.info("Received GET request: /api/notes/{}", id);
        return noteService.getNoteById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // PUT /api/notes/{id} -> full update
    @PutMapping("/{id}")
    public ResponseEntity<Note> updateNote(@PathVariable Long id,
                                           @RequestBody Note updatedNote) {
        logger.info("Received PUT request: update note id={} with updatedBy={}", id, updatedNote.getUpdatedBy());
        return noteService.updateNote(id, updatedNote)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // PATCH /api/notes/{id} -> partial update
    @PatchMapping("/{id}")
    public ResponseEntity<Note> patchNote(@PathVariable Long id,
                                          @RequestBody Note partialNote) {
        logger.info("Received PATCH request: partial update for note id={} with updatedBy={}", id, partialNote.getUpdatedBy());
        return noteService.patchNote(id, partialNote)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // HEAD /api/notes/{id} -> check existence
    @RequestMapping(value = "/{id}", method = RequestMethod.HEAD)
    public ResponseEntity<Void> headNote(@PathVariable Long id) {
        logger.info("Received HEAD request: /api/notes/{}", id);
        return noteService.existsById(id)
                ? ResponseEntity.ok().build()
                : ResponseEntity.notFound().build();
    }

    // OPTIONS /api/notes/{id} -> allowed methods
    @RequestMapping(value = "/{id}", method = RequestMethod.OPTIONS)
    public ResponseEntity<Void> optionsNote() {
        logger.info("Received OPTIONS request: /api/notes/{id}");
        HttpHeaders headers = new HttpHeaders();
        headers.add("Allow", String.join(",", noteService.getAllowedMethods()));
        return ResponseEntity.ok().headers(headers).build();
    }

    // DELETE /api/notes/{id} -> delete note
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNote(@PathVariable Long id) {
        logger.info("Received DELETE request: /api/notes/{}", id);
        return noteService.deleteNoteById(id)
                ? ResponseEntity.ok().build()
                : ResponseEntity.notFound().build();
    }
}
