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

    @GetMapping("/create")
    public String form(Model model) {
        return "product_form";
    }
  
    @GetMapping(value = "/product/detail/{id}")
    public String detail(Model model, @PathVariable("id") Integer id) {
        Product product = this.productService.getProduct(id);
        model.addAttribute("product", product);
        return "product_detail";
    }

    @PostMapping("/create")
    public String createProduct(Model model, 
    @RequestParam(value="pName") String pName, 
    @RequestParam(value="price") String price,
    @RequestParam(value="description") String description) {

    this.productService.create(pName, price, description);
    return String.format("redirect:/question/detail");
    }
}
