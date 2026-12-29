package com.mysite.bookshop.goods;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface GoodsRepository extends JpaRepository<Goods, Integer>{
    Page<Goods> findAll(Pageable pageable);
    @Query("select "
        + "distinct g "
        + "from Goods g "
        + "where "
        + "     g.goods_sort like %:kw% "
        + "     or g.goods_title like %:kw% "
        + "     or g.goods_writer like %:kw% "
        + "     or g.goods_publisher like %:kw% "
        + "     or g.goods_status like %:kw% "
        + "     or g.goods_intro like %:kw% "
        + "     or g.goods_publisher_comment like %:kw% "
        + "     or g.goods_recommendation like %:kw% "
        + "     or g.goods_contents_order like %:kw% "
        + "     or g.goods_writer_intro like %:kw% ")
    Page<Goods> findAllByKeyword(@Param("kw") String kw, Pageable pageable);
}
