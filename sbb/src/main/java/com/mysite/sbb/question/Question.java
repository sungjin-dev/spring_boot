package com.mysite.sbb.question;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

import com.mysite.sbb.answer.Answer;
import com.mysite.sbb.user.SiteUser;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;  /* 시퀀스 */

    @Column(length = 200)   /*  VARCHAR2(200 CHAR)  : 글자 수 200제한 한글은 100자*/ 
    private String subject;
    
    @Column(length = 200) 
    private String content;

    private LocalDateTime createDate;

    @OneToMany(mappedBy = "question", cascade = CascadeType.REMOVE)
    /* question은 Answer 클래스에 선언된 필드명 (Java 객체의 필드명)*/
    private List<Answer> answerList;  /* DB 데이터를 Java 객체 형태로 다루기 위해서 */

    @ManyToOne
    private SiteUser author;

    private LocalDateTime modifyDate;

    @ManyToMany
    Set<SiteUser> voter;
}

// @Id	해당 필드를 기본키(PK)로 지정
// @GeneratedValue	기본키 값을 자동 생성하도록 지정
// GenerationType.IDENTITY	DB의 자동 증가 기능을 이용