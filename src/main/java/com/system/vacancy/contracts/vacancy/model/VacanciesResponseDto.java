package com.system.vacancy.contracts.vacancy.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record VacanciesResponseDto(
        List<VacancyDto> items,

        Integer found,
        Integer pages,
        Integer page,

        @JsonProperty("per_page") Integer perPage,
        @JsonProperty("alternative_url") String url
) {}
