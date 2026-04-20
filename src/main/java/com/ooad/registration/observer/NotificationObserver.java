package com.ooad.registration.observer;

import com.ooad.registration.model.Notification;
import com.ooad.registration.model.User;
import com.ooad.registration.repository.NotificationRepository;
import org.springframework.stereotype.Component;

/**
 * Concrete Observer — persists notifications to the database when events occur.
 *
 * Design Pattern: OBSERVER (Behavioral)
 * This is a concrete implementation of EventObserver.
 * It reacts to domain events by creating and saving Notification entities.
 */
@Component
public class NotificationObserver implements EventObserver {

    private final NotificationRepository notificationRepository;

    public NotificationObserver(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @Override
    public void onEvent(String eventType, String message, User user) {
        Notification notification = new Notification(user, message);
        notificationRepository.save(notification);
    }
}
