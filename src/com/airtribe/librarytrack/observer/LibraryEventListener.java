package com.airtribe.librarytrack.observer;

/**
 * The LibraryEventListener class defines an interface for observers that want to receive updates about library events.
 * It contains a single method, update, which will be called when an event occurs in the library system.
 */

public class LibraryEventListener {

    public interface ObserverInterface {
        void update(String message);
        
    }
}
