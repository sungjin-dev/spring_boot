package com.mysite.bookshop.review;

import java.security.Principal;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.server.ResponseStatusException;

import com.mysite.bookshop.goods.Goods;
import com.mysite.bookshop.goods.GoodsService;
import com.mysite.bookshop.member.SiteUser;
import com.mysite.bookshop.member.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequestMapping("/review")
@RequiredArgsConstructor
@Controller
public class ReviewController {
    private final GoodsService goodsService;
    private final ReviewService reviewService;
    private final UserService userService;

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/modify/{id}")
    public String reviewModify(ReviewForm reviewForm, @PathVariable("id") Integer id, Principal principal) {
        
        Review review = this.reviewService.getReview(id);

        if(!review.getAuthor().getMemberId().equals(principal.getName())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "수정권한이 없습니다.");
        }
        reviewForm.setContent(review.getContent());
        return "review_form";
    }
    
    @PreAuthorize("isAuthenticated()")
    @PostMapping("/create/{id}")
    public String createReview(Model model, @PathVariable("id") Integer id,
    @Valid ReviewForm reviewForm, BindingResult bindingResult, Principal principal) {

        Goods Goods = this.goodsService.getGoods(id);
        SiteUser siteUser = this.userService.getUser(principal.getName());

        if(bindingResult.hasErrors()){
            model.addAttribute("Goods", Goods);
            return "goods_detail";
        }
        
        Review review = this.reviewService.create(Goods, reviewForm.getContent(), siteUser);
        return String.format("redirect:/goods/detail/%s#review_%s", review.getGoods().getId(), review.getId());
    }
    
    @PreAuthorize("isAuthenticated()")
    @PostMapping("/modify/{id}")
    public String reviewModify(@Valid ReviewForm reviewForm, BindingResult bindingResult, @PathVariable("id") Integer id, Principal principal){
       
        if(bindingResult.hasErrors()){
            return "review_form";
        }

        Review review = this.reviewService.getReview(id);
        if (!review.getAuthor().getMemberId().equals(principal.getName())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "수정권한이 없습니다.");
        }
        this.reviewService.modify(review, reviewForm.getContent());
        return String.format("redirect:/Goods/detail/%s#review_%s", review.getGoods().getId(), review.getId());                  
    }
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/delete/{id}")
    public String reviewDelete(Principal principal, @PathVariable("id") Integer id) {
        Review review = this.reviewService.getReview(id);
        if (!review.getAuthor().getMemberId().equals(principal.getName())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "삭제권한이 없습니다.");
        }
        this.reviewService.delete(review);
        return String.format("redirect:/Goods/detail/%s", review.getGoods().getId());
    }
    
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/vote/{id}")
    public String voteReview(Principal principal, @PathVariable("id") Integer id) {
        Review review = this.reviewService.getReview(id);
        SiteUser siteUser = this.userService.getUser(principal.getName());
        this.reviewService.vote(review, siteUser);
        return String.format("redirect:/goods/detail/%s#review_%s", review.getGoods().getId(), review.getId());
    } 
       
}
