package com.mysite.sbb;

// import static org.junit.Assert.assertTrue;
// import static org.junit.jupiter.api.Assertions.assertEquals;

// import java.time.LocalDateTime;
// import java.util.List;
// import java.util.Optional;

// import org.hibernate.query.spi.QueryEngine;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

// import com.mysite.sbb.answer.Answer;
// import com.mysite.sbb.answer.AnswerRepository;
// import com.mysite.sbb.question.Question;
// import com.mysite.sbb.question.QuestionRepository;
import com.mysite.sbb.question.QuestionService;
import com.mysite.sbb.user.SiteUser;

// import jakarta.transaction.Transactional;

@SpringBootTest
class SbbApplicationTests {

	// @Autowired
	// private QuestionRepository questionRepository;

	// @Autowired
	// private AnswerRepository answerRepository;

	@Autowired
		private QuestionService questionService;

	// @Transactional
	@Test
	void testJpa() {

		// for (int i = 1; i <=300; i++) {
		// 	String subject = String.format("테스트 데이터입니다:[%03d]", i);
		// 	String content = "내용무";
		// 	SiteUser author = "admin";
		// 	this.questionService.create(subject, content, author);
		// }


		// Optional<Question> oq = this.questionRepository.findById(2);
		// assertTrue(oq.isPresent());
		// Question q = oq.get();

		// List<Answer> answerList = q.getAnswerList();

		// assertEquals(1, answerList.size());
		// assertEquals("네 자동으로 생성됩니다.", answerList.get(0).getContent());

		// Optional<Answer> oa = this.answerRepository.findById(1);
		// assertTrue(oa.isPresent());
		// Answer a = oa.get();
		// assertEquals(2, a.getQuestion().getId());

		// Optional<Question> oq = this.questionRepository.findById(2);
		// assertTrue(oq.isPresent());
		// Question q = oq.get();

		// Answer a = new Answer();
		// a.setContent("네 자동으로 생성됩니다.");
		// a.setQuestion(q);
		// a.setCreateDate(LocalDateTime.now());
		// this.answerRepository.save(a);

		// assertEquals(3, this.questionRepository.count());
		// Optional<Question> oq = this.questionRepository.findById(1);
		// assertTrue(oq.isPresent());
		// Question q = oq.get();
		// this.questionRepository.delete(q);
		// assertEquals(2, this.questionRepository.count());

		// Optional<Question> oq = this.questionRepository.findById(2);
		// assertTrue(oq.isPresent());
		// Question q = oq.get();
		// q.setSubject("그것이 알고 싶다 설날)");
		// q.setContent("CONTENT 3차 변경");
		// this.questionRepository.save(q);

		// List<Question> qList = this.questionRepository.findBySubjectLike("%sbb%");
		// Question q = qList.get(0);
		// assertEquals("sbb가 무엇인가요?", q.getSubject());

		// Question q = this.questionRepository.findBySubjectAndContent("미소란 무엇인가요?", "웃음기를 머문채 입꼬리가 살짝 올라간 상태");
		// assertEquals(3, q.getId());

		// Question q = this.questionRepository.findBySubject("미소란 무엇인가요?");
		// assertEquals(5, q.getId()); // 주제가 중복되면 안 되네, 오라클에서 DELETE했는데 바로 연동되지는 않음

		// Optional<Question> oq = this.questionRepository.findById(1);
		// if(oq.isPresent()) {
		// 	Question q = oq.get();
		// 	assertEquals("sbb가 무엇인가요?", q.getSubject());
		// 	System.out.println("검증 성공- 조회된 제목: " + q.getSubject());
		// }

		// List<Question> all = this.questionRepository.findAll();
		// assertEquals(5, all.size());

		// Question q = all.get(0);
		// assertEquals("sbb가 무엇인가요?", q.getSubject());

		// Question q1 = new Question();
		// q1.setSubject("sbb가 무엇인가요?");
		// q1.setContent("sbb에 대해서 알고 싶습니다.");
		// q1.setCreateDate(LocalDateTime.now());
		// this.questionRepository.save(q1);

		// Question q2 = new Question();
		// q2.setSubject("스프링 부트 모델 질문입니다.");
		// q2.setContent("id는 자동으로 생성되나요?");
		// q2.setCreateDate(LocalDateTime.now());
		// this.questionRepository.save(q2);

		// Question q3 = new Question();
		// q3.setSubject("미소란 무엇인가요?");
		// q3.setContent("웃음기를 머문채 입꼬리가 살짝 올라간 상태");
		// q3.setCreateDate(LocalDateTime.now());
		// this.questionRepository.save(q3);
	}

}
