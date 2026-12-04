package com.system.vacancy.externalSources.hhClient.client;

import com.system.vacancy.contracts.vacancy.model.VacanciesResponseDto;
import com.system.vacancy.contracts.vacancy.model.VacancyDto;
import com.system.vacancy.contracts.vacancy.model.filter.VacancyFilterParameters;
import lombok.NonNull;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.cloud.openfeign.SpringQueryMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.*;

/**
 *  HhClient предназначен для отправки запросов на hh.ru и hh.api.ru
 * **/
@FeignClient(
        name = "HhClient",
        url = "https://api.hh.ru"
)
public interface HhClient {

    /**------------------------------| VACANCIES |------------------------------**/

    /**
     * Запрашивает одну вакансию по её id-номеру
     * **/
    @GetMapping("/vacancies/{vacancyId}")
    VacancyDto getVacancy(@RequestHeader("HH-User-Agent") String agent,
                          @RequestHeader("Authorization") String authorization,
                          @PathVariable String vacancyId);

    /**
     * Запрашивает список вакансий на основе параметров фильтра VacancyFilterParameters
     * **/
    @GetMapping("/vacancies")
    VacanciesResponseDto getVacancies(@RequestHeader("HH-User-Agent") String agent,
                                      @RequestHeader("Authorization") String authorization,
                                      @SpringQueryMap VacancyFilterParameters parameters);

    /**------------------------------| AUTHORIZATION |------------------------------**/

    /**
     * Запрашивает токен authorize для авторизации пользователей
     * **/
    @GetMapping("/oauth/authorize")
    String authorization(@RequestBody MultiValueMap<@NonNull String, String> multiMap);

    /**------------------------------| TOKEN |------------------------------**/

    /**
     * Запрашивает accessToken для авторизации приложения
     * **/
    @PostMapping("/token")
    String token(@RequestHeader("HH-User-Agent") String agent,
                 @RequestBody MultiValueMap<@NonNull String, String> multiMap);

    /**------------------------------| OTHER |------------------------------**/

    /**
     * Запрашивает информацию о пользователе
     * **/
    @GetMapping("/me")
    String checkMe(@RequestHeader("HH-User-Agent") String agent,
                   @RequestHeader("Authorization") String token);
}
