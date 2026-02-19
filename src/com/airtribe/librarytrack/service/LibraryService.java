package com.airtribe.librarytrack.service;

import java.time.Year;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import com.airtribe.librarytrack.entity.Book;
import com.airtribe.librarytrack.entity.Patron;
import com.airtribe.librarytrack.observer.ObserverInterface;
import com.airtribe.librarytrack.observer.LibraryEventPublisher;

public class LibraryService implements LibraryEventPublisher {

    private static final Logger logger = Logger.getLogger(LibraryService.class.getName());
    private static final int MIN_PUBLICATION_YEAR = 1450;

    private Map<String, Book> books = new HashMap<>(); // Map to store books by their ID
    private Map<String, Patron> patrons = new HashMap<>(); // Map to store patrons by their ID
    private List<ObserverInterface> observers = new ArrayList<>(); // List of observers subscribed

    //Book Management
    public void addBook(Book book) {
        if (book == null) {
            logger.warning("Failed to add book: book is null"); 
            return;
        }
        books.put(book.getId(), book);
        logger.fine("Book added: " + book.getId() + " - " + book.getTitle());
        notifyObservers("Book added: " + book.getTitle());
    }

    public void removeBook(String bookId) {
        Book removedBook = books.remove(bookId);
        if (removedBook != null) {
            logger.fine("Book removed: " + removedBook.getId() + " - " + removedBook.getTitle());
            notifyObservers("Book removed: " + removedBook.getTitle());
        } else {
            logger.warning("Failed to remove book: Book not found for ID " + bookId);
        }
    }

    public void updateBookInfo(String bookId, String title, String author, String isbn, int publicationYear) {
        if (title == null || title.trim().isEmpty()) {
            logger.warning("Failed to update book info: title is null or empty");
            return;
        }
        if (author == null || author.trim().isEmpty()) {
            logger.warning("Failed to update book info: author is null or empty");
            return;
        }
        if (isbn == null || isbn.trim().isEmpty()) {
            logger.warning("Failed to update book info: isbn is null or empty");
            return;
        }
        int currentYear = Year.now().getValue();
        if (publicationYear < MIN_PUBLICATION_YEAR || publicationYear > currentYear) {
            logger.warning("Failed to update book info: publication year must be between " + MIN_PUBLICATION_YEAR + " and " + currentYear);
            return;
        }

        Book book = books.get(bookId);
        if (book != null) {
            book.updateBookInfo(title.trim(), author.trim(), isbn.trim(), publicationYear);
            logger.fine("Book information updated: " + book.getId() + " - " + book.getTitle());
            notifyObservers("Book info updated: " + book.getTitle());
        } else {
            logger.warning("Failed to update book info: Book not found for ID " + bookId);
        }
    }

    public void updateBookAvailability(String bookId, boolean isAvailable) {
        Book book = books.get(bookId);
        if (book != null) {
            book.setAvailable(isAvailable);
            logger.fine("Book availability updated: " + book.getId() + " is now " + (isAvailable ? "available" : "unavailable"));
            notifyObservers("Book availability updated: " + book.getTitle() + " is now " + (isAvailable ? "available" : "unavailable"));
        } else {
            logger.warning("Failed to update availability: Book not found for ID " + bookId);
        }
    }

    public List<Book> searchByTitle(String title) {
        List<Book> results = new ArrayList<>();
        if (title == null) {
            logger.warning("Failed to search by title: title is null");
            return results;
        }
        String normalizedTitle = title.toLowerCase();
        for (Book book : books.values()) {
            String bookTitle = book.getTitle();
            if (bookTitle != null && bookTitle.toLowerCase().contains(normalizedTitle)) {
                results.add(book);
            }
        }
        return results;
    }

    public List<Book> searchByAuthor(String author) {
        List<Book> results = new ArrayList<>();
        if (author == null) {
            logger.warning("Failed to search by author: author is null");
            return results;
        }
        String normalizedAuthor = author.toLowerCase();
        for (Book book : books.values()) {
            String bookAuthor = book.getAuthor();
            if (bookAuthor != null && bookAuthor.toLowerCase().contains(normalizedAuthor)) {
                results.add(book);
            }
        }
        return results;
    }

