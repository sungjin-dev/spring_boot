package com.myproject.sungjin.product;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer>{  // Jpa에서 상속을 받아서 메서드를 사용할 수 있게되는 듯함
    Page<Product> findByproductNameContainingIgnoreCase(String kw, Pageable pageable);
    Page<Product> findAll(Pageable pageable);
}


// findBy  Name  Containing  IgnoreCase
//   │      │       │            │
//   │      │       │            └ 대소문자 무시
//   │      │       └ LIKE %값%
//   │      └ 엔티티의 필드명 (Product.name)
//   └ SELECT ... WHERE