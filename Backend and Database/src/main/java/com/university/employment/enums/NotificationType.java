package com.university.employment.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Notification type enumeration.
 */
@Getter
@AllArgsConstructor
public enum NotificationType {
    SYSTEM(1, "System message"),
    APPLICATION_STATUS(2, "Application status"),
    ACTIVITY_REMINDER(3, "Activity reminder");

    private final Integer code;
    private final String desc;

    public static NotificationType getByCode(Integer code) {
        for (NotificationType type : values()) {
            if (type.getCode().equals(code)) {
                return type;
            }
        }
        return null;
    }
}

