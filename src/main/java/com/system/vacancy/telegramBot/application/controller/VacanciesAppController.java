package com.system.vacancy.telegramBot.application.controller;

import com.system.vacancy.telegramBot.application.model.FavoriteDto;
import com.system.vacancy.telegramBot.application.model.ResponseVacancyPaginationDto;
import com.system.vacancy.telegramBot.application.model.VacancyFilterDto;
import org.springframework.web.bind.annotation.*;

/**
 * Интерфейс для взаимодействия с вакансиями, отображаемые на сайте MiniApp
 * **/
public interface VacanciesAppController {

    /**------------------------------| VACANCY |------------------------------**/

    /**
     * Отправляет запрос на поиск вакансий по параметрам формы VacancyFilterDto
     * Через данный метод отправляется запрос через поисковую строку на главной странице сайта MiniApp
     * или через форму фильтра VacancyFilterDto.
     *
     * Integer page передаётся QueryParam запроса и нужна для пагинации на сайте MiniApp.
     * **/
    @PostMapping("/vacancies/search")
    ResponseVacancyPaginationDto searchVacancies(@RequestBody VacancyFilterDto filter);

    /**------------------------------| FAVORITE |------------------------------**/

    /**
     * Запрашивает список всех вакансий, находящихся в "избранном"
     * **/
    @GetMapping("/favorite/getAll")
    ResponseVacancyPaginationDto getAllFavorites();

    /**
     * Запрашивает добавление вакансии в "избранное"
     * **/
    @PostMapping("/favorite/add")
    void addFavorite(@RequestBody FavoriteDto favoriteDto);

    /**
     * Запрашивает удаление вакансии из "избранного"
     * **/
    @DeleteMapping("/favorite/delete")
    void deleteFavorite(@RequestParam String vacancyId, @RequestParam String name);

    /**
     * Запрашивает удаление всех вакансий из "избранного"
     * **/
    @DeleteMapping("/favorite/delete/all")
    void deleteAllFavorites();
}
