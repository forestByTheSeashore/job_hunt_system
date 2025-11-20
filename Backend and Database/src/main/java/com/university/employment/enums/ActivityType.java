package com.university.employment.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Activity type enumeration.
 */
@Getter
@AllArgsConstructor
public enum ActivityType {
    PRESENTATION(1, "Information session"),
    JOB_FAIR(2, "Career fair");

    private final Integer code;
    private final String desc;

    public static ActivityType getByCode(Integer code) {
        for (ActivityType type : values()) {
            if (type.getCode().equals(code)) {
                return type;
            }
        }
        return null;
    }
}

