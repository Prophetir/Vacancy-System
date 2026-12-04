package com.system.vacancy.telegramBot.application.service.impl;

import com.system.vacancy.contracts.vacancy.model.filter.VacancyFilterParameters;
import com.system.vacancy.telegramBot.application.config.FilterVacancyMapper;
import com.system.vacancy.telegramBot.application.model.FavoriteDto;
import com.system.vacancy.telegramBot.application.model.ResponseVacancyPaginationDto;
import com.system.vacancy.telegramBot.application.model.VacancyFilterDto;
import com.system.vacancy.telegramBot.application.service.VacanciesAppService;
import com.system.vacancy.vacancySystemCore.vacancyManager.model.dto.ConfigurationAppDto;
import com.system.vacancy.vacancySystemCore.vacancyManager.service.VacancyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class VacanciesAppServiceImpl implements VacanciesAppService {

    private final FilterVacancyMapper mapper;

    private final VacancyService vacancyService;

    /**------------------------------| VACANCY |------------------------------**/

    @Override
    public ResponseVacancyPaginationDto searchVacancy(VacancyFilterDto filter) {
        return vacancyService.requestVacancies(mapper.toFilterParameters(filter));
    }

    /**------------------------------| FAVORITE |------------------------------**/

    @Override
    public void addFavorite(FavoriteDto favoriteDto) {
        vacancyService.addFavorite(favoriteDto);
    }

    @Override
    public ResponseVacancyPaginationDto getAllFavorites() {
        return vacancyService.requestAllFavorites();
    }

    @Override
    public void deleteFavorite(String vacancyId, String name) {
        vacancyService.deleteFavorite(vacancyId, name);
    }

    @Override
    public void deleteAllFavorites() {
        vacancyService.deleteAllFavorites();
    }

    /**------------------------------| CONFIGURATION |------------------------------**/

    @Override
    public void enableConfiguration(String name) {
        vacancyService.enableConfiguration(name);
    }

    @Override
    public List<ConfigurationAppDto> getAllConfigurations() {
        return vacancyService.requestAllConfigurations();
    }

    @Override
    public void createConfiguration(ConfigurationAppDto configurationDto) {
        vacancyService.createFormConfiguration(configurationDto);
    }

    @Override
    public ConfigurationAppDto updateConfiguration(ConfigurationAppDto configurationAppDto) {
        return vacancyService.updateFormConfiguration(configurationAppDto);
    }

    @Override
    public void deleteConfiguration(String name) {
        vacancyService.deleteFormConfiguration(name);
    }
}
