package com.system.vacancy.vacancySystemCore.vacancyManager.config;

import com.system.vacancy.contracts.vacancy.model.VacancyDto;
import com.system.vacancy.contracts.vacancy.model.param.EmployerDto;
import com.system.vacancy.telegramBot.application.model.FavoriteDto;
import com.system.vacancy.telegramBot.application.model.ResponseVacancyDto;
import com.system.vacancy.vacancySystemCore.vacancyManager.model.entity.VacancyEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface VacancyMapper {

    ResponseVacancyDto vacancyDtoToResponseVacancyDto(VacancyDto vacancyDto);

    @Mapping(target = "id", source = "vacancyId")
    VacancyDto vacancyEntityToVacancyDto(VacancyEntity vacancy);

    VacancyEntity favoriteDtoToVacancyEntity(FavoriteDto favoriteDto);

    FavoriteDto vacancyEntityToFavoriteDto(VacancyEntity vacancy);

    VacancyEntity updateVacancyEntityFromFavoriteDto(FavoriteDto favoriteDto,
                                                     @MappingTarget VacancyEntity vacancy);

    default String toStringEmployer(EmployerDto employer) {
        return employer.name();
    }
}
