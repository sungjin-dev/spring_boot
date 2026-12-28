package com.myproject.sungjin.product;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Integer>{  // Jpa에서 상속을 받아서 메서드를 사용할 수 있게되는 듯함
    Page<Product> findByproductNameContainingIgnoreCase(String kw, Pageable pageable);
    Page<Product> findAll(Pageable pageable);
    @Query("select "
        + "distinct q "
        + "from Product p "
        + "left outer join SiteUser u1 on p.author = u1 "
        + "left outer join Review r on r.product = p "
        + "left outer join SiteUser u2 on r.author = u2 "
        + "where "
        + "     p.productName like %:kw% "
        + "     or p.description like %:kw% "
        + "     or r.content like %:kw% "
        + "     or u1.username like %:kw% "
        + "     or u2.username like %:kw% ")
    Page<Product> findAllByKeyword(@Param("kw") String kw, Pageable pageable);
}


// findBy  Name  Containing  IgnoreCase
//   │      │       │            │
//   │      │       │            └ 대소문자 무시
//   │      │       └ LIKE %값%
//   │      └ 엔티티의 필드명 (Product.name)
//   └ SELECT ... WHERE