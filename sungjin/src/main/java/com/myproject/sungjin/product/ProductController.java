package com.myproject.sungjin.product;

import java.security.Principal;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

import com.myproject.sungjin.review.ReviewForm;
import com.myproject.sungjin.user.SiteUser;
import com.myproject.sungjin.user.SiteUserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequestMapping("/product")
@RequiredArgsConstructor
@Controller
public class ProductController {
    private final ProductService productService;
    private final SiteUserService siteUserService;

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/create")
    public String productCreate(ProductForm productForm) {
        return "product_form";
    }

    @GetMapping("/list")
    public String list(Model model, 
        @RequestParam(value = "page", defaultValue = "0") int page,
        @RequestParam(value = "kw", defaultValue = "") String kw) {

        Page<Product> paging = this.productService.getList(page, kw);  // 자동 쿼리 결과를 받음
        model.addAttribute("paging", paging);
        model.addAttribute("kw", kw);  // 화면에서 검색어 유지용

        return "product_list";
    }
                                    /* ReviewForm reviewForm = new ReviewForm();
                                    model.addAttribute("reviewForm", reviewForm); */
    @GetMapping("/detail/{id}")
    public String detail(Model model, @PathVariable("id") Integer id, ReviewForm reviewForm) {
        Product product = this.productService.getProduct(id);
        model.addAttribute("product", product);
        return "product_detail";
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/delete/{id}")
    public String productDelete(Principal principal, @PathVariable("id") Integer id) {
        Product product = this.productService.getProduct(id);
        if (!product.getAuthor().getUsername().equals(principal.getName())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "삭제권한이 없습니다.");
        }
        this.productService.delete(product);
        return "redirect:/";
    }
    
    @PreAuthorize("isAuthenticated()")
    @PostMapping("/create")
    public String createProduct(@Valid ProductForm productForm, BindingResult bindingResult, Principal principal) {

        if(bindingResult.hasErrors()) {
            return "product_form";
        }    
    SiteUser siteUser = this.siteUserService.getUser(principal.getName());   
    this.productService.create(productForm.getProductName(), productForm.getPrice(), productForm.getDescription(), siteUser);
    return String.format("redirect:/product/list");
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/modify/{id}")
    public String ProductModify(ProductForm productForm, @PathVariable("id") Integer id, Principal principal) {
        
        Product product = this.productService.getProduct(id);
        
        if (!product.getAuthor().getUsername().equals(principal.getName())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "수정권한이 없습니다.");
        }

        productForm.setProductName(product.getProductName());
        productForm.setPrice(product.getPrice());
        productForm.setDescription(product.getDescription());
        return "product_form";
    }


    @PreAuthorize("isAuthenticated()")
    @PostMapping("/modify/{id}")
    public String productModify(@PathVariable("id") Integer id, 
                          @Valid ProductForm productForm, BindingResult bindingResult, Principal principal){

        if(bindingResult.hasErrors()) {
            return "product_form";
        }
        Product product = this.productService.getProduct(id);

        if (!product.getAuthor().getUsername().equals(principal.getName())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "수정권한이 없습니다.");
        }

        this.productService.modify(product, productForm.getProductName(), productForm.getPrice(), productForm.getDescription());
        return String.format("redirect:/product/detail/%s", id);                  
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/vote/{id}")
    public String voteProduct(Principal principal, @PathVariable("id") Integer id) {
        Product product = this.productService.getProduct(id);
        SiteUser siteUser = this.siteUserService.getUser(principal.getName());
        this.productService.vote(product, siteUser);
        return String.format("redirect:/product/detail/%s", id);
    } 
}
