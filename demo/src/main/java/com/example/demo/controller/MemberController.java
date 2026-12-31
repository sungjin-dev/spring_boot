package com.example.demo.controller;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.dto.ComtCreateDto;
import com.example.demo.dto.MemberCreateDto;
import com.example.demo.dto.MemberUpdateDto;
import com.example.demo.entity.Member;
import com.example.demo.service.MemberService;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequestMapping("/member")
@RequiredArgsConstructor
@Controller
public class MemberController {
    private final MemberService memberService;

    @GetMapping("/create")
    public String signup(MemberCreateDto memberCreateDto) {
        return "member_form";
    }

    @PostMapping("/create")
    public String signup(@Valid MemberCreateDto memberCreateDto, BindingResult bindingResult) {
        if(bindingResult.hasErrors()) {
            return "member_form";
        }

        try {
            memberService.create(memberCreateDto.getUsername(), memberCreateDto.getEmail(), memberCreateDto.getBio());

        } catch (DataIntegrityViolationException e) {
            e.printStackTrace();
            bindingResult.reject("signupFailed", "이미 등록된 사용자입니다.");
            return "member_form";
        } catch (Exception e) {
            e.printStackTrace();
            bindingResult.reject("signupFailed", e.getMessage());
            return "member_form";
        }
        return "redirect:/member/list";
    }
    @GetMapping("/list")
    public String list(Model model, 
        @RequestParam(value="page", defaultValue = "0") int page, 
        @RequestParam(value="kw", defaultValue = "") String kw) {
    
        Page<Member> paging = this.memberService.getList(page, kw);
        model.addAttribute("paging", paging);
        model.addAttribute("kw", kw);
        return "member_list";
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/modify/{id}")
    public String MemberModify(MemberUpdateDto memberUpdateDto, @PathVariable("id") Integer id) {
        Member member = this.memberService.getMember(id);

        memberUpdateDto.setUsername(member.getUsername());
        memberUpdateDto.setBio(member.getBio());
        memberUpdateDto.setEmail(member.getEmail());

        return "member_form";
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/modify/{id}")
    public String memberModify(@PathVariable("id") Integer id, 
                          @Valid MemberUpdateDto memberUpdateDto, BindingResult bindingResult){

        if(bindingResult.hasErrors()) {
            return "member_form";
        }
        Member member = this.memberService.getMember(id);

        this.memberService.modify(member, memberUpdateDto.getUsername(), memberUpdateDto.getBio(), memberUpdateDto.getEmail());
        return String.format("redirect:/member/detail/%s", id);                  
    }

    @Transactional
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/delete/{id}")
    public String memberDelete(@PathVariable("id") Integer id) {
        Member member = this.memberService.getMember(id);
    
        this.memberService.delete(member);
        return "redirect:/";
    }

    @GetMapping("/detail/{id}")
    public String detail(Model model, @PathVariable("id") Integer id, ComtCreateDto comtCreateDto) {
        Member member = this.memberService.getMember(id);
        model.addAttribute("member", member);
        return "member_detail";
    }
 
}
