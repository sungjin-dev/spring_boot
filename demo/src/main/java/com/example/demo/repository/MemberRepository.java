package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.entity.Comt;
import com.example.demo.entity.Member;

public interface MemberRepository extends JpaRepository<Member, Integer>{
    Page<Member> findAll(Pageable pageable);
    Optional<Comt> findByUsername(String username); 
    @Query("select "
        + "distinct m "
        + "from Member m "
        + "left outer join Comt c on c.member = m "
        + "where "
        + "     m.username like %:kw% "
        + "     or m.email like %:kw% "
        + "     or c.content like %:kw% ")
    Page<Member> findByUsernameContaining(@Param("kw") String kw, Pageable pageable);

}
