package com.university.employment.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * User type enumeration.
 */
@Getter
@AllArgsConstructor
public enum UserType {
    STUDENT(1, "Student"),
    HR(2, "HR"),
    TEACHER(3, "Teacher"),
    ADMIN(4, "Administrator");

    private final Integer code;
    private final String desc;

    public static UserType getByCode(Integer code) {
        for (UserType userType : values()) {
            if (userType.getCode().equals(code)) {
                return userType;
            }
        }
        return null;
    }
}

