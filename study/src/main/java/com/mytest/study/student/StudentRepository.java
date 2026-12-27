package com.mytest.study.student;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer>{
    Student findByStudentNo(Integer studentNo);
    Page<Student> findAll(Pageable pageable);
    Page<Student> findByStudentNameContainingIgnoreCase(String kw, Pageable pageable);
}
