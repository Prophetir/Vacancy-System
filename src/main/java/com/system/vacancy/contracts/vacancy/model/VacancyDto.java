package com.system.vacancy.contracts.vacancy.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.system.vacancy.contracts.vacancy.deserializer.VacancyDtoCustomDeserializer;
import com.system.vacancy.contracts.vacancy.model.param.AddressDto;
import com.system.vacancy.contracts.vacancy.model.param.EmployerDto;
import com.system.vacancy.contracts.vacancy.model.param.SalaryDto;
import com.system.vacancy.contracts.vacancy.util.filter.*;
import lombok.Builder;
import lombok.Data;
import tools.jackson.databind.annotation.JsonDeserialize;

import java.util.List;

@Builder
@Data
@JsonDeserialize(using = VacancyDtoCustomDeserializer.class)
@JsonIgnoreProperties(ignoreUnknown = true)
public class VacancyDto {
    private String id;
    private String name;
    private ExperienceParam experience;

    private String url;
    private String mode;
    private String frequency;

    private Boolean viewed;
    private Boolean favorite;

    @JsonProperty(value = "published_at")
    private String publishedAt;

    @JsonProperty(value = "created_at")
    private String createdAt;

    private List<String> contacts;

    @JsonProperty(value = "employment_form")
    private EmploymentForm employmentForm;

    @JsonProperty(value = "work_format")
    private List<WorkFormatParam> workFormat;

    @JsonProperty(value = "working_hours")
    private List<WorkingHoursFormatParam> workingHours;

    @JsonProperty(value = "work_schedule_by_days")
    private List<WorkScheduleByDaysParam> workScheduleByDays;

    private SalaryDto salary;

    private EmployerDto employer;

    private AddressDto address;
}