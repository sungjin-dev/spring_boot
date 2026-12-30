package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Comt;
import com.example.demo.entity.Member;
import com.example.demo.exception.DataNotFoundException;
import com.example.demo.repository.ComtRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ComtService {
    private final ComtRepository comtRepository;

    public Comt create(Member member, String content) {
        Comt comt = new Comt();
        comt.setContent(content);
        comt.setCreateDate(LocalDateTime.now());
        comt.setMember(member);
        this.comtRepository.save(comt);
        return comt;
    }

    public Comt getComt(Integer id) {
        Optional<Comt> comt = this.comtRepository.findById(id);
        if (comt.isPresent()) {
            return comt.get();
        } else {
            throw new DataNotFoundException("comt not found");
        }
    }

    public void modify(Comt comt, String content) {
        comt.setContent(content);
        comt.setModifyDate(LocalDateTime.now());
        this.comtRepository.save(comt);
    }

    public void delete(Comt comt) {
        this.comtRepository.delete(comt);
    }
}
