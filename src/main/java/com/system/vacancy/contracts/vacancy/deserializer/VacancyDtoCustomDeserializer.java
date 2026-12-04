package com.system.vacancy.contracts.vacancy.deserializer;

import com.system.vacancy.contracts.vacancy.model.VacancyDto;
import com.system.vacancy.contracts.vacancy.model.param.AddressDto;
import com.system.vacancy.contracts.vacancy.model.param.EmployerDto;
import com.system.vacancy.contracts.vacancy.model.param.SalaryDto;
import com.system.vacancy.contracts.vacancy.util.filter.*;
import org.springframework.stereotype.Component;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ValueDeserializer;

import java.util.stream.StreamSupport;

@Component
public class VacancyDtoCustomDeserializer extends ValueDeserializer<VacancyDto> {

    @Override
    public VacancyDto deserialize(JsonParser p, DeserializationContext ctxt) throws JacksonException {
        JsonNode node = p.readValueAsTree();

        return VacancyDto.builder()
                .id(node.path("id")
                        .asString())
                .name(node.path("name")
                        .asString())
                .experience(ExperienceParam.fromValue(node
                        .path("experience")
                        .path("id")
                        .asString()))
                .url(node.path("alternative_url")
                        .asString())
                .mode(node.path("salary_range")
                        .path("mode")
                        .path("name")
                        .asString())
                .frequency(node.path("salary_range")
                        .path("frequency")
                        .path("name")
                        .asString())
                .publishedAt(node.path("published_at")
                        .asString())
                .createdAt(node.path("created_at")
                        .asString())
                .salary(ctxt.readTreeAsValue(node
                        .get("salary_range"), SalaryDto.class))
                .employer(ctxt.readTreeAsValue(node
                        .get("employer"), EmployerDto.class))
                .address(ctxt.readTreeAsValue(node
                        .get("address"), AddressDto.class))
                .employmentForm(EmploymentForm.valueOf(node
                        .path("employment_form")
                        .path("id").asString()))
                .contacts(StreamSupport.stream(node
                                .path("contacts").spliterator(), false)
                        .map(item ->
                                item.path("name")
                                        .asString())
                        .toList())
                .workFormat(StreamSupport.stream(node
                                .path("work_format").spliterator(), false)
                        .map(item ->
                                WorkFormatParam.valueOf(item.path("id").asString()))
                        .toList())
                .workingHours(StreamSupport.stream(node
                                .path("working_hours").spliterator(), false)
                        .map(item ->
                                WorkingHoursFormatParam.valueOf(item.path("id").asString()))
                        .toList())
                .workScheduleByDays(StreamSupport.stream(node
                                .path("work_schedule_by_days").spliterator(), false)
                        .map(item ->
                                WorkScheduleByDaysParam.valueOf(item.path("id").asString()))
                        .toList())
                .build();
    }
}
