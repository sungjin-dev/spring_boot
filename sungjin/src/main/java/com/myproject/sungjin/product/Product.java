package com.myproject.sungjin.product;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

import com.myproject.sungjin.review.Review;
import com.myproject.sungjin.user.SiteUser;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 200)   
    private String productName;
    
    @Column
    private Integer price;

    @Column(length = 200)   
    private String description;

    @OneToMany(mappedBy = "product", cascade = CascadeType.REMOVE)
    
    private List<Review> reviewList;

    private LocalDateTime createDate;

    @ManyToOne
    private SiteUser author;

    private LocalDateTime modifyDate;

    @ManyToMany
    Set<SiteUser> voter;
}
