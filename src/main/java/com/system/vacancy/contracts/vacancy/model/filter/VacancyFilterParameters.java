package com.system.vacancy.contracts.vacancy.model.filter;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class VacancyFilterParameters {

    @JsonProperty(value = "page")     private int page;    /** С какой страницы начинать поиск **/
    @JsonProperty(value = "per_page") private int per_page; /** Количество элементов **/
    @JsonProperty(value = "text")     private String text; /** Поиск переданного текста по полям вакансии **/

    @JsonProperty(value = "employment_form") private String employment_form; /** Форма занятости **/
    @JsonProperty(value = "experience") private String experience; /** Опыт работы **/
    @JsonProperty(value = "education")  private String education;  /** Образование **/

    @JsonProperty(value = "work_format")   private String work_format;   /** Формат работы **/
    @JsonProperty(value = "working_hours") private String working_hours; /** Рабочие часы **/
    @JsonProperty(value = "work_schedule_by_days") private String work_schedule_by_days; /** Рабочие дни **/

    @JsonProperty(value = "salary") private Integer salary; /** Размер оплаты **/
    @JsonProperty(value = "salary_frequency") private String salary_frequency; /** Частоту выплат **/
    @JsonProperty(value = "salary_mode")      private String salary_mode;      /** Гранулярность зарплаты **/
    @JsonProperty(value = "currency")         private String currency; /** Указывает валюту. По-умолчанию, если передан null, используется RUR **/

    @JsonProperty(value = "area")     private String area;     /** Регион **/
    @JsonProperty(value = "counters") private String counters; /** Количество откликов на вакансии. Требуется для responseCountEnabled **/

    @JsonProperty(value = "date_from") private String date_from; /** Диапазон снизу даты публикации вакансии **/
    @JsonProperty(value = "date_to")   private String date_to;   /** Диапазон сверху даты публикации вакансии **/

    @JsonProperty(value = "clusters") private Boolean clusters; /** Возвращать ли кластеры **/
    @JsonProperty(value = "no_magic") private Boolean noMagic;  /** Включить ли автоматическое преобразование вакансий **/
    @JsonProperty(value = "describe_arguments")     private Boolean describe_arguments;    /** Возвращать ли описание параметров поиска **/
    @JsonProperty(value = "response_count_enabled") private Boolean response_count_enabled; /** Учитывать ли количество откликов на вакансии из поля counters **/
}