package com.system.vacancy.telegramBot.application.config;

import com.system.vacancy.contracts.vacancy.model.filter.VacancyFilterParameters;
import com.system.vacancy.contracts.vacancy.model.param.EmployerDto;
import com.system.vacancy.contracts.vacancy.util.filter.EducationParam;
import com.system.vacancy.contracts.vacancy.util.filter.ExperienceParam;
import com.system.vacancy.telegramBot.application.model.VacancyFilterDto;
import org.mapstruct.Condition;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface FilterVacancyMapper {

    /**-----------------------------| FILTER |-----------------------------**/

    @Mapping(target = "area", source = "dto.city")
    VacancyFilterParameters toFilterParameters(VacancyFilterDto dto);

    /**-----------------------------| UTILS |-----------------------------**/

    default String toStringEducation(EducationParam education) {
        return education != null ? education.getEducation() : null;
    }

    default String toStringExperience(ExperienceParam experience) {
        return experience.getExperience() != null ? experience.getExperience() : null;
    }

    default String toStringEmployer(EmployerDto employer) {
        return employer.name();
    }

    @Condition
    default boolean isNotNull(ExperienceParam experience) {
        return experience != null;
    }

    @Condition
    default boolean isNotNull(EmployerDto employer) {
        return employer != null;
    }
}
