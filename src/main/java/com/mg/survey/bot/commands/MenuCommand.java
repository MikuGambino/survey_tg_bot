package com.mg.survey.bot.commands;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardRow;

@Component
public class MenuCommand implements Executable {

    @Override
    public SendMessage apply(Update update) {
        long chatId = update.getMessage().getChatId();

        SendMessage message = SendMessage
                .builder()
                .chatId(chatId)
                .text("В данном боте вы можете пройти опрос.\nДля начала опроса, нажмите кнопку ниже.")
                .build();

        message.setReplyMarkup(InlineKeyboardMarkup.builder()
                .keyboardRow(
                        new InlineKeyboardRow(InlineKeyboardButton
                                .builder()
                                .text("Пройти опрос")
                                .callbackData("start_survey")
                                .build())
                ).build());

        return message;
    }

}
