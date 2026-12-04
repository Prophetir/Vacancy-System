package com.system.vacancy.contracts.vacancy.model.param;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * text - наименование работодателя
 * url - ссылка на профиль работодателя.
 * accredited - аккредитован ли работодатель
 * additionalCheck - проходит ли аккаунт работодателя проверку. Если true - временно недоступен
 * trusted - прошёл ли аккаунт работодателя проверку модерации hh.ru
 * **/
@JsonIgnoreProperties(ignoreUnknown = true)
public record EmployerDto (
        String name,

        @JsonProperty("alternative_url")
        String url,

        @JsonProperty("accredited_it_employer")
        Boolean accredited,

        @JsonProperty("employer_on_additional_check")
        Boolean additionalCheck,

        Boolean trusted
){}
