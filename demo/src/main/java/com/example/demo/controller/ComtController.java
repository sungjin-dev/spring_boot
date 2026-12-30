package com.example.demo.controller;

import java.security.Principal;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.dto.ComtCreateDto;
import com.example.demo.entity.Comt;
import com.example.demo.entity.Member;
import com.example.demo.service.ComtService;
import com.example.demo.service.MemberService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequestMapping("/comt")
@RequiredArgsConstructor
@Controller
public class ComtController {
    private final MemberService memberService;
    private final ComtService comtService;

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/modify/{id}")
    public String comtModify(ComtCreateDto comtCreateDto, @PathVariable("id") Integer id, Principal principal) {
        
        Comt comt = this.comtService.getComt(id);

        comtCreateDto.setContent(comt.getContent());
        return "comt_form";
    }
    
    @PreAuthorize("isAuthenticated()")
    @PostMapping("/create/{id}")
    public String createComt(Model model, @PathVariable("id") Integer id,
    @Valid ComtCreateDto comtCreateDto, BindingResult bindingResult, Principal principal) {

        Member member = this.memberService.getMember(id);

        if(bindingResult.hasErrors()){
            model.addAttribute("member", member);
            return "member_detail";
        }
        
        Comt comt = this.comtService.create(member, comtCreateDto.getContent());
        return String.format("redirect:/member/detail/%s#comt_%s", comt.getMember().getId(), comt.getId());
    }
    
    @PreAuthorize("isAuthenticated()")
    @PostMapping("/modify/{id}")
    public String comtModify(@Valid ComtCreateDto comtCreateDto, BindingResult bindingResult, @PathVariable("id") Integer id, Principal principal){
       
        if(bindingResult.hasErrors()){
            return "comt_form";
        }

        Comt comt = this.comtService.getComt(id);
        
        this.comtService.modify(comt, comtCreateDto.getContent());
        return String.format("redirect:/member/detail/%s#comt_%s", comt.getMember().getId(), comt.getId());                  
    }
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/delete/{id}")
    public String comtDelete(Principal principal, @PathVariable("id") Integer id) {
        Comt comt = this.comtService.getComt(id);
        
        this.comtService.delete(comt);
        return String.format("redirect:/member/detail/%s", comt.getMember().getId());
    }
}
