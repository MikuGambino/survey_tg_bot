package com.mg.survey.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jetbrains.annotations.NotNull;

@Data
@Entity(name = "survey_result")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SurveyResult {
    @Id
    @Column(name = "chat_id")
    private Long chatId;
    private String name;
    private String email;
    private int age;
    @Column(name = "has_study")
    private boolean hasStudy;
    @Column(name = "study_place")
    private String studyPlace;
    @Column(name = "has_job")
    private boolean hasJob;
    @Column(name = "job_place")
    private String jobPlace;
    @Enumerated(EnumType.STRING)
    @NotNull
    @Column(name = "current_status")
    private SurveyStatus status;
    @Column(name = "edit_mode")
    private boolean editMode;
}
