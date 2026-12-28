package com.myproject.sungjin.review;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.myproject.sungjin.DataNotFoundException;
import com.myproject.sungjin.product.Product;
import com.myproject.sungjin.user.SiteUser;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ReviewService {
    private final ReviewRepository reviewRepository;

    public Review create(Product product, String content, SiteUser author) {
        Review review = new Review();
        review.setContent(content);
        review.setCreateDate(LocalDateTime.now());
        review.setProduct(product);
        review.setAuthor(author);
        this.reviewRepository.save(review);
        return review;
    }

    public void modify(Review review, String content) {
        review.setContent(content);
        review.setModifyDate(LocalDateTime.now());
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
    public void delete(Review review) {
        this.reviewRepository.delete(review);
    }

    public void vote(Review review, SiteUser siteUser) {
        review.getVoter().add(siteUser);
        this.reviewRepository.save(review);
    }
}


// 자바:  review ──(참조)──> product 객체 (id=5, name="노트북", ...)
//                               │
//                               ▼  save() 시 PK만 추출
// DB:    review 행 (product_id = 5)                        객체-관계 매핑(ORM)