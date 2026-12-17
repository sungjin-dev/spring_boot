package com.mytest.study.student;

import java.time.LocalDateTime;
import java.util.List;

import com.mytest.study.subject.Subject;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private Integer studentNo;

    @Column(length = 200)
    private String name;

    @Column(length = 200)
    private String department;

    private LocalDateTime createDate;

    @OneToMany(mappedBy = "student", cascade = CascadeType.REMOVE)

    private List<Subject> subjectList;
}
