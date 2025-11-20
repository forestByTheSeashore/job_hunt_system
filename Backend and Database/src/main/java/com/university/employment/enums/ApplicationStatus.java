package com.university.employment.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Job application status enumeration.
 */
@Getter
@AllArgsConstructor
public enum ApplicationStatus {
    APPLIED(1, "Applied"),
    VIEWED(2, "Reviewed"),
    INVITED(3, "Interview invited"),
    HIRED(4, "Hired"),
    REJECTED(5, "Rejected");

    private final Integer code;
    private final String desc;

    public static ApplicationStatus getByCode(Integer code) {
        for (ApplicationStatus status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }
}

