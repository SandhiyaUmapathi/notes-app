package com.notes;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class NoteServiceTest {

    NoteService service = new NoteService();

    @Test
    void testCreateNote() {
        service.createNote(new Note(1, "Hello"));
        assertEquals(1, service.count());
    }

    @Test
    void testReadNote() {
        service.createNote(new Note(1, "Test"));
        assertEquals("Test", service.getNote(1).getContent());
    }

    @Test
    void testUpdateNote() {
        service.createNote(new Note(1, "Old"));
        service.updateNote(1, "New");
        assertEquals("New", service.getNote(1).getContent());
    }

    @Test
    void testDeleteNote() {
        service.createNote(new Note(1, "Delete"));
        service.deleteNote(1);
        assertNull(service.getNote(1));
    }

    @Test
    void testInvalidUpdate() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.updateNote(99, "Fail");
        });
    }

    @Test
    void testInvalidDelete() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.deleteNote(99);
        });
    }
}