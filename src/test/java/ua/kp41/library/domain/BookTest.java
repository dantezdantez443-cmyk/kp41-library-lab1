package ua.kp41.library.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BookTest {
    @Test
    void borrowCopyShouldDecreaseAvailableCopies() {
        Book book = new Book("B1", "Java Basics", "Herbert Schildt", 2021, 2);

        book.borrowCopy();

        assertEquals(1, book.getAvailableCopies());
    }

    @Test
    void borrowCopyShouldThrowWhenNoAvailableCopies() {
        Book book = new Book("B1", "Java Basics", "Herbert Schildt", 2021, 1);
        book.borrowCopy();

        assertThrows(IllegalStateException.class, book::borrowCopy);
    }

    @Test
    void returnCopyShouldIncreaseAvailableCopies() {
        Book book = new Book("B1", "Java Basics", "Herbert Schildt", 2021, 1);
        book.borrowCopy();

        book.returnCopy();

        assertEquals(1, book.getAvailableCopies());
    }

    @Test
    void constructorShouldThrowForInvalidCopies() {
        assertThrows(IllegalArgumentException.class,
                () -> new Book("B1", "Java Basics", "Herbert Schildt", 2021, 0));
    }
}
