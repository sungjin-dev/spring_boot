package com.mytest.study.student;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.mytest.study.DataNotFoundException;
import com.mytest.study.user.SiteUser;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;

    public void create(String studentNo, String studentName, String department, SiteUser user){
        Student student = new Student();
        student.setStudentNo(studentNo);
        student.setStudentName(studentName);
        student.setDepartment(department);
        student.setCreateDate(LocalDateTime.now());
        student.setAuthor(user);
        this.studentRepository.save(student); 
    }

    public Page<Student> getList(String kw, int page) {
        List<Sort.Order> sorts = new ArrayList<>();
        sorts.add(Sort.Order.asc("studentNo"));
        Pageable pageable = PageRequest.of(page, 10, Sort.by(sorts));

        if(kw == null || kw.isBlank()) {
            return this.studentRepository.findAll(pageable);
        }
        return this.studentRepository.findByStudentNameContainingIgnoreCase(kw, pageable);
    }

    public Student getStudent(Integer id) {
        Optional<Student> student = this.studentRepository.findById(id);
        if (student.isPresent()) {
            return student.get();
        } else {
            throw new DataNotFoundException("student not found");
        }
    }

    public void modify(Student student, String studentNo, String studentName, String department){
        student.setStudentNo(studentNo);
        student.setStudentName(studentName);
        student.setDepartment(department);
        student.setModifyDate(LocalDateTime.now());
        this.studentRepository.save(student);
    }

    public void delete(Student student) {
        this.studentRepository.delete(student);
    }
}
