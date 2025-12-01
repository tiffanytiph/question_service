package com.tiffanytiph.question_service.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.tiffanytiph.question_service.dto.questions.QuestionRequest;
import com.tiffanytiph.question_service.dto.questions.QuestionsResponse;
import com.tiffanytiph.question_service.dto.questions.ScoreResult;
import com.tiffanytiph.question_service.entity.QuestionsEntity;

@Mapper(componentModel = "spring")
public interface QuestionMapper {
    
    QuestionsResponse toQuestionsResponse(QuestionsEntity entity);

    @Mapping(target = "id", ignore = true)
    QuestionsEntity toQuestionsEntity(QuestionRequest request);

    default ScoreResult showScore(int totalQuestion, long correctAnswers, double score) {
        return ScoreResult.builder()
            .totalQuestions(totalQuestion)
            .correctAnswers(correctAnswers)
            .score(score)
            .build();
    }
}
