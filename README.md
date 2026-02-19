# Library Management System (Java)

## Overview
This project implements a console-based Library Management System in Java focused on core OOP concepts and design patterns. It allows librarians to manage books, patron, and the lending process efficiently.

Scope covered:
- Book Management
- Patron Management
- Lending and Return Process
- Inventory Tracking (available vs borrowed)

## Prerequisites

- Java Development Kit (JDK) 11 or higher
- Windows PowerShell / Command Prompt / Terminal

## Core Features

### 1) Book Management
- Add, remove, and update book details
- Search books by title, author, and ISBN
- Track book availability status

### 2) Patron Management
- Add and remove patrons
- Update patron information
- Track currently borrowed books per patron

### 3) Lending Process
- Lend books to patrons
- Return books from patrons
- Validation with success/failure notifications

### 4) Inventory Management
- View all books
- View available books
- View borrowed books

## Design and Architecture

### OOP Concepts Used
- Encapsulation: fields are private with controlled access via methods
- Abstraction: service layer provides high-level library operations
- Composition/association: LibraryService manages Book and Patron collections
- Polymorphism: observer interface-based notification handling

### SOLID Alignment (practical level)
- Single Responsibility: entity, factory, observer, and service classes are separated
- Open/Closed: observer subscribers can be extended without modifying publisher logic
- Dependency Inversion (basic): service depends on observer interface contract

### Design Patterns Used
- Factory Pattern: `BookFactory` creates `Book` objects
- Observer Pattern: `LibraryEventPublisher` + observer interface + `PatronObserver`

## Project Structure

```text
src/com/airtribe/librarytrack/
├── app/
│   └── Main.java
├── entity/
│   ├── Book.java
│   └── Patron.java
├── factory/
│   └── BookFactory.java
├── observer/
│   ├── LibraryEventListener.java
│   ├── LibraryEventPublisher.java
│   └── PatronEventListener.java
└── service/
    └── LibraryService.java
```

## Class Diagram

```text
                +----------------+
                |     Book       |
                +----------------+
                | id             |
                | title          |
                | author         |
                | isbn           |
                | publicationYear|
                | isAvailable    |
                +----------------+

                +----------------+
                |     Patron     |
                +----------------+
                | id             |
                | name           |
                | email          |
                | borrowedBookIds|
                +----------------+

                +------------------------+
                |      BookFactory       |
                +------------------------+
                | + createBook(...)      |
                +------------------------+

                +------------------------+
                |     LibraryService     |
                +------------------------+
                | books : Map            |
                | patrons : Map          |
                | observers : List       |
                +------------------------+

                +------------------------------+
                | <<interface>>                |
                | LibraryEventPublisher        |
                +------------------------------+
                | subscribe(observer)          |
                | unsubscribe(observer)        |
                | notifyObservers(message)     |
                +------------------------------+

                +------------------------------+
                | LibraryEventListener         |
                +------------------------------+
                | ObserverInterface (inner)    |
                +------------------------------+

                +------------------------------+
                | <<interface>>                |
                | ObserverInterface            |
                +------------------------------+
                | update(message)              |
                +------------------------------+

                +------------------------------+
                | PatronEventListener          |
                +------------------------------+
                | PatronObserver (inner)       |
                +------------------------------+

                +------------------------------+
                | PatronObserver               |
                +------------------------------+
                | patron : Patron              |
                | update(message)              |
                +------------------------------+

                +------------------------------+
                | Main                         |
                +------------------------------+
                | main(args)                   |
                +------------------------------+

Relationships:
BookFactory -> Book : creates
LibraryService -> Book : manages
LibraryService -> Patron : manages
LibraryService -> LibraryEventPublisher : implements
LibraryService -> ObserverInterface : notifies/subscribes
PatronObserver -> ObserverInterface : implements
PatronObserver -> Patron : observes
LibraryEventListener -> ObserverInterface : contains
PatronEventListener -> PatronObserver : contains
Main -> LibraryService, BookFactory, PatronEventListener, Book, Patron : uses

Factory Pattern:
BookFactory -> creates Book

Observer Pattern:
Subject = LibraryEventPublisher
Observer = ObserverInterface
PatronObserver implements Observer
LibraryService implements Subject
```

## Compile & Run the Project

From the project root directory, run the following commands in terminal:

Compile all Java files using the below command
```bash
javac -d bin -sourcepath src src/com/airtribe/librarytrack/app/Main.java 
```
Run all Java files using the below command
```bash
java -cp bin com.airtribe.librarytrack.app.Main
```

## Logging
- Uses Java built-in logging (`java.util.logging`) in `LibraryService`
- Important events and failures are logged


