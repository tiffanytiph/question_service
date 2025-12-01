package com.tiffanytiph.question_service.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tiffanytiph.question_service.dto.BaseResponse;
import com.tiffanytiph.question_service.dto.questions.QuestionRequest;
import com.tiffanytiph.question_service.dto.questions.QuestionsAnswers;
import com.tiffanytiph.question_service.enums.Categories;
import com.tiffanytiph.question_service.enums.response.ResponseCode;
import com.tiffanytiph.question_service.service.QuestionsService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("questions")
@RequiredArgsConstructor
public class QuestionsController extends BaseController {

    private final QuestionsService questionsService;

    @GetMapping("list")
    public ResponseEntity<BaseResponse> getAllQuestions(
        @RequestParam(value = "page", defaultValue = "0") int page,
        @RequestParam(value = "size", defaultValue = "20") int size,
        @RequestParam(value = "sortBy", defaultValue = "id") String sortBy,
        @RequestParam(value = "sortDirection", defaultValue = "desc") String sortDirection,
        @RequestParam(value = "category", required = false, defaultValue = "") Categories category
    ){
        return data(questionsService.getAllQuestions(page, size, sortBy, sortDirection, category));
    }

    @PostMapping("/create")
    public ResponseEntity<BaseResponse> createQuestion(
        @RequestBody List<QuestionRequest> requests
    ){
        questionsService.createQuestion(requests);
        return success(ResponseCode.QUESTION_CREATED);
    }

    @PostMapping("/calculate_score")
    public ResponseEntity<BaseResponse> calculateScore(
        @RequestBody List<QuestionsAnswers> answers
    ){
        return data(questionsService.calculateScore(answers));
    }

    @GetMapping("/random_question")
     public ResponseEntity<BaseResponse> getQuestionsForQuiz
            (@RequestParam Categories category, @RequestParam Integer totalQuestion){
        return data(questionsService.getQuestionsForQuiz(category, totalQuestion));
    }

    @PostMapping("/ids")
    public ResponseEntity<BaseResponse> getQuestionsByIds(
        @RequestBody List<UUID> ids
    ){
        return data(questionsService.getQuestionsByIds(ids));
    }
}
