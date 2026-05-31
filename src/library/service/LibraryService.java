package library.service;

import library.model.Book;
import java.util.HashMap;
import java.util.Map;

public class LibraryService {

    private Map<String, Book> books = new HashMap<>();
    private int bookCounter = 101;

    public Book addBook(String title, String author) {
        if (title == null || title.trim().isEmpty())
            throw new IllegalArgumentException("Book title cannot be empty.");
        if (author == null || author.trim().isEmpty())
            throw new IllegalArgumentException("Author name cannot be empty.");

        String bookId = "BK" + bookCounter++;
        Book book = new Book(bookId, title.trim(), author.trim());
        books.put(bookId, book);
        return book;
    }

    public Book getBook(String bookId) {
        Book book = books.get(bookId);
        if (book == null)
            throw new IllegalArgumentException("Book not found: " + bookId);
        return book;
    }

    public void issueBook(String bookId) {
        Book book = getBook(bookId);
        if (!book.isAvailable())
            throw new IllegalArgumentException("Book is already issued.");
        book.setAvailable(false);
    }

    public void returnBook(String bookId) {
        Book book = getBook(bookId);
        if (book.isAvailable())
            throw new IllegalArgumentException("Book was not issued.");
        book.setAvailable(true);
    }

    public Map<String, Book> getAllBooks() {
        return books;
    }
}
