package com.system.vacancy.contracts.vacancy.model.param;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record AddressDto(
        String city,
        String street,
        String building
) {}
