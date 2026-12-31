package com.mysite.bookshop.goods;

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

    public void create(GoodsForm goodsForm) {

            Goods goods = new Goods();

            goods.setGoods_sort(goodsForm.getGoods_sort());
            goods.setGoods_title(goodsForm.getGoods_title());
            goods.setGoods_writer(goodsForm.getGoods_writer());
            goods.setGoods_publisher(goodsForm.getGoods_publisher());
            goods.setGoods_price(goodsForm.getGoods_price());
            goods.setGoods_sales_price(goodsForm.getGoods_sales_price());
            goods.setGoods_point(goodsForm.getGoods_point());
            goods.setPublishedDate(goodsForm.getPublishedDate());
            goods.setGoods_total_page(goodsForm.getGoods_total_page());
            goods.setGoods_isbn(goodsForm.getGoods_isbn());
            goods.setGoods_delivery_price(goodsForm.getGoods_delivery_price());
            goods.setGoods_delivery_date(goodsForm.getGoods_delivery_date());
            goods.setGoods_status(goodsForm.getGoods_status());
            goods.setGoods_intro(goodsForm.getGoods_intro());
            goods.setGoods_writer_intro(goodsForm.getGoods_writer_intro());
            goods.setGoods_publisher_comment(goodsForm.getGoods_publisher_comment());
            goods.setGoods_recommendation(goodsForm.getGoods_recommendation());
            goods.setGoods_contents_order(goodsForm.getGoods_contents_order());
            goods.setGoods_entered_date(goodsForm.getGoods_entered_date());

            goods.setCreateDate(LocalDateTime.now());

            this.goodsRepository.save(goods);
        }

    public void modify(Goods goods, GoodsForm goodsForm) {

            goods.setGoods_sort(goodsForm.getGoods_sort());
            goods.setGoods_title(goodsForm.getGoods_title());
            goods.setGoods_writer(goodsForm.getGoods_writer());
            goods.setGoods_publisher(goodsForm.getGoods_publisher());
            goods.setGoods_price(goodsForm.getGoods_price());
            goods.setGoods_sales_price(goodsForm.getGoods_sales_price());
            goods.setGoods_point(goodsForm.getGoods_point());
            goods.setPublishedDate(goodsForm.getPublishedDate());
            goods.setGoods_total_page(goodsForm.getGoods_total_page());
            goods.setGoods_isbn(goodsForm.getGoods_isbn());
            goods.setGoods_delivery_price(goodsForm.getGoods_delivery_price());
            goods.setGoods_delivery_date(goodsForm.getGoods_delivery_date());
            goods.setGoods_status(goodsForm.getGoods_status());
            goods.setGoods_intro(goodsForm.getGoods_intro());
            goods.setGoods_writer_intro(goodsForm.getGoods_writer_intro());
            goods.setGoods_publisher_comment(goodsForm.getGoods_publisher_comment());
            goods.setGoods_recommendation(goodsForm.getGoods_recommendation());
            goods.setGoods_contents_order(goodsForm.getGoods_contents_order());
            goods.setGoods_entered_date(goodsForm.getGoods_entered_date());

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
        sorts.add(Sort.Order.desc("createDate").nullsLast());
        Pageable pageable = PageRequest.of(page, 10, Sort.by(sorts));

        return this.goodsRepository.findAllByKeyword(kw, pageable);     
    }

    public void vote(Goods goods, SiteUser siteUser) {
        goods.getVoter().add(siteUser);
        this.goodsRepository.save(goods);
    }
}
