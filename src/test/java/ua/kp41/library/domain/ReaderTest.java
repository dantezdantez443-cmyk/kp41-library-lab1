package ua.kp41.library.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ReaderTest {
    @Test
    void addBorrowedBookShouldAddBookId() {
        Reader reader = new Reader("R1", "Petro Ivanenko", "petro@example.com");

        reader.addBorrowedBook("B1");

        assertTrue(reader.hasBook("B1"));
        assertEquals(1, reader.getBorrowedCount());
    }

    @Test
    void addBorrowedBookShouldThrowForDuplicateBook() {
        Reader reader = new Reader("R1", "Petro Ivanenko", "petro@example.com");
        reader.addBorrowedBook("B1");

        assertThrows(IllegalStateException.class, () -> reader.addBorrowedBook("B1"));
    }

    @Test
    void constructorShouldThrowForInvalidEmail() {
        assertThrows(IllegalArgumentException.class,
                () -> new Reader("R1", "Petro Ivanenko", "invalid-email"));
    }
}
