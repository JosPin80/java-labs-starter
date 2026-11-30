package edu.course.lab04;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class BookTest {

    @Test
    void booksWithSameIsbnAreEqual() {
        Book first = new Book("12345", "Java");
        Book second = new Book("12345", "Java Programming");

        assertEquals(first, second);
    }

    @Test
    void booksWithDifferentIsbnAreNotEqual() {
        Book first = new Book("12345", "Java");
        Book second = new Book("67890", "Java");

        assertNotEquals(first, second);
    }

    @Test
    void equalBooksHaveSameHashCode() {
        Book first = new Book("12345", "Java");
        Book second = new Book("12345", "Another title");

        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void hashmapFindsValueUsingAnotherEqualBook() {
        Map<Book, String> books = new HashMap<>();

        Book first = new Book("12345", "Java");
        Book second = new Book("12345", "Java Programming");

        books.put(first, "Found!");

        assertEquals("Found!", books.get(second));
    }

    @Test
    void comparisonWithNullReturnsFalse() {
        Book book = new Book("12345", "Java");

        assertFalse(book.equals(null));
    }

    @Test
    void comparisonWithAnotherTypeReturnsFalse() {
        Book book = new Book("12345", "Java");

        assertFalse(book.equals("12345"));
    }
}