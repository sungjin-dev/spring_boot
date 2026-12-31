package com.mysite.bookshop.goods;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GoodsForm {
    @NotEmpty(message = "상품종류는 반드시 입력해주세요.")
    @Size(max=200)
    private String goods_sort;

    @NotEmpty(message = "상품명은 반드시 입력해주세요.")
    @Size(max=500)
    private String goods_title;

    @NotEmpty(message = "작가 반드시 입력해주세요.")
    @Size(max=200)
    private String goods_writer;

    @NotEmpty(message = "출판사는 반드시 입력해주세요.")
    @Size(max=200)
    private String goods_publisher;

    @NotNull(message = "가격은 반드시 입력해주세요.")
    private Long goods_price;

    @NotNull(message = "판매가격은 반드시 입력해주세요.")
    private Long goods_sales_price;

    private Integer goods_point;

    @NotNull(message = "출판일은 반드시 입력해주세요.")
    private LocalDate publishedDate;

    private Integer goods_total_page;

    @NotEmpty(message = "도서식별번호 반드시 입력해주세요.")
    @Size(max=500)
    private String goods_isbn;

    @NotNull(message = "배달가격은 반드시 입력해주세요.")
    private Long goods_delivery_price;

    @NotNull(message = "상품배송일은 반드시 입력해주세요.")
    private LocalDate goods_delivery_date;

    @NotEmpty(message = " 분류는 반드시 입력해주세요.")
    @Size(max=200)
    private String goods_status;

    @NotEmpty(message = "ISBN번호 반드시 입력해주세요.")
    @Size(max=1000)
    private String goods_intro;

    @NotEmpty(message = "저자 소개는 반드시 입력해주세요.")
    @Size(max=1000)
    private String goods_writer_intro;

    @NotEmpty(message = "출판사평은 반드시 입력해주세요.")
    @Size(max=1000)
    private String goods_publisher_comment;

    @NotEmpty(message = "도서 추천은 반드시 입력해주세요.")
    @Size(max=1000)
    private String goods_recommendation;

    @NotEmpty(message = "상품목차는 반드시 입력해주세요.")
    @Size(max=200)
    private String goods_contents_order;

    @NotNull(message = "상품입고일은 반드시 입력해주세요.")
    private LocalDate goods_entered_date;

    private LocalDateTime createDate;
    
    private LocalDateTime modifyDate;

}
