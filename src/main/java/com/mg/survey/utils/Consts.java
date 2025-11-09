package com.mg.survey.utils;

import com.vdurmont.emoji.EmojiParser;

public class Consts {
    public static final String AGE_QUESTION_TYPE = "AGE_QUESTION";
    public static final String NAME_QUESTION_TYPE = "NAME_QUESTION";
    public static final String EMAIL_QUESTION_TYPE = "EMAIL_QUESTION";
    public static final String JOB_QUESTION_TYPE = "JOB_QUESTION";
    public static final String STUDY_QUESTION_TYPE = "STUDY_QUESTION";

    public static final String AGE_TEXT = "Введите Ваш возраст";
    public static final String NAME_TEXT = "Введите ваше имя";
    public static final String EMAIL_TEXT = "Введите электронный адрес почты";
    public static final String JOB_TEXT = "Введите место работы.\nЕсли нет работы, напишите 'Пропустить'";
    public static final String STUDY_TEXT = "Введите место учёбы.\nЕсли вы не учитесь, напишите 'Пропустить'";

    public static final String AGE_ERROR = "Возраст должен быть числом";
    public static final String BASE_ERROR = "Неверный формат";

    public static final String NAME_EDIT = "Редактировать имя";
    public static final String AGE_EDIT = "Редактировать возраст";
    public static final String EMAIL_EDIT = "Редактировать адрес электронной почты";
    public static final String JOB_EDIT = "Редактировать место работы";
    public static final String STUDY_EDIT = "Редактировать место учёбы";

    public static final String WRONG_COMMAND = "Такой команды нет";
    public static final String SURVEY_STARTED_OR_COMPLETED = "Опрос уже начат/закончен";

    public static final String CONFIRMED_CALLBACK = "confirmed";
    public static final String CONFIRMED_TEXT = EmojiParser.parseToUnicode(":white_check_mark:") + " Опрос успешно завершён!\n";
    public static final String CANT_UNDERSTAND = "Я не понимаю...";
}
