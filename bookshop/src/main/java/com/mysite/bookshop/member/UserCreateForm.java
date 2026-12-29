package com.mysite.bookshop.member;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserCreateForm {
    @Size(min = 3, max = 25)
    @NotEmpty(message = "사용자 ID는 필수항목입니다.")
    private String memberId;

    @NotEmpty(message = "성함은 필수항목입니다.")
    private String memberName;

    @NotEmpty(message = "비밀번호는 필수항목입니다.")
    private String password1;

    @NotEmpty(message = "비밀번호 확인은 필수항목입니다.")
    private String password2;

    @NotEmpty(message = "성별은 필수항목입니다.")
    private String memberGender;

    @NotEmpty(message = "성별은 필수항목입니다.")
    private String phoneNo;

    @NotEmpty(message = "이메일은 필수항목입니다.")
    @Email
    private String email;
    
    @NotEmpty(message = "주소는 필수항목입니다.")
    private String address;

    private LocalDate memberBirth;

    private LocalDateTime joinDate;
    
}
