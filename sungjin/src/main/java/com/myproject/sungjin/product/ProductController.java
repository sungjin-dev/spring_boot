package com.myproject.sungjin.product;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import lombok.RequiredArgsConstructor;

@RequestMapping("/product")
@RequiredArgsConstructor
@Controller
public class ProductController {
    private final ProductService productService;
    private final ProductRepository productRepository;

    @GetMapping("/create")
    public String form() {
        return "product_form";
    }

    @GetMapping("/list")
    public String list(Model model, 
        @RequestParam(value = "keyword", defaultValue = "") String kw) {

        String keyword = kw.trim();
            
        List<Product> productList = this.productService.getList(keyword);  // 자동 쿼리 결과를 받음
        model.addAttribute("productList", productList);
        model.addAttribute("keyword", keyword);  // 화면에서 검색어 유지용

        return "product_list";
    }
  
    @GetMapping("/detail/{id}")
    public String detail(Model model, @PathVariable("id") Integer id) {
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
    @RequestParam(value="productName") String productName, 
    @RequestParam(value="price") String price,
    @RequestParam(value="description") String description) {

    this.productService.create(productName, price, description);
    return String.format("redirect:/product/list");
    }

    @PostMapping("/modify/{id}")
    public String modifyProduct(@PathVariable("id") Integer id, 
                          @RequestParam("productName")String productName,  
                          @RequestParam("price")String price,
                          @RequestParam("description")String description){
        Product product = this.productService.getProduct(id);
        this.productService.modify(product, productName, price, description);
        return String.format("redirect:/product/detail/%s", product.getId());                  
    }

    @PostMapping("/delete/{id}")
    public String deleteProduct(@PathVariable("id") Integer id){
        this.productRepository.deleteById(id);
        return String.format("redirect:/product/list");                  
    }

  
}
