package com.mysite.bookshop.cart;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mysite.bookshop.goods.Goods;
import com.mysite.bookshop.member.SiteUser;

public interface CartRepository extends JpaRepository<Cart, Integer>{
    List<Cart> findByCustomer(SiteUser customer);
    Optional<Cart> findByCustomerAndGoods(SiteUser customer, Goods goods);
}


// SELECT *
// FROM CART
// WHERE CUSTOMER_ID = ?
// AND GOODS_ID = ?;

// 여러 상품 -> List 
// 단일 상품(타겟) - > Optional