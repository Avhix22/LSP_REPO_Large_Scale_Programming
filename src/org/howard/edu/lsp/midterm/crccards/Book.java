package org.howard.edu.lsp.midterm.crccards;

/**
 * A single book in the library lending system. A book stores its ISBN,
 * title, and author, and tracks whether it is currently available.
 * New books start out available, and availability can only change through
 * {@link #borrowBook()} and {@link #returnBook()}.
 *
 * @author Avion Hicks
 */
public class Book {

    /** The book's ISBN, which identifies it uniquely. */
    private final String isbn;

    /** The book's title. */
    private final String title;

    /** The book's author. */
    private final String author;

    /** Whether the book is available to borrow. */
    private boolean available;

    /**
     * Creates a new book that starts out available.
     *
     * @param isbn the book's ISBN
     * @param title the book's title
     * @param author the book's author
     */
    public Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.available = true;
    }

    /**
     * Returns the book's ISBN.
     *
     * @return the ISBN
     */
    public String getIsbn() {
        return isbn;
    }

    /**
     * Returns the book's title.
     *
     * @return the title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Returns the book's author.
     *
     * @return the author
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Checks whether the book is available to borrow.
     *
     * @return {@code true} if the book is available; {@code false} if it is borrowed
     */
    public boolean isAvailable() {
        return available;
    }

    /**
     * Marks an available book as borrowed.
     *
     * @throws IllegalStateException if the book is already borrowed
     */
    public void borrowBook() {
        if (!available) {
            throw new IllegalStateException("Book " + isbn + " is already borrowed.");
        }
        available = false;
    }

    /**
     * Marks a borrowed book as available again.
     *
     * @throws IllegalStateException if the book is already available
     */
    public void returnBook() {
        if (available) {
            throw new IllegalStateException("Book " + isbn + " is not currently borrowed.");
        }
        available = true;
    }

    /**
     * Returns the book's details, for example
     * {@code B101 Effective Java by Joshua Bloch [AVAILABLE]}, or
     * {@code [BORROWED]} when the book is not available.
     *
     * @return the formatted book details
     */
    @Override
    public String toString() {
        return isbn + " " + title + " by " + author + " [" + (available ? "AVAILABLE" : "BORROWED") + "]";
    }
}
