package com.mytest.study.student;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentForm {

    @NotEmpty(message = "학번은 반드시 입력해주세요.")
    @Size(max=500)
    private String studentNo;

    @NotEmpty(message = "학생 이름은 반드시 입력해주세요.")
    @Size(max=200)
    private String studentName;

    @NotEmpty(message = "학과는 반드시 입력해주세요.")
    @Size(max=200)
    private String department;

    
}
