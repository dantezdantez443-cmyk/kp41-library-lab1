package ua.kp41.library.storage;

import ua.kp41.library.domain.Book;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class BookCsvStorage {
    private static final String HEADER = "id,title,author,year,totalCopies,availableCopies";
    private final FileGateway fileGateway;

    public BookCsvStorage(FileGateway fileGateway) {
        this.fileGateway = fileGateway;
    }

    public void exportBooks(Path path, List<Book> books, Comparator<Book> comparator) throws IOException {
        if (books == null) {
            throw new IllegalArgumentException("Books list cannot be null");
        }
        List<String> lines = new ArrayList<>();
        lines.add(HEADER);
        books.stream()
                .sorted(comparator)
                .map(Book::toCsvLine)
                .forEach(lines::add);
        fileGateway.writeLines(path, lines);
    }

    public List<Book> importBooks(Path path) throws IOException {
        List<String> lines = fileGateway.readLines(path);
        if (lines.isEmpty() || !HEADER.equals(lines.get(0))) {
            throw new IllegalArgumentException("Invalid CSV header");
        }
        List<Book> books = new ArrayList<>();
        for (int i = 1; i < lines.size(); i++) {
            if (!lines.get(i).isBlank()) {
                books.add(Book.fromCsvLine(lines.get(i)));
            }
        }
        return books;
    }
}
