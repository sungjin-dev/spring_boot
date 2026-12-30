package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Member;
import com.example.demo.exception.DataNotFoundException;
import com.example.demo.repository.MemberRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class MemberService {
    private final MemberRepository memberRepository;

    public Member create(String username, String email,  String dio) {
        Member member = new Member();
        member.setUsername(username);
        member.setEmail(email);
        member.setBio(dio);
        this.memberRepository.save(member);
        return member;
    }

     public void modify(Member member, String username, String bio, String email) {
        member.setUsername(username);
        member.setBio(bio);
        member.setEmail(email);
        member.setModifyDate(LocalDateTime.now());
        this.memberRepository.save(member);
    }

    public Page<Member> getList(int page, String kw) {
    
        Pageable pageable = PageRequest.of(page, 10);
        return this.memberRepository.findByUsernameContaining(kw, pageable);
    }

    public Member getMember(Integer id) {
        Optional<Member> member = this.memberRepository.findById(id);
        if (member.isPresent()) {
            return member.get();
        } else {
            throw new DataNotFoundException("member not found");
        }
    }

    public void delete(Member member){
        this.memberRepository.delete(member);
    }


}
