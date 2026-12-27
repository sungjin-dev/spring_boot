package com.mytest.study.student;

import java.time.LocalDateTime;
import java.util.List;

import com.mytest.study.enrollment.Enrollment;
import com.mytest.study.user.SiteUser;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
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

    @Column(length = 500)
    private String studentNo;

    @Column(length = 200)
    private String studentName;

    @Column(length = 200)
    private String department;

    private LocalDateTime createDate;

    @OneToMany(mappedBy = "student", cascade = CascadeType.REMOVE)
                        /* student는 Enrollment 클래스 내부에 선언된 필드명 */
    private List<Enrollment> enrollmentList;

    @ManyToOne
    private SiteUser author;

    private LocalDateTime modifyDate;
}


// - @ManyToOne : 외래 키(FK)를 가지고 있는 쪽
// - @OneToMany(mappedBy = "...") : 상대 엔터티가 가진 외래 키를 기준으로 관계를 설정하는 쪽
// - mappedBy : 상대 엔터티의 필드명