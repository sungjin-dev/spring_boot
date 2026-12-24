package com.myproject.sungjin.review;

import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedDate;

import com.myproject.sungjin.product.Product;
import com.myproject.sungjin.user.SiteUser;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 200)
    private String content;

    @CreatedDate
    private LocalDateTime createDate;

    @ManyToOne
    private Product product;

    @ManyToOne
    private SiteUser author;

    private LocalDateTime modifyDate;

    // @ManyToOne 필드가 있으면 JPA는 review 테이블에 외래키 컬럼(product_id) 을 만듦
}
