package com.mysite.sbb;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.time.LocalDateTime;
//import java.time.LocalDateTime; 
//JUnit 실습 관련
import java.util.List;
//findAll 실습 관련
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cglib.core.Local;
import org.springframework.transaction.annotation.Transactional;

import com.mysite.sbb.answer.Answer;
import com.mysite.sbb.question.Question;
import com.mysite.sbb.question.QuestionRepository;

@SpringBootTest
class SbbApplicationTests {

	@Autowired
	private QuestionRepository questionRepository;

	@Transactional
	@Test
	void testJpa() {
		Optional<Question> oq = this.questionRepository.findById(2);
		assertTrue(oq.isPresent());
		Question q = oq.get();

		List<Answer> answerList = q.getAnswerList();
		assertEquals(1, answerList.size());
		assertEquals("네 자동으로 생성됩니다.", answerList.get(0).getContent());
		/*
		 * Optional<Answer> oa = this.answerRepository.findById(1);
		 * assertTrue(oa.isPresent());
		 * Answer a = oa.get();
		 * assertEquals(2, a.getQuestion().getId());
		 */
		// Answer를 타고 외래키 Question 찾기
		/*
		 * Optional<Question> oq = this.questionRepository.findById(2);
		 * assertTrue(oq.isPresent());
		 * Question q = oq.get();
		 * 
		 * Answer a = new Answer();
		 * a.setContent("네 자동으로 생성됩니다.");
		 * a.setQuestion(q);
		 * a.setCreateDate(LocalDateTime.now());
		 * this.answerRepository.save(a);
		 */
		// answer 생성하기 관련 실습
		/*
		 * assertEquals(2, this.questionRepository.count());
		 * Optional<Question> oq = this.questionRepository.findById(1);
		 * assertTrue(oq.isPresent());
		 * Question q = oq.get();
		 * this.questionRepository.delete(q);
		 * assertEquals(1, this.questionRepository.count());
		 */
		// delete 문 관련 실습
		/*
		 * Optional<Question> oq = this.questionRepository.findById(1);
		 * assertTrue(oq.isPresent());
		 * Question q = oq.get();
		 * q.setSubject("수정된 제목");
		 * this.questionRepository.save(q);
		 */
		// update 문 관련 실습
		// List<Question> qList = this.questionRepository.findBySubjectLike("sbb%");
		// Question q = qList.get(0);
		// assertEquals("sbb가 무엇인가요?", q.getSubject());
		// find~ Like 관련 실습
		// Question q = this.questionRepository.findBySubjectAndContent("sbb가 무엇인가요?",
		// "sbb에 대해 알고싶습니다.");
		// assertEquals(1, q.getId());
		// findBySubjectAndContent 관련 실습
		// Question q = this.questionRepository.findBySubject("sbb가 무엇인가요?");
		// assertEquals(1, q.getId());
		// findBySubject 관련 실습
		/*
		 * Optional<Question> oq = this.questionRepository.findById(1);
		 * if (oq.isPresent()) {
		 * Question q = oq.get();
		 * assertEquals("sbb가 무엇인가요?", q.getSubject());
		 * }
		 */
		// findById 관련 실습
		/*
		 * List<Question> all = this.questionRepository.findAll();
		 * assertEquals(2, all.size());
		 * 
		 * Question q = all.get(0);
		 * assertEquals("sbb가 무엇인가요?", q.getSubject());
		 */
		// findAll 실습 관련 코드
		/*
		 * Question q1 = new Question();
		 * q1.setSubject("sbb가 무엇인가요?");
		 * q1.setContent("sbb에 대해 알고싶습니다.");
		 * q1.setCreateDate(LocalDateTime.now());
		 * this.questionRepository.save(q1);
		 * 
		 * Question q2 = new Question();
		 * q2.setSubject("스프링 부트 모델 질문입니다.");
		 * q2.setContent("id는 자동으로 생성되나요?");
		 * q2.setCreateDate(LocalDateTime.now());
		 * this.questionRepository.save(q2);
		 */ // JUnit 실습 관련 코드
	}

}
