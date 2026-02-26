package com.example.trolleyproblem.service;

import com.example.trolleyproblem.domain.AgeGroup;
import com.example.trolleyproblem.domain.Gender;

public final class SegmentKeyUtil {
    private SegmentKeyUtil() {
    }

    public static String all() {
        return "ALL";
    }

    public static String gender(Gender gender) {
        return "G:" + gender.name();
    }

    public static String age(AgeGroup ageGroup) {
        return "A:" + ageGroup.getCode();
    }

    public static String genderAge(Gender gender, AgeGroup ageGroup) {
        return "G:" + gender.name() + "|A:" + ageGroup.getCode();
    }
}
