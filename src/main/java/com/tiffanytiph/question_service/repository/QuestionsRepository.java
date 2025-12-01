package com.tiffanytiph.question_service.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.tiffanytiph.question_service.entity.QuestionsEntity;
import com.tiffanytiph.question_service.enums.Categories;

@Repository
public interface QuestionsRepository extends JpaRepository<QuestionsEntity, UUID> {

    List<QuestionsEntity> findByCategory(Categories category);

    @Query("""
        SELECT q 
        FROM QuestionsEntity q
        WHERE (:category IS NULL OR q.category = :category) 
    """)
    Page<QuestionsEntity> searchQuestion(
        Pageable pageable, 
        @Param("category") Categories category
    );

    @Query(value = """
        SELECT q.id 
        FROM questions q 
        WHERE q.category = :category 
            ORDER BY RANDOM() 
            LIMIT :totalQuestion
    """, nativeQuery = true)
    List<UUID> findRandomQuestionsByCategory(
        @Param("category") String category, 
        @Param("totalQuestion") Integer totalQuestion
    );
}
