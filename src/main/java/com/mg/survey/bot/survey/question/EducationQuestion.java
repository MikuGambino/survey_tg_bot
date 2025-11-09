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
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardRemove;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;

import java.util.ArrayList;
import java.util.List;

import static com.mg.survey.utils.Consts.STUDY_QUESTION_TYPE;

@Data
@RequiredArgsConstructor
@Component(STUDY_QUESTION_TYPE)
public class EducationQuestion implements Question {
    private Question nextQuestion;
    private final SurveyService surveyService;
    private final SurveyStatus type = SurveyStatus.STUDY_QUESTION;
    private final String text = Consts.STUDY_TEXT;
    private final String error = Consts.BASE_ERROR;
    private final String editMessage = Consts.STUDY_EDIT;
    private int position;

    @Override
    public boolean handleUpdate(Update update) {
        Message message = update.getMessage();
        if (message.getText().trim().equalsIgnoreCase("пропустить")) {
            surveyService.updateNoStudy(message.getChatId());
        } else {
            surveyService.updateStudy(message.getChatId(), message.getText());
        }

        return true;
    }

    public SendMessage getMessage(String chatId) {
        List<KeyboardRow> keyboard = new ArrayList<>();
        KeyboardRow row = new KeyboardRow("Пропустить");
        keyboard.add(row);
        ReplyKeyboardMarkup keyboardMarkup = new ReplyKeyboardMarkup(keyboard);
        keyboardMarkup.setResizeKeyboard(true);
        SendMessage message = new SendMessage(chatId, text);
        message.setReplyMarkup(keyboardMarkup);
        return message;
    }
}
