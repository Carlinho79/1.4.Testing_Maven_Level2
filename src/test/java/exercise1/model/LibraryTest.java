package exercise1.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LibraryTest {
    private Library library;

    @BeforeEach
    void setUp() {
        library = new Library();
        library.addBook("Cien años de soledad");
        library.addBook("El Aleph");
        library.addBook("Pedro Páramo");
    }

    @Test
    void testBookListIsNotNullAfterInitialization() {
        assertNotNull(library.getBooks(), "Book list should not be null after library initialization");
    }

    @Test
    void testListSizeAfterAddingBooks() {
        library.addBook("La casa de los espíritus");
        assertEquals(4, library.size(), "Library size should be 4 after adding one books");
    }

    @Test
    void noDuplicateBooksAllowed() {
        library.addBook("La casa de los espíritus");
        library.addBook("El Aleph"); // Duplicate
        assertEquals(4, library.size(), "Library size should still be 4 after attempting to add duplicate book");
    }

    @Test
    void testGetBookByIndex() {
        assertEquals("El Aleph", library.getBook(1), "Book at index 1 should be 'El Aleph'");
        assertEquals("Cien años de soledad", library.getBook(0), "Book at index 0 should be 'Cien años de soledad'");
    }

    @Test
    void testRemoveBookByTitle() {
        library.removeBook("Pedro Páramo");
        assertEquals(2, library.size(), "Library size should be 2 after removing one book");
        assertFalse(library.getBooks().contains("Pedro Páramo"), "'Pedro Páramo' should no longer be in the library");
    }

    @Test
    void testAddBookAtSpecificIndex() {
        library.addBookAt(2,"El túnel");
        library.addBookAt(3, "La casa de los espíritus");
        assertEquals(5, library.size(), "Library size should be 5 after adding two books");
        assertEquals("El túnel", library.getBook(2), "Book at index 2 should be 'el túnel'");
        assertEquals("La casa de los espíritus", library.getBook(3), "Book at index 3 should be 'La casa de los espíritus'");
    }

    @Test
    void testListIsSortedAlphabetically() {
        List<String> books = library.getBooks();
        List<String> sortedBooks = new ArrayList<>(books);
        Collections.sort(sortedBooks, String.CASE_INSENSITIVE_ORDER);
        assertEquals(sortedBooks, books, "Book list should be sorted alphabetically");
    }
}
