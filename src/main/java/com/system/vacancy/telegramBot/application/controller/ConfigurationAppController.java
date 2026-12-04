package com.system.vacancy.telegramBot.application.controller;

import com.system.vacancy.vacancySystemCore.vacancyManager.model.dto.ConfigurationAppDto;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public interface ConfigurationAppController {

    @PostMapping("/config/enable")
    void enableConfiguration(@RequestParam String name);

    @GetMapping("/config/getAll")
    List<ConfigurationAppDto> getAllConfigurations();

    @PostMapping("/config/create")
    void createConfiguration(@RequestBody ConfigurationAppDto configurationDto);

    @PostMapping("/config/update")
    ConfigurationAppDto updateConfiguration(@RequestBody ConfigurationAppDto configurationAppDto);

    @DeleteMapping("/config/delete")
    void deleteConfiguration(@RequestParam("name") String name);
}
