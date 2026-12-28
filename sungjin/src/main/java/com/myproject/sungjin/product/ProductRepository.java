package com.myproject.sungjin.product;

import org.aspectj.weaver.patterns.TypePatternQuestions.Question;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Integer>{  // Jpa에서 상속을 받아서 메서드를 사용할 수 있게되는 듯함
    Page<Product> findAll(Pageable pageable);
    Page<Question> findAll(Specification<Question> spec, Pageable pageable);
    @Query("select "
        + "distinct p "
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


// 서로 다른 테이블에 있는 데이터를 한 번의 검색 조건으로 묶기 위해 JOIN