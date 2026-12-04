package com.system.vacancy.telegramBot.application.model;

import java.util.List;

public record ResponseVacancyPaginationDto(
        List<ResponseVacancyDto> vacancies,

        Integer perPage,
        Integer countPages,
        Integer countVacancies
) {}
