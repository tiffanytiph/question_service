package com.tiffanytiph.question_service.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.tiffanytiph.question_service.dto.questions.QuestionRequest;
import com.tiffanytiph.question_service.dto.questions.QuestionsAnswers;
import com.tiffanytiph.question_service.dto.questions.QuestionsResponse;
import com.tiffanytiph.question_service.dto.questions.ScoreResult;
import com.tiffanytiph.question_service.entity.QuestionsEntity;
import com.tiffanytiph.question_service.enums.Categories;
import com.tiffanytiph.question_service.enums.response.ResponseCode;
import com.tiffanytiph.question_service.mapper.QuestionMapper;
import com.tiffanytiph.question_service.repository.QuestionsRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class QuestionsService extends AppService {

    private final QuestionsRepository questionsRepository;

    private final QuestionMapper questionMapper;

    public QuestionsEntity getQuestionById(UUID questionId){
        return questionsRepository.findById(questionId)
            .orElseThrow(() -> new EntityNotFoundException(
                getMessage(ResponseCode.QUESTION_NOT_FOUND, questionId.toString())));
    }

    public List<QuestionsEntity> getAllQuestionById(List<UUID> questionIds){
        return questionsRepository.findAllById(questionIds);
    }

    public Page<QuestionsResponse> getAllQuestions(int page, int size, String sortBy, 
        String sortDirection, Categories category) {
        Pageable pageable = PageRequest.of(page, size, Sort.Direction.fromString(sortDirection), sortBy);
        Page<QuestionsEntity> questions = questionsRepository.searchQuestion(pageable, category);

        return questions.map(q -> questionMapper.toQuestionsResponse(q));
    }

    public List<QuestionsResponse> getQuestionsByIds(List<UUID> questionIds){
        List<QuestionsEntity> entities = questionsRepository.findAllById(questionIds);
        return entities.stream()
            .map(questionMapper::toQuestionsResponse)
            .toList();
    }

    public void createQuestion(List<QuestionRequest> requests) {
        for (QuestionRequest req : requests) {
            QuestionsEntity entity = questionMapper.toQuestionsEntity(req);
            questionsRepository.save(entity);
        }
    }

    public ScoreResult calculateScore(List<QuestionsAnswers> answers) {
        int totalQuestion = answers.size();

        // get the id
        List<UUID> ids = answers.stream()
            .map(QuestionsAnswers::getQuestionId)
            .toList();

        // fetch once by ids
        Map<UUID, QuestionsEntity> questionMap = this.getAllQuestionById(ids)
            .stream()
            .collect(Collectors.toMap(QuestionsEntity::getId, q -> q));
        
        long correctAnswers = answers.stream()
            .filter(a -> {
                QuestionsEntity q = questionMap.get(a.getQuestionId());
                return q != null &&
                       a.getAnswer().equalsIgnoreCase(q.getRightAnswer());
            })
            .count();

        double score = new BigDecimal((correctAnswers * 100.00) / totalQuestion)
            .setScale(2, RoundingMode.HALF_UP)
            .doubleValue();

        return questionMapper.showScore(totalQuestion, correctAnswers, score);
    }

    public List<UUID> getQuestionsForQuiz(Categories category, Integer totalQuestion) {
        return questionsRepository.findRandomQuestionsByCategory(category.name(), totalQuestion);
    }
    
}
