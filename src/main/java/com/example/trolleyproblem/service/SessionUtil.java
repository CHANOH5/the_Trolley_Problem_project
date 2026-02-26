package com.example.trolleyproblem.service;

import com.example.trolleyproblem.domain.AgeGroup;
import com.example.trolleyproblem.domain.Gender;
import com.example.trolleyproblem.exception.ApiException;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;

public final class SessionUtil {
    public static final String ATTR_GENDER = "gender";
    public static final String ATTR_AGE_GROUP = "ageGroup";
    public static final String ATTR_LAST_REQ_AT = "lastReqAt";

    private SessionUtil() {
    }

    public static Gender requireGender(HttpSession session) {
        Object value = session.getAttribute(ATTR_GENDER);
        if (value instanceof Gender) {
            return (Gender) value;
        }
        throw new ApiException("ONBOARDING_REQUIRED", "성별/연령대 선택이 필요합니다.", HttpStatus.BAD_REQUEST);
    }

    public static AgeGroup requireAgeGroup(HttpSession session) {
        Object value = session.getAttribute(ATTR_AGE_GROUP);
        if (value instanceof AgeGroup) {
            return (AgeGroup) value;
        }
        throw new ApiException("ONBOARDING_REQUIRED", "성별/연령대 선택이 필요합니다.", HttpStatus.BAD_REQUEST);
    }
}
