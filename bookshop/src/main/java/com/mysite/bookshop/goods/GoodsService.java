package com.mysite.bookshop.goods;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.mysite.bookshop.DataNotFoundException;
import com.mysite.bookshop.member.SiteUser;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class GoodsService {
    private final GoodsRepository goodsRepository;

    public void create(String goods_sort, String goods_title, String goods_writer, String goods_publisher, 
        Long goods_price, Long goods_sales_price, Integer goods_point, LocalDate publishedDate, Integer goods_total_page, String goods_isbn, Long goods_delivery_price,
        LocalDate goods_delivery_date, String goods_status, String goods_intro, String goods_writer_intro, String goods_publisher_comment, 
        String goods_recommendation, String goods_contents_order, LocalDate goods_entered_date) {
            Goods goods = new Goods();
            goods.setGoods_sort(goods_sort);
            goods.setGoods_title(goods_title);
            goods.setGoods_writer(goods_writer_intro);
            goods.setGoods_publisher(goods_publisher_comment);
            goods.setGoods_price(goods_price);
            goods.setGoods_sales_price(goods_sales_price);
            goods.setGoods_point(goods_point);
            goods.setPublishedDate(null);
            goods.setGoods_total_page(goods_total_page);
            goods.setGoods_isbn(goods_isbn);
            goods.setGoods_delivery_price(goods_delivery_price);
            goods.setGoods_delivery_date(null);
            goods.setGoods_status(goods_status);
            goods.setGoods_intro(goods_intro);
            goods.setGoods_writer_intro(goods_writer_intro);
            goods.setGoods_publisher_comment(goods_publisher_comment);
            goods.setGoods_recommendation(goods_recommendation);
            goods.setGoods_contents_order(goods_contents_order);
            goods.setGoods_entered_date(null);
            goods.setCreateDate(LocalDateTime.now());
            this.goodsRepository.save(goods);
        }

    public void modify(Goods goods, String goods_sort, String goods_title, String goods_writer, String goods_publisher, 
        Long goods_price, Long goods_sales_price, Integer goods_point, LocalDate publishedDate, Integer goods_total_page, String goods_isbn, Long goods_delivery_price,
        LocalDate goods_delivery_date, String goods_status, String goods_intro, String goods_writer_intro, String goods_publisher_comment, 
        String goods_recommendation, String goods_contents_order, LocalDate goods_entered_date) {
            goods.setGoods_sort(goods_sort);
            goods.setGoods_title(goods_title);
            goods.setGoods_writer(goods_writer_intro);
            goods.setGoods_publisher(goods_publisher_comment);
            goods.setGoods_price(goods_price);
            goods.setGoods_sales_price(goods_sales_price);
            goods.setGoods_point(goods_point);
            goods.setPublishedDate(null);
            goods.setGoods_total_page(goods_total_page);
            goods.setGoods_isbn(goods_isbn);
            goods.setGoods_delivery_price(goods_delivery_price);
            goods.setGoods_delivery_date(null);
            goods.setGoods_status(goods_status);
            goods.setGoods_intro(goods_intro);
            goods.setGoods_writer_intro(goods_writer_intro);
            goods.setGoods_publisher_comment(goods_publisher_comment);
            goods.setGoods_recommendation(goods_recommendation);
            goods.setGoods_contents_order(goods_contents_order);
            goods.setGoods_entered_date(null);
            goods.setModifyDate(LocalDateTime.now());
            this.goodsRepository.save(goods);
        }

    public Goods getGoods(Integer id) {
        Optional<Goods> goods = this.goodsRepository.findById(id);
        if(goods.isPresent()) {
            return goods.get();
        } else {
            throw new DataNotFoundException("goods not found");
        }
    }    

    public void delete(Goods goods) {
        this.goodsRepository.delete(goods);
    }

    public Page<Goods> getList(int page, String kw) {
        List<Sort.Order> sorts = new ArrayList<>();
        sorts.add(Sort.Order.desc("publishedDate").nullsLast());
        Pageable pageable = PageRequest.of(page, 10, Sort.by(sorts));

        return this.goodsRepository.findAllByKeyword(kw, pageable);     
    }

    public void vote(Goods goods, SiteUser siteUser) {
        goods.getVoter().add(siteUser);
        this.goodsRepository.save(goods);
    }
}
