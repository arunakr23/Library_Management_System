package com.airtribe.librarytrack.observer;

/**
 * ObserverInterface defines a contract for observers that want to receive updates about library events.
 * It contains a single method, update, which will be called when an event occurs in the library system.
 */
public interface ObserverInterface {
    /**
     * Receives an event message from the publisher.
     *
     * @param message event message to be delivered to observers
     */
    void update(String message);
}