package com.airtribe.librarytrack.observer;

import com.airtribe.librarytrack.entity.Patron;
/**
 * The PatronEventListener class defines an observer that listens for events related to a specific patron in the library system.
 * It contains an inner class, PatronObserver, which implements the ObserverInterface and provides a method to handle updates when events occur for the observed patron.
 */

public class PatronEventListener {
    
    public class PatronObserver implements LibraryEventListener.ObserverInterface {
        
        private Patron patron; // Reference to the patron being observed

        //here we are initializing the patron observer with the patron we want to observe
        public PatronObserver(Patron patron) { 
            this.patron = patron;
        }
        
        @Override
        public void update(String message) {
            System.out.println("Notification for Patron " + patron.getName() + ": " + message);
        }
    }
}
