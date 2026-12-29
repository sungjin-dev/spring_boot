package com.mysite.bookshop.goods_detail;

import java.time.LocalDateTime;

import com.mysite.bookshop.goods.Goods;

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
public class GoodsDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 200)
    private String fileName;

    @Column(length = 200)
    private String reg_id;

    @Column(length = 200)
    private String fileType;

    private LocalDateTime credate;

    @ManyToOne
    private Goods goods;
}
