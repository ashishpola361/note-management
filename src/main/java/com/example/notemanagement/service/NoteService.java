package com.example.notemanagement.service;   // Defines the package for service layer

import com.example.notemanagement.model.Note; // Import Note entity
import com.example.notemanagement.repository.NoteRepository; // Import repository interface for DB ops
import org.springframework.beans.factory.annotation.Autowired; // For dependency injection
import org.springframework.stereotype.Service;   // Marks class as service
import org.slf4j.Logger;                        // Logger interface
import org.slf4j.LoggerFactory;                 // Logger factory to create logger

import java.time.LocalDateTime;                 // For createdAt and updatedAt timestamps
import java.util.List;                          // For returning multiple notes
import java.util.Optional;                      // For returning nullable objects safely
import java.util.Set;                           // For returning allowed HTTP methods

@Service                                        // Tells Spring this is a Service bean
public class NoteService {

    private static final Logger logger = LoggerFactory.getLogger(NoteService.class);

    private final NoteRepository noteRepository;

    @Autowired
    public NoteService(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    // Create or update a Note
    public Note saveOrUpdate(Note note) {
        LocalDateTime now = LocalDateTime.now();
        if (note.getCreatedAt() == null) {  // New note
            note.setCreatedAt(now);
            logger.info("Creating new Note for email={} by createdBy={}", note.getEmail(), note.getCreatedBy());
        } else {
            logger.info("Updating existing Note id={} by updatedBy={}", note.getUserId(), note.getUpdatedBy());
        }
        note.setUpdatedAt(now); // always update timestamp
        return noteRepository.save(note);
    }

    // Retrieve all notes
    public List<Note> getAllNotes() {
        logger.debug("Fetching all notes from database");
        return noteRepository.findAll();
    }

    // Retrieve a note by ID
    public Optional<Note> getNoteById(Long id) {
        logger.debug("Fetching Note by id={}", id);
        return noteRepository.findById(id);
    }

    // Full update (PUT request)
    public Optional<Note> updateNote(Long id, Note updatedNote) {
        logger.info("Attempting full update for Note id={} by updatedBy={}", id, updatedNote.getUpdatedBy());
        return noteRepository.findById(id).map(existing -> {
            existing.setName(updatedNote.getName());
            existing.setEmail(updatedNote.getEmail());
            existing.setPhone(updatedNote.getPhone());
            existing.setUpdatedBy(updatedNote.getUpdatedBy()); // keep from JSON
            return saveOrUpdate(existing);
        });
    }

    // Partial update (PATCH request)
    public Optional<Note> patchNote(Long id, Note partialNote) {
        logger.info("Attempting partial update for Note id={} by updatedBy={}", id, partialNote.getUpdatedBy());
        return noteRepository.findById(id).map(existing -> {
            if (partialNote.getName() != null) {
                existing.setName(partialNote.getName());
            }
            if (partialNote.getEmail() != null) {
                existing.setEmail(partialNote.getEmail());
            }
            if (partialNote.getPhone() != null) {
                existing.setPhone(partialNote.getPhone());
            }
            if (partialNote.getUpdatedBy() != null) {
                existing.setUpdatedBy(partialNote.getUpdatedBy()); // keep from JSON
            }
            return saveOrUpdate(existing);
        });
    }

    // Delete a note by ID
    public boolean deleteNoteById(Long id) {
        if (noteRepository.existsById(id)) {
            logger.warn("Deleting Note with id={}", id);
            noteRepository.deleteById(id);
            return true;
        }
        logger.error("Delete failed: Note with id={} not found", id);
        return false;
    }

    // Check if Note exists by ID
    public boolean existsById(Long id) {
        logger.debug("Checking existence for Note id={}", id);
        return noteRepository.existsById(id);
    }

    // Return allowed HTTP methods
    public Set<String> getAllowedMethods() {
        logger.debug("Returning allowed HTTP methods for /api/notes");
        return Set.of("GET", "POST", "PUT", "PATCH", "DELETE", "HEAD", "OPTIONS");
    }
}
