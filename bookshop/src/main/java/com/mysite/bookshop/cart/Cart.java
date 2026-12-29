package com.mysite.bookshop.cart;

import java.time.LocalDateTime;

import com.mysite.bookshop.goods.Goods;
import com.mysite.bookshop.member.SiteUser;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id; 

    private Integer goods_qty;

    private LocalDateTime createDate;

    @ManyToOne
    private Goods goods;

    @ManyToOne
    private SiteUser customoer;

}
