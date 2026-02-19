package com.airtribe.librarytrack.observer;

import com.airtribe.librarytrack.observer.LibraryEventListener.ObserverInterface;
/**
 * The LibraryEventPublisher class defines an interface for publishers that want to notify observers about library events.
 * It contains methods to subscribe, unsubscribe, and notify observers when an event occurs in the library system.
 */

    public interface LibraryEventPublisher {

        void subscribe(ObserverInterface observer); // Method to subscribe an observer to receive updates
        void unsubscribe(ObserverInterface observer);
        void notifyObservers(String message);
    
    }

