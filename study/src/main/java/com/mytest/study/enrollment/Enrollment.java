package com.mytest.study.enrollment;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Enrollment {

}


// - id : 수강 PK
// - student_id : 학생 FK
// - subject_id : 과목 FK
// - semester : 수강 학기
// - enrolledDate : 수강 신청일
// - grade : 성적
// - status : 수강 상태