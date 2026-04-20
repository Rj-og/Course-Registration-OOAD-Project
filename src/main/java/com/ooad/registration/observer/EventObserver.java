package com.ooad.registration.observer;

import com.ooad.registration.model.User;

/**
 * Observer interface — part of the Observer (Behavioral) design pattern.
 *
 * Design Pattern: OBSERVER
 * Defines a contract for objects that should be notified when
 * domain events occur (e.g., enrollment, course approval).
 *
 * Design Principle: OCP — New observer types can be added without
 * modifying the EventManager or existing observers.
 */
public interface EventObserver {

    /**
     * Called when an event occurs.
     *
     * @param eventType The type of event (e.g., "ENROLLMENT", "COURSE_APPROVED")
     * @param message   A human-readable message describing the event
     * @param user      The user to be notified
     */
    void onEvent(String eventType, String message, User user);
}
