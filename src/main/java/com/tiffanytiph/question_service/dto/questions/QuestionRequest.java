package com.tiffanytiph.question_service.dto.questions;

import com.tiffanytiph.question_service.enums.Categories;
import com.tiffanytiph.question_service.enums.Difficulties;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class QuestionRequest {

    private Categories category;

    private Difficulties difficulty;

    private String question;

    private String optOne;

    private String optTwo;

    private String optThree;

    private String optFour;
    
    private String rightAnswer;

}
