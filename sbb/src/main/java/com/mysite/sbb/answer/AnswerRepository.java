package com.mysite.sbb.answer;

import com.mysite.sbb.question.Question;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

public interface AnswerRepository extends JpaRepository<Answer, Integer> {

    // 추천수에 맞춰서 count 가져오기
    @Query("SELECT a FROM Answer a " +
            "LEFT JOIN a.voter v " +
            "WHERE a.question=:question " +
            "GROUP BY a " +
            "ORDER BY COUNT(v) DESC, a.createDate ASC")
    Page<Answer> findByQuestion(@Param("question") Question question, Pageable pageable);
    // 질문에 맞는 Answer만 거르기
}
