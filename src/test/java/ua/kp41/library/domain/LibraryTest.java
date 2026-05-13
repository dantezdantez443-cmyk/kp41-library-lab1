package ua.kp41.library.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LibraryTest {
    @Test
    void borrowBookShouldUpdateBookAndReader() {
        Library library = createLibrary();

        library.borrowBook("B1", "R1");

        Book book = library.findBookById("B1").orElseThrow();
        Reader reader = library.findReaderById("R1").orElseThrow();
        assertEquals(0, book.getAvailableCopies());
        assertTrue(reader.hasBook("B1"));
    }

    @Test
    void returnBookShouldUpdateBookAndReader() {
        Library library = createLibrary();
        library.borrowBook("B1", "R1");

        library.returnBook("B1", "R1");

        Book book = library.findBookById("B1").orElseThrow();
        Reader reader = library.findReaderById("R1").orElseThrow();
        assertEquals(1, book.getAvailableCopies());
        assertFalse(reader.hasBook("B1"));
    }

    @Test
    void borrowBookShouldThrowWhenReaderNotFound() {
        Library library = createLibrary();

        assertThrows(IllegalArgumentException.class, () -> library.borrowBook("B1", "R99"));
    }

    @Test
    void getAvailableBooksSortedByTitleShouldReturnSortedBooks() {
        Library library = new Library("Central Library");
        library.addBook(new Book("B1", "Zoo", "A", 2000, 1));
        library.addBook(new Book("B2", "Alpha", "A", 2001, 1));

        List<Book> result = library.getAvailableBooksSortedByTitle();

        assertEquals("Alpha", result.get(0).getTitle());
        assertEquals("Zoo", result.get(1).getTitle());
    }

    private Library createLibrary() {
        Library library = new Library("Central Library");
        library.addBook(new Book("B1", "Java Basics", "Herbert Schildt", 2021, 1));
        library.addReader(new Reader("R1", "Petro Ivanenko", "petro@example.com"));
        return library;
    }
}
