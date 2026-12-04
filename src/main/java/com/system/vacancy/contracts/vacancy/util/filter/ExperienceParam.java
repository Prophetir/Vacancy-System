package com.system.vacancy.contracts.vacancy.util.filter;

import lombok.Getter;

import java.util.Arrays;

/**
 * Опыт работы.
 * Hh принимает текстовое значение experience в качестве id для запроса
 * **/
@Getter
public enum ExperienceParam {

    NO_EXPERIENCE("noExperience"),
    ONE_TO_THREE("between1And3"),
    THREE_TO_SIX("between3And6"),
    MORE_SIX("moreThan6");

    private final String experience;

    ExperienceParam(String experience) {
        this.experience = experience;
    }

    public static ExperienceParam fromValue(String value) {
        return Arrays.stream(values())
                .filter(exp -> exp.experience.equals(value))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No such experience: " + value));
    }
}
