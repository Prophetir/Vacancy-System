package com.system.vacancy.externalSources.hhClient.service;

import com.system.vacancy.contracts.vacancy.model.VacanciesResponseDto;
import com.system.vacancy.contracts.vacancy.model.VacancyDto;
import com.system.vacancy.contracts.vacancy.model.filter.VacancyFilterParameters;
import org.springframework.cloud.openfeign.SpringQueryMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.Map;

public interface ClientService {

    /**------------------------------| VACANCY |------------------------------**/

    /**
     * Служит для получения списка вакансий на основе фильтра параметров VacancyFilterParameters
     * **/
    @GetMapping("/vacancies")
    VacanciesResponseDto getVacancies(@SpringQueryMap VacancyFilterParameters parameters);

    /**
     * Служит для получения списка вакансий по её id-номеру
     * **/
    @GetMapping("/vacancies/{vacancyId}")
    VacancyDto getVacancy(@RequestHeader String vacancyId);

    /**------------------------------| AUTHORIZATION |------------------------------**/

    /**
     * Служит для авторизации пользователя приложения.
     * Запрашивает accessToken и refreshToken.
     * Необходимо для работы пользователям.
     * **/
    @GetMapping("/oauth/authorize")
    String authorization();

    /**------------------------------| TOKEN |------------------------------**/

    /**
     * Запрашивает accessToken токен приложения.
     * Токен необходим для работы от имени приложения.
     * **/
    @PostMapping("/token/get")
    String getAppToken();

    /**
     * Обновляет срок действия accessToken
     * **/
    @PostMapping("/token/refresh")
    String refreshToken();

    /**------------------------------| FUNCTIONAL |------------------------------**/

    /**
     * Запрашивает информацию о пользователе.
     * **/
    @GetMapping("/me")
    String checkMe();
}
