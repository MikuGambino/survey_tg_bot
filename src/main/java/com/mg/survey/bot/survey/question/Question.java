package com.mg.survey.bot.survey.question;


import com.mg.survey.model.SurveyStatus;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

public interface Question {
    void setNextQuestion(Question question);
    Question getNextQuestion();
    boolean handleUpdate(Update update);
    SendMessage getMessage(String chatId);
    SurveyStatus getType();
    String getError();
    String getEditMessage();
    void setPosition(int pos);
    int getPosition();
}
