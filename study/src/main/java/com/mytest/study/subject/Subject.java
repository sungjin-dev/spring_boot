package com.mytest.study.subject;

import java.math.BigDecimal;

import com.mytest.study.student.Student;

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
public class Subject {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 200)
    private String subjectCode;

    @Column(length = 200)
    private String name;

    @Column(length = 200)
    private String professor;

    @Column
    private BigDecimal  credit;

    @ManyToOne
    private Student student;
}
