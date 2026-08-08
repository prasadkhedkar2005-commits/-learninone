package com.learninone.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learninone.entity.Notes;
import com.learninone.repository.NotesRepository;

@Service
public class NotesService {

    @Autowired
    private NotesRepository notesRepository;

    // Save Notes
    public Notes saveNotes(Notes notes) {
        return notesRepository.save(notes);
    }

    // Get All Notes
    public List<Notes> getAllNotes() {
        return notesRepository.findAll();
    }

    // Get Note By ID
    public Notes getNoteById(Long id) {
        return notesRepository.findById(id).orElse(null);
    }

    // Delete Note
    public void deleteNote(Long id) {
        notesRepository.deleteById(id);
    }
}