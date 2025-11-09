package com.mg.survey.bot.survey;

import com.mg.survey.bot.survey.question.*;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class SurveyConfig {
    private final ApplicationContext app;

    @Bean("FIRST_QUESTION")
    public Question mainSurveyChain() {
        Question nameQuestion = app.getBean(NameQuestion.class);
        Question ageQuestion = app.getBean(AgeQuestion.class);
        Question educationQuestion = app.getBean(EducationQuestion.class);
        Question jobQuestion = app.getBean(JobQuestion.class);
        Question emailQuestion = app.getBean(EmailQuestion.class);

        nameQuestion.setPosition(0);
        nameQuestion.setNextQuestion(ageQuestion);

        ageQuestion.setNextQuestion(emailQuestion);
        ageQuestion.setPosition(1);

        emailQuestion.setNextQuestion(educationQuestion);
        emailQuestion.setPosition(2);

        educationQuestion.setNextQuestion(jobQuestion);
        educationQuestion.setPosition(3);
        jobQuestion.setPosition(4);

        return nameQuestion;
    }
}
