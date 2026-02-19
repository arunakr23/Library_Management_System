package com.airtribe.librarytrack.entity;

import java.util.List;

public class Patron {
    
    private String id;
    private String name;
    private String email;
    private List<String> borrowedBookIds; // List of book IDs that the patron has borrowed

    public Patron(String id, String name, String email, List<String> borrowedBookIds) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.borrowedBookIds = borrowedBookIds;
    }

    //Getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public List<String> getBorrowedBookIds() {
        return borrowedBookIds;
    }

    // Method to update patron information
    public void updatePatronInfo(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // Method to add a borrowed book ID to the patron's list
    public void borrowBook(String bookId) {
        borrowedBookIds.add(bookId);
    }

    // Method to remove a returned book ID from the patron's list
    public void returnBook(String bookId) {
        borrowedBookIds.remove(bookId);
    }

    @Override
    //this method is used to print the patron information in a readable format  
    public String toString() {
        return "Patron name: " + name + ", ID: " + id +
                " | Email: " + email +
                " | Borrowed Books: " + borrowedBookIds;
    }
}
