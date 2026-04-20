package com.ooad.registration.observer;

import com.ooad.registration.model.User;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * EventManager — the Subject in the Observer (Behavioral) design pattern.
 *
 * Design Pattern: OBSERVER
 * Maintains a registry of observers per event type and notifies them when events occur.
 *
 * Design Pattern: SINGLETON (Framework-enforced)
 * As a Spring @Component, this bean is a singleton by default — only one instance
 * exists in the application context, demonstrating the Singleton pattern
 * enforced by the Spring Framework.
 */
@Component
public class EventManager {

    private final Map<String, List<EventObserver>> listeners = new HashMap<>();

    /**
     * Subscribe an observer to a specific event type.
     */
    public void subscribe(String eventType, EventObserver observer) {
        listeners.computeIfAbsent(eventType, k -> new ArrayList<>()).add(observer);
    }

    /**
     * Unsubscribe an observer from a specific event type.
     */
    public void unsubscribe(String eventType, EventObserver observer) {
        List<EventObserver> observers = listeners.get(eventType);
        if (observers != null) {
            observers.remove(observer);
        }
    }

    /**
     * Notify all observers subscribed to the given event type.
     */
    public void notify(String eventType, String message, User user) {
        List<EventObserver> observers = listeners.get(eventType);
        if (observers != null) {
            for (EventObserver observer : observers) {
                observer.onEvent(eventType, message, user);
            }
        }
    }
}
