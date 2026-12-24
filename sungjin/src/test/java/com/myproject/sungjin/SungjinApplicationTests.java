package com.myproject.sungjin;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Commit;

// import com.myproject.sungjin.product.Product;
// import com.myproject.sungjin.product.ProductRepository;
import com.myproject.sungjin.product.ProductService;
// import com.myproject.sungjin.review.Review;
// import com.myproject.sungjin.review.ReviewRepository;

@SpringBootTest
class SungjinApplicationTests {

	@Autowired
	private ProductService productService;

	// @Autowired
	// private ReviewRepository reviewRepository;

	// @Test
	// @Commit
	// void contextLoads() {
	// 	for (int i = 1; i<=300; i++) {
	// 		String productName = String.format("테스트 데이터입니다: [%03d]", i);
	// 		Integer price = 10000;
	// 		String description = "내용무";
	// 		this.productService.create(productName,price,description);
	// 	}
	// }
	

		
}
