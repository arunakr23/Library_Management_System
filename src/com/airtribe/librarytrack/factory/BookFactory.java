package com.airtribe.librarytrack.factory;

import com.airtribe.librarytrack.entity.Book;

/**
 * The BookFactory class is responsible for creating instances of the Book class.
 * It provides a static method to create a new book with the specified attributes.
 */

public class BookFactory {
    
    //public static method to create a new book instance with the provided attributes
    public static Book createBook(String id, String title, String author, String isbn, int publicationYear, boolean isAvailable) {
        return new Book(id, title, author, isbn, publicationYear, isAvailable);
    }

    
}
