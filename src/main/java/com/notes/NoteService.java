package com.notes;

import java.util.*;

public class NoteService {

    private Map<Integer, Note> notes = new HashMap<>();

    // CREATE
    public void createNote(Note note) {
        notes.put(note.getId(), note);
    }

    // READ
    public Note getNote(int id) {
        return notes.get(id);
    }

    // UPDATE
    public void updateNote(int id, String newContent) {
        if (!notes.containsKey(id)) {
            throw new IllegalArgumentException("Note not found");
        }
        notes.get(id).setContent(newContent);
    }

    // DELETE
    public void deleteNote(int id) {
        if (!notes.containsKey(id)) {
            throw new IllegalArgumentException("Note not found");
        }
        notes.remove(id);
    }

    public int count() {
        return notes.size();
    }
}