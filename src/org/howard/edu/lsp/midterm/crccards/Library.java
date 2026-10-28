package org.howard.edu.lsp.midterm.crccards;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A library that holds books, coordinates borrowing and returning, and
 * enforces a limit of three books borrowed at one time. Books are stored in
 * a map keyed by ISBN, which gives fast lookup and makes duplicate ISBNs
 * easy to detect.
 *
 * @author Avion Hicks
 */
public class Library {

    /** The most books that may be borrowed from the library at one time. */
    private static final int MAX_BORROWED = 3;

    /** The library's books, keyed by ISBN. */
    private final Map<String, Book> booksByIsbn;

    /** The number of books currently borrowed. */
    private int borrowedCount;

    /**
     * Creates an empty library.
     */
    public Library() {
        booksByIsbn = new HashMap<>();
        borrowedCount = 0;
    }

    /**
     * Adds a book to the library.
     *
     * @param book the book to add
     * @throws IllegalArgumentException if {@code book} is {@code null} or a
     *         book with the same ISBN is already in the library; the original
     *         book is kept
     */
    public void addBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Book cannot be null.");
        }
        if (booksByIsbn.containsKey(book.getIsbn())) {
            throw new IllegalArgumentException("A book with ISBN " + book.getIsbn() + " already exists.");
        }
        booksByIsbn.put(book.getIsbn(), book);
        if (!book.isAvailable()) {
            borrowedCount++;
        }
    }

    /**
     * Finds a book by its ISBN.
     *
     * @param isbn the ISBN to look up
     * @return the matching book, or {@code null} if the library has no such book
     */
    public Book findBook(String isbn) {
        return booksByIsbn.get(isbn);
    }

    /**
     * Borrows the book with the given ISBN. The library checks the ISBN and
     * the borrowing limit, then asks the book to change its own state.
     *
     * @param isbn the ISBN of the book to borrow
     * @throws IllegalArgumentException if the library has no book with this ISBN
     * @throws IllegalStateException if the book is already borrowed or three
     *         books are already borrowed
     */
    public void borrowBook(String isbn) {
        Book book = requireBook(isbn);
        if (!book.isAvailable()) {
            throw new IllegalStateException("Book " + isbn + " is already borrowed.");
        }
        if (borrowedCount >= MAX_BORROWED) {
            throw new IllegalStateException("No more than " + MAX_BORROWED + " books may be borrowed at one time.");
        }
        book.borrowBook();
        borrowedCount++;
    }

    /**
     * Returns the book with the given ISBN. The library checks the ISBN, then
     * asks the book to change its own state.
     *
     * @param isbn the ISBN of the book to return
     * @throws IllegalArgumentException if the library has no book with this ISBN
     * @throws IllegalStateException if the book is not currently borrowed
     */
    public void returnBook(String isbn) {
        Book book = requireBook(isbn);
        book.returnBook();
        borrowedCount--;
    }

    /**
     * Returns every book that is currently available.
     *
     * @return a new list of the available books, empty if there are none
     */
    public List<Book> getAvailableBooks() {
        List<Book> result = new ArrayList<>();
        for (Book book : booksByIsbn.values()) {
            if (book.isAvailable()) {
                result.add(book);
            }
        }
        return result;
    }

    /**
     * Returns every book whose author exactly matches the given name,
     * including borrowed books. The comparison is case-sensitive.
     *
     * @param author the author's name
     * @return a new list of matching books, empty if there are none
     */
    public List<Book> getBooksByAuthor(String author) {
        List<Book> result = new ArrayList<>();
        for (Book book : booksByIsbn.values()) {
            if (book.getAuthor().equals(author)) {
                result.add(book);
            }
        }
        return result;
    }

    /**
     * Returns every book in the library, sorted by ISBN in ascending String
     * order, whether or not it is borrowed. The library itself is not changed.
     *
     * @return a new sorted list of all books, empty if the library is empty
     */
    public List<Book> getBooksSortedByIsbn() {
        List<Book> result = new ArrayList<>(booksByIsbn.values());
        result.sort(Comparator.comparing(Book::getIsbn));
        return result;
    }

    /**
     * Returns the number of books currently borrowed.
     *
     * @return the borrowed-book count
     */
    public int getBorrowedBookCount() {
        return borrowedCount;
    }

    /**
     * Looks up a book that must exist in the library.
     *
     * @param isbn the ISBN to look up
     * @return the matching book
     * @throws IllegalArgumentException if the library has no book with this ISBN
     */
    private Book requireBook(String isbn) {
        Book book = booksByIsbn.get(isbn);
        if (book == null) {
            throw new IllegalArgumentException("No book with ISBN " + isbn + " is in the library.");
        }
        return book;
    }
}
