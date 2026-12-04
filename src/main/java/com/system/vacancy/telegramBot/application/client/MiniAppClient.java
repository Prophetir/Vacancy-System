package com.system.vacancy.telegramBot.application.client;

import com.system.vacancy.telegramBot.application.model.ResponseVacancyDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(
        name = "MiniClient",
        url  = "https://desktop-houam3g.tailec4087.ts.net/api/v1"
)
public interface MiniAppClient {

    @PostMapping("/vacancies/search")
    void sendVacancies(@RequestBody List<ResponseVacancyDto> vacancies);
}
