package com.mg.survey.bot.commands;

import com.mg.survey.bot.survey.question.Question;
import com.mg.survey.model.SurveyResult;
import com.mg.survey.model.SurveyStatus;
import com.mg.survey.service.SurveyService;
import com.mg.survey.utils.Consts;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.message.Message;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class StartSurveyCommand implements Executable {
    private final SurveyService surveyService;
    private final Map<String, Question> questionBeans;

    @Override
    public SendMessage apply(Update update) {
        Message message = update.getMessage();
        Long chatId = message.getChatId();
        if (surveyService.surveyResultExist(chatId)) {
            return new SendMessage(String.valueOf(chatId), Consts.SURVEY_STARTED_OR_COMPLETED);
        }

        SurveyResult surveyResult = SurveyResult.builder()
                .chatId(chatId)
                .status(SurveyStatus.FIRST_QUESTION)
                .editMode(false)
                .build();
        surveyService.save(surveyResult);

        Question question = questionBeans.get(SurveyStatus.FIRST_QUESTION.name());
        return question.getMessage(String.valueOf(chatId));
    }
}
