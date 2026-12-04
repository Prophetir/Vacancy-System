package com.system.vacancy.vacancySystemCore.vacancyManager.service;

import com.system.vacancy.contracts.vacancy.model.VacancyDto;
import com.system.vacancy.contracts.vacancy.model.filter.VacancyFilterParameters;
import com.system.vacancy.telegramBot.application.model.FavoriteDto;
import com.system.vacancy.telegramBot.application.model.ResponseVacancyPaginationDto;
import com.system.vacancy.vacancySystemCore.vacancyManager.model.dto.ConfigurationAppDto;

import java.util.List;

public interface VacancyService {

    /**------------------------------| VACANCY |------------------------------**/

    /**
     * Возвращает список вакансий по параметрам фильтра VacancyFilterParameters
     * **/
    ResponseVacancyPaginationDto requestVacancies(VacancyFilterParameters parameters);

    /**
     * Возвращает вакансию по её id-номеру
     * **/
    VacancyDto requestVacancy(String vacancyId);

    /**------------------------------| FAVORITE |------------------------------**/

    /**
     * Возвращает список всех "избранных" вакансий
     * **/
    ResponseVacancyPaginationDto requestAllFavorites();

    /**
     * Добавляет вакансию в "избранное" путём установки параметра Boolean favorite = true
     * **/
    void addFavorite(FavoriteDto favorite);

    /**
     * Удаляет вакансию из "избранного" путём установки параметра Boolean favorite = false
     * **/
    void deleteFavorite(String vacancyId, String name);

    /**
     * Удаляет из "избранного" все вакансии, т.е. имеющие значение параметра Boolean favorite = true
     * путём установки параметра Boolean favorite = false
     * **/
    void deleteAllFavorites();

    /**------------------------------| VIEWED |------------------------------**/

    ResponseVacancyPaginationDto requestAllViewedVacancies();

    /**------------------------------| CONFIGURATION |------------------------------**/

    void enableConfiguration(String name);

    List<ConfigurationAppDto> requestAllConfigurations();

    void createFormConfiguration(ConfigurationAppDto configurationDto);

    ConfigurationAppDto updateFormConfiguration(ConfigurationAppDto configurationAppDto);

    void deleteFormConfiguration(String name);
}
