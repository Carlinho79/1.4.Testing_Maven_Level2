package exercise1.model;

import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<String> books;

    public Library() {
        this.books = new ArrayList<>();
    }

    // Add a book to the library (alphabetically without duplicates)
    public void addBook(String title) {
        if (title == null || title.isBlank()) return;
        if (!books.contains(title)) {
            books.add(title);
            books.sort(String.CASE_INSENSITIVE_ORDER);
        }
    }

    // Get the list of books
    public List<String> getBooks() {
        return new ArrayList<>(books);
    }

    // Get a title by index
    public String getBook  (int index) {
        if (index < 0 || index >= books.size()) {
            return null;
        }
        return books.get(index);
    }

    // Add a book at a specific index
    public void addBookAt(int index, String title) {
        if (title == null || title.isBlank()) return;
        if (index < 0 || index > books.size()) return;
        if (!books.contains(title)) {
            books.add(index, title);
            books.sort(String.CASE_INSENSITIVE_ORDER);
        }
    }

    // Remove a book by title
    public void removeBook(String title) {
        books.remove(title);
        books.sort(String.CASE_INSENSITIVE_ORDER);
    }

    // Show actual size of the library
    public int size() {
        return books.size();
    }

    @Override
    public String toString() {
        return "Library{" +
                "books=" + books +
                '}';
    }
}
