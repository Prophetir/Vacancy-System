package com.system.vacancy.contracts.vacancy.model.param;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record SalaryDto(
        Integer from,
        Integer to,

        String currency,
        Boolean gross
) {}