    public List<Book> searchByIsbn(String isbn) {
        List<Book> results = new ArrayList<>();
        if (isbn == null) {
            logger.warning("Failed to search by ISBN: isbn is null");
            return results;
        }
        for (Book book : books.values()) {
            String bookIsbn = book.getIsbn();
            if (bookIsbn != null && bookIsbn.equals(isbn)) {
                results.add(book);
            }
        }
        return results;
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books.values());
    }

    public List<Book> getAvailableBooks() {
        List<Book> availableBooks = new ArrayList<>();
        for (Book book : books.values()) {
            if (book.isAvailable()) {
                availableBooks.add(book);
            }
        }
        return availableBooks;
    }

    public List<Book> getBorrowedBooks() {
        List<Book> borrowedBooks = new ArrayList<>();
        for (Book book : books.values()) {
            if (!book.isAvailable()) {
                borrowedBooks.add(book);
            }
        }
        return borrowedBooks;
    }

    //Patron Management
    public void addPatron(Patron patron) {
        if (patron == null) {
            logger.warning("Failed to add patron: patron is null");
            return;
        }
        String patronId = patron.getId();
        if (patronId == null || patronId.trim().isEmpty()) {
            logger.warning("Failed to add patron: patron ID is null or empty");
            return;
        }
        if (patrons.containsKey(patronId)) {
            logger.warning("Failed to add patron: duplicate patron ID " + patronId);
            return;
        }
        patrons.put(patronId, patron);
        logger.fine("Patron added: " + patron.getId() + " - " + patron.getName());
        notifyObservers("Patron added: " + patron.getName());
    }

    public void removePatron(String patronId) {
        Patron removedPatron = patrons.remove(patronId);
        if (removedPatron != null) {
            logger.fine("Patron removed: " + removedPatron.getId() + " - " + removedPatron.getName());
            notifyObservers("Patron removed: " + removedPatron.getName());
        } else {
            logger.warning("Failed to remove patron: Patron not found for ID " + patronId);
        }
    }

    public void updatePatronInfo(String patronId, String name, String email) {
        Patron patron = patrons.get(patronId);
        if (patron != null) {
            patron.updatePatronInfo(name, email);
            logger.fine("Patron information updated: " + patron.getId() + " - " + patron.getName());
            notifyObservers("Patron info updated: " + patron.getName());
        } else {
            logger.warning("Failed to update patron info: Patron not found for ID " + patronId);
        }
    }

    //Lending and Return Management
    public void lendBook(String bookId, String patronId) {
        Book book = books.get(bookId);
        Patron patron = patrons.get(patronId);
        if (book != null && patron != null && book.isAvailable()) {
            if (patron.getBorrowedBookIds().contains(bookId)) {
                logger.warning("Failed to lend book: patron " + patronId + " already borrowed bookId=" + bookId);
                notifyObservers("Failed to lend book: patron already has this book");
                return;
            }
            boolean borrowed = patron.borrowBook(bookId);
            if (!borrowed) {
                logger.warning("Failed to lend book: patron already has bookId=" + bookId + " or bookId is invalid");
                notifyObservers("Failed to lend book: patron already has this book or invalid book ID");
                return;
            }
            book.setAvailable(false);
            logger.info("Book lent: " + book.getId() + " to patron " + patron.getId());
            notifyObservers("Book lent successfully: " + book.getTitle() + " to " + patron.getName());
        }
        else {
            logger.warning("Failed to lend book. bookId=" + bookId + ", patronId=" + patronId);
            notifyObservers("Failed to lend book: " + (book == null ? "Book not found" : "Book is not available") + " or " + (patron == null ? "Patron not found" : ""));
        }
    }

    public void returnBook(String bookId, String patronId) {
        Book book = books.get(bookId);
        Patron patron = patrons.get(patronId);
        if (book != null && patron != null && !book.isAvailable()) {
            if (!patron.getBorrowedBookIds().contains(bookId)) {
                logger.warning("Failed to return book: patron " + patronId + " did not borrow bookId=" + bookId);
                notifyObservers("Failed to return book: this patron did not borrow the book");
                return;
            }
            boolean returned = patron.returnBook(bookId);
            if (!returned) {
                logger.warning("Failed to return book: patron does not have bookId=" + bookId + " or bookId is invalid");
                notifyObservers("Failed to return book: patron does not have this book or invalid book ID");
                return;
            }
            book.setAvailable(true);
            logger.info("Book returned: " + book.getId() + " by patron " + patron.getId());
            notifyObservers("Book returned successfully: " + book.getTitle() + " by " + patron.getName());
        }
        else {
            logger.warning("Failed to return book. bookId=" + bookId + ", patronId=" + patronId);
            notifyObservers("Failed to return book: " + (book == null ? "Book not found" : "Book is not currently lent out") + " or " + (patron == null ? "Patron not found" : ""));
        }
    }

    //Observer Management
    @Override
    public void subscribe(ObserverInterface observer) {
        observers.add(observer);
    }

    @Override
    public void unsubscribe(ObserverInterface observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String message) {
        for (ObserverInterface observer : observers) {
            observer.update(message);
        }   
    }
}
