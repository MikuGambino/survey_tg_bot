package com.mg.survey.bot;

import com.mg.survey.bot.commands.CommandsHandler;
import com.mg.survey.bot.survey.SurveyAnswerHandler;
import com.mg.survey.model.SurveyResult;
import com.mg.survey.model.SurveyStatus;
import com.mg.survey.service.SurveyService;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.longpolling.util.LongPollingSingleThreadUpdateConsumer;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.DeleteMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardRemove;
import org.telegram.telegrambots.meta.generics.TelegramClient;

@Component
@RequiredArgsConstructor
public class UpdateConsumer implements LongPollingSingleThreadUpdateConsumer {
    private final TelegramClient telegramClient;
    private final CommandsHandler commandsHandler;
    private final SurveyService surveyService;
    private final SurveyAnswerHandler answerHandler;

    @Override
    public void consume(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            Long chatId = update.getMessage().getChatId();
            SurveyResult surveyResult = surveyService.getSurveyResult(chatId);

            if (update.getMessage().getText().startsWith("/")) {
                sendMessage(commandsHandler.handleCommands(update));
            } else if (surveyResult != null && surveyResult.getStatus().equals(SurveyStatus.CONFIRMATION)) {
                sendMessage(new SendMessage(String.valueOf(chatId), "Проверьте введенную информацию и нажмите на кнопку"));
            } else if (surveyResult != null && !surveyResult.getStatus().equals(SurveyStatus.COMPLETED)) {
                sendMessage(answerHandler.handleAnswer(update));
            } else if (surveyResult == null) {
                sendMessage(new SendMessage(String.valueOf(chatId), "Для начала опроса введите команду /start"));
            } else {
                sendMessage(new SendMessage(String.valueOf(chatId), "Опрос уже пройден!"));
            }
        } else if (update.hasCallbackQuery()) {
            Long chatId = update.getCallbackQuery().getMessage().getChatId();
            int messageId = update.getCallbackQuery().getMessage().getMessageId();
            SurveyResult surveyResult = surveyService.getSurveyResult(chatId);

            if (surveyResult != null && update.hasCallbackQuery() && surveyResult.isEditMode()) {
                deleteMessage(new DeleteMessage(String.valueOf(chatId), messageId));
                SendMessage message = answerHandler.handleCallback(update);
                message.setReplyMarkup(new ReplyKeyboardRemove(true));
                sendMessage(message);
            }
        }
    }

    @SneakyThrows
    public void sendMessage(SendMessage message) {
        telegramClient.execute(message);
    }

    @SneakyThrows
    public void deleteMessage(DeleteMessage deleteMessage) {
        telegramClient.execute(deleteMessage);
    }
}
