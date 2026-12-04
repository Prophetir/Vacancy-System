package com.system.vacancy.contracts.vacancy.util.filter;

import lombok.Getter;

import java.util.Arrays;

@Getter
public enum EducationParam {

    NOT_EDUCATION("not_required_or_not_specified"), // Не требуется или не указано
    SPECIAL_SECONDARY("special_secondary"), // Среднее специальное
    HIGHER("higher"); // Высшее

    private final String education;

    EducationParam(String education) {
        this.education = education;
    }

    public static EducationParam fromValue(String education) {
        return Arrays.stream(values())
                .filter(item -> item.education.equals(education))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Invalid education: " + education));
    }
}
