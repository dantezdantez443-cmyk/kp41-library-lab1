package ua.kp41.library.domain;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class Library {
    private String name;
    private final List<Book> books = new ArrayList<>();
    private final List<Reader> readers = new ArrayList<>();

    public Library(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Library name cannot be empty");
        }
        this.name = name;
    }

    public void addBook(Book book) {
        Objects.requireNonNull(book, "Book cannot be null");
        if (findBookById(book.getId()).isPresent()) {
            throw new IllegalArgumentException("Book with this id already exists");
        }
        books.add(book);
    }

    public void addReader(Reader reader) {
        Objects.requireNonNull(reader, "Reader cannot be null");
        if (findReaderById(reader.getId()).isPresent()) {
            throw new IllegalArgumentException("Reader with this id already exists");
        }
        readers.add(reader);
    }

    public Optional<Book> findBookById(String id) {
        return books.stream().filter(book -> book.getId().equals(id)).findFirst();
    }

    public Optional<Reader> findReaderById(String id) {
        return readers.stream().filter(reader -> reader.getId().equals(id)).findFirst();
    }

    public List<Book> findBooksByAuthor(String author) {
        return books.stream()
                .filter(book -> book.getAuthor().equalsIgnoreCase(author))
                .toList();
    }

    public void borrowBook(String bookId, String readerId) {
        Book book = findBookById(bookId).orElseThrow(() -> new IllegalArgumentException("Book not found"));
        Reader reader = findReaderById(readerId).orElseThrow(() -> new IllegalArgumentException("Reader not found"));
        book.borrowCopy();
        reader.addBorrowedBook(bookId);
    }

    public void returnBook(String bookId, String readerId) {
        Book book = findBookById(bookId).orElseThrow(() -> new IllegalArgumentException("Book not found"));
        Reader reader = findReaderById(readerId).orElseThrow(() -> new IllegalArgumentException("Reader not found"));
        reader.removeBorrowedBook(bookId);
        book.returnCopy();
    }

    public List<Book> getAvailableBooksSortedByTitle() {
        return books.stream()
                .filter(Book::isAvailable)
                .sorted(Comparator.comparing(Book::getTitle))
                .toList();
    }

    public double calculateAvailabilityPercent() {
        int total = books.stream().mapToInt(Book::getTotalCopies).sum();
        if (total == 0) {
            return 0.0;
        }
        int available = books.stream().mapToInt(Book::getAvailableCopies).sum();
        return available * 100.0 / total;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Library name cannot be empty");
        }
        this.name = name;
    }

    public List<Book> getBooks() {
        return new ArrayList<>(books);
    }

    public List<Reader> getReaders() {
        return new ArrayList<>(readers);
    }

    @Override
    public String toString() {
        return "Library{" +
                "name='" + name + '\'' +
                ", books=" + books +
                ", readers=" + readers +
                '}';
    }
}
