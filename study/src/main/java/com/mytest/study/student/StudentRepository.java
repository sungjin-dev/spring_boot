package com.mytest.study.student;

import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer>{
    Student findByStudentNo(Integer studentNo);
}
