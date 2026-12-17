package com.mytest.study.enrollment;

import java.time.LocalDateTime;

import com.mytest.study.student.Student;
import com.mytest.study.subject.Subject;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Enrollment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column
    private Integer semester;

    private LocalDateTime createDate;

    @Column(length = 200)
    private String grade;

    @ManyToOne
    private Student student;

    @ManyToOne
    private Subject subject;
}



// @ManyToOne
//     @JoinColumn(name = "subject_id") -> 외래키 직접 입력도 가능
//      