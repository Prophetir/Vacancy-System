package com.system.vacancy.externalSources.hhClient.service.impl;

import com.system.vacancy.contracts.vacancy.model.VacanciesResponseDto;
import com.system.vacancy.contracts.vacancy.model.VacancyDto;
import com.system.vacancy.contracts.vacancy.model.filter.VacancyFilterParameters;
import com.system.vacancy.externalSources.hhClient.client.HhClient;
import com.system.vacancy.externalSources.hhClient.service.ClientService;
import com.system.vacancy.externalSources.hhClient.util.HhConfigurationProperties;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Отложу разработку до подходящего момента, сейчас не вижу смысла в сервисе.
 * Сейчас сохранение токенов в файлах - это временная мера для тестирования.
 *
 * Не доработал сохранение connections. Думаю убрать логику connections.
 **/

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {

    private final HhClient hhClient;

    private final HhConfigurationProperties properties;

    /**------------------------------| VACANCY |------------------------------**/

    @Override
    public VacanciesResponseDto getVacancies(VacancyFilterParameters parameters) {
        return hhClient.getVacancies(properties.hhUserAgent(), getApplicationToken(), parameters);
    }

    @Override
    public VacancyDto getVacancy(String vacancyId) {
        return hhClient.getVacancy(properties.hhUserAgent(), getApplicationToken(), vacancyId);
    }

    /**------------------------------| AUTHORIZATION |------------------------------**/

    @Override
    public String authorization() {
        return hhClient.authorization(buildMultiMap(properties.grantTypeAuthorizationCode()));
    }

    /**------------------------------| TOKEN |---------------------------------------**/

    @Override
    public String getAppToken() {
        String token = hhClient.token(properties.hhUserAgent(),
                buildMultiMap(properties.grantTypeClientCredentials()));

        saveApplicationToken(token);

        return token;
    }

    @Override
    public String refreshToken() {
        String token = hhClient.token(properties.hhUserAgent(),
                buildMultiMapRefreshToken(properties.grantTypeRefreshToken(), getRefreshToken()));

        return token;
    }

    /**------------------------------| OTHER |---------------------------------------**/

    @Override
    public String checkMe() {
        return hhClient.checkMe(properties.hhUserAgent(), getAccessToken());
    }

    /**------------------------------| UTILS |---------------------------------------**/

    private MultiValueMap<@NonNull String, String> buildMultiMap(String grantType) {
        MultiValueMap<@NonNull String, String> multiMap = new LinkedMultiValueMap<>();

        multiMap.add("client_id",     properties.clientId());
        multiMap.add("client_secret", properties.clientSecret());
        multiMap.add("grant_type",    grantType);

        return multiMap;
    }

    private MultiValueMap<@NonNull String, String> buildMultiMapRefreshToken(String grantType, String token) {
        MultiValueMap<@NonNull String, String> multiMap = new LinkedMultiValueMap<>();

        multiMap.add("grant_type",    grantType);
        multiMap.add("refresh_token", token);

        return multiMap;
    }

    /**
     * Система save/get токенов является временной заглушкой, не более
     * **/
    private final Path accessPath      = Path.of("D:\\java_projects\\Vacancy_System\\src\\main\\resources\\hh-access-token.txt");
    private final Path applicationPath = Path.of("D:\\java_projects\\Vacancy_System\\src\\main\\resources\\hh-application-token.txt");
    private final Path refreshPath     = Path.of("D:\\java_projects\\Vacancy_System\\src\\main\\resources\\hh-refresh-token.txt");

    public String getApplicationToken() {
        String token = null;

        try {
            if (Files.notExists(applicationPath)) {
                System.out.println(
                        "\n----------| Reade Application Token |----------\n" +
                                "                 Токен не найден                   " +
                                "\n----------| Reade Application Token |----------\n");
                throw new IOException("Файл токена не был найден.");
            }

            token = Files.readString(applicationPath).trim();
        } catch (IOException e) { e.printStackTrace(); }

        return token;
    }

    public String getAccessToken() {

        String token = null;

        try {
            if (Files.notExists(accessPath)) {
                System.out.println(
                        "\n----------| Reade Access Token |----------\n" +
                                "               Токен не найден                " +
                                "\n----------| Reade Access Token |----------\n");
                throw new IOException("Файл токена не был найден.");
            }

            token = Files.readString(accessPath).trim();
        } catch (IOException e) { e.printStackTrace(); }

        return token;
    }

    public String getRefreshToken() {
        String token = null;

        try {
            if (Files.notExists(refreshPath)) {
                System.out.println(
                        "\n----------| Reade Refresh Token |----------\n" +
                                "               Токен не найден                " +
                                "\n----------| Reade Refresh Token |----------\n");
                throw new IOException("Файл токена не был найден.");
            }

            token = Files.readString(refreshPath).trim();
        } catch (IOException e) { e.printStackTrace(); }

        return token;
    }

    private void saveApplicationToken(String token) {
        try {
            if (Files.notExists(applicationPath))
                Files.createFile(applicationPath);

            Files.write(applicationPath, token.trim().getBytes());
        } catch (IOException e) { e.printStackTrace(); }
    }
}
