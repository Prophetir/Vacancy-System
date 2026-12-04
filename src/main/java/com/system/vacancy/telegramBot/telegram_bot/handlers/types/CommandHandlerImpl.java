package com.system.vacancy.telegramBot.telegram_bot.handlers.types;

import com.system.vacancy.telegramBot.telegram_bot.handlers.UpdateHandler;
import com.system.vacancy.vacancySystemCore.vacancyManager.service.VacancyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;

@Component
@RequiredArgsConstructor
public class CommandHandlerImpl implements UpdateHandler {

    private final VacancyService vacancyService;

    private final TelegramClient telegramClient;

    @Override
    public void handle(Update update) throws TelegramApiException {
        switch (update.getMessage().getCommand()) {
            case "getVacancies":
        }
    }
}
