package com.myproject.sungjin.review;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReviewForm {

    @NotEmpty(message = "제목은 반드시 입력해주세요.")
    @Size(max=200)
    private String subject;

    @NotEmpty(message = "제목은 반드시 입력해주세요.")
    @Size(max=200)
    private String content;

    private LocalDateTime createDate;

}
