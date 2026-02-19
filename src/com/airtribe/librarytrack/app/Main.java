package com.airtribe.librarytrack.app;

import java.util.ArrayList;
import java.util.List;

import com.airtribe.librarytrack.entity.Book;
import com.airtribe.librarytrack.entity.Patron;
import com.airtribe.librarytrack.factory.BookFactory;
import com.airtribe.librarytrack.observer.PatronEventListener;
import com.airtribe.librarytrack.observer.PatronEventListener.PatronObserver;
import com.airtribe.librarytrack.service.LibraryService;

public class Main {

    public static void main(String[] args) {
        LibraryService libraryService = new LibraryService();

        System.out.println("\n==================== LIBRARY MANAGEMENT SYSTEM ====================");

        //creating and adding books to the library using the BookFactory
        Book book1 = BookFactory.createBook("B001", "The Alchemist", "Paulo Coelho", "9780061122415", 1988, true);
        Book book2 = BookFactory.createBook("B002", "Rich Dad Poor Dad", "Robert Kiyosaki", "9781612680194", 1997, true);
        Book book3 = BookFactory.createBook("B003", "Wings of Fire", "A.P.J. Abdul Kalam", "9788173711468", 1999, true);

        libraryService.addBook(book1);
        libraryService.addBook(book2);
        libraryService.addBook(book3);

        System.out.println("\n--- Books Added ---");
        System.out.println(book1);
        System.out.println(book2);
        System.out.println(book3);

        //creating and adding patrons to the library
        Patron patron1 = new Patron("P001", "Aruna Setty", "arunasetty@test.com", new ArrayList<>());
        Patron patron2 = new Patron("P002", "Rohan Kumar", "rohankumar@test.com", new ArrayList<>());
        Patron patron3 = new Patron("P003", "Sithara Reddy", "sitarareddy@test.com", new ArrayList<>());

        libraryService.addPatron(patron1);
        libraryService.addPatron(patron2);
        libraryService.addPatron(patron3);

        System.out.println("\n--- Patrons Added ---");
        System.out.println(patron1);
        System.out.println(patron2);    
        System.out.println(patron3);

        // Setting up observers for patrons to receive notifications about library events
        PatronEventListener patronEventListener = new PatronEventListener();
        PatronObserver patronObserver1 = patronEventListener.new PatronObserver(patron1);
        libraryService.subscribe(patronObserver1);
        PatronObserver patronObserver2 = patronEventListener.new PatronObserver(patron2);
        libraryService.subscribe(patronObserver2);
        PatronObserver patronObserver3 = patronEventListener.new PatronObserver(patron3);
        libraryService.subscribe(patronObserver3);

        // Searching for books by title
        System.out.println("\n--- Search by Title: The Alchemist ---");
        List<Book> searchResults = libraryService.searchByTitle("The Alchemist");
        for (Book book : searchResults) {
            System.out.println(book);
        }
        if (searchResults.isEmpty()) {
            System.out.println("No books found with the title 'The Alchemist'.");
        }

        // Updating book information
        System.out.println("\n--- Update Book: B001 ---");
        libraryService.updateBookInfo(
            "B001",
                "The Alchemist - Updated Edition",
                "Paulo Coelho",
                "9780061122415",
                2005
        );

        System.out.println("Updated Book Details:");
        System.out.println(book1);

        // Searching for books by author
        System.out.println("\n--- Search by Author: Robert Kiyosaki ---");
        List<Book> authorSearchResults = libraryService.searchByAuthor("Robert Kiyosaki");
        for (Book book : authorSearchResults) {
            System.out.println(book);
        }
        if (authorSearchResults.isEmpty()) {
            System.out.println("No books found by author 'Robert Kiyosaki'.");
        }

        // Searching for books by ISBN
        System.out.println("\n--- Search by ISBN: 9788173711468 ---");
        List<Book> isbnSearchResults = libraryService.searchByIsbn("9788173711468");
        for (Book book : isbnSearchResults) {
            System.out.println(book);
        }
        if (isbnSearchResults.isEmpty()) {
            System.out.println("No books found with ISBN '9788173711468'.");
        }

        // Removing a book from the library
        System.out.println("\n--- Remove Book: B002 ---");
        libraryService.removeBook("B002");
        System.out.println("Current Books in Inventory:");
        List<Book> allBooks = libraryService.getAllBooks();
        for (Book book : allBooks) {
            System.out.println(book);
        }

        // Displaying available books in the library
        System.out.println("\n--- Available Books ---");
        List<Book> availableBooks = libraryService.getAvailableBooks();
        for (Book book : availableBooks) {
            System.out.println(book);
        }

        // Lending (borrowing) books
        System.out.println("\n--- Lending Books ---");
        libraryService.lendBook("B001", "P001");
        libraryService.lendBook("B003", "P002");

        System.out.println("\nBorrowed Books After Lending:");
        List<Book> borrowedBooks = libraryService.getBorrowedBooks();
        for (Book book : borrowedBooks) {
            System.out.println(book);
        }

        System.out.println("\nPatrons After Borrowing:");
        System.out.println(patron1);
        System.out.println(patron2);
        System.out.println(patron3);

        // Returning books
        System.out.println("\n--- Return Book: B001 by P001 ---");
        libraryService.returnBook("B001", "P001");

        System.out.println("\nBorrowed Books After Return:");
        List<Book> borrowedBooksAfterReturn = libraryService.getBorrowedBooks();
        for (Book book : borrowedBooksAfterReturn) {
            System.out.println(book);
        }

        System.out.println("\nAvailable Books After Return:");
        List<Book> availableBooksAfterReturn = libraryService.getAvailableBooks();
        for (Book book : availableBooksAfterReturn) {
            System.out.println(book);
        }

        System.out.println("\nPatron Details After Return:");
        System.out.println(patron1);
        System.out.println(patron2);
        System.out.println(patron3);

    }
}
