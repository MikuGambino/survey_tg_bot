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

import static com.mg.survey.utils.Consts.AGE_QUESTION_TYPE;


@Data
@RequiredArgsConstructor
@Component(AGE_QUESTION_TYPE)
public class AgeQuestion implements Question {
    private Question nextQuestion;
    private final SurveyService surveyService;
    private final SurveyStatus type = SurveyStatus.AGE_QUESTION;
    private final String text = Consts.AGE_TEXT;
    private final String error = Consts.AGE_ERROR;
    private final String editMessage = Consts.AGE_EDIT;
    private int position;

    @Override
    public boolean handleUpdate(Update update) {
        Message message = update.getMessage();
        try {
            int age = Integer.parseInt(message.getText());
            surveyService.updateAge(message.getChatId(), age);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public SendMessage getMessage(String chatId) {
        SendMessage message = new SendMessage(chatId, text);
        message.setReplyMarkup(new ReplyKeyboardRemove(true));
        return message;
    }
}
