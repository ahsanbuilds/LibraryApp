package library.test;

import library.model.Book;
import library.service.LibraryService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LibraryServiceTest {

    private LibraryService service;

    @BeforeEach
    void setUp() {
        service = new LibraryService();
    }

    @Test
    void testAddBook_ValidInput() {
        Book book = service.addBook("Clean Code", "Robert Martin");
        assertNotNull(book);
        assertEquals("Clean Code", book.getTitle());
        assertTrue(book.isAvailable());
    }

    @Test
    void testAddBook_EmptyTitle_ThrowsException() {
        assertThrows(IllegalArgumentException.class,
            () -> service.addBook("", "Some Author"));
    }

    @Test
    void testAddBook_EmptyAuthor_ThrowsException() {
        assertThrows(IllegalArgumentException.class,
            () -> service.addBook("Some Title", ""));
    }

    @Test
    void testIssueBook_AvailableBook_SetsUnavailable() {
        Book book = service.addBook("Java Basics", "Author A");
        service.issueBook(book.getBookId());
        assertFalse(book.isAvailable());
    }

    @Test
    void testIssueBook_AlreadyIssued_ThrowsException() {
        Book book = service.addBook("Design Patterns", "GoF");
        service.issueBook(book.getBookId());
        assertThrows(IllegalArgumentException.class,
            () -> service.issueBook(book.getBookId()));
    }

    @Test
    void testReturnBook_IssuedBook_SetsAvailable() {
        Book book = service.addBook("Refactoring", "Martin Fowler");
        service.issueBook(book.getBookId());
        service.returnBook(book.getBookId());
        assertTrue(book.isAvailable());
    }

    @Test
    void testReturnBook_NotIssued_ThrowsException() {
        Book book = service.addBook("Test Driven Dev", "Kent Beck");
        assertThrows(IllegalArgumentException.class,
            () -> service.returnBook(book.getBookId()));
    }

    @Test
    void testGetBook_InvalidId_ThrowsException() {
        assertThrows(IllegalArgumentException.class,
            () -> service.getBook("BK9999"));
    }
}
