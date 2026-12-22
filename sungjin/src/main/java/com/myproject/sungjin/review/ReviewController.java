package com.myproject.sungjin.review;

import com.myproject.sungjin.product.ProductService;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.myproject.sungjin.product.Product;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;

@RequestMapping("/review")
@RequiredArgsConstructor
@Controller
public class ReviewController {
    
    private final ProductService productService;
    private final ReviewService reviewService;

    @GetMapping("/modify/{id}")
    public String modifyForm(@PathVariable("id") Integer id, Model model) {
        Review review = this.reviewService.getReview(id);
        model.addAttribute("review", review);
        return "review_modify";
    }
   
    @PostMapping("/create/{id}")
    public String createReview(Model model, @PathVariable("id") Integer id,
    @Valid ReviewForm reviewForm, BindingResult bindingResult) {

        Product product = this.productService.getProduct(id);
        if(bindingResult.hasErrors()){
            return "product_detail";
        }
        
        this.reviewService.create(product, reviewForm.getSubject(), reviewForm.getContent());
        return String.format("redirect:/product/detail/%s", id);
    }
    
    @PostMapping("/modify/{id}")
    public String modifyReview(@PathVariable("id") Integer id, 
    @Valid ReviewForm reviewForm, BindingResult bindingResult){
        Review review = this.reviewService.getReview(id);
        if(bindingResult.hasErrors()){
            return "review_modify";
        }
        this.reviewService.modify(review, reviewForm.getSubject(), reviewForm.getContent());
        return String.format("redirect:/product/detail/%s", review.getProduct().getId());                  
    }
       
    }
     

