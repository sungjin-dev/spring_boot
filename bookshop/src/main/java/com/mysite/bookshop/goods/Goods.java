package com.mysite.bookshop.goods;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

import com.mysite.bookshop.member.SiteUser;
import com.mysite.bookshop.review.Review;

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

@Setter
@Getter
@Entity
public class Goods {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id; 

    @Column(length = 200)
    private String goods_sort;

    @Column(length = 500)
    private String goods_title;

    @Column(length = 200)
    private String goods_writer;

    @Column(length = 200)
    private String goods_publisher;

    private Long goods_price;

    private Long goods_sales_price;

    private Integer goods_point;

    private LocalDate publishedDate;

    private Integer goods_total_page;

    @Column(length = 200)
    private String goods_isbn;

    private Long goods_delivery_price;

    private LocalDate goods_delivery_date;

    @Column(length = 200)
    private String goods_status;

    @Column(length = 1000)
    private String goods_intro;

    @Column(length = 1000)
    private String goods_writer_intro;

    @Column(length = 1000)
    private String goods_publisher_comment;

    @Column(length = 1000)
    private String goods_recommendation;

    @Column(length = 200)
    private String goods_contents_order;

    private LocalDate goods_entered_date;

    private LocalDateTime modifyDate;

    private LocalDateTime createDate;
    
    @OneToMany(mappedBy = "goods", cascade = CascadeType.REMOVE)
    
    private List<Review> reviewList;

    @ManyToOne
    private SiteUser author;

    @ManyToMany
    Set<SiteUser> voter;
}

// private List<Review> reviewList;