package com.ooad.registration.repository;

import com.ooad.registration.model.Notification;
import com.ooad.registration.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for Notification entity.
 * Supports the Observer pattern by persisting notifications for users.
 */
@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByUserOrderByTimestampDesc(User user);

    List<Notification> findByUserAndIsReadFalseOrderByTimestampDesc(User user);

    long countByUserAndIsReadFalse(User user);
}
