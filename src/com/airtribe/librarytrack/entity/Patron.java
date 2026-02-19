package com.airtribe.librarytrack.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

public class Patron {

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    
    private String id;
    private String name;
    private String email;
    private List<String> borrowedBookIds; // List of book IDs that the patron has borrowed

    public Patron(String id, String name, String email, List<String> borrowedBookIds) {
        this.id = id;
        this.name = validateName(name);
        this.email = validateEmail(email);
        this.borrowedBookIds = borrowedBookIds == null ? new ArrayList<>() : borrowedBookIds;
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
        return Collections.unmodifiableList(new ArrayList<>(borrowedBookIds));
    }

    // Method to update patron information
    public void updatePatronInfo(String name, String email) {
        this.name = validateName(name);
        this.email = validateEmail(email);
    }

    // Method to add a borrowed book ID to the patron's list
    public boolean borrowBook(String bookId) {
        if (bookId == null || bookId.trim().isEmpty()) {
            return false;
        }
        if (borrowedBookIds.contains(bookId)) {
            return false;
        }
        borrowedBookIds.add(bookId);
        return true;
    }

    // Method to remove a returned book ID from the patron's list
    public boolean returnBook(String bookId) {
        if (bookId == null || bookId.trim().isEmpty()) {
            return false;
        }
        if (!borrowedBookIds.contains(bookId)) {
            return false;
        }
        borrowedBookIds.removeIf(id -> id.equals(bookId));
        return true;
    }

    @Override
    //this method is used to print the patron information in a readable format  
    public String toString() {
        return "Patron name: " + name + ", ID: " + id +
                " | Email: " + email +
                " | Borrowed Books: " + borrowedBookIds;
    }

    private String validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Patron name cannot be null or empty");
        }
        return name.trim();
    }

    private String validateEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Patron email cannot be null or empty");
        }
        String normalizedEmail = email.trim();
        if (!EMAIL_PATTERN.matcher(normalizedEmail).matches()) {
            throw new IllegalArgumentException("Patron email format is invalid");
        }
        return normalizedEmail;
    }
}
