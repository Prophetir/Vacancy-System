package com.system.vacancy.telegramBot.telegram_bot.consumer;

import com.system.vacancy.telegramBot.telegram_bot.handlers.types.CommandHandlerImpl;
import com.system.vacancy.telegramBot.telegram_bot.handlers.types.MessageHandlerImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.longpolling.util.DefaultLongPollingUpdateConsumer;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

@Component
@RequiredArgsConstructor
public class UpdateConsumer extends DefaultLongPollingUpdateConsumer {

    private final CommandHandlerImpl commandHandler;
    private final MessageHandlerImpl messageHandler;

    @Override
    public void consume(Update update) {
        try {
            if (update.hasMessage() && update.getMessage().hasText() && update.getMessage().getCommand() == null)
                messageHandler.handle(update);
            else if (update.getMessage().getCommand() != null) {
                commandHandler.handle(update);
            }
        } catch (TelegramApiException e) {
            System.out.println(e.getMessage());
        }
    }
}
