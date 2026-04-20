package com.ooad.registration.model;

/**
 * Enum representing the lifecycle status of a Course.
 * Demonstrates the State pattern concept — courses transition through defined states.
 */
public enum CourseStatus {
    CREATED,
    PENDING_APPROVAL,
    APPROVED,
    OPEN,
    FULL,
    CLOSED
}
