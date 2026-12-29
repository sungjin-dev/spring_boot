package com.mysite.bookshop.member;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class SiteUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true)
    private String memberId;

    @Column(unique = true)
    private String memberName;

    private String password;

    private String memberGender;

    @Column(unique = true)
    private String phoneNo;
    
    @Column(unique = true)
    private String email;

    private String address;
    
    private LocalDate memberBirth;

    private LocalDateTime joinDate;

}
