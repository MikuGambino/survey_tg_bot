package com.mg.survey.repository;

import com.mg.survey.model.SurveyResult;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.data.repository.query.Param;

public interface SurveyResultRepository extends ListCrudRepository<SurveyResult, Integer> {
    @Query(value = "select * from survey_result sr where sr.chat_id = :id", nativeQuery = true)
    SurveyResult getByChatId(@Param("id") Long id);
}
