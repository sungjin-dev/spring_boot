package com.myproject.sungjin.review;

import com.myproject.sungjin.product.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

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
    @RequestParam(value = "subject") String subject,
    @RequestParam(value = "content") String content) {

        Product product = this.productService.getProduct(id);
        
        this.reviewService.create(product, subject, content);
        return String.format("redirect:/product/detail/%s", id);
    }

    @PostMapping("/modify/{id}")
    public String modifyReview(@PathVariable("id") Integer id, 
                          @RequestParam("subject")String subject,  
                          @RequestParam("content")String content){
        Review review = this.reviewService.getReview(id);
        this.reviewService.modify(review, subject, content);
        return String.format("redirect:/product/detail/%s", review.getProduct().getId());                  
    }
       
    }
     

