package com.mytest.study.subject;

import java.math.BigDecimal;
import java.util.List;

import com.mytest.study.enrollment.Enrollment;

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
    private BigDecimal credit;

    @OneToMany(mappedBy = "subject",  /* subject는 Enrollment 클래스 내부에 선언된 필드명 */
    cascade = CascadeType.REMOVE)

    private List<Enrollment> enrollmentList;
}
