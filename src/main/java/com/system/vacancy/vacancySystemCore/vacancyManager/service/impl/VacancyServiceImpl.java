package com.system.vacancy.vacancySystemCore.vacancyManager.service.impl;

import com.system.vacancy.contracts.vacancy.model.VacanciesResponseDto;
import com.system.vacancy.contracts.vacancy.model.VacancyDto;
import com.system.vacancy.contracts.vacancy.model.filter.VacancyFilterParameters;
import com.system.vacancy.externalSources.hhClient.service.ClientService;
import com.system.vacancy.telegramBot.application.model.FavoriteDto;
import com.system.vacancy.telegramBot.application.model.ResponseVacancyDto;
import com.system.vacancy.telegramBot.application.model.ResponseVacancyPaginationDto;
import com.system.vacancy.vacancySystemCore.vacancyManager.config.ConfigurationAppMapper;
import com.system.vacancy.vacancySystemCore.vacancyManager.config.VacancyMapper;
import com.system.vacancy.vacancySystemCore.vacancyManager.model.dto.ConfigurationAppDto;
import com.system.vacancy.vacancySystemCore.vacancyManager.model.entity.ConfigurationAppEntity;
import com.system.vacancy.vacancySystemCore.vacancyManager.model.entity.VacancyEntity;
import com.system.vacancy.vacancySystemCore.vacancyManager.repository.ConfigurationAppRepository;
import com.system.vacancy.vacancySystemCore.vacancyManager.repository.VacancyRepository;
import com.system.vacancy.vacancySystemCore.vacancyManager.service.VacancyService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VacancyServiceImpl implements VacancyService {

    private final VacancyRepository vacancyRepo;

    private final ConfigurationAppRepository configRepo;

    private final ClientService clientService;

    private final ConfigurationAppMapper configMapper;

    private final VacancyMapper vacancyMapper;

    private ConfigurationAppDto currentConfig;

    /**-----------------------------| REQUEST |-----------------------------**/

    @Override
    public ResponseVacancyPaginationDto requestVacancies(VacancyFilterParameters parameters) {
        parameters.setPer_page(currentConfig.perPage());

        VacanciesResponseDto response = clientService.getVacancies(parameters);

        List<FavoriteDto> favoritesDto = vacancyRepo.findByFavorite(true)
                .stream().map(vacancyMapper::vacancyEntityToFavoriteDto).toList();

        response.items().forEach(vacancy -> {
            for (FavoriteDto favoriteDto : favoritesDto)
                if (favoriteDto.vacancyId().equals(vacancy.getId()))
                    vacancy.setFavorite(true);
        });

        return new ResponseVacancyPaginationDto(
                response.items().stream().map(vacancyMapper::vacancyDtoToResponseVacancyDto).toList(),
                response.perPage(),
                response.pages(),
                response.found());
    }

    @Override
    public VacancyDto requestVacancy(String vacancyId) {
        return clientService.getVacancy(vacancyId);
    }

    /**------------------------------| FAVORITE |------------------------------**/

    @Override
    public ResponseVacancyPaginationDto requestAllFavorites() {
        ConfigurationAppDto configDto =
                configMapper.configAppEntityToConfigAppDto(configRepo.findByName("default"));

        List<FavoriteDto> favoritesDto = vacancyRepo.findByFavorite(true)
                .stream().map(vacancyMapper::vacancyEntityToFavoriteDto).toList();

        List<ResponseVacancyDto> responseDto = favoritesDto.stream()
                .map(favorite -> {
                    VacancyDto vacancyDto = clientService.getVacancy(favorite.vacancyId());
                    vacancyDto.setFavorite(true);

                    return vacancyMapper.vacancyDtoToResponseVacancyDto(vacancyDto);
                })
                .toList();

        Integer countPages = (int) Math.ceil((double) responseDto.size() / configDto.perPage());

        return new ResponseVacancyPaginationDto(
                responseDto,
                configDto.perPage(),
                countPages,
                responseDto.size()
        );
    }

    @Override
    public void addFavorite(FavoriteDto favorite) {
        if (vacancyRepo.findByVacancyId(favorite.vacancyId()) == null)
            vacancyRepo.save(vacancyMapper.favoriteDtoToVacancyEntity(favorite));
        else {
            vacancyRepo.save(vacancyMapper.updateVacancyEntityFromFavoriteDto(
                    favorite, vacancyRepo.findByVacancyId(favorite.vacancyId())));
        }
    }

    @Override
    public void deleteFavorite(String vacancyId, String name) {
        if (vacancyRepo.findByVacancyIdAndName(vacancyId, name) != null) {
            VacancyEntity vacancy = vacancyRepo.findByVacancyIdAndName(vacancyId, name);
            vacancy.setFavorite(false);

            vacancyRepo.save(vacancy);
        }
    }

    @Override
    public void deleteAllFavorites() {
        vacancyRepo.findByFavorite(true)
                .forEach(favorite -> favorite.setFavorite(false));
    }

    /**------------------------------| VIEWED |------------------------------**/

    @Override
    public ResponseVacancyPaginationDto requestAllViewedVacancies() {
        ConfigurationAppDto configDto =
                configMapper.configAppEntityToConfigAppDto(configRepo.findByName("default"));

        List<VacancyDto> vacanciesDto = vacancyRepo.findByViewed((true))
                .stream().map(vacancyMapper::vacancyEntityToVacancyDto).toList();

        Integer countPages = (int) Math.ceil((double) vacanciesDto.size() / configDto.perPage());

//        return new ResponseVacancyPaginationDto(
//                vacanciesDto,
//                configDto.perPage(),
//                countPages,
//                vacanciesDto.size()
//        );
        return null;
    }

    /**------------------------------| CONFIGURATION |------------------------------**/

    @Override
    public void enableConfiguration(String name) {
        if (configRepo.findByName(name) != null) {
            configRepo.findByName(currentConfig.name()).setCurrent(false);

            ConfigurationAppEntity newCurrentConfig = configRepo.findByName(name);
            newCurrentConfig.setCurrent(true);

            configRepo.save(newCurrentConfig);

            currentConfig = configMapper.configAppEntityToConfigAppDto(newCurrentConfig);
        } else
            System.out.println("\n----------| Конфигурации " + name + " не существует |----------\n");
    }

    @Override
    public List<ConfigurationAppDto> requestAllConfigurations() {
        return configRepo.findAll()
                .stream().map(configMapper::configAppEntityToConfigAppDto).toList();
    }

    @Override
    public void createFormConfiguration(ConfigurationAppDto configurationDto) {
        if (configRepo.findByName(configurationDto.name()) == null)
            configRepo.save(configMapper.configAppDtoToConfigEntity(configurationDto));
        else
            System.out.println("---------| Конфигурация под этим именем уже существует |----------");
    }

    @Override
    public ConfigurationAppDto updateFormConfiguration(ConfigurationAppDto configuration) {
        if (configRepo.findByName(configuration.oldName()) != null) {
            ConfigurationAppEntity configEntity = configRepo.findByName(configuration.oldName());

            configMapper.updateEntity(configuration, configEntity);

            configRepo.save(configEntity);

            return configMapper.configAppEntityToConfigAppDto(configEntity);
        } else {
            System.out.println("---------| Конфигурации под этим именем не существует |----------");
            return null;
        }
    }

    @Override
    public void deleteFormConfiguration(String name) {
        if (configRepo.findByName(name) != null)
            configRepo.delete(configRepo.findByName(name));
        else
            System.out.println("---------| Конфигурации под этим именем не существует |----------");
    }

    /**------------------------------| UTIL |------------------------------**/

    @PostConstruct
    private void enableDefaultConfigureIfCurrentNotFound() {
        ConfigurationAppEntity currentConfig = configRepo.findAll().stream()
                .filter(config -> config.getCurrent() == true)
                .findFirst()
                .orElseGet(() -> configRepo.findByName("default"));

        System.out.println(
                "\n" +  currentConfig.getId()      + "\n" +
                        currentConfig.getName()    + "\n" +
                        currentConfig.getPerPage() + "\n" +
                        currentConfig.getCurrent() + "\n");

        this.currentConfig = configMapper.configAppEntityToConfigAppDto(currentConfig);
    }
}
