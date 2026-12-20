package com.myproject.sungjin.product;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer>{
    List<Product> findByNameContainingIgnoreCase(String keyword);
}

// findBy  Name  Containing  IgnoreCase
//   │      │       │            │
//   │      │       │            └ 대소문자 무시
//   │      │       └ LIKE %값%
//   │      └ 엔티티의 필드명 (Product.name)
//   └ SELECT ... WHERE