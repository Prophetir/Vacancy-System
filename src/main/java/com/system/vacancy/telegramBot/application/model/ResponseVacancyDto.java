package com.system.vacancy.telegramBot.application.model;

import com.system.vacancy.contracts.vacancy.model.param.SalaryDto;
import com.system.vacancy.contracts.vacancy.util.filter.*;

import java.util.List;

public record ResponseVacancyDto(

        String id, // Неявно хранится внутри карточки для поиска этой вакансии
        Boolean archived, // Находится ли вакансия в архиве. Неявно хранится внутри карточки
        Boolean favorite, // Является ли вакансия "избранной"
        Boolean viewed,   // Просматривалась ли эта вакансия ранее

        String  name, // Наименование вакансии
        SalaryDto salary,
        String experience,

        EmploymentForm employmentForm,    // Форма занятости
        List<WorkFormatParam> workFormat, // Форма работы
        List<WorkScheduleByDaysParam> workScheduleByDays, // График работы

        String url, // Ссылка на вакансию
        String company,
        String employer,
        String city,

        String publishedAt // Дата публикации вакансии
){}
