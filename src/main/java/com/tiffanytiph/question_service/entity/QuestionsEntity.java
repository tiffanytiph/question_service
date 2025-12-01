package com.tiffanytiph.question_service.entity;

import java.util.UUID;

import com.fasterxml.uuid.Generators;
import com.tiffanytiph.question_service.enums.Categories;
import com.tiffanytiph.question_service.enums.Difficulties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "questions")
@SuperBuilder
public class QuestionsEntity {

    @Id
    @Column(unique = true, name = "id")
    @Builder.Default
    private UUID id = Generators.timeBasedEpochGenerator().generate();

    @Enumerated(EnumType.STRING)
    private Categories category;

    @Enumerated(EnumType.STRING)
    private Difficulties difficulty;

    private String question;

    private String optOne;

    private String optTwo;

    private String optThree;

    private String optFour;

    private String rightAnswer;
}
