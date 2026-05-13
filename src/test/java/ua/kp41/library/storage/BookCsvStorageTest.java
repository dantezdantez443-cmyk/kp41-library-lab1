package ua.kp41.library.storage;

import org.junit.jupiter.api.Test;
import ua.kp41.library.domain.Book;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BookCsvStorageTest {
    @Test
    void exportBooksShouldSortBooksByTitleAndWriteLines() throws IOException {
        FileGateway gateway = mock(FileGateway.class);
        BookCsvStorage storage = new BookCsvStorage(gateway);
        Path path = Path.of("books.csv");
        List<Book> books = List.of(
                new Book("B2", "Zoo", "Author", 2020, 1),
                new Book("B1", "Alpha", "Author", 2021, 2)
        );

        storage.exportBooks(path, books, Comparator.comparing(Book::getTitle));

        verify(gateway).writeLines(eq(path), argThat(lines ->
                lines.get(1).startsWith("B1,Alpha") && lines.get(2).startsWith("B2,Zoo")
        ));
    }

    @Test
    void importBooksShouldReadBooksFromCsv() throws IOException {
        FileGateway gateway = mock(FileGateway.class);
        BookCsvStorage storage = new BookCsvStorage(gateway);
        Path path = Path.of("books.csv");
        when(gateway.readLines(path)).thenReturn(List.of(
                "id,title,author,year,totalCopies,availableCopies",
                "B1,Java Basics,Herbert Schildt,2021,3,2"
        ));

        List<Book> books = storage.importBooks(path);

        assertEquals(1, books.size());
        assertEquals("Java Basics", books.get(0).getTitle());
        assertEquals(2, books.get(0).getAvailableCopies());
    }

    @Test
    void importBooksShouldThrowWhenHeaderIsInvalid() throws IOException {
        FileGateway gateway = mock(FileGateway.class);
        BookCsvStorage storage = new BookCsvStorage(gateway);
        Path path = Path.of("books.csv");
        when(gateway.readLines(path)).thenReturn(List.of("wrong-header"));

        assertThrows(IllegalArgumentException.class, () -> storage.importBooks(path));
    }
}
