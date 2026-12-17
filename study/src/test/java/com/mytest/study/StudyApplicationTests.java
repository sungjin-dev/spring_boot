package com.mytest.study;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.mytest.study.enrollment.Enrollment;
import com.mytest.study.enrollment.EnrollmentRepository;
import com.mytest.study.student.Student;
import com.mytest.study.student.StudentRepository;
import com.mytest.study.subject.Subject;
import com.mytest.study.subject.SubjectRepository;

import jakarta.transaction.Transactional;

@SpringBootTest
class StudyApplicationTests {

	@Autowired
	private StudentRepository studentRepository;

	@Autowired
	private SubjectRepository subjectRepository;

	@Autowired
	private EnrollmentRepository enrollmentRepository;

	// @Transactional
	@Test
	void contextLoads() {

	// 학생 조회
		Student s1 = studentRepository.findByStudentNo(2026001);
		Student s2 = studentRepository.findByStudentNo(2026002);
		Student s3 = studentRepository.findByStudentNo(2026003);
		Student s4 = studentRepository.findByStudentNo(2026004);
		Student s5 = studentRepository.findByStudentNo(2026005);

		// 과목 조회
		Subject j1 = subjectRepository.findBySubjectCode("CS101");
		Subject j2 = subjectRepository.findBySubjectCode("CS102");
		Subject j3 = subjectRepository.findBySubjectCode("CS103");
		Subject j4 = subjectRepository.findBySubjectCode("CS104");
		Subject j5 = subjectRepository.findBySubjectCode("CS105");
		// 조회 결과가 존재하면 값을 꺼내고, 없으면 예외를 발생시키는 기능

	Enrollment e1 = new Enrollment();
	e1.setStudent(s1);
	e1.setSubject(j1);
	e1.setSemester(1);
	e1.setCreateDate(LocalDateTime.now());
	e1.setGrade("A+");
	enrollmentRepository.save(e1);

	Enrollment e2 = new Enrollment();
	e2.setStudent(s2);
	e2.setSubject(j2);
	e2.setSemester(1);
	e2.setCreateDate(LocalDateTime.now());
	e2.setGrade("B+");
	enrollmentRepository.save(e2);

	Enrollment e3 = new Enrollment();
	e3.setStudent(s3);
	e3.setSubject(j3);
	e3.setSemester(1);
	e3.setCreateDate(LocalDateTime.now());
	e3.setGrade("A");
	enrollmentRepository.save(e3);

	Enrollment e4 = new Enrollment();
	e4.setStudent(s4);
	e4.setSubject(j4);
	e4.setSemester(2);
	e4.setCreateDate(LocalDateTime.now());
	e4.setGrade("B");
	enrollmentRepository.save(e4);

	Enrollment e5 = new Enrollment();
	e5.setStudent(s5);
	e5.setSubject(j5);
	e5.setSemester(2);
	e5.setCreateDate(LocalDateTime.now());
	e5.setGrade("A+");
	enrollmentRepository.save(e5);

	// Student s1 = new Student();
	// s1.setStudentNo(2026001);
	// s1.setName("김민수");
	// s1.setDepartment("컴퓨터공학과");
	// s1.setCreateDate(LocalDateTime.now());
	// this.studentRepository.save(s1);

	// Student s2 = new Student();
	// s2.setStudentNo(2026002);
	// s2.setName("이서연");
	// s2.setDepartment("경영학과");
	// s2.setCreateDate(LocalDateTime.now());
	// this.studentRepository.save(s2);

	// Student s3 = new Student();
	// s3.setStudentNo(2026003);
	// s3.setName("박지훈");
	// s3.setDepartment("소프트웨어학과");
	// s3.setCreateDate(LocalDateTime.now());
	// this.studentRepository.save(s3);

	// Student s4 = new Student();
	// s4.setStudentNo(2026004);
	// s4.setName("최유진");
	// s4.setDepartment("전자공학과");
	// s4.setCreateDate(LocalDateTime.now());
	// this.studentRepository.save(s4);

	// Student s5 = new Student();
	// s5.setStudentNo(2026005);
	// s5.setName("정하늘");
	// s5.setDepartment("컴퓨터공학과");
	// s5.setCreateDate(LocalDateTime.now());
	// this.studentRepository.save(s5);

	// Subject j1 = new Subject();
	// j1.setSubjectCode("CS101");
	// j1.setName("자바 프로그래밍");
	// j1.setProfessor("김철수");
	// j1.setCredit(new BigDecimal(4.0));
	// this.subjectRepository.save(j1);

	// Subject j2 = new Subject();
	// j2.setSubjectCode("CS102");
	// j2.setName("데이터베이스");
	// j2.setProfessor("이영희");
	// j2.setCredit(new BigDecimal(3.5));
	// this.subjectRepository.save(j2);

	// Subject j3 = new Subject();
	// j3.setSubjectCode("CS103");
	// j3.setName("자료구조");
	// j3.setProfessor("박민수");
	// j3.setCredit(new BigDecimal(3.0));
	// this.subjectRepository.save(j3);

	// Subject j4 = new Subject();
	// j4.setSubjectCode("CS104");
	// j4.setName("컴퓨터 네트워크");
	// j4.setProfessor("최지훈");
	// j4.setCredit(new BigDecimal(4.5));
	// this.subjectRepository.save(j4);

	// Subject j5 = new Subject();
	// j5.setSubjectCode("CS105");
	// j5.setName("인공지능 개론");
	// j5.setProfessor("정유진");
	// j5.setCredit(new BigDecimal(4.0));
	// this.subjectRepository.save(j5);

	}

}
