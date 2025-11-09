package com.mg.survey.bot.survey.question;

import com.mg.survey.model.SurveyStatus;
import com.mg.survey.service.SurveyService;
import com.mg.survey.utils.Consts;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.message.Message;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardRemove;

import static com.mg.survey.utils.Consts.NAME_QUESTION_TYPE;

@Data
@RequiredArgsConstructor
@Component(NAME_QUESTION_TYPE)
public class NameQuestion implements Question {
    private Question nextQuestion;
    private final SurveyService surveyService;
    private final SurveyStatus type = SurveyStatus.NAME_QUESTION;
    private final String text = Consts.NAME_TEXT;
    private final String error = Consts.BASE_ERROR;
    private final String editMessage = Consts.NAME_EDIT;
    private int position;

    @Override
    public boolean handleUpdate(Update update) {
        Message message = update.getMessage();
        surveyService.updateName(message.getChatId(), message.getText().trim());
        return true;
    }

    public SendMessage getMessage(String chatId) {
        SendMessage message = new SendMessage(chatId, text);
        message.setReplyMarkup(new ReplyKeyboardRemove(true));
        return message;
    }
}

