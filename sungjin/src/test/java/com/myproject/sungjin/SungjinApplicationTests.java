package com.myproject.sungjin;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.myproject.sungjin.product.Product;
import com.myproject.sungjin.product.ProductRepository;
import com.myproject.sungjin.review.Review;
import com.myproject.sungjin.review.ReviewRepository;

@SpringBootTest
class SungjinApplicationTests {

	@Autowired
	private ProductRepository productRepository;

	@Autowired
	private ReviewRepository reviewRepository;

	@Test
	void contextLoads() {
	}
	

		
}
