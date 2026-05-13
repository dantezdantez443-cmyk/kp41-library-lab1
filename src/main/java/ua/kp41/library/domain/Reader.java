package ua.kp41.library.domain;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Reader {
    private String id;
    private String fullName;
    private String email;
    private final Set<String> borrowedBookIds = new HashSet<>();

    public Reader(String id, String fullName, String email) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Reader id cannot be empty");
        }
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Reader full name cannot be empty");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Reader email is invalid");
        }
        this.id = id;
        this.fullName = fullName;
        this.email = email;
    }

    public void addBorrowedBook(String bookId) {
        if (bookId == null || bookId.isBlank()) {
            throw new IllegalArgumentException("Book id cannot be empty");
        }
        if (!borrowedBookIds.add(bookId)) {
            throw new IllegalStateException("Reader already borrowed this book");
        }
    }

    public void removeBorrowedBook(String bookId) {
        if (!borrowedBookIds.remove(bookId)) {
            throw new IllegalStateException("Reader did not borrow this book");
        }
    }

    public boolean hasBook(String bookId) {
        return borrowedBookIds.contains(bookId);
    }

    public int getBorrowedCount() {
        return borrowedBookIds.size();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Reader id cannot be empty");
        }
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Reader full name cannot be empty");
        }
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Reader email is invalid");
        }
        this.email = email;
    }

    public Set<String> getBorrowedBookIds() {
        return new HashSet<>(borrowedBookIds);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Reader reader)) return false;
        return Objects.equals(id, reader.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Reader{" +
                "id='" + id + '\'' +
                ", fullName='" + fullName + '\'' +
                ", email='" + email + '\'' +
                ", borrowedBookIds=" + borrowedBookIds +
                '}';
    }
}
