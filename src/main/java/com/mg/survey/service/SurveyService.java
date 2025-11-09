package com.mg.survey.service;

import com.mg.survey.model.SurveyResult;
import com.mg.survey.model.SurveyStatus;
import com.mg.survey.repository.SurveyResultRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SurveyService {
    private final SurveyResultRepository surveyResultRepository;

    public SurveyResult getSurveyResult(Long chatId) {
        return surveyResultRepository.getByChatId(chatId);
    }

    public void updateStatus(Long chatId, SurveyStatus status) {
        SurveyResult surveyResult = getSurveyResult(chatId);
        surveyResult.setStatus(status);
        save(surveyResult);
    }

    public void updateName(Long chatId, String name) {
        SurveyResult surveyResult = getSurveyResult(chatId);
        surveyResult.setName(name);
        save(surveyResult);
    }

    public void updateEmail(Long chatId, String email) {
        SurveyResult surveyResult = getSurveyResult(chatId);
        surveyResult.setEmail(email);
        save(surveyResult);
    }

    public void updateAge(Long chatId, int age) {
        SurveyResult surveyResult = getSurveyResult(chatId);
        surveyResult.setAge(age);
        save(surveyResult);
    }

    public void updateNoWork(Long chatId) {
        SurveyResult surveyResult = getSurveyResult(chatId);
        surveyResult.setJobPlace(null);
        surveyResult.setHasJob(false);
        save(surveyResult);
    }

    public void updateWork(Long chatId, String jobPlace) {
        SurveyResult surveyResult = getSurveyResult(chatId);
        surveyResult.setJobPlace(jobPlace);
        surveyResult.setHasJob(true);
        save(surveyResult);
    }

    public void updateNoStudy(Long chatId) {
        SurveyResult surveyResult = getSurveyResult(chatId);
        surveyResult.setStudyPlace(null);
        surveyResult.setHasStudy(false);
        save(surveyResult);
    }

    public void updateStudy(Long chatId, String jobPlace) {
        SurveyResult surveyResult = getSurveyResult(chatId);
        surveyResult.setStudyPlace(jobPlace);
        surveyResult.setHasStudy(true);
        save(surveyResult);
    }

    public boolean surveyResultExist(Long chatId) {
        return surveyResultRepository.getByChatId(chatId) != null;
    }

    public void save(SurveyResult surveyResult) {
        surveyResultRepository.save(surveyResult);
    }

    public String getSurveyInfo(Long chatId) {
        SurveyResult surveyResult = getSurveyResult(chatId);
        String stringResult = "Имя: %s\nВозраст: %d\nАдрес электронной почты: %s".formatted(
                surveyResult.getName(), surveyResult.getAge(), surveyResult.getEmail()
        );

        if (surveyResult.isHasStudy()) {
            stringResult += "\nМесто учёбы: %s".formatted(surveyResult.getStudyPlace());
        }

        if (surveyResult.isHasJob()) {
            stringResult += "\nМесто работы: %s".formatted(surveyResult.getJobPlace());
        }

        return stringResult;
    }

    public void confirm(Long chatId) {
        SurveyResult surveyResult = getSurveyResult(chatId);
        surveyResult.setEditMode(false);
        surveyResult.setStatus(SurveyStatus.COMPLETED);
        save(surveyResult);
    }
}
