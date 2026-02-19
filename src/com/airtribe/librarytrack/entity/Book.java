package com.airtribe.librarytrack.entity;

/**
 * The Book class represents a book in the library system.
 * It contains information about the book such as title, author, ISBN, publication year, and availability status.
 */

public class Book {
    
    private String id;
    private String title;
    private String author;
    private String isbn;
    private int publicationYear;
    private boolean isAvailable;

    public Book(String id, String title, String author, String isbn, int publicationYear, boolean isAvailable) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationYear = publicationYear;
        this.isAvailable = isAvailable; // Set availability status based on input parameter
    }

    //Getters
    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    //because field isAvailable is private, we need a setter to change its value
    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    // Method to update book information 
    public void updateBookInfo(String title, String author, String isbn, int publicationYear) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationYear = publicationYear;
    }

    @Override
    //this method is used to print the book information in a readable format
    public String toString() {
        return title + ", by " + author +
            " | ISBN: " + isbn +
            " | Year: " + publicationYear +
            " | Availability: " + isAvailable;
    }
}
