package com.myproject.sungjin.product;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.myproject.sungjin.review.ReviewForm;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequestMapping("/product")
@RequiredArgsConstructor
@Controller
public class ProductController {
    private final ProductService productService;
    private final ProductRepository productRepository;

    @GetMapping("/create")
    public String productCreate(ProductForm productForm) {
        return "product_form";
    }

    @GetMapping("/list")
    public String list(Model model, 
        @RequestParam(value = "keyword", defaultValue = "") String kw,
        @RequestParam(value = "page", defaultValue = "0") int page) {

        String keyword = kw.trim();
            
            Page<Product> paging = this.productService.getList(keyword, page);  // 자동 쿼리 결과를 받음
        model.addAttribute("paging", paging);
        model.addAttribute("keyword", keyword);  // 화면에서 검색어 유지용

        return "product_list";
    }
                                    /* ReviewForm reviewForm = new ReviewForm();
                                    model.addAttribute("reviewForm", reviewForm); */
    @GetMapping("/detail/{id}")
    public String detail(Model model, @PathVariable("id") Integer id, ReviewForm reviewForm
) {
        Product product = this.productService.getProduct(id);
        model.addAttribute("product", product);
        return "product_detail";
    }

    @GetMapping("/modify/{id}")
    public String modify(Model model, @PathVariable("id") Integer id) {
        Product product = this.productService.getProduct(id);
        model.addAttribute("product", product);
        return "product_modify";
    }

    @GetMapping("/delete/{id}")
    public String getDelete(@PathVariable("id") Integer id) {
        return "product_delete";
    }

    @PostMapping("/create")
    public String createProduct(Model model, 
    @Valid ProductForm productForm, BindingResult bindingResult) {

        if(bindingResult.hasErrors()) {
            return "product_form";
        }    

    this.productService.create(productForm.getProductName(), productForm.getPrice(), productForm.getDescription());
    return String.format("redirect:/product/list");
    }

    @PostMapping("/modify/{id}")
    public String modifyProduct(@PathVariable("id") Integer id, 
                          @Valid ProductForm productForm, BindingResult bindingResult){
        Product product = this.productService.getProduct(id);
        if(bindingResult.hasErrors()) {
            return "product_modify";
        }
        this.productService.modify(product, productForm.getProductName(), productForm.getPrice(), productForm.getDescription());
        return String.format("redirect:/product/detail/%s", product.getId());                  
    }

    @PostMapping("/delete/{id}")
    public String deleteProduct(@PathVariable("id") Integer id){
        this.productRepository.deleteById(id);
        return String.format("redirect:/product/list");                  
    }

  
}
