package com.system.vacancy.telegramBot.application.model;

import com.system.vacancy.contracts.vacancy.util.filter.DatePublicParam;
import com.system.vacancy.contracts.vacancy.util.filter.EducationParam;
import com.system.vacancy.contracts.vacancy.util.filter.ExperienceParam;

public record VacancyFilterDto (
        String text,
        Integer salary,

        String city,
        String employer,
        String company,

        EducationParam education,
        ExperienceParam experience,
        DatePublicParam datePublicParam
){}
