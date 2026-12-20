package com.myproject.sungjin.review;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.myproject.sungjin.DataNotFoundException;
import com.myproject.sungjin.product.Product;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ReviewService {
    private final ReviewRepository reviewRepository;

    public void create(Product product, String subject, String content) {
        Review review = new Review();
        review.setSubject(subject);
        review.setContent(content);
        review.setCreateDate(LocalDateTime.now());
        review.setProduct(product);
        this.reviewRepository.save(review);
    }

    public void modify(Review review, String subject, String content) {
        review.setSubject(subject);
        review.setContent(content);
        this.reviewRepository.save(review);
    }

     public Review getReview(Integer id) {
        Optional<Review> review = this.reviewRepository.findById(id);
        if (review.isPresent()) {
            return review.get();
        } else {
            throw new DataNotFoundException("review not found");
        }
    }
}


// 자바:  review ──(참조)──> product 객체 (id=5, name="노트북", ...)
//                               │
//                               ▼  save() 시 PK만 추출
// DB:    review 행 (product_id = 5)                        객체-관계 매핑(ORM)