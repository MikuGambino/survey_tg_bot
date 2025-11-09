package com.mg.survey.bot.survey;

import com.mg.survey.bot.survey.question.Question;
import com.mg.survey.model.SurveyResult;
import com.mg.survey.model.SurveyStatus;
import com.mg.survey.service.SurveyService;
import com.mg.survey.utils.Consts;
import com.vdurmont.emoji.EmojiParser;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.message.Message;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardRow;

import java.util.Comparator;
import java.util.Map;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class SurveyAnswerHandler {
    private final SurveyService surveyService;
    private final Map<String, Question> questionBeans;

    public SendMessage handleAnswer(Update update) {
        Message message = update.getMessage();
        Long chatId = message.getChatId();

        SurveyResult surveyResult = surveyService.getSurveyResult(chatId);
        Question currentQuestion = questionBeans.get(surveyResult.getStatus().name());

        boolean success = currentQuestion.handleUpdate(update);
        if (!success) {
            return new SendMessage(String.valueOf(chatId), currentQuestion.getError());
        }

        SurveyResult editedResult = surveyService.getSurveyResult(chatId);
        Question nextQuestion = currentQuestion.getNextQuestion();

        if (nextQuestion == null || surveyResult.isEditMode()) {
            editedResult.setStatus(SurveyStatus.CONFIRMATION);
            editedResult.setEditMode(true);
            surveyService.save(editedResult);
            return confirmResult(String.valueOf(chatId), surveyService.getSurveyInfo(chatId));
        }

        editedResult.setStatus(nextQuestion.getType());
        surveyService.save(editedResult);

        return nextQuestion.getMessage(String.valueOf(chatId));
    }

    public SendMessage handleCallback(Update update) {
        Long chatId = update.getCallbackQuery().getMessage().getChatId();
        String callbackData = update.getCallbackQuery().getData();

        if (callbackData.equals(Consts.CONFIRMED_CALLBACK)) {
            surveyService.confirm(chatId);
            return new SendMessage(String.valueOf(chatId), Consts.CONFIRMED_TEXT + surveyService.getSurveyInfo(chatId));
        }

        Question question = questionBeans.get(callbackData);
        if (question == null) {
            return new SendMessage(String.valueOf(chatId), Consts.CANT_UNDERSTAND);
        }

        surveyService.updateStatus(chatId, question.getType());
        return question.getMessage(String.valueOf(chatId));
    }

    public SendMessage confirmResult(String chatId, String surveyResult) {
        var keyboardButtonsRow = questionBeans.entrySet().stream()
                .filter(set -> !set.getKey().equals("FIRST_QUESTION"))
                .map(Map.Entry::getValue)
                .sorted(Comparator.comparingInt(Question::getPosition))
                .map(q -> InlineKeyboardButton.builder()
                        .text(q.getEditMessage())
                        .callbackData(q.getType().name())
                        .build()
                )
                .map(InlineKeyboardRow::new)
                .collect(Collectors.toList());

        keyboardButtonsRow.add(new InlineKeyboardRow(InlineKeyboardButton
                .builder()
                .text(EmojiParser.parseToUnicode(":white_check_mark:") + " Подтвердить информацию")
                .callbackData(Consts.CONFIRMED_CALLBACK)
                .build())
        );

        return SendMessage.builder()
                .chatId(chatId)
                .text(surveyResult)
                .replyMarkup(new InlineKeyboardMarkup(keyboardButtonsRow))
                .build();
    }
}
