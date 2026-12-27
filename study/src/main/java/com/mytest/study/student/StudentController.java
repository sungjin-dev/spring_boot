package com.mytest.study.student;

import com.mytest.study.user.UserService;
import java.security.Principal;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

import com.mytest.study.user.SiteUser;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequestMapping("/student")
@RequiredArgsConstructor
@Controller
public class StudentController {

    private final UserService userService;
    private final StudentService studentService;

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/create")
    public String studentCreate(StudentForm studentForm){
        return "student_form";
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/create")
    public String createStudent(@Valid StudentForm studentForm, BindingResult bindingResult, Principal principal){
        if(bindingResult.hasErrors()){
            return "student_form";
        }
        SiteUser siteUser = this.userService.getUser(principal.getName());
        this.studentService.create(studentForm.getStudentNo(), studentForm.getStudentName(), studentForm.getDepartment(), siteUser);
        return String.format("redirect:/student/list");
    }

    @GetMapping("/list")
    public String list(Model model, 
        @RequestParam(value = "keyword", defaultValue = "") String kw,
        @RequestParam(value = "page", defaultValue = "0") int page) {

        String keyword = kw.trim();
            
        Page<Student> paging = this.studentService.getList(keyword,page);
        model.addAttribute("paging", paging);
        model.addAttribute("keyword", keyword);
        
        return "student_list";
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/modify/{id}")
    public String modifyStudent(StudentForm studentForm, @PathVariable("id") Integer id, Principal principal) {
        Student student = this.studentService.getStudent(id);
        if (!student.getAuthor().getUsername().equals(principal.getName())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "수정 권한이 없습니다.");
        }

    studentForm.setStudentNo(student.getStudentNo());
    studentForm.setStudentName(student.getStudentName());
    studentForm.setDepartment(student.getDepartment());
    return "student_form";

    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/modify/{id}")
    public String modifyStudent(@Valid StudentForm studentForm, BindingResult bindingResult, Principal principal, @PathVariable("id") Integer id) {
        if(bindingResult.hasErrors()) {
            return "student_form";
        }
        Student student = this.studentService.getStudent(id);
        if (!student.getAuthor().getUsername().equals(principal.getName())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"수정권한이 없습니다.");
        }
        this.studentService.modify(student, studentForm.getStudentNo(), studentForm.getStudentName(), studentForm.getDepartment());
        return String.format("redirect:/student/detail/%s", id);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/delete/{id}")
    public String deleteStudent(Principal principal, @PathVariable("id") Integer id){
        Student student = this.studentService.getStudent(id);
        if(!student.getAuthor().getUsername().equals(principal.getName())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "삭제권한이 없습니다.");
        }
        this.studentService.delete(student);
        return "redirect:/";
    }
}