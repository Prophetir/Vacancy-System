package com.system.vacancy.vacancySystemCore.vacancyManager.model.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

/**
 * id - UUID-номер записи в системе.
 * vacancyId - id-номер вакансии
 * name - наименование вакансии.
 * url(alternative_url на hh.api.ru) - ссылка на расположение вакансии в интернете.
 * viewed - просмотрена ли вакансия пользователем.
 * favorite - находится ли вакансия в "избранном"
 * recordCreatedAt - дата создания записи вакансии в системе
 * **/

@Entity
@Data
@Table(name = "vacancy_db")
public class VacancyEntity {

    @Id
    @Column(name = "id", unique = true)
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "vacancy_id")
    private String vacancyId;

    @Column(name = "vacancy_name")
    private String name;

    @Column(name = "alternative_url")
    private String url;

    @Column(name = "viewed")
    private Boolean viewed;

    @Column(name = "favorite")
    private Boolean favorite;

    @Column(name = "record_created_at")
    private LocalDate recordCreateAt = LocalDate.parse(Instant.now().toString().split("T")[0]);
}
