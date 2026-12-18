package com.myproject.sungjin.review;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.myproject.sungjin.product.Product;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ReviewService {
    private final ReviewRepository reviewRepository;

    public void create(Product product, String subject, String content) {
        Review review = new Review();
        review.setContent(subject);
        review.setContent(content);
        review.setCreateDate(LocalDateTime.now());
        review.setProduct(product);
        this.reviewRepository.save(review);
    }
}
