package com.system.vacancy.vacancySystemCore.vacancyManager.model.dto;

public record ConfigurationAppDto(
        String oldName,
        String name,
        Integer perPage,
        Boolean current
) {}
