package com.system.vacancy.telegramBot.application.model;

public record FavoriteDto(
        String vacancyId,
        String name,
        String url,
        Boolean favorite
) {}
