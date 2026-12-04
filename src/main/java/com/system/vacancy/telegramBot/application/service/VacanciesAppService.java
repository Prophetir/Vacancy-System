package com.system.vacancy.telegramBot.application.service;

import com.system.vacancy.telegramBot.application.model.FavoriteDto;
import com.system.vacancy.telegramBot.application.model.ResponseVacancyPaginationDto;
import com.system.vacancy.telegramBot.application.model.VacancyFilterDto;
import com.system.vacancy.vacancySystemCore.vacancyManager.model.dto.ConfigurationAppDto;

import java.util.List;

public interface VacanciesAppService {

    /**------------------------------| VACANCY |------------------------------**/

    /**
     * Запрашивает список вакансий, соответствующих параметрам формы фильтра VacancyFilterDto
     * **/
    ResponseVacancyPaginationDto searchVacancy(VacancyFilterDto filter);

    /**------------------------------| FAVORITE |------------------------------**/

    /**
     * Запрашивает добавление вакансии в "избранное"
     * **/
    void addFavorite(FavoriteDto favoriteDto);

    /**
     * Запрашивает список всех вакансий, находящиеся в "избранном"
     * **/
    ResponseVacancyPaginationDto getAllFavorites();

    /**
     * Запрашивает удаление вакансии из "избранного"
     * **/
    void deleteFavorite(String vacancyId, String name);

    /**
     * Запрашивает удаление всех вакансий из "избранного"
     * **/
    void deleteAllFavorites();

    /**------------------------------| CONFIGURATION |------------------------------**/

    void enableConfiguration(String name);

    List<ConfigurationAppDto> getAllConfigurations();

    void createConfiguration(ConfigurationAppDto configDto);

    ConfigurationAppDto updateConfiguration(ConfigurationAppDto configDto);

    void deleteConfiguration(String name);
}
