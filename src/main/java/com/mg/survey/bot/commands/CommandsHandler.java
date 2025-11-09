package com.mg.survey.bot.commands;

import com.mg.survey.utils.Consts;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

import java.util.Map;

@Component
public class CommandsHandler {
    private final Map<String, Executable> commands;

    public CommandsHandler(StartSurveyCommand startSurveyCommand,
                           MenuCommand menuCommand) {
        this.commands = Map.of(
            "/start", startSurveyCommand,
            "/menu", menuCommand
        );
    }

    public SendMessage handleCommands(Update update) {
        String messageText = update.getMessage().getText();
        String command = messageText.split(" ")[0];
        long chatId = update.getMessage().getChatId();

        var commandHandler = commands.get(command);
        if (commandHandler != null) {
            return commandHandler.apply(update);
        } else {
            return new SendMessage(String.valueOf(chatId), Consts.WRONG_COMMAND);
        }
    }

}