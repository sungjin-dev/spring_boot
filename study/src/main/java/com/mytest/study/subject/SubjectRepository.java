package com.mytest.study.subject;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectRepository extends JpaRepository<Subject, Integer>{
    Subject findBySubjectCode(String subjectCode);
}
