package com.system.vacancy.telegramBot.application.controller.impl;

import com.system.vacancy.telegramBot.application.controller.ConfigurationAppController;
import com.system.vacancy.telegramBot.application.controller.VacanciesAppController;
import com.system.vacancy.telegramBot.application.model.FavoriteDto;
import com.system.vacancy.telegramBot.application.model.ResponseVacancyPaginationDto;
import com.system.vacancy.telegramBot.application.model.VacancyFilterDto;
import com.system.vacancy.telegramBot.application.service.VacanciesAppService;
import com.system.vacancy.vacancySystemCore.vacancyManager.model.dto.ConfigurationAppDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1")
public class MiniAppControllerImpl implements VacanciesAppController, ConfigurationAppController {

    private final VacanciesAppService service;

    /**------------------------------| VACANCY |------------------------------**/

    @Override
    public ResponseVacancyPaginationDto searchVacancies(VacancyFilterDto filter) {
        return service.searchVacancy(filter);
    }

    /**------------------------------| FAVORITE |------------------------------**/

    @Override
    public ResponseVacancyPaginationDto getAllFavorites() {
        return service.getAllFavorites();
    }

    @Override
    public void addFavorite(FavoriteDto favorite) {
        service.addFavorite(favorite);
    }

    @Override
    public void deleteFavorite(String vacancyId, String name) {
        service.deleteFavorite(vacancyId, name);
    }

    @Override
    public void deleteAllFavorites() {
        service.deleteAllFavorites();
    }

    /**------------------------------| CONFIGURATION |------------------------------**/

    @Override
    public void enableConfiguration(String name) {
        service.enableConfiguration(name);
    }

    @Override
    public List<ConfigurationAppDto> getAllConfigurations() {
        return service.getAllConfigurations();
    }

    @Override
    public void createConfiguration(ConfigurationAppDto configurationDto) {
        service.createConfiguration(configurationDto);
    }

    @Override
    public ConfigurationAppDto updateConfiguration(ConfigurationAppDto configurationAppDto) {
        return service.updateConfiguration(configurationAppDto);
    }

    @Override
    public void deleteConfiguration(String name) {
        service.deleteConfiguration(name);
    }
}